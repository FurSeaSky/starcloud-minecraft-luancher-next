package cn.starcloud.web.commands.version;

import build.krema.core.KremaCommand;
import cn.starcloud.core.game.version.Version;
import cn.starcloud.core.game.version.dto.VersionManifest;
import cn.starcloud.core.game.version.dto.VersionManifestEntry;

public class GetVersion {
  @KremaCommand
  VersionManifest getVersionList(){
    return new Version().getVersionManifest();
  }
  @KremaCommand
  VersionManifestEntry getLastestReleaseVersion(){
    Version v = new Version();
    return v.getVersionInfoByID(v.getLastestVersion().release());
  }
  @KremaCommand
  VersionManifestEntry getLastestSnapshotVersion(){
    Version v = new Version();
    return v.getVersionInfoByID(v.getLastestVersion().snapshot());
  }
}
