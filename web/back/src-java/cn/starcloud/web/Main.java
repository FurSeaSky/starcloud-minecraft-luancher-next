package cn.starcloud.web;

import build.krema.core.Krema;
import cn.starcloud.web.command.AppCommands;
import cn.starcloud.web.command.AuthCommands;
import cn.starcloud.web.command.DevCommands;
import cn.starcloud.web.command.DownloadCommands;
import cn.starcloud.web.command.LaunchCommands;
import cn.starcloud.web.command.MultiplayerCommands;
import cn.starcloud.web.command.SettingsCommands;
import cn.starcloud.web.command.VersionCommands;
import java.util.Arrays;

/** Desktop entry point: opens the Krema window and exposes the command surface to the frontend. */
public final class Main {

  private static final int WIDTH = 1280;
  private static final int HEIGHT = 800;
  private static final int MIN_WIDTH = 960;
  private static final int MIN_HEIGHT = 640;

  /** Classpath root that {@code krema build} fills with the frontend bundle. */
  private static final String ASSETS_PATH = "/assets";

  private Main() {}

  public static void main(String[] args) {
    String devUrl = System.getenv("KREMA_DEV_URL");

    Krema app =
        Krema.app()
            .title(AppInfo.TITLE)
            .version(AppInfo.VERSION)
            .size(WIDTH, HEIGHT)
            .minSize(MIN_WIDTH, MIN_HEIGHT)
            .commands(
                new AppCommands(),
                new VersionCommands(),
                new AuthCommands(),
                new LaunchCommands(),
                new DownloadCommands(),
                new MultiplayerCommands(),
                new SettingsCommands(),
                new DevCommands());

    // In production the frontend is served from the packaged assets, so devUrl must stay unset.
    if (isDevMode(args) && devUrl != null) {
      app.devUrl(devUrl);
    } else {
      app.prodAssets(ASSETS_PATH);
    }

    app.run();
  }

  private static boolean isDevMode(String[] args) {
    if (Arrays.asList(args).contains("--dev")) {
      return true;
    }
    String flag = System.getenv("KREMA_DEV");
    return "true".equals(flag) || "1".equals(flag);
  }
}
