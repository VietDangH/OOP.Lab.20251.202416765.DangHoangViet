package hust.soict.dsai.aims.screen;

import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

import hust.soict.dsai.aims.media.Book;
import hust.soict.dsai.aims.store.Store;

public class AddBookToStoreScreen extends JFrame {
    private Store store;
    private StoreScreen storeScreen;

    public AddBookToStoreScreen(Store store, StoreScreen storeScreen) {
        this.store = store;
        this.storeScreen = storeScreen;

        setTitle("Add Book");
        setSize(400, 300);
        setLayout(new GridLayout(5, 2));

        JLabel titleLabel = new JLabel("Title:");
        JTextField titleField = new JTextField();

        JLabel categoryLabel = new JLabel("Category:");
        JTextField categoryField = new JTextField();

        JLabel costLabel = new JLabel("Cost:");
        JTextField costField = new JTextField();

        JButton addButton = new JButton("Add Book");

        addButton.addActionListener(e -> {
            try {
                String title = titleField.getText();
                String category = categoryField.getText();
                float cost = Float.parseFloat(costField.getText());

                Book newBook = new Book(title, category, cost);
                store.addMedia(newBook);
                
                storeScreen.refresh();
                
                this.dispose(); // close after adding
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        add(titleLabel); add(titleField);
        add(categoryLabel); add(categoryField);
        add(costLabel); add(costField);
        add(new JLabel("")); 
        add(addButton);

        setVisible(true);
    }
}
