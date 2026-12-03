package org.lostguard.codeblocks;

public class BlockException extends Exception {
  private Class<?> block;

  @Override
  public String getMessage() {
    return String.format("[%s] %s", this.block.getSimpleName(), super.getMessage());
  }

  public BlockException(Class<?> block) {
    super();
    this.block = block;
  }

  public BlockException(String msg, Class<?> block) {
    super(msg);
    this.block = block;
  }

  public BlockException(Throwable cause, Class<?> block) {
    super(cause);
    this.block = block;
  }

  public BlockException(String msg, Throwable cause, Class<?> block) {
    super(msg, cause);
    this.block = block;
  }
}
