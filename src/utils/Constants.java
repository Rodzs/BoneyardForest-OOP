package utils;

import main.Game;

public class Constants {
	public static final float GRAVITY = 0.04f * Game.SCALE;
	
	public static class ObjectConstants {

		public static final int RED_POTION = 0;
		public static final int BLUE_POTION = 1;
		public static final int CHEST_1 = 2;
		public static final int CHEST_2 = 3;
		public static final int SPIKE = 4;

		public static final int RED_POTION_VALUE = 25;
		public static final int BLUE_POTION_VALUE = 50;

		public static final int CONTAINER_WIDTH_DEFAULT = 64;
		public static final int CONTAINER_HEIGHT_DEFAULT = 48;
		public static final int CONTAINER_WIDTH = (int) (Game.SCALE * CONTAINER_WIDTH_DEFAULT);
		public static final int CONTAINER_HEIGHT = (int) (Game.SCALE * CONTAINER_HEIGHT_DEFAULT);

		public static final int POTION_WIDTH_DEFAULT = 32;
		public static final int POTION_HEIGHT_DEFAULT = 32;
		public static final int POTION_WIDTH = (int) (Game.SCALE * POTION_WIDTH_DEFAULT);
		public static final int POTION_HEIGHT = (int) (Game.SCALE * POTION_HEIGHT_DEFAULT);
		
		public static final int SPIKE_WIDTH_DEFAULT = 32;
		public static final int SPIKE_HEIGHT_DEFAULT = 32;
		public static final int SPIKE_WIDTH = (int) (Game.SCALE * SPIKE_WIDTH_DEFAULT);
		public static final int SPIKE_HEIGHT = (int) (Game.SCALE * SPIKE_HEIGHT_DEFAULT);

		public static int GetSpriteAmount(int object_type) {
			switch (object_type) {
			case RED_POTION, BLUE_POTION:
				return 1;
			case CHEST_1, CHEST_2:
				return 7;
			}
			return 1;
		}
	}
	
	public static class EnemyCostants{
		public static final int SKELETON = 0;
		
		public static final int IDLE = 0;
		public static final int RUNNING = 1;
		public static final int ATTACK = 2;
		public static final int HIT = 3;
		public static final int DEAD = 4;
		
		public static final int SKELETON_WIDTH_DEFAULT = 64;
		public static final int SKELETON_HEIGHT_DEFAULT = 48;
		
		public static final int SKELETON_WIDTH = (int)(SKELETON_WIDTH_DEFAULT * Game.SCALE);
		public static final int SKELETON_HEIGHT = (int)(SKELETON_HEIGHT_DEFAULT * Game.SCALE);
		
		public static final int SKEL_DRAWOFFSET_X = (int)(21 * Game.SCALE);
		public static final int SKEL_DRAWOFFSET_Y = (int)(16 * Game.SCALE);
		
		public static int getSpriteAmount(int enemyType, int enemyState) {
			switch(enemyType) {
			case SKELETON:
				switch(enemyState) {
				case IDLE:
					return 4;
				case RUNNING:
					return 12;
				case HIT:
					return 3;
				case DEAD:
				case ATTACK:
					return 13;
				default:
					return 1;
				}
			}
			return 0;
		}
		
		public static int GetMaxHealth(int enemyType) {
			switch(enemyType) {
			case SKELETON:
				return 30;
			default:
				return 1;
			}
		}
		
		public static int GetEnemyDmg(int enemyType) {
			switch(enemyType) {
			case SKELETON:
				return 15;
			default:
				return 0;
			}
		}
	}
	
	public static class Environments{
		public static final int BACKGROUND_OVERLAY_WIDTH_DEFAULT = 320;
		public static final int BACKGROUND_OVERLAY_HEIGHT_DEFAULT = 180;
		public static final int BACKGROUND_OVERLAY_2_WIDTH_DEFAULT = 320;
		public static final int BACKGROUND_OVERLAY_2_HEIGHT_DEFAULT = 180;
		public static final int BACKGROUND_OVERLAY_WIDTH = (int)(BACKGROUND_OVERLAY_WIDTH_DEFAULT * Game.SCALE);
		public static final int BACKGROUND_OVERLAY_HEIGHT = (int)(BACKGROUND_OVERLAY_HEIGHT_DEFAULT * Game.SCALE);
		public static final int BACKGROUND_OVERLAY_2_WIDTH = (int)(BACKGROUND_OVERLAY_WIDTH_DEFAULT * Game.SCALE);
		public static final int BACKGROUND_OVERLAY_2_HEIGHT = (int)(BACKGROUND_OVERLAY_HEIGHT_DEFAULT * Game.SCALE);
	}
	
	public static class UI {
		public static class Buttons {
			public static final int B_WIDTH_DEFAULT = 140;
			public static final int B_HEIGHT_DEFAULT = 56;
			public static final int B_WIDTH = (int) (B_WIDTH_DEFAULT * Game.SCALE);
			public static final int B_HEIGHT = (int) (B_HEIGHT_DEFAULT * Game.SCALE);
		}

		public static class PauseButtons {
			public static final int SOUND_SIZE_DEFAULT = 42;
			public static final int SOUND_SIZE = (int) (SOUND_SIZE_DEFAULT * Game.SCALE);
		}

		public static class UrmButtons {
			public static final int URM_SIZE_DEFAULT = 56;
			public static final int URM_SIZE = (int) (URM_SIZE_DEFAULT * Game.SCALE);
		}

		public static class VolumeButtons {
			public static final int VOLUME_DEFAULT_WIDTH = 28;
			public static final int VOLUME_DEFAULT_HEIGHT = 44;
			public static final int SLIDER_DEFAULT_WIDTH = 215;

			public static final int VOLUME_WIDTH = (int) (VOLUME_DEFAULT_WIDTH * Game.SCALE);
			public static final int VOLUME_HEIGHT = (int) (VOLUME_DEFAULT_HEIGHT * Game.SCALE);
			public static final int SLIDER_WIDTH = (int) (SLIDER_DEFAULT_WIDTH * Game.SCALE);
		}
	}

	public static class Directions {
		public static final int LEFT = 0;
		public static final int UP = 1;
		public static final int RIGHT = 2;
		public static final int DOWN = 3;
	}

	public static class PlayerConstants {
		public static final int IDLE = 0;
		public static final int RUNNING = 1;
		public static final int CROUCH = 2;
		public static final int JUMP = 3;
		public static final int FLIP = 4;
		public static final int FALL = 5;
		public static final int SLIDE = 6;
		public static final int IDLE_2 = 7;
		public static final int ATTACK_1 = 8;
		public static final int ATTACK_2 = 9;
		public static final int ATTACK_3 = 10;
		public static final int HURT = 11;
		public static final int DEAD = 12;
		public static final int UNSHEATH = 13;
		public static final int SHEATH = 14;
		public static final int AIR_ATTACK_1 = 15;
		public static final int AIR_ATTACK_2 = 16;

		public static int GetSpriteAmount(int player_action) {
			switch (player_action) {
			case IDLE:
			case CROUCH:
			case JUMP:
			case FLIP:
			case IDLE_2:
			case UNSHEATH:
			case SHEATH:
			case AIR_ATTACK_1:
				return 4;
			case RUNNING:
			case ATTACK_2:
			case ATTACK_3:
				return 6;
			case FALL:
				return 2;
			case SLIDE:
			case ATTACK_1:
				return 5;
			case HURT:
			case AIR_ATTACK_2:
				return 3;
			case DEAD:
				return 7;
			default:
				return 1;
			}
		}
	}

}
