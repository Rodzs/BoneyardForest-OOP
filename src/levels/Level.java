package levels;

import java.awt.Point;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import entities.Skeleton;
import main.Game;
import objects.GameContainer;
import objects.Potion;
import objects.Spike;
import utils.HelpMethods;

import static utils.HelpMethods.GetLevelData;
import static utils.HelpMethods.GetSkeletons;
import static utils.HelpMethods.GetPlayerSpawn;;;

public class Level {
	private BufferedImage img;
	private int[][] lvlData;
	private ArrayList<Skeleton> skelly;
	private ArrayList<Potion> potions;
	private ArrayList<Spike> spikes;
	private ArrayList<GameContainer> containers;
	private int lvlTilesWide;
	private int maxTilesOffset;
	private int maxLvlOffsetX;
	private Point playerSpawn;
	
	public Level(BufferedImage img) {
		this.img = img;
		createLevelData();
		createEnemies();
		createPotions();
		createContainer();
		createSpikes();
		calclvlOffsets();
		calcPlayerSpawn();
	}
	
	private void createSpikes() {
		spikes = HelpMethods.GetSpikes(img);
	}

	private void createContainer() {
		containers = HelpMethods.GetContainers(img);
	}

	private void createPotions() {
		potions = HelpMethods.GetPotions(img);
	}

	private void calcPlayerSpawn() {
		playerSpawn = GetPlayerSpawn(img);
	}

	private void calclvlOffsets() {
		lvlTilesWide = img.getWidth();
		maxTilesOffset = lvlTilesWide - Game.TILES_IN_WIDTH;
		maxLvlOffsetX = Game.TILES_SIZE * maxTilesOffset;
	}

	private void createEnemies() {
		skelly = GetSkeletons(img);
	}

	private void createLevelData() {
		lvlData = GetLevelData(img);
	}

	public int getSpriteIndex(int x, int y) {
		return lvlData[y][x];
	}
	
	public int[][] getLevelData(){
		return lvlData;
	}
	public int getlvlOffset() {
		return maxLvlOffsetX;
	}
	public ArrayList<Skeleton> getSkeletons(){
		return skelly;
	}
	public Point getPlayerSpawn() {
		return playerSpawn;
	}
	public ArrayList<Potion> getPotions(){
		return potions;
	}
	public ArrayList<GameContainer> getContainers(){
		return containers;
	}
	public ArrayList<Spike> getSpikes(){
		return spikes;
	}
}
