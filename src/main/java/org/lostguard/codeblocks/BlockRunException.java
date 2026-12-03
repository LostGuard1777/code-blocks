package org.lostguard.codeblocks;

public class BlockRunException extends BlockException {
  private Class<?> block;
  public BlockRunException(Class<?> block) {
    super(block);
  }
  public BlockRunException(String msg, Class<?> block) {
    super(msg, block);
  }
  public BlockRunException(Throwable cause, Class<?> block) {
    super(cause, block);
  }
  public BlockRunException(String msg, Throwable cause, Class<?> block) {
    super(msg, cause, block);
  }
}
