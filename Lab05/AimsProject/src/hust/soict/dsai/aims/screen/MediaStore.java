package hust.soict.dsai.aims.screen;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import hust.soict.dsai.aims.cart.Cart;
import hust.soict.dsai.aims.exception.PlayerException;
import hust.soict.dsai.aims.media.Media;
import hust.soict.dsai.aims.media.Playable;

public class MediaStore extends JPanel {
	private Media media;
	private Cart cart;

	public MediaStore(Media media, Cart cart) {
		
		this.media = media;
		this.cart = cart;
		
		this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
		
		JLabel title = new JLabel(media.getTitle());
		title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 20));
		title.setAlignmentX(CENTER_ALIGNMENT);
		
		JLabel cost = new JLabel("" + media.getCost() + " $");
		cost.setAlignmentX(CENTER_ALIGNMENT);
		
		JPanel container = new JPanel();
		container.setLayout(new FlowLayout(FlowLayout.CENTER));
		
		JButton btnAddToCart = new JButton("Add to cart");
		btnAddToCart.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				cart.addMedia(media);
			}
		});
		container.add(btnAddToCart);
		

		
		if (media instanceof Playable) {

		    JButton btnPlay = new JButton("Play");
		    btnPlay.addActionListener(new ActionListener() {

		        @Override
		        public void actionPerformed(ActionEvent e) {
		            try {
		                ((Playable) media).play();

		                JDialog dialogPlay = new JDialog();
		                dialogPlay.setLayout(new FlowLayout());

		                JLabel lblPlay = new JLabel("Playing...");
		                dialogPlay.add(lblPlay);

		                dialogPlay.setSize(200, 100);
		                dialogPlay.setLocationRelativeTo(container);
		                dialogPlay.setVisible(true);

		            } catch (PlayerException ex) {
		                JOptionPane.showMessageDialog(
		                    container,
		                    ex.getMessage(),
		                    "Playback Error",
		                    JOptionPane.ERROR_MESSAGE
		                );
		            }
		        }
		    });
		    
		    container.add(btnPlay);
		}

		
		this.add(Box.createVerticalGlue());
		this.add(title);
		this.add(cost);
		this.add(Box.createVerticalGlue());
		this.add(container);
		
		this.setBorder(BorderFactory.createLineBorder(Color.BLACK));
		
	}
}
