/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import static Control.GameManager.board;

/**
 *
 * @author USER
 */
public class Pawn extends SquareButton {

	public Pawn(int i, int j, PawnColor color) {
		super(i, j, PawnType.Pawn, color);
	}

	@Override
	public void showPossibleMoves() {
		int m1 = i;
		int m2 = j;

		if (color == PawnColor.BLACK) {
			// first move
			if (this.i == 1) {
				System.out.println("First Move!");
				if (board[m1 + 2][m2].getType() == PawnType.None && board[m1 + 1][m2].getType() == PawnType.None)
					setAsPossibleMove(board[m1 + 2][m2]);

			}

			// Enemy nearby
			m1 = i;
			m2 = j;
			if (validGridBound(m1 + 1, m2 + 1) && board[m1 + 1][m2 + 1].getType() != PawnType.None)
				setAsPossibleAttack(board[m1 + 1][m2 + 1]);
			m1 = i;
			m2 = j;
			if (validGridBound(m1 + 1, m2 - 1) && board[m1 + 1][m2 - 1].getType() != PawnType.None)
				setAsPossibleAttack(board[m1 + 1][m2 - 1]);

			m1 = i;
			m2 = j;
			if (validGridBound(m1 + 1, m2) && board[m1 + 1][m2].getType() == PawnType.None)
				setAsPossibleMove(board[m1 + 1][m2]);
		} else {
			// first move
			if (this.i == 6) {
				System.out.println("First Move!");
				if (board[m1 - 2][m2].getType() == PawnType.None && board[m1 - 1][m2].getType() == PawnType.None)
					setAsPossibleMove(board[m1 - 2][m2]);

			}

			// Enemy nearby
			m1 = i;
			m2 = j;
			if (validGridBound(m1 - 1, m2 + 1) && board[m1 - 1][m2 + 1].getType() != PawnType.None)
				setAsPossibleAttack(board[m1 - 1][m2 + 1]);
			m1 = i;
			m2 = j;
			if (validGridBound(m1 - 1, m2 - 1) && board[m1 - 1][m2 - 1].getType() != PawnType.None)
				setAsPossibleAttack(board[m1 - 1][m2 - 1]);

			m1 = i;
			m2 = j;

			if (validGridBound(m1 - 1, m2) && board[m1 - 1][m2].getType() == PawnType.None)
				setAsPossibleMove(board[m1 - 1][m2]);

		}

	}

	@Override
	public boolean validGridBound(int i, int j) {
		// first check
		if (!((i >= 0 && i < 8) && (j >= 0 && j < 8)))
			return false;

		return true;
	}

}
