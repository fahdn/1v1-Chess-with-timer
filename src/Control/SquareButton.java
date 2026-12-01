/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import static Control.GameManager.POSSIBLE_ATTACK_COLOR;
import static Control.GameManager.POSSIBLE_MOVE_COLOR;
import static Control.GameManager.board;
import View.Game;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JButton;

/**
 *
 * @author USER
 */
public class SquareButton extends JButton {

	public static int width = (int) (100 * 0.7);
	public static int height = (int) (100 * 0.7);
	public int i;
	public int j;
	PawnColor color;
	PawnType type;

	static Game game;

	public SquareButton(Game game) {
		this.game = game;
	}

	public SquareButton(int i, int j) {
		super();
		this.i = i;
		this.j = j;

		this.color = PawnColor.EMPTY;
		this.type = PawnType.None;
		setFocusable(false);

//        addMouseListener(this);
//        Action doNothing = new AbstractAction() {
//        @Override
//        public void actionPerformed(ActionEvent e) {
//                //do nothing
//                System.out.println("Do nothing");
//                Stats.p1TimerActive = !Stats.p1TimerActive;
//            }
//        };
//        getInputMap().put(KeyStroke.getKeyStroke("SPACE"),
//                                "doNothing");
//        getActionMap().put("doNothing",
//                                 doNothing);
	}

	public SquareButton(int i, int j, PawnType type, PawnColor color) {
		super();
		this.i = i;
		this.j = j;

		this.color = color;
		this.type = type;
		setIcon(type, color);
		setFocusable(false);

		// Action doNothing = new AbstractAction() {
		// @Override
		// public void actionPerformed(ActionEvent e) {
		// //do nothing
		// System.out.println("Do nothing");
		// Stats.p1TimerActive = !Stats.p1TimerActive;
		// }
		// };
		// getInputMap().put(KeyStroke.getKeyStroke("SPACE"),
		// "doNothing");
		// getActionMap().put("doNothing",
		// doNothing);
	}

	public void setIcon(PawnType type, PawnColor color) {
		StringBuilder path = new StringBuilder();
		if (color == PawnColor.BLACK)
			path.append("b-");
		else if (color == PawnColor.WHITE)
			path.append("w-");

		switch (type) {
		case Rook -> path.append("rook");
		case Bishop -> path.append("bishop");
		case Knight -> path.append("knight");
		case Pawn -> path.append("pawn");
		case Queen -> path.append("queen");
		case King -> path.append("king");

		}

		path.append(".png");

		ImageIcon icon = new javax.swing.ImageIcon(getClass().getResource("/pics/" + path));
		setIcon(icon);
	}

	@Override
	public void setIcon(Icon icon) {
		super.setIcon(icon);

		try {
			changeIcon(icon);
			// System.out.println(icon.toString());
		} catch (Exception e) {
		}
	}

	public void changeIcon(Icon icon) {
		String path = icon.toString().substring(6);

		ImageIcon img = null;
		BufferedImage myPicture = null;

		try {
			myPicture = ImageIO.read(new File(path));
			try {

				Image newImage = myPicture.getScaledInstance(width, height, Image.SCALE_DEFAULT);

				img = new ImageIcon(newImage);
				setIcon(img);

			} catch (Exception ex) {

			}
		} catch (Exception e) {
		}

	}

	public static int getGridIndex(int i, int j) {
		return ((i * 8) + j);
	}

	public void showPossibleMoves() {

	}

	public PawnType getType() {
		return type;
	}

	public boolean validGridBound(int i, int j) {
		// first check
		if (!((i >= 0 && i < 8) && (j >= 0 && j < 8)))
			return false;

		// second is collision with other elements of the same type
		if (board[i][j].getColor() == this.getColor())
			return false;
		else if (board[i][j].getColor() != PawnColor.EMPTY)
			setAsPossibleAttack(board[i][j]);
		else
			setAsPossibleMove(board[i][j]);

		game.getjPanel1().revalidate();
		game.getjPanel1().repaint();

		return true;

	}

	public void setAsPossibleAttack(SquareButton s) {
		if (this.getColor() != s.getColor())
			s.setBackground(POSSIBLE_ATTACK_COLOR);
	}

	public void setAsPossibleMove(SquareButton s) {
		s.setBackground(POSSIBLE_MOVE_COLOR);
	}

	public static void changeIconsSize(int widtha, int heighta) {
		width = widtha;
		height = heighta;

		for (int i = 0; i < 8; i++)
			for (int j = 0; j < 8; j++) {
				PawnColor color = board[i][j].getColor();
				PawnType type = board[i][j].getType();
				if (type != PawnType.None)
					board[i][j].setIcon(type, color);
			}
		game.getjPanel1().revalidate();
		game.getjPanel1().repaint();

	}

	public PawnColor getColor() {
		return color;
	}

}
