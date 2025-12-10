package hust.soict.dsai.aims.screen;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import hust.soict.dsai.aims.media.CompactDisc;
import hust.soict.dsai.aims.store.Store;

public class AddCompactDiscToStoreScreen extends JFrame {
    private Store store;
    private StoreScreen storeScreen;
    
    public AddCompactDiscToStoreScreen(Store store, StoreScreen storeScreen) {
        this.store = store;
        this.storeScreen = storeScreen;
        
        setTitle("Add CD");
        setSize(400, 350);
        setLayout(new GridLayout(7, 2));

        JLabel titleLabel = new JLabel("Title:");
        JTextField titleField = new JTextField();

        JLabel categoryLabel = new JLabel("Category:");
        JTextField categoryField = new JTextField();

        JLabel directorLabel = new JLabel("Director:");
        JTextField directorField = new JTextField();

        JLabel artistLabel = new JLabel("Artist:");
        JTextField artistField = new JTextField();

        JLabel costLabel = new JLabel("Cost:");
        JTextField costField = new JTextField();

        JLabel lengthLabel = new JLabel("Length:");
        JTextField lengthField = new JTextField();

        JButton addButton = new JButton("Add CD");

        addButton.addActionListener(e -> {
            try {
                String title = titleField.getText();
                String category = categoryField.getText();
                String director = directorField.getText();
                String artist = artistField.getText();
                float cost = Float.parseFloat(costField.getText());
                int length = Integer.parseInt(lengthField.getText());

                CompactDisc cd = new CompactDisc(title, category, cost, length, director, artist);
                store.addMedia(cd);
                
                storeScreen.refresh();

                this.dispose();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        add(titleLabel); add(titleField);
        add(categoryLabel); add(categoryField);
        add(directorLabel); add(directorField);
        add(artistLabel); add(artistField);
        add(costLabel); add(costField);
        add(lengthLabel); add(lengthField);

        add(new JLabel(""));
        add(addButton);

        setVisible(true);
    }
}
