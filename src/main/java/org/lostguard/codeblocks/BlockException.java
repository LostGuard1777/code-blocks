package org.lostguard.codeblocks;

public class BlockException extends Exception {
  private Class<? extends Block> block;
	
	@Override
  public String getMessage() {
    return String.format("[%s] %s", this.block.getSimpleName(), super.getMessage());
  }

  public BlockException(Class<? extends Block> block) {
    super();
    this.block = block;
  }

  public BlockException(String msg, Class<? extends Block> block) {
    super(msg);
    this.block = block;
  }

  public BlockException(Throwable cause, Class<? extends Block> block) {
    super(cause);
    this.block = block;
  }

  public BlockException(String msg, Throwable cause, Class<? extends Block> block) {
    super(msg, cause);
    this.block = block;
  }
}
