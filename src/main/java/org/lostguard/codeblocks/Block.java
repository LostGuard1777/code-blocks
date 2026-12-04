package org.lostguard.codeblocks;

import java.util.*;

/**
	* The base class for all blocks. 
	*
	* Every block supports a:
	* <ul>
	* <li>{@link java.util.List} of connections</li>
	* <li>A function that connects a block</li>
	* <li>A function that runs ths block</li>
	* </ul>
	*/
public abstract class Block {
	/**
		* The list of connections. For some blocks, this will always be {@code null}.
		*/
  List<Block> connections;
	/**
		* Connects another block to this.
		*
		* @param that the {@link org.lostguard.codeblocks.Block} to connect
		*
		* @throws org.lostguard.codeblocks.BlockConnectException if connection is not allowed
		*/
  public abstract void connect(Block that) throws BlockConnectException;
	/**
		* Runs the entire script, starting from this block.
		*
		* @throws org.lostguard.codeblocks.BlockRunException if an exception is caught at runtime
		*/
  public abstract void run() throws BlockRunException;
}
