
package sounds;

import java.io.File;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

/**
 *
 * @author USER
 */
public class Sounds {
	static Clip music;

	static Clip[] effects;

	public Sounds() {
		effects = new Clip[2];
		int i = 0;
		try {

			File ff = new File("src/sounds");
			for (File f : ff.listFiles()) {
				System.out.println(f.getName());
				if (f.getName().contains("wav")) {
					AudioInputStream auda = AudioSystem.getAudioInputStream(f);
					effects[i] = AudioSystem.getClip();
					effects[i].open(auda);

					i++;
				}
			}
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

		// music = effects[4];

	}

	public static void setFile(Clip clip, String name) {
		try {
			AudioInputStream auda = AudioSystem.getAudioInputStream(new File(name));
			clip = AudioSystem.getClip();
			clip.open(auda);
		} catch (Exception e) {
		}

	}

	public static void playSong() {
		music.setFramePosition(0);
		music.start();
	}

	public static void loopSong() {
		music.loop(Clip.LOOP_CONTINUOUSLY);
	}

	public static void stopSong() {
		music.stop();

	}

	public static void playYouWon() {
		effects[6].setFramePosition(0);
		effects[6].start();
	}

	public static void playYouLost() {
		effects[5].setFramePosition(0);
		effects[5].start();

	}

	public static void playDraw() {
		effects[0].setFramePosition(0);
		effects[0].start();
	}

	public static void playCheckmate() {
		effects[0].setFramePosition(0);
		effects[0].start();
	}

	public static void playMove() {
		if (effects[1].isRunning() || effects[1].isActive())
			effects[1].stop();
		effects[1].setFramePosition(0);
		effects[1].start();
	}
}
