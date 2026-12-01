/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;


/**
 *
 * @author USER
 */
public class Knight extends SquareButton {

	public Knight(int i, int j, PawnColor color) {
		super(i, j, PawnType.Knight, color);
	}

	@Override
	public void showPossibleMoves() {
		// Knight
		int m1 = i;
		int m2 = j;
		validGridBound(m1 += 2, m2 += 1);
		m1 = i;
		m2 = j;
		validGridBound(m1 += 2, m2 -= 1);
		m1 = i;
		m2 = j;
		validGridBound(m1 -= 2, m2 += 1);
		m1 = i;
		m2 = j;
		validGridBound(m1 -= 2, m2 -= 1);
		m1 = i;
		m2 = j;
		validGridBound(m1 += 1, m2 += 2);
		m1 = i;
		m2 = j;
		validGridBound(m1 -= 1, m2 += 2);
		m1 = i;
		m2 = j;
		validGridBound(m1 += 1, m2 -= 2);
		m1 = i;
		m2 = j;
		validGridBound(m1 -= 1, m2 -= 2);
	}

}
