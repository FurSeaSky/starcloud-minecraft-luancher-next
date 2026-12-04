package cn.starcloud.web;

import build.krema.core.Krema;
import java.util.Arrays;

/** Desktop entry point: opens the Krema window and exposes the command surface to the frontend. */
public final class Main {

  private static final int WIDTH = 1280;
  private static final int HEIGHT = 800;
  private static final int MIN_WIDTH = 960;
  private static final int MIN_HEIGHT = 640;

  /** Classpath root that {@code krema build} fills with the frontend bundle. */
  private static final String ASSETS_PATH = "/assets";

  private Main() {}

  public static void main(String[] args) {
    Krema app =
        Krema.app()
            .title(AppInfo.TITLE)
            .version(AppInfo.VERSION)
            .size(WIDTH, HEIGHT)
            .minSize(MIN_WIDTH, MIN_HEIGHT);
      app.prodAssets(ASSETS_PATH);
    app.run();
  }
}
