package org.lostguard.codeblocks;

import java.util.*;
import java.util.function.*;

public class IfBlock extends Block {
  Supplier<Boolean> test;
  public IfBlock(Supplier<Boolean> test) {
    this.connections = new ArrayList<>();
    this.test = test;
  }
  public void connect(Block that) throws BlockConnectException {
    if (this.connections.size() >= 2) {
      throw new BlockConnectException("IfBlock objects support exactly two connections.", IfBlock.class);
    } else {
      this.connections.add(that);
    }
  }
  public void run() throws BlockRunException {
    try {
      if (this.test.get()) {
        this.connections.get(0).run();
      } else {
        this.connections.get(1).run();
      }
    } catch (ArrayIndexOutOfBoundsException e) {
      // do nothing
    } catch (Exception e) {
      throw new BlockRunException("Something went wrong.", e, IfBlock.class);
    }
  }
}
