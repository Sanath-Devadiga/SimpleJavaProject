package com.springbootrest.game;

public class gameRunner {
	
//	private MarioGame game ; // loose couple
//	public gameRunner(MarioGame game) {
//		this.game  =game;
//	}
	
	private gamingConsole game;
	public gameRunner(gamingConsole game) {
		this.game  = game;
	}
	
	public void run() {
		System.out.println("Running game" + game);//recommended some login framework
		game.up();
		game.down();
		game.left();
		game.right();
		}
}
