#include <iostream>
#include <string>
#include <vector>
#include <filesystem>
#include <cerrno>
#include <cosmo.h>
#include <unistd.h>
#include <limits.h>
#include <cstring>
#include <cstdlib>
#include <termios.h>

namespace fs = std::filesystem;
using namespace std;

enum class Key { None, Up, Down, Tab, Enter, Quit };

struct termios old_tio;

void restore_terminal() {
    tcsetattr(STDIN_FILENO, TCSANOW, &old_tio);
}

void enable_raw_mode() {
    tcgetattr(STDIN_FILENO, &old_tio);
    atexit(restore_terminal);
    struct termios new_tio = old_tio;
    new_tio.c_lflag &= ~(ICANON | ECHO);
    new_tio.c_cc[VMIN] = 1;
    new_tio.c_cc[VTIME] = 0;
    tcsetattr(STDIN_FILENO, TCSANOW, &new_tio);
}

fs::path getExecutablePath() {
    char* path = GetProgramExecutableName();
    if (!path) return {};
    return fs::path(path);
}

fs::path getExecutableDir() {
    fs::path p = getExecutablePath();
    return p.empty() ? fs::path{} : p.parent_path();
}

void clear() {
    cout << "\033[2J\033[H" << flush;
}

Key getKey() {
    char buffer[64] = {0};
    ssize_t res = read(0, buffer, sizeof(buffer) - 1);
    if (res <= 0) return Key::None;

    if (res == 1) {
        switch (buffer[0]) {
            case 'w': case 'W': return Key::Up;
            case 's': case 'S': return Key::Down;
            case '\t':          return Key::Tab;
            case '\r': case '\n': return Key::Enter;
            case 'q': case 'Q': return Key::Quit;
            default: return Key::None;
        }
    }

    if (buffer[0] == '\033' && res >= 3 && buffer[1] == '[') {
        switch (buffer[2]) {
            case 'A': return Key::Up;
            case 'B': return Key::Down;
            default: return Key::None;
        }
    }
    return Key::None;
}

string findTool(const fs::path& dir, const string& base) {
    if (IsWindows()) {
        for (auto& ext : {".cmd", ".exe", ".bat"}) {
            fs::path p = dir / (base + ext);
            if (fs::exists(p)) return p.string();
        }
    } else {
        fs::path p = dir / base;
        if (fs::exists(p)) return p.string();
    }
    return base;
}

// 在指定工作目录下执行命令；Windows 用 cd /d 以支持跨盘符
int runCommand(const fs::path& workdir, const string& cmd) {
    cout << "[" << workdir.string() << "] > " << cmd << endl;
    string full;
    if (IsWindows()) {
        full = "cd /d \"" + workdir.string() + "\" && " + cmd;
    } else {
        full = "cd \"" + workdir.string() + "\" && " + cmd;
    }
    int ret = system(full.c_str());
    cout << "Exit code: " << ret << endl;
    return ret;
}

// 不切换工作目录的命令（如全局 npm 安装）
int runCommand(const string& cmd) {
    cout << "> " << cmd << endl;
    int ret = system(cmd.c_str());
    cout << "Exit code: " << ret << endl;
    return ret;
}

void InitDevelop() {
    fs::path dir = getExecutableDir();

    cout << "Installing @krema-build/krema globally..." << endl;
    int ret = runCommand("npm install -g @krema-build/krema");
    if (ret != 0) {
        cout << "Global install failed. On Linux you may need sudo, or configure npm prefix." << endl;
        cout << "Press any key to continue anyway..." << endl;
        getKey();
    }

    string mvnw = findTool(dir, "mvnw");
    runCommand(dir, "\"" + mvnw + "\" clean install");

    fs::path front = dir / "web" / "front";
    runCommand(front, "npm install");
}

void CleanCode() {
    fs::path dir = getExecutableDir();

    cout << "Running spotless:apply for Java formatting..." << endl;
    string mvnw = findTool(dir, "mvnw");
    runCommand(dir, "\"" + mvnw + "\" spotless:apply");

    fs::path front = dir / "web" / "front";
    cout << "Running frontend typecheck..." << endl;
    runCommand(front, "npx vue-tsc --noEmit");
}

void UpdateMVNW() {
    fs::path dir = getExecutableDir();
    string mvnw = findTool(dir, "mvnw");
    runCommand(dir, "\"" + mvnw + "\" clean install");
}

void UpdateNPM() {
    fs::path dir = getExecutableDir();
    fs::path front = dir / "web" / "front";
    runCommand(front, "npm install");
}

void RunFront() {
    fs::path dir = getExecutableDir();
    fs::path front = dir / "web" / "front";
    runCommand(front, "npx vite");
}

void Run() {
    fs::path dir = getExecutableDir();
    fs::path web = dir / "web";
    runCommand(web, "npx krema dev");
}

void Package() {
    fs::path dir = getExecutableDir();
    string mvnw = findTool(dir, "mvnw");
    runCommand(dir, "\"" + mvnw + "\" package");
}

struct MenuItem {
    string label;
    void (*func)();
};

void drawMenu(const vector<MenuItem>& items, size_t selected) {
    clear();
    cout << "Your System is: " << (IsWindows() ? "Windows" : "Linux") << endl;
    cout << "Use W/S or Up/Down to move, Tab to cycle, Enter to run, Q to quit." << endl;
    cout << endl;
    for (size_t i = 0; i < items.size(); ++i) {
        if (i == selected) {
            cout << "\033[7m>>> " << items[i].label << "\033[0m" << endl;
        } else {
            cout << "    " << items[i].label << endl;
        }
    }
    cout << flush;
}

int main() {
    enable_raw_mode();

    vector<MenuItem> items = {
        {"Init Develop",  InitDevelop},
        {"Clean Code",    CleanCode},
        {"Update MVNW",   UpdateMVNW},
        {"Update NPM",    UpdateNPM},
        {"Run Front",     RunFront},
        {"Run",           Run},
        {"Package",       Package},
    };

    size_t selected = 0;
    bool exitflag = false;

    while (!exitflag) {
        drawMenu(items, selected);
        Key k = getKey();
        switch (k) {
            case Key::Up:
                selected = (selected == 0) ? items.size() - 1 : selected - 1;
                break;
            case Key::Down:
            case Key::Tab:
                selected = (selected + 1) % items.size();
                break;
            case Key::Enter:
                restore_terminal();
                items[selected].func();
                cout << "\nPress any key to return to menu..." << endl;
                getKey();
                enable_raw_mode();
                break;
            case Key::Quit:
                exitflag = true;
                break;
            default:
                break;
        }
    }

    restore_terminal();
    cout << "Bye." << endl;
    return 0;
}