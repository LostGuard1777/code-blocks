package org.lostguard.codeblocks;

import java.util.*;

public class ScriptBlock extends Block {
  Runnable script;
  public ScriptBlock(Runnable script) {
    this.connections = new ArrayList<>();
    this.script = script;
  }
  public void connect(Block that) throws BlockConnectException {
    if (this.connections.size() == 1) {
      throw new BlockConnectException("ScriptBlock objects support only one connection.", ScriptBlock.class);
    } else {
      this.connections.add(that);
    }
  }
  public void run() throws BlockRunException {
    try {
      this.script.run();
      if (this.connections.size() == 1) {
        this.connections.get(0).run();
      }
    } catch (Exception e) {
      throw new BlockRunException("Error running ScriptBlock", e, ScriptBlock.class);
    }
  }
}
