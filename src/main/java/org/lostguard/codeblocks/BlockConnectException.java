package org.lostguard.codeblocks;

public class BlockConnectException extends BlockException {
  private Class<?> block;
  public BlockConnectException(Class<?> block) {
    super(block);
  }
  public BlockConnectException(String msg, Class<?> block) {
    super(msg, block);
  }
  public BlockConnectException(Throwable cause, Class<?> block) {
    super(cause, block);  
  }
  public BlockConnectException(String msg, Throwable cause, Class<?> block) {
    super(msg, cause, block);
  }
}
