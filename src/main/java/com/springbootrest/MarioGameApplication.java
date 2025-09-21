package com.springbootrest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.springbootrest.game.MarioGame;
import com.springbootrest.game.PacMan;
import com.springbootrest.game.SuperContraGame;
import com.springbootrest.game.gameRunner;

@SpringBootApplication
public class MarioGameApplication {

	public static void main(String[] args) {
		SpringApplication.run(MarioGameApplication.class, args);
		
//tight coupling 		
//		var mariogame = new MarioGame();
//		var gamerunner = new gameRunner(mariogame);
//		
//		var supercontragame =new SuperContraGame();  
//		var gamerunner = new gameRunner(supercontragame);
//		gamerunner.run();
		
//		var game = new MarioGame(); //loosely coupling
//		var game =new SuperContraGame();  //loose couple
		var game =new PacMan();  //1: object creation
		var gamerunner = new gameRunner(game); 
		//object 2 creation + wiring of dependencies
		//game is a dependency of GameRunner.
		gamerunner.run();
		
	}

}
