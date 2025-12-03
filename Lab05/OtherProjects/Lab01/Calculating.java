import javax.swing.JOptionPane;

public class Calculating {
    public static void main(String[] args) {
        String strNum1, strNum2;
        strNum1 = JOptionPane.showInputDialog(null, "Enter the first number: ");
        strNum2 = JOptionPane.showInputDialog(null, "Enter the second number: ");
        double num1 = Double.parseDouble(strNum1), num2 = Double.parseDouble(strNum2);
        double sum = num1 + num2, diff = num1 - num2, product = num1 * num2;
        if (num2 != 0) {
            double quotient = num1 / num2;
            JOptionPane.showMessageDialog(null, "Sum: " + sum + "\nDifference: " + diff + "\nProduct: " + product + "\nQuotient: " + quotient);
        }
        else {
            JOptionPane.showMessageDialog(null, "Sum: " + sum + "\nDifference: " + diff + "\nProduct: " + product + "\nQuotient: Undefined (division by zero)");
        }
    }
}