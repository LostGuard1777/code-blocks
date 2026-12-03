package org.lostguard.codeblocks;

public class ExitBlock extends Block {
	public void connect(Block that) throws BlockConnectException {
		throw new BlockConnectException("ExitBlock objects do not support connections.", ExitBlock.class);
	}
	public void run() throws BlockRunException {
		System.exit(0);
	}
}