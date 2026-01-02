package entities;

import static utils.Constants.Directions.*;
import static utils.Constants.EnemyCostants.*;
import static utils.HelpMethods.CanMoveHere;
import static utils.HelpMethods.GetEntityYPosUnderRoofOrAboveFloor;
import static utils.HelpMethods.IsEntityOnFloor;
import static utils.HelpMethods.IsFloor;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;

import main.Game;

public class Skeleton extends Enemy {

	// Attack box
	private int attackBoxOffsetX;

	public Skeleton(float x, float y) {
		super(x, y, SKELETON_WIDTH, SKELETON_HEIGHT, SKELETON);
		initHitbox(21,31);
		initAttackBox();
	}

	private void initAttackBox() {
		attackBox = new Rectangle2D.Float(x, y, (int) (25 * Game.SCALE), (int) (31 * Game.SCALE));
		attackBoxOffsetX = (int) (Game.SCALE * 10);
	}

	public void update(int[][] lvlData, Player player) {
		updateBehavior(lvlData, player);
		updateAnimationTick();
		updateAttackBox();
	}

	private void updateAttackBox() {
//		attackBox.x = hitbox.x - attackBoxOffsetX;
//		attackBox.y = hitbox.y;

		if (walkDir == RIGHT) {
//			attackBox.x = hitbox.x + hitbox.width + (int)(Game.SCALE * 10);
			attackBox.x = hitbox.x + attackBoxOffsetX + (int) (Game.SCALE * 10);
		} else if (walkDir == LEFT) {
			attackBox.x = hitbox.x - attackBoxOffsetX - (int) (Game.SCALE * 10);
		}
		attackBox.y = hitbox.y - 15 + (Game.SCALE * 10);
	}

	private void updateBehavior(int[][] lvlData, Player player) {
		if (firstUpdate) {
			firstUpdateCheck(lvlData);
		}
		if (inAir) {
			updateInAir(lvlData);
		} else {
			switch (state) {
			case IDLE:
				newState(RUNNING);
				break;
			case RUNNING:
				if (canSeePlayer(lvlData, player)) {
					turnTowardsPlayer(player);
					if (isPlayerCloseForAttack(player)) {
						newState(ATTACK);
					}
				}

				move(lvlData);
				break;
			case ATTACK:
				if (aniIndex == 0) {
					attackChecked = false;
				}
				if (aniIndex == 4 && !attackChecked) {
					checkPlayerHit(attackBox, player);
				}
				if (aniIndex == 5) {
					attackChecked = false;
				}
				if (aniIndex == 8 && !attackChecked) {
					checkPlayerHit(attackBox, player);
				}
				break;
			case HIT:
				break;
			}
		}
	}

	public int flipX() {
		if (walkDir == LEFT) {
			return width;
		} else {
			return 0;
		}
	}

	public int flipW() {
		if (walkDir == LEFT) {
			return -1;
		} else {
			return 1;
		}
	}

}
