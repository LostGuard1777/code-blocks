package org.lostguard.codeblocks;

import java.util.*;

public abstract class Block {
  List<Block> connections;
  public abstract void connect(Block that) throws BlockConnectException;
  public abstract void run() throws BlockRunException;
}
