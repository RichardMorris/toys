package toys;

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

//Sample code to toggle full screen in a JFrame
import javax.swing.JFrame;

public class FullScreenExample {
	public static void main(String[] args) {
		JFrame frame = new JFrame("Full Screen Example");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setSize(800, 600);
		frame.setVisible(true);

		// Add a key listener to toggle full screen
		frame.addKeyListener(new KeyAdapter() {
			public void keyPressed(KeyEvent e) {
				System.out.println("Key Pressed: " + e.getKeyCode());
				if (e.getKeyCode() == KeyEvent.VK_F11) {
					toggleFullScreen(frame);
				}
				if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
					toggleFullScreen(frame);
				}
			}
			public void keyReleased(KeyEvent e) {
				System.out.println("Key Released: " + e.getKeyCode());
			}
			public void keyTyped(KeyEvent e) {
				System.out.println("Key Typed: " + e.getKeyChar());
			}
		});
	}

	public static void toggleFullScreen(JFrame frame) {
		GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
		if (gd.isFullScreenSupported()) {
			if (frame.getExtendedState() == JFrame.MAXIMIZED_BOTH) {
				System.out.println("Exiting Full-Screen");
				frame.dispose();
				frame.setUndecorated(false);
				frame.setExtendedState(JFrame.NORMAL);
				frame.setVisible(true);
			    gd.setFullScreenWindow(null);

			} else {
				System.out.println("Entering Full-Screen");
				frame.dispose();
				frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
				frame.setUndecorated(true);
				gd.setFullScreenWindow(frame);
			}
		}
	}
}