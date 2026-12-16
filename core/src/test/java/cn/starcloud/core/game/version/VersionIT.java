package cn.starcloud.core.game.version;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import cn.starcloud.core.game.version.dto.VersionManifest;
import cn.starcloud.core.game.version.dto.VersionManifestEntry;
import java.util.Random;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 集成测试：真实访问 BMCLAPI 镜像（{@code https://bmclapi2.bangbang93.com}）获取版本清单。
 *
 * <p>所有用例标记 {@code @Tag("network")}，但 failsafe 不按该标签过滤：{@code mvn verify} 默认执行。
 */
@Tag("network")
class VersionIT {
  private static final Logger logger = LoggerFactory.getLogger(VersionIT.class);

  @Test
  void getVersionList() {
    Version v = new Version();
    var a = v.getVersionList();
    logger.info("Version count: {}", a.size());
    for (VersionManifestEntry vme : a) {
      logger.info("{}", vme);
    }
    assertFalse(a.isEmpty());
  }

  @Test
  void getVersionInfoById() {
    Version v = new Version();
    var a = v.getVersionList();
    int chooseIndex = new Random().nextInt(a.size());
    VersionManifestEntry vme = a.get(chooseIndex);
    logger.info("version: {}", vme);
    VersionManifestEntry vme2 = v.getVersionInfoByID(vme.id());
    assertNotNull(vme2);
  }

  @Test
  void getVersinByType() {
    Version v = new Version();
    var a = v.getVersionList();
    int chooseIndex = new Random().nextInt(a.size());
    VersionManifestEntry vme = a.get(chooseIndex);
    String type = vme.type();
    logger.info("type: {}", type);
    var versions = v.getVersionsByType(type);
    for (var vs : versions) {
      logger.info("{}", vs);
    }
    assertFalse(versions.isEmpty());
  }

  @Test
  void getLastestVersionTest() {
    Version v = new Version();
    VersionManifest.Latest vme = v.getLastestVersion();
    assertNotNull(vme);
    logger.info("lastest version: {}", vme);
  }

  @Test
  void getVersionManifestTest() {
    Version v = new Version();
    VersionManifest manifest = v.getVersionManifest();
    assertNotNull(manifest);
    logger.info("version manifest: {}", manifest);
  }
}
