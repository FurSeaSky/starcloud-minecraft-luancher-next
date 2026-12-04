package cn.starcloud.web.command;

import java.util.concurrent.CompletableFuture;

/**
 * Exit point for commands whose contract is fixed but whose implementation is not written yet.
 *
 * <p>Returning a failed future instead of throwing keeps every command asynchronous: the IPC layer
 * only has one reply path to care about, and the frontend receives a single readable message.
 */
final class Pending {

  private Pending() {}

  static <T> CompletableFuture<T> of(String command) {
    return CompletableFuture.failedFuture(new UnsupportedOperationException(command + " 后端尚未实现"));
  }
}
