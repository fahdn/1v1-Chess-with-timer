/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;


/**
 *
 * @author USER
 */
public class King extends SquareButton {

	public King(int i, int j, PawnColor color) {
		super(i, j, PawnType.King, color);
	}

	@Override
	public void showPossibleMoves() {
		// King
		int m1 = i;
		int m2 = j;
		validGridBound(m1 += 1, m2 += 1);
		m1 = i;
		m2 = j;
		validGridBound(m1 -= 1, m2 -= 1);
		m1 = i;
		m2 = j;
		validGridBound(m1 -= 1, m2 += 1);
		m1 = i;
		m2 = j;
		validGridBound(m1 += 1, m2 -= 1);
		m1 = i;
		m2 = j;
		validGridBound(m1 += 1, m2);
		m1 = i;
		m2 = j;
		validGridBound(m1 -= 1, m2);
		m1 = i;
		m2 = j;
		validGridBound(m1, m2 += 1);
		m1 = i;
		m2 = j;
		validGridBound(m1, m2 -= 1);
	}

}
