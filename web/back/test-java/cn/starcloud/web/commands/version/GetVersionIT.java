package cn.starcloud.web.commands.version;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import cn.starcloud.core.game.version.dto.VersionManifest;
import cn.starcloud.core.game.version.dto.VersionManifestEntry;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * 集成测试：真实访问 BMCLAPI 镜像（{@code https://bmclapi2.bangbang93.com}）校验 {@link GetVersion} 命令。
 *
 * <p>所有用例标记 {@code @Tag("network")}，但 failsafe 不按该标签过滤：{@code mvn verify} 默认执行。
 */
@Tag("network")
class GetVersionIT {

  @Test
  void getVersionListReturnsNonEmptyManifest() {
    VersionManifest manifest = new GetVersion().getVersionList();

    assertNotNull(manifest);
    assertNotNull(manifest.versions());
    assertFalse(manifest.versions().isEmpty());
  }

  @Test
  void getLastestReleaseVersionReturnsReleaseEntry() {
    VersionManifestEntry release = new GetVersion().getLastestReleaseVersion();

    assertNotNull(release);
    assertTrue(release.id() != null && !release.id().isBlank());
  }

  @Test
  void getLastestSnapshotVersionReturnsSnapshotEntry() {
    VersionManifestEntry snapshot = new GetVersion().getLastestSnapshotVersion();

    assertNotNull(snapshot);
    assertTrue(snapshot.id() != null && !snapshot.id().isBlank());
  }
}
