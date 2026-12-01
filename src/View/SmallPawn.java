/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Control.PawnColor;
import Control.PawnType;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JLabel;

/**
 *
 * @author USER
 */

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author USER
 */
public class SmallPawn extends JLabel {

	public static int width = (int) (100 * 0.4);
	public static int height = (int) (100 * 0.4);
	PawnColor color;
	PawnType type;

	public SmallPawn(PawnColor color, PawnType type) {

		this.color = color;
		this.type = type;
		setIcon(type, color);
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
}
