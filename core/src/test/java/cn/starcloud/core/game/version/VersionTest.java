package cn.starcloud.core.game.version;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import cn.starcloud.core.download.downloads.DownloadStringSync;
import cn.starcloud.core.game.version.dto.VersionManifest;
import cn.starcloud.core.game.version.dto.VersionManifestEntry;
import cn.starcloud.core.game.version.exception.VersionException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

/**
 * Unit tests for {@link Version}; the manifest HTTP client is mocked so no network access occurs.
 * Real manifest fetching is covered by {@link VersionIT}.
 */
class VersionTest {
  private static final String MANIFEST_JSON =
      """
      {
        "latest": {"release": "1.21.4", "snapshot": "25w03a"},
        "versions": [
          {"id": "1.21.4", "type": "release", "url": "https://example.invalid/1.21.4.json",
           "time": "2024-12-03T10:12:25+00:00", "releaseTime": "2024-12-03T10:12:25+00:00",
           "sha1": "0000000000000000000000000000000000000001", "complianceLevel": 1},
          {"id": "25w03a", "type": "snapshot", "url": "https://example.invalid/25w03a.json",
           "time": "2025-01-15T13:00:00+00:00", "releaseTime": "2025-01-15T13:00:00+00:00",
           "sha1": "0000000000000000000000000000000000000002", "complianceLevel": 1}
        ]
      }
      """;

  @Test
  @SuppressWarnings("unchecked")
  void getVersionManifestDownloadsFromMirrorSource() throws Exception {
    HttpClient client = mockClient(200, MANIFEST_JSON);

    Version version = newVersion(client);
    VersionManifest manifest = version.getVersionManifest();

    assertNotNull(manifest);
    assertEquals("1.21.4", manifest.latest().release());
    ArgumentCaptor<HttpRequest> captor = ArgumentCaptor.forClass(HttpRequest.class);
    verify(client).send(captor.capture(), any(HttpResponse.BodyHandler.class));
    URI uri = captor.getValue().uri();
    assertEquals(
        "https://bmclapi2.bangbang93.com/mc/game/version_manifest_v2.json", uri.toString());
  }

  @Test
  @SuppressWarnings("unchecked")
  void getVersionManifestRejectsMalformedJson() throws Exception {
    HttpClient client = mockClient(200, "{not json");

    Version version = newVersion(client);
    assertThrows(VersionException.class, version::getVersionManifest);
  }

  @Test
  @SuppressWarnings("unchecked")
  void getVersionManifestRejectsEmptyVersionList() throws Exception {
    HttpClient client =
        mockClient(200, "{\"latest\": {\"release\": \"1.21.4\"}, \"versions\": []}");

    Version version = newVersion(client);
    assertThrows(VersionException.class, version::getVersionManifest);
  }

  @Test
  @SuppressWarnings("unchecked")
  void getVersionListParsesEntriesAndCachesThem() throws Exception {
    HttpClient client = mockClient(200, MANIFEST_JSON);

    Version version = newVersion(client);
    List<VersionManifestEntry> first = version.getVersionList();
    List<VersionManifestEntry> second = version.getVersionList();

    assertEquals(2, first.size());
    assertEquals("1.21.4", first.get(0).id());
    assertEquals("snapshot", first.get(1).type());
    assertTrue(first == second, "second call must reuse the cached list");
    verify(client, times(1)).send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class));
  }

  @Test
  @SuppressWarnings("unchecked")
  void getVersionInfoByIdFindsEntryAndHandlesNull() throws Exception {
    HttpClient client = mockClient(200, MANIFEST_JSON);

    Version version = newVersion(client);
    VersionManifestEntry entry = version.getVersionInfoByID("25w03a");

    assertNotNull(entry);
    assertEquals("snapshot", entry.type());
    assertNull(version.getVersionInfoByID("does-not-exist"));
    assertNull(version.getVersionInfoByID(null));
  }

  @Test
  @SuppressWarnings("unchecked")
  void getVersionsByTypeFiltersEntriesAndHandlesNull() throws Exception {
    HttpClient client = mockClient(200, MANIFEST_JSON);

    Version version = newVersion(client);
    List<VersionManifestEntry> releases = version.getVersionsByType("release");

    assertEquals(1, releases.size());
    assertEquals("1.21.4", releases.get(0).id());
    assertTrue(version.getVersionsByType("old_alpha").isEmpty());
    assertTrue(version.getVersionsByType(null).isEmpty());
    assertFalse(version.getVersionList().isEmpty());
  }

  @Test
  @SuppressWarnings("unchecked")
  void getLastestVersionReturnsManifestLatest() throws Exception {
    HttpClient client = mockClient(200, MANIFEST_JSON);

    VersionManifest.Latest latest = newVersion(client).getLastestVersion();

    assertNotNull(latest);
    assertEquals("1.21.4", latest.release());
    assertEquals("25w03a", latest.snapshot());
  }

  @Test
  @SuppressWarnings("unchecked")
  void setMirrorBackToMirrorInvalidatesCache() throws Exception {
    HttpClient client = mockClient(200, MANIFEST_JSON);

    Version version = newVersion(client);
    List<VersionManifestEntry> before = version.getVersionList();
    // The official MOJANGSOURCE lacks a scheme, so only the cache-invalidation side is exercised.
    version.setMirror(false);
    version.setMirror(true);
    List<VersionManifestEntry> after = version.getVersionList();

    assertEquals(before, after);
    ArgumentCaptor<HttpRequest> captor = ArgumentCaptor.forClass(HttpRequest.class);
    verify(client, times(2)).send(captor.capture(), any(HttpResponse.BodyHandler.class));
    assertEquals(
        "https://bmclapi2.bangbang93.com/mc/game/version_manifest_v2.json",
        captor.getValue().uri().toString());
  }

  @Test
  @SuppressWarnings("unchecked")
  void refreshCacheReloadsManifest() throws Exception {
    HttpClient client = mockClient(200, MANIFEST_JSON);

    Version version = newVersion(client);
    version.getVersionList();
    version.refreshCache();

    verify(client, times(2)).send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class));
  }

  @SuppressWarnings("unchecked")
  private static HttpClient mockClient(int status, String body) throws Exception {
    HttpResponse<String> response = mock(HttpResponse.class);
    when(response.statusCode()).thenReturn(status);
    when(response.body()).thenReturn(body);
    HttpClient client = mock(HttpClient.class);
    when(client.send(any(HttpRequest.class), any(HttpResponse.BodyHandler.class)))
        .thenReturn(response);
    return client;
  }

  private static Version newVersion(HttpClient client) {
    return new Version(new DownloadStringSync(client));
  }
}
