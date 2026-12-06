import java.util.InputMismatchException;

public class Test {
    public static void main(String[] args) {
        BrowserHistory browserHistory = new BrowserHistory();
        int Option = 7;
        while (true) {
        System.out.println("=== Browser HISTORY MENU ===");
        System.out.println("1. Visit a Page");
        System.out.println("2. Go Back");
        System.out.println("3. Go Forward");
        System.out.println("4. Display Status");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
        try {
            Option = Sc.in.nextInt();
        }
        catch (Exception e) {
            Option = 7;
            Sc.in.nextLine();
        }
        switch (Option) {
          case 1:
            browserHistory.visitPage();
            break;
            case 2:
                browserHistory.backHistory();
                break;
              case 3:
                browserHistory.forwardHistory();
                break;
                case 4:
                browserHistory.displayStatus();
                break;
            case 0 :
                System.exit(0);
                default:
                    System.out.println("Invalid choice");
        }
    }
    }

}