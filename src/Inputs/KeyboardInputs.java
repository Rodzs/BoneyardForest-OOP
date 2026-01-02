package Inputs;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import gamestates.Gamestate;
import main.GamePanel;

import static utils.Constants.Directions.*;
public class KeyboardInputs implements KeyListener {
	
	private GamePanel gamepanel;
	
	public KeyboardInputs(GamePanel gamepanel) {
		this.gamepanel = gamepanel;
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		switch(Gamestate.state) {
		case MENU:
			gamepanel.getGame().getMenu().keyPressed(e);
			break;
		case PLAYING:
			gamepanel.getGame().getPlaying().keyPressed(e);
			break;
		case OPTIONS:
			gamepanel.getGame().getGameOptions().keyPressed(e);
			break;
		default:
			break;
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		switch(Gamestate.state) {
		case MENU:
			gamepanel.getGame().getMenu().keyReleased(e);
			break;
		case PLAYING:
			gamepanel.getGame().getPlaying().keyReleased(e);
			break;
		default:
			break;
		}
	}
}
