package cn.starcloud.web.commands.version;

import build.krema.core.KremaCommand;
import cn.starcloud.core.game.version.Version;
import cn.starcloud.core.game.version.dto.VersionManifest;
import cn.starcloud.core.game.version.dto.VersionManifestEntry;

public class GetVersion {
  private final Version version;

  public GetVersion() {
    this(new Version());
  }

  GetVersion(Version version) {
    this.version = version;
  }

  @KremaCommand
  VersionManifest getVersionList() {
    return version.getVersionManifest();
  }

  @KremaCommand
  VersionManifestEntry getLastestReleaseVersion() {
    return version.getVersionInfoByID(version.getLastestVersion().release());
  }

  @KremaCommand
  VersionManifestEntry getLastestSnapshotVersion() {
    return version.getVersionInfoByID(version.getLastestVersion().snapshot());
  }
}
