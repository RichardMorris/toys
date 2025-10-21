package toys;

import java.awt.FlowLayout;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;

public class FullScreen {

	
	private static final class NormalScreenListner implements ActionListener {
		private final JFrame frame;
		private final JFrame frame2;

		private NormalScreenListner(JFrame frame, JFrame frame2) {
			this.frame = frame;
			this.frame2 = frame2;
		}

		@Override
		public void actionPerformed(ActionEvent e) {
		    device.setFullScreenWindow(null);
		    frame.setVisible(true);
		    frame2.setVisible(false);
		    frame2.enableInputMethods(true);
		    System.out.println("Normal"+frame.getGraphicsConfiguration().getBounds());
		}
	}

	private static final class FullScreenListner implements ActionListener {
		private final JFrame frame;
		private final JFrame frame2;

		private FullScreenListner(JFrame frame, JFrame frame2) {
			this.frame = frame;
			this.frame2 = frame2;
		}

		@Override
		public void actionPerformed(ActionEvent e) {
		    device.setFullScreenWindow(frame2);
		    frame.setVisible(false);
		    frame2.setVisible(true);
		    System.out.println("Full-Screen"+frame.getGraphicsConfiguration().getBounds());
		}
	}

	static GraphicsDevice device = GraphicsEnvironment
	        .getLocalGraphicsEnvironment().getScreenDevices()[0];

	public static void main(String[] args) {

	    final JFrame frame = new JFrame("Display Mode");
	    frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
	    final JFrame frame2 = new JFrame("Display Mode");
	    frame2.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
	    frame2.setUndecorated(true);

	    JButton btn1 = new JButton("Full-Screen");
	    btn1.addActionListener(new FullScreenListner(frame, frame2));
	    JButton btn2 = new JButton("Normal");
	    btn2.addActionListener(new NormalScreenListner(frame, frame2));

	    JButton btn3 = new JButton("Full-Screen");
	    btn3.addActionListener(new FullScreenListner(frame, frame2));
	    JButton btn4 = new JButton("Normal");
	    btn4.addActionListener(new NormalScreenListner(frame, frame2));

	    JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
	    panel.add(btn1);
	    panel.add(btn2);
	    frame.add(panel);

	    frame.pack();
	    frame.setVisible(true);

	    JPanel panel2 = new JPanel(new FlowLayout(FlowLayout.CENTER));
	    panel2.add(btn3);
	    panel2.add(btn4);
	    frame2.add(panel2);

	    frame2.addKeyListener(new java.awt.event.KeyAdapter() {
	        public void keyPressed(java.awt.event.KeyEvent evt) {
	        	System.out.println("Key Pressed"+evt.getKeyCode());
	            if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ESCAPE) {
	                device.setFullScreenWindow(null);
	                frame.setVisible(true);
	                frame2.setVisible(false);
	            }
	        }
	    });
	    
	    frame2.pack();

	}

}
