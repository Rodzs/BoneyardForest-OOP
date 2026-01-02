package utils;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.imageio.ImageIO;

import main.Game;
import entities.Skeleton;
import static utils.Constants.EnemyCostants.SKELETON;

public class LoadSave {
	public static final String PLAYER_ATLAS = "player.png";
	public static final String LEVEL_ATLAS = "outside.png";
	public static final String MENU_BUTTONS = "button_atlas.png";
	public static final String MENU_BACKGROUND = "menu_background.png";
	public static final String PAUSE_BACKGROUND = "pause_menu.png";
	public static final String SOUND_BUTTONS = "sound_button.png";
	public static final String URM_BUTTONS = "urm_buttons.png";
	public static final String VOLUME_BUTTONS = "volume_buttons.png";
	public static final String BACKGROUND_MENU = "background_menu.png";
	public static final String PLAYING_BACKGROUND_1 = "background_layer_1.png";
	public static final String PLAYING_BACKGROUND_2 = "background_layer_4.png";
	public static final String PLAYING_BACKGROUND_3 = "background_layer_3.png";
//	public static final String PLAYING_BACKGROUND_1 = "background_0.png";
//	public static final String PLAYING_BACKGROUND_2 = "background_1.png";
//	public static final String PLAYING_BACKGROUND_3 = "background_2.png";
	public static final String SKELETON_SPRITE = "skeleton_sprite.png";
	public static final String STATUS_BAR = "health_power_bar.png";
	public static final String COMPLETED_SPRITE = "completed_sprite.png";
	public static final String CHEST = "chest.png";
	public static final String POTIONS = "potions.png";
	public static final String TRAP = "trap.png";
	public static final String DEATH_SCREEN = "death_screen.png";
	public static final String OPTIONS_BACKGROUND = "options_background.png";
	public static final String LEVEL_1 = "1.png";
	public static final String LEVEL_2 = "2.png";
	public static final String LEVEL_3 = "3.png";

	public static BufferedImage GetSpriteAtlas(String fileName) {
		BufferedImage img = null;
		InputStream is = LoadSave.class.getResourceAsStream("/" + fileName);

		try {
			img = ImageIO.read(is);

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				is.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return img;
	}

	public static BufferedImage[] GetAllLevels() {
//		URL url = LoadSave.class.getResource("/lvls");
//		File file = null;
//
//		try {
//			file = new File(url.toURI());
//		} catch (URISyntaxException e) {
//			e.printStackTrace();
//		}
//
//		File[] files = file.listFiles();
//		File[] filesSorted = new File[files.length];
//
//		for (int i = 0; i < filesSorted.length; i++)
//			for (int j = 0; j < files.length; j++) {
//				if (files[j].getName().equals((i + 1) + ".png"))
//					filesSorted[i] = files[j];
//
//			}
//
		
//
//		for (int i = 0; i < imgs.length; i++)
		BufferedImage[] imgs = new BufferedImage[3];
		InputStream is = LoadSave.class.getResourceAsStream("/1.png");
		InputStream is2 = LoadSave.class.getResourceAsStream("/2.png");
		InputStream is3 = LoadSave.class.getResourceAsStream("/3.png");

		try {
			imgs[0] = ImageIO.read(is);
			imgs[1] = ImageIO.read(is2);
			imgs[2] = ImageIO.read(is3);

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			try {
				is.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
//		
//			try {
//				imgs[i] = ImageIO.read(filesSorted[i]);
//			} catch (IOException e) {
//				e.printStackTrace();
//			}

		return imgs;
	}

}
