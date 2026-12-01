/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import View.SmallPawn;
import View.Stats;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

/**
 *
 * @author USER
 */
public class Player {
	public static int COUNTER_DURATION = 60 * 10; // 5 minutes

	public String name;
	public PawnColor color;
	public Timer timer;
	public TimerTask timerTask;
	public int counter;
	public boolean timerActive = false;
	ArrayList<SmallPawn> lostPawns;

	public static Stats stats;

	public Player(Stats stats) {
		Player.stats = stats;
		stats.getP2Time().setText("10:00");
		stats.getP1Time().setText("10:00");

		System.out.println(stats.toString());

		stats.getBtPause().addActionListener(((e) -> {

		}));

	}

	public void setName(String name) {
		this.name = name;
		if (color == PawnColor.BLACK)
			stats.getP1Name().setText(name);
		else
			stats.getP2Name().setText(name);

	}

	public void setTimerActive(boolean timerActive) {
		Color backgroundIfMyTurn = (timerActive) ? Color.GRAY : Color.BLACK;
		this.timerActive = timerActive;
		if (color == PawnColor.BLACK)
			stats.getP1Name().setBackground(backgroundIfMyTurn);
		else
			stats.getP2Name().setBackground(backgroundIfMyTurn);

	}

	public Player(PawnColor color) {
		this.counter = COUNTER_DURATION;
		lostPawns = new ArrayList<>();
		this.color = color;

		timer = new Timer();

		timer.scheduleAtFixedRate(new TimerTask() {
			@Override
			public void run() {
				if (timerActive) {

					int sec = counter % 60;
					int min = counter / 60;

					String s = String.format("%02d:%02d", min, sec);
					if (color == PawnColor.BLACK)
						stats.getP1Time().setText(s);
					else
						stats.getP2Time().setText(s);
					// p1Time.setText(String.valueOf(s));

					if (counter == 0)
						timer.cancel();
					else
						counter--;
				}
			}
		}, 0, 1 * 1000);
	}

	public void addLostPawn(SmallPawn losted) {
		lostPawns.add(losted);
		if (color == PawnColor.BLACK)
			stats.addP1LostPawn(losted);
		else
			stats.addP2LostPawn(losted);
	}

	public void resetCounter() {
		this.counter = COUNTER_DURATION;
	}

	public void clearLostPawns() {
		stats.clearLostPawns();
	}

}
