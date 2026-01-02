package objects;

import main.Game;

public class GameContainer extends GameObject{

	public GameContainer(int x, int y, int objType) {
		super(x, y, objType);
		initHitbox(34, 29);
		xDrawOffset = (int)(30 * Game.SCALE);
		yDrawOffset = (int)(20 * Game.SCALE);
		
		hitbox.y += 5 + (int)(Game.SCALE * 2);
	}

	public void update() {
		if(doAnimation) {
			updateAnimationTick();
		}
	}
}
