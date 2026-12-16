package cn.starcloud.core.game.version;

import cn.starcloud.core.download.downloads.DownloadStringSync;
import cn.starcloud.core.download.dto.DownloadRequest;
import cn.starcloud.core.game.version.dto.VersionManifest;
import cn.starcloud.core.game.version.dto.VersionManifestEntry;
import cn.starcloud.core.game.version.exception.VersionException;
import cn.starcloud.core.launcherCore.LauncherCoreConsts;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/**
 * Provides access to the list of published Minecraft versions from the configured manifest source.
 *
 * <p>Fetches {@code version_manifest_v2.json} on first use and caches the version list in memory
 * for the lifetime of this instance. Switching the download source via {@link #setMirror(boolean)}
 * invalidates the cache so stale entries from another source are not reused, and {@link
 * #refreshCache()} forces an immediate reload.
 */
public class Version {
  private static final String MANIFEST_PATH = "/mc/game/version_manifest_v2.json";

  private final DownloadStringSync downloader;
  private final Gson gson = new Gson();

  private volatile boolean isMirror = true;
  private volatile List<VersionManifestEntry> cachedVersions = null;

  /** Creates a {@code Version} manager defaulting to the mirror source with an empty cache. */
  public Version() {
    this(new DownloadStringSync());
  }

  /** Creates a manager that downloads the manifest through the supplied downloader. */
  Version(DownloadStringSync downloader) {
    this.downloader = downloader;
  }

  /**
   * Selects whether version manifests are fetched from the mirror or the official endpoint.
   *
   * <p>If the source changes, any cached version list is cleared so subsequent lookups read from
   * the newly selected source.
   *
   * @param mirror {@code true} to use the BMCLAPI mirror source, {@code false} to use Mojang's
   *     official source
   */
  public void setMirror(boolean mirror) {
    if (this.isMirror == mirror) {
      return;
    }
    this.isMirror = mirror;
    // The cached list came from the previous source and may contain entries the new one lacks.
    this.cachedVersions = null;
  }

  public VersionManifest getVersionManifest() {
    URI versionUri = buildManifestUri();
    VersionManifest manifest;
    String json = downloader.download(new DownloadRequest(versionUri, null, null, null));
    try {
      manifest = gson.fromJson(json, VersionManifest.class);
    } catch (JsonSyntaxException e) {
      throw new VersionException("version manifest json parse failed", e);
    }
    if (manifest == null || manifest.versions() == null || manifest.versions().isEmpty()) {
      throw new VersionException("version manifest is empty or malformed");
    }
    return manifest;
  }

  /**
   * Returns all published versions in manifest order, loading and caching them if not yet cached.
   *
   * @return an unmodifiable list of published version entries
   * @throws VersionException if the manifest cannot be downloaded, parsed as JSON, or contains no
   *     version entries
   */
  public List<VersionManifestEntry> getVersionList() {
    List<VersionManifestEntry> local = cachedVersions;
    if (local != null) {
      return local;
    }
    VersionManifest manifest = getVersionManifest();
    List<VersionManifestEntry> versions = List.copyOf(manifest.versions());
    cachedVersions = versions;
    return versions;
  }

  /**
   * Finds a published version entry by its exact version ID.
   *
   * @param id target version identifier, such as {@code "1.21.4"}
   * @return the matching {@link VersionManifestEntry}, or {@code null} if {@code id} is {@code
   *     null} or not found in the manifest
   * @throws VersionException if loading the version manifest fails
   */
  public VersionManifestEntry getVersionInfoByID(String id) {
    if (id == null) {
      return null;
    }
    for (VersionManifestEntry entry : getVersionList()) {
      if (id.equals(entry.id())) {
        return entry;
      }
    }
    return null;
  }

  /**
   * Returns all published version entries belonging to the specified release channel type.
   *
   * @param type channel type such as {@code "release"}, {@code "snapshot"}, {@code "old_beta"}, or
   *     {@code "old_alpha"}
   * @return a list of matching entries, or an empty list if {@code type} is {@code null} or nothing
   *     matches
   * @throws VersionException if loading the version manifest fails
   */
  public List<VersionManifestEntry> getVersionsByType(String type) {
    List<VersionManifestEntry> result = new ArrayList<>();
    if (type == null) {
      return result;
    }
    for (VersionManifestEntry entry : getVersionList()) {
      if (type.equals(entry.type())) {
        result.add(entry);
      }
    }
    return result;
  }

  /**
   * Builds the manifest {@link URI} from the active source base and {@link #MANIFEST_PATH}.
   *
   * @return the resolved manifest URI
   */
  private URI buildManifestUri() {
    String base =
        (isMirror ? LauncherCoreConsts.BMCLSOURCE : LauncherCoreConsts.MOJANGSOURCE).toString();
    // The constants end with a slash, the path starts with one; trimming keeps the URI valid.
    while (base.endsWith("/")) {
      base = base.substring(0, base.length() - 1);
    }
    return URI.create(base + MANIFEST_PATH);
  }

  /**
   * Returns the first entry in the cached or newly loaded version list.
   *
   * @return the first {@link VersionManifestEntry}, or {@code null} if the list is empty
   * @throws VersionException if loading the version manifest fails
   */
  public VersionManifest.Latest getLastestVersion() {
    VersionManifest manifest = getVersionManifest();
    if (manifest == null) {
      return null;
    }
    return manifest.latest();
  }

  /**
   * Clears the cached version list and immediately reloads it from the current source.
   *
   * @throws VersionException if reloading the version manifest fails
   */
  public void refreshCache() {
    this.cachedVersions = null;
    getVersionList();
  }
}
