package cn.starcloud.core.game.version.dto;

import java.util.List;

public record VersionInfo(
    String id,
    String type,
    String mainClass,
    String assets,
    JavaVersion javaVersion,
    Downloads downloads,
    AssetIndex assetIndex,
    List<LibraryIndex> libraries,
    Arguments arguments) {
  public record JavaVersion(String component, int majorVersion) {}

  public record Client(String sha1, long size, String url) {}

  public record Downloads(Client client) {}

  public record AssetIndex(String id, String sha1, long size, long totalSize, String url) {}

  public record LibraryArtifact(String path, String sha1, long size, String url) {}

  public record LibraryDownloads(LibraryArtifact artifact) {}

  public record LibraryRuleOs(String name, String arch, String version) {}

  public record LibraryRuleIndex(String action, LibraryRuleOs os) {}

  public record LibraryIndex(
      String name, List<LibraryRuleIndex> rules, LibraryDownloads downloads) {}

  public sealed interface ArgumentEntry permits RawArgument, ConditionalArgument {}

  public record RawArgument(String value) implements ArgumentEntry {}

  public record ConditionalArgument(List<Rule> rules, ArgumentValue value)
      implements ArgumentEntry {
    public sealed interface ArgumentValue permits SingleValue, MultiValue {}

    public record SingleValue(String value) implements ArgumentValue {}

    public record MultiValue(List<String> values) implements ArgumentValue {}
  }

  public record Rule(String action, OsRule os) {
    public record OsRule(String name, String arch, String version) {}
  }

  public record Arguments(List<ArgumentEntry> jvm, List<ArgumentEntry> game) {}
}
