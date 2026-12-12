package cn.starcloud.core.auth.dto;

import java.time.Instant;
import java.util.List;

public record YggdrasilAuthSession(
    AuthSession session,
    String clientToken,
    List<YggdrasilTokenJson.AvailableProfile> availableProfiles,
    YggdrasilTokenJson.AvailableProfile selectedProfile)
    implements AuthSession {

  @Override
  public String username() {
    return session != null ? session.username() : "";
  }

  @Override
  public String uuid() {
    return session != null ? session.uuid() : "";
  }

  @Override
  public String accessToken() {
    return session != null ? session.accessToken() : "";
  }

  @Override
  public String refreshToken() {
    return session != null ? session.refreshToken() : "";
  }

  @Override
  public Instant expitesAt() {
    return session != null ? session.expitesAt() : null;
  }
}
