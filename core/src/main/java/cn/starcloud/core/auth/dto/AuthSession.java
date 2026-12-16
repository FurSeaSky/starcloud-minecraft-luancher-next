package cn.starcloud.core.auth.dto;

import java.time.Instant;

public sealed interface AuthSession permits DefaultAuthSession, YggdrasilAuthSession {
  String username();

  String uuid();

  String accessToken();

  String refreshToken();

  Instant expitesAt();
}
