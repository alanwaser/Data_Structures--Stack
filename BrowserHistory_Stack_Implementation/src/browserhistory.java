import java.sql.SQLOutput;
import java.util.Stack;
import java.util.Scanner;

public class browserhistory {

    public static void main(String[] args) {

        boolean life = true;

        Scanner input = new Scanner(System.in);

        Stack<String> browserHistory = new Stack<String>();

        while (life) {
            System.out.println(
                    "    Press 1 to enter URL   " +
                            "    Press 2 to go back to the previous page    " +
                            "    Press 3 show full browser history  " +
            "   Press 4 to exit program ");
            String options = input.nextLine();
            if (options.equals("1")){
                System.out.println("Enter website URL: ");
                String website = input.nextLine();
                browserHistory.push(website);
                System.out.println("Current Page: " + browserHistory.peek());
            }else if (options.equals("2")){
                if (!browserHistory.isEmpty()){
                    browserHistory.pop();
                    if (!browserHistory.isEmpty()){
                        System.out.println("Current Page: " + browserHistory.peek());
                    }
                    else{
                        System.out.println("No pages in history");
                    }
                }else{
                    System.out.println("No pages to go back to");
                }
            }else if (options.equals("3")){
                System.out.println(browserHistory);
            }else if (options.equals("4")){
                System.out.println("Thank you");
                life = false;
            }else{
                System.out.println("Invalid option");
            }

        }


    }

}
