package entities;

import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import gamestates.Playing;
import levels.Level;
import utils.LoadSave;
import static utils.Constants.EnemyCostants.*;

public class EnemyManager {

	private Playing playing;
	private BufferedImage[][] skeleArr;
	private ArrayList<Skeleton> skellies = new ArrayList<>();

	public EnemyManager(Playing playing) {
		this.playing = playing;
		loadEnemyImgs();
	}

	public void loadEnemies(Level level) {
		skellies = level.getSkeletons();
	}

	public void update(int[][] lvlData, Player player) {
		boolean isAnyActive = false;
		for (Skeleton s : skellies) {
			if(s.isActive()) {
				s.update(lvlData, player);
				isAnyActive = true;
			}
		}
		if(!isAnyActive) {
			playing.setLevelCompleted(true);
		}
	}

	public void draw(Graphics g, int xLvlOffset) {
		drawSkel(g, xLvlOffset);
	}

	private void drawSkel(Graphics g, int xLvlOffset) {
		for (Skeleton s : skellies) {
			if(s.isActive()) {
				g.drawImage(skeleArr[s.getEnemyState()][s.getAniIndex()],
						(int) s.getHitbox().x - xLvlOffset - SKEL_DRAWOFFSET_X + s.flipX(),
						(int) s.getHitbox().y - SKEL_DRAWOFFSET_Y, SKELETON_WIDTH * s.flipW(), SKELETON_HEIGHT, null);
//				s.drawHitbox(g, xLvlOffset);
//				s.drawAttackBox(g, xLvlOffset);
			}
		}
	}
	
	public void checkEnemyHit(Rectangle2D.Float attackBox) {
		for(Skeleton s : skellies) {
			if(s.isActive()) {
				if(s.getCurrentHealth() > 0) {
					if(attackBox.intersects(s.getHitbox())) {
						s.hurt(10);
						return;
					}
				}
			}
		}
	}

	private void loadEnemyImgs() {
		skeleArr = new BufferedImage[5][13];
		BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.SKELETON_SPRITE);
		for (int j = 0; j < skeleArr.length; j++) {
			for (int i = 0; i < skeleArr[j].length; i++) {
				skeleArr[j][i] = temp.getSubimage(i * SKELETON_WIDTH_DEFAULT, j * SKELETON_HEIGHT_DEFAULT,
						SKELETON_WIDTH_DEFAULT, SKELETON_HEIGHT_DEFAULT);
			}
		}
	}

	public void resetAllEnemies() {
		for(Skeleton s : skellies) {
			s.resetEnemy();
		}
	}
}
