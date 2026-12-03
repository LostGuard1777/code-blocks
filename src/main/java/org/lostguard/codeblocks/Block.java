package org.lostguard.codeblocks;

import java.util.*;

public abstract class Block {
  List<Block> connections;
  public abstract void connect(Block that) throws ConnectException;
  public abstract void run() throws BlockRunException;
}
