package cn.starcloud.web.commands.version;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import cn.starcloud.core.game.version.Version;
import cn.starcloud.core.game.version.dto.VersionManifest;
import cn.starcloud.core.game.version.dto.VersionManifestEntry;
import java.util.List;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for {@link GetVersion}; {@link Version} is mocked so no network access occurs. Real
 * manifest fetching is covered by {@link GetVersionIT}.
 */
class GetVersionTest {

  @Test
  void getVersionListReturnsManifestFromVersion() {
    Version version = mock(Version.class);
    VersionManifest manifest =
        new VersionManifest(new VersionManifest.Latest("1.21.4", "25w03a"), List.of());
    when(version.getVersionManifest()).thenReturn(manifest);

    GetVersion command = new GetVersion(version);

    assertSame(manifest, command.getVersionList());
  }

  @Test
  void getLastestReleaseVersionLooksUpLatestRelease() {
    Version version = mock(Version.class);
    VersionManifestEntry release = entry("1.21.4", "release");
    when(version.getLastestVersion()).thenReturn(new VersionManifest.Latest("1.21.4", "25w03a"));
    when(version.getVersionInfoByID("1.21.4")).thenReturn(release);

    GetVersion command = new GetVersion(version);

    assertEquals(release, command.getLastestReleaseVersion());
  }

  @Test
  void getLastestSnapshotVersionLooksUpLatestSnapshot() {
    Version version = mock(Version.class);
    VersionManifestEntry snapshot = entry("25w03a", "snapshot");
    when(version.getLastestVersion()).thenReturn(new VersionManifest.Latest("1.21.4", "25w03a"));
    when(version.getVersionInfoByID("25w03a")).thenReturn(snapshot);

    GetVersion command = new GetVersion(version);

    assertEquals(snapshot, command.getLastestSnapshotVersion());
  }

  private static VersionManifestEntry entry(String id, String type) {
    return new VersionManifestEntry(
        id,
        type,
        "https://example.invalid/" + id + ".json",
        "2024-12-03T10:12:25+00:00",
        "2024-12-03T10:12:25+00:00",
        "0000000000000000000000000000000000000000",
        1);
  }
}
