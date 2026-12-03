package org.lostguard.codeblocks;

public class ConnectException extends BlockException {
  private Class<?> block;
  public ConnectException(Class<?> block) {
    super(block);
  }
  public ConnectException(String msg, Class<?> block) {
    super(msg, block);
  }
  public ConnectException(Throwable cause, Class<?> block) {
    super(cause, block);  
  }
  public ConnectException(String msg, Throwable cause, Class<?> block) {
    super(msg, cause, block);
  }
}
