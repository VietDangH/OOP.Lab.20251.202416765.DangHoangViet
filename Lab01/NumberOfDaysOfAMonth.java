import java.util.Scanner;

public class NumberOfDaysOfAMonth {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] month_full_name = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        String[] month_abbreviation = {"Jan.", "Feb.", "Mar.", "Apr.", "May", "June", "July", "Aug.", "Sept.", "Oct.", "Nov.", "Dec."};
        String[] month_three_letters = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        String[] month_num = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12"};

        int month = -1, year = -1;

        while (month == -1) {
            System.out.print("Enter a month: ");
            String month_input = scanner.nextLine().trim();

            for (int i = 0; i < 12; i++) {
                if (month_input.equalsIgnoreCase(month_full_name[i]) ||
                	month_input.equalsIgnoreCase(month_abbreviation[i]) ||
                    month_input.equalsIgnoreCase(month_three_letters[i]) ||
                    month_input.equals(month_num[i])) {
                    month = i + 1;
                    break;
                }
            }

            if (month == -1) {
                System.out.println("Invalid month. Try again.");
            }
        }

        while (year == -1) {
            System.out.print("Enter a year: ");
            String year_input = scanner.nextLine().trim();

            if (year_input.matches("\\d+")) {
            	int parsedYear = Integer.parseInt(year_input);
            	if (parsedYear > 0) {
            		year = parsedYear;
            	}
            } else {
                System.out.println("Invalid year. Try again");
            }
        }

        int days;
        switch (month) {
            case 1: case 3: case 5: case 7:
            case 8: case 10: case 12:
                days = 31; break;
                
            case 4: case 6: case 9: case 11:
                days = 30; break;
                
            case 2:
                if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0))
                    days = 29;
                else
                    days = 28;
                break;
            default:
                days = 0;
        }

        System.out.println("The number of days in " + month_full_name[month-1] + " " + year + " is: " + days);
        scanner.close();
    }
}
