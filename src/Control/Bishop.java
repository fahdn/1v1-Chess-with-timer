/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import static Control.GameManager.POSSIBLE_MOVE_COLOR;
import static Control.GameManager.POSSIBLE_ATTACK_COLOR;
import static Control.GameManager.board;

/**
 *
 * @author USER
 */
public class Bishop extends SquareButton {

	public Bishop(int i, int j, PawnColor color) {
		super(i, j, PawnType.Bishop, color);
	}

	@Override
	public void showPossibleMoves() {
		// Bishop
		int m1 = i;
		int m2 = j;
		while (validGridBound(m1 += 1, m2 += 1))
			if (board[m1][m2].getBackground() == POSSIBLE_ATTACK_COLOR)
				break;
		m1 = i;
		m2 = j;
		while (validGridBound(m1 -= 1, m2 -= 1))
			if (board[m1][m2].getBackground() == POSSIBLE_ATTACK_COLOR)
				break;
		m1 = i;
		m2 = j;
		while (validGridBound(m1 += 1, m2 -= 1))
			if (board[m1][m2].getBackground() == POSSIBLE_ATTACK_COLOR)
				break;
		m1 = i;
		m2 = j;
		while (validGridBound(m1 -= 1, m2 += 1))
			if (board[m1][m2].getBackground() == POSSIBLE_ATTACK_COLOR)
				break;
	}

}
