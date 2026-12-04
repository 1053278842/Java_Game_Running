package Game;

import java.awt.Dimension;

import javax.swing.*;

/*
 * 窗体
 */
public class GameFrame extends JFrame {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	public final static int fw=300,fh=340;

	public GameFrame() {
		setTitle("Run! 涂鸦快跑");
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		GamePanel p = new GamePanel(this);
		setContentPane(p);
		//用 pack() 让客户区正好是 300 × 340，否则默认标题栏会吃掉底部画面
		pack();
		setResizable(false);
		setLocationRelativeTo(null);
	}

	public static void main(String[] args) {
		GameFrame f = new GameFrame();
		f.setVisible(true);
		((GamePanel) f.getContentPane()).startGame();
	}
}