package cn.starcloud.core.auth.dto;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public record YggdrasilTokenJson(
    @SerializedName("accessToken") String accessToken,
    @SerializedName("clientToken") String clientToken,
    @SerializedName("availableProfiles") List<AvailableProfile> availableProfiles,
    @SerializedName("selectedProfile") AvailableProfile selectedProfile) {
  public record AvailableProfile(
      @SerializedName("id") String id, @SerializedName("name") String name) {}
}
