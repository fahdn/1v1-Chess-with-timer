/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import static Control.SquareButton.getGridIndex;
import View.ButtonPawn;
import View.Game;
import View.ReplacePawn;
import View.SmallPawn;
import View.Stats;
import View.Welcome;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowStateListener;
import javax.swing.JFrame;
import javax.swing.WindowConstants;
import sounds.Sounds;

/**
 *
 * @author USER
 */
public class GameManager extends JFrame implements WindowStateListener, MouseListener {
	public static void main(String[] args) {
		new GameManager();
	}

	Player p1;
	Player p2;
	SquareButton selected;
	public static SquareButton[][] board;
	public static final Color BOARD_COLOR_1 = Color.decode("#ECD28C");
	public static final Color BOARD_COLOR_2 = Color.decode("#C3B07A");
	public static final Color POSSIBLE_MOVE_COLOR = Color.decode("#444444");
	public static final Color POSSIBLE_ATTACK_COLOR = Color.red;
	public static final Color CHECKMATE_COLOR = Color.red;
	Game gamePanel;
	Stats statsPanel;
	Welcome welcomePanel;

	private MouseListener m;

	Player turn;

	public GameManager() {
		setLayout(new BorderLayout());
		setSize(new Dimension(800, 600));
		setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);

		new sounds.Sounds();
		welcomePanel = new Welcome();
		add(welcomePanel, BorderLayout.CENTER);
		pack();

		welcomePanel.getBtStart().addActionListener(((e) -> {
			System.out.println("aa");
			String p1Name = welcomePanel.getEdtPlayer1().getText();
			String p2Name = welcomePanel.getEdtPlayer2().getText();

			remove(welcomePanel);

			revalidate();
			repaint();
			initGame(p1Name, p2Name);
		}));

		setVisible(true);
	}

	// @Override
	public void windowStateChanged(WindowEvent e) {
		int newState = e.getNewState();
		if ((newState & Frame.ICONIFIED) == Frame.ICONIFIED) {

			System.out.println("Window minimized");
		} else if ((newState & Frame.MAXIMIZED_BOTH) == Frame.MAXIMIZED_BOTH) {
			SquareButton.changeIconsSize((int) (100 * 1), (int) (100 * 1));
			System.out.println("Window maximized");
		} else if ((newState & Frame.NORMAL) == Frame.NORMAL) {
			SquareButton.changeIconsSize((int) (100 * 0.65), (int) (100 * 0.65));
			System.out.println("Window restored to normal");
		}
	}

	void initalizeBoard() {
		board = new SquareButton[8][8];

		for (int i = 0; i < 8; i++)
			for (int j = 0; j < 8; j++) {
				switch (i) {
				case 0 -> {
					switch (j) {
					case 0 -> board[i][j] = new Rook(i, j, PawnColor.BLACK);
					case 1 -> board[i][j] = new Knight(i, j, PawnColor.BLACK);
					case 2 -> board[i][j] = new Bishop(i, j, PawnColor.BLACK);
					case 3 -> board[i][j] = new Queen(i, j, PawnColor.BLACK);
					case 4 -> board[i][j] = new King(i, j, PawnColor.BLACK);
					case 5 -> board[i][j] = new Bishop(i, j, PawnColor.BLACK);
					case 6 -> board[i][j] = new Knight(i, j, PawnColor.BLACK);
					case 7 -> board[i][j] = new Rook(i, j, PawnColor.BLACK);
					}
				}
				case 1 -> {
					board[i][j] = new Pawn(i, j, PawnColor.BLACK);
				}
				case 6 -> {
					board[i][j] = new Pawn(i, j, PawnColor.WHITE);
				}
				case 7 -> {
					switch (j) {
					case 0 -> board[i][j] = new Rook(i, j, PawnColor.WHITE);
					case 1 -> board[i][j] = new Knight(i, j, PawnColor.WHITE);
					case 2 -> board[i][j] = new Bishop(i, j, PawnColor.WHITE);
					case 3 -> board[i][j] = new Queen(i, j, PawnColor.WHITE);
					case 4 -> board[i][j] = new King(i, j, PawnColor.WHITE);
					case 5 -> board[i][j] = new Bishop(i, j, PawnColor.WHITE);
					case 6 -> board[i][j] = new Knight(i, j, PawnColor.WHITE);
					case 7 -> board[i][j] = new Rook(i, j, PawnColor.WHITE);
					}
				}
				default -> {
					board[i][j] = new SquareButton(i, j);
				}

				}
				gamePanel.getjPanel1().add(board[i][j]);
				board[i][j].addMouseListener(this);

			}

		normalizeBoard();

	}

	public Player getTurn() {
		return turn;
	}

	public void setTurn(Player turn) {
		this.turn.setTimerActive(false);
		this.turn = turn;
		turn.setTimerActive(true);
	}

	public void normalizeBoard() {
		for (int i = 0; i < 8; i++) {
			for (int j = 0; j < 8; j++) {
				if ((i % 2 == 0 && j % 2 != 0) || (i % 2 != 0 && j % 2 == 0))
					board[i][j].setBackground(BOARD_COLOR_1);
				else
					board[i][j].setBackground(BOARD_COLOR_2);
			}
		}

	}

	@Override
	public void mousePressed(MouseEvent e) {
		if (e.getButton() != MouseEvent.BUTTON1)
			return;
		SquareButton s = (SquareButton) e.getSource();
		System.out.println("You clicked on i=" + s.i + ", j=" + s.j);

		System.out.println(POSSIBLE_MOVE_COLOR);

		if (getTurn().color == s.getColor() || s.getColor() == PawnColor.EMPTY
				|| (s.getBackground() == POSSIBLE_MOVE_COLOR || s.getBackground() == POSSIBLE_ATTACK_COLOR)) {
			if (s.getBackground() == POSSIBLE_MOVE_COLOR
					|| (s.getBackground() == POSSIBLE_ATTACK_COLOR && !(s instanceof King))) {
				// the selected one should be empty
				int selectedIndex = getGridIndex(selected.i, selected.j);
				gamePanel.getjPanel1().remove(selectedIndex);

				board[selected.i][selected.j] = new SquareButton(selected.i, selected.j);

				board[selected.i][selected.j].addMouseListener(this);
				gamePanel.getjPanel1().add(board[selected.i][selected.j], selectedIndex);

				int toI = s.i;
				int toJ = s.j;
				SquareButton newPlace = null;

				System.out.println("to i: " + toI);
				System.out.println("to j: " + toJ);

				if (s.getBackground() == POSSIBLE_ATTACK_COLOR) {
					Player lostPlayer = (getTurn() == p1) ? p2 : p1;
					lostPlayer.addLostPawn(new SmallPawn(s.color, s.type));
				}

				int gridIndex = getGridIndex(toI, toJ);
				gamePanel.getjPanel1().remove(gridIndex);

				switch (selected.getType()) {
				case Pawn -> newPlace = new Pawn(toI, toJ, selected.getColor());
				case Rook -> newPlace = new Rook(toI, toJ, selected.getColor());
				case Knight -> newPlace = new Knight(toI, toJ, selected.getColor());
				case Bishop -> newPlace = new Bishop(toI, toJ, selected.getColor());
				case Queen -> newPlace = new Queen(toI, toJ, selected.getColor());
				case King -> newPlace = new King(toI, toJ, selected.getColor());
				}
				board[toI][toJ] = newPlace;
				board[toI][toJ].addMouseListener(this);

				gamePanel.getjPanel1().add(board[toI][toJ], gridIndex);

				gamePanel.getjPanel1().revalidate();
				gamePanel.getjPanel1().repaint();
				Sounds.playMove();

				if (getTurn() == p1)
					setTurn(p2);
				else
					setTurn(p1);

				// when completing a normal move for a Pawn that exist at i=0 or i == 7
				if (toI == 0 && selected.getColor() == PawnColor.WHITE && selected.getType() == PawnType.Pawn) {
					replacePawn(s, selected.getColor());

				} else if (toI == 7 && selected.getColor() == PawnColor.BLACK && selected.getType() == PawnType.Pawn) {
					replacePawn(s, selected.getColor());

				}

			}
			// when making a normal or attack move, do a checkmate test

			boolean checkmate = checkmateTest();
			normalizeBoard();
			if (s.getBackground() != POSSIBLE_ATTACK_COLOR)
				s.showPossibleMoves();
			if (s.getType() != PawnType.None) {
				selected = s;
				System.out.println("selected");
			}

			if (checkmate) {
				SquareButton king = getKing();
				king.setBackground(POSSIBLE_ATTACK_COLOR);
				Sounds.playCheckmate();
			}

		}
	}

	@Override
	public void mouseClicked(MouseEvent e) {

	}

	@Override
	public void mouseReleased(MouseEvent e) {
	}

	@Override
	public void mouseEntered(MouseEvent e) {
	}

	@Override
	public void mouseExited(MouseEvent e) {
	}

	public void replacePawn(SquareButton pawn, PawnColor color) {
		int toI = pawn.i;
		int toJ = pawn.j;
		ReplacePawn replacePawn = new ReplacePawn(color, this);
		Component[] btns = replacePawn.getjPanel1().getComponents();
		for (Component bt : btns) {
			if (bt instanceof ButtonPawn source) {
				source.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent e) {
						SquareButton replaced = null;
						ButtonPawn pawn = (ButtonPawn) e.getSource();
						if (pawn == replacePawn.getBtRook()) {
							replaced = new Rook(toI, toJ, color);

						} else if (pawn == replacePawn.getBtBishop()) {
							replaced = new Bishop(toI, toJ, color);

						} else if (pawn == replacePawn.getBtKnight()) {
							replaced = new Knight(toI, toJ, color);

						} else if (pawn == replacePawn.getBtQueen()) {
							replaced = new Queen(toI, toJ, color);

						}
						int gridIndex = getGridIndex(toI, toJ);
						gamePanel.getjPanel1().remove(gridIndex);

						board[toI][toJ] = replaced;

						gamePanel.getjPanel1().add(board[toI][toJ], gridIndex);
						board[toI][toJ].addMouseListener(m);
						replacePawn.dispose();

						gamePanel.getjPanel1().revalidate();
						gamePanel.getjPanel1().repaint();

						normalizeBoard();
					}
				});
			}
		}
	}

	private void initGame(String player1, String player2) {
		// board
		gamePanel = new Game();
		statsPanel = new Stats();
		statsPanel.getBtReset().addActionListener(((e) -> {
			reset();
		}));
		statsPanel.getBtPause().addActionListener(((e) -> {
			pause();
		}));

		add(gamePanel, BorderLayout.CENTER);
		add(statsPanel, BorderLayout.WEST);

		// this is temprorey
		new SquareButton(gamePanel);

		// board
		board = new SquareButton[8][8];

		new Player(statsPanel);
		m = this;

		this.p1 = new Player(PawnColor.BLACK);
		this.p2 = new Player(PawnColor.WHITE);
		turn = p2;
		p1.setName(player1);
		p2.setName(player2);

		setTurn(p2);

		initalizeBoard();

		addWindowStateListener(this);
	}

	public boolean checkmateTest() {
		SquareButton king = null;
		for (int i = 0; i < 8; i++) {
			for (int j = 0; j < 8; j++) {
				// check if the king belong to the player turn
				if (board[i][j].getColor() == getTurn().color && board[i][j].getType() == PawnType.King) {
					king = board[i][j];

					break;
				}
			}
			if (king != null)
				break;

		}

		System.out.println("we here");

		// now see if there's elements from other opponent can make this king red then
		// return true
		for (int i = 0; i < 8; i++) {
			for (int j = 0; j < 8; j++) {
				// check if the king belong to the player turn
				if (board[i][j].getColor() != getTurn().color && board[i][j].getType() != PawnType.None) {
					board[i][j].showPossibleMoves();
					if (king.getBackground() == POSSIBLE_ATTACK_COLOR) {
						return true;
					}

				}
			}

		}

		return false;
	}

	public void reset() {
//        paused = false;
//        pause();
		p1.setTimerActive(false);
		p2.setTimerActive(false);
		p1.resetCounter();
		p2.resetCounter();
		p1.clearLostPawns();
		p2.clearLostPawns();
		statsPanel.getP1Time().setText("10:00");
		statsPanel.getP2Time().setText("10:00");
		gamePanel.getjPanel1().removeAll();

		initalizeBoard();
		gamePanel.getjPanel1().revalidate();
		gamePanel.getjPanel1().repaint();

		setTurn(p2);

	}

	boolean paused = false;

	public void pause() {
		paused = !paused;
		if (!paused) {
			System.out.println("started");
			if (getTurn() == p1)
				p1.setTimerActive(true);
			else
				p2.setTimerActive(true);

		} else {
			p1.setTimerActive(false);
			p2.setTimerActive(false);
		}

	}

	public SquareButton getKing() {
		for (int i = 0; i < 8; i++) {
			for (int j = 0; j < 8; j++) {
				// check if the king belong to the player turn
				if (board[i][j].getColor() == getTurn().color && board[i][j].getType() == PawnType.King) {
					return board[i][j];
				}
			}

		}
		return null;
	}

}
