package cn.starcloud.web.command;

/**
 * Task-shaped values shared by the command classes that hand work to the download layer.
 *
 * <p>Kept in one place because several commands (install, downloads, launch) hand the frontend the
 * same two shapes and the JSON field names must stay identical.
 */
final class Tasks {

  private Tasks() {}

  /** Handle returned as soon as a background task is queued. */
  record TaskHandle(String taskId) {}

  /** Progress of a background task, already normalised to a percentage for the UI. */
  record TaskProgress(long current, long total, int percent, String stage) {}
}
