package boje;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JColorChooser;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Boje {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Boje window = new Boje();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Boje() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 450, 300);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JButton btnBorderColor = new JButton("Border color");
		btnBorderColor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color izabrana=JColorChooser.showDialog(null, "Izaberite boju", btnBorderColor.getBackground());
				if (izabrana != null) {
			        btnBorderColor.setBackground(izabrana);
			    }
			}
		});
		btnBorderColor.setBounds(105, 49, 208, 53);
		frame.getContentPane().add(btnBorderColor);
		
		JButton btnInnerColor = new JButton("Inner color");
		btnInnerColor.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color izabrana=JColorChooser.showDialog(null, "Izaberite boju", btnInnerColor.getBackground());
				if (izabrana != null) {
			        btnInnerColor.setBackground(izabrana);
			    }
			}
		});
		btnInnerColor.setBounds(105, 154, 208, 53);
		frame.getContentPane().add(btnInnerColor);
	}
}
