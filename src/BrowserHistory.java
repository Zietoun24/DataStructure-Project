public class BrowserHistory {
    private String currentPage = "Home";
    StringStack Forward =  new StringStack(9999);
    StringStack Backward =  new StringStack(9999);
    public void displayStatus() {
        System.out.println("---------------------------------------------");
        System.out.println("Current Page: " + currentPage);
        System.out.print("Back History: "); Backward.elements();
        System.out.print("Forward History: "); Forward.elements();
        System.out.println("---------------------------------------------");
    }
    public void backHistory() {
        if (Backward.isEmpty()) {
            System.out.println("Edge Case: Back history is empty! Cannot go back.");
        }
        else {
            Forward.push(currentPage);
            currentPage = Backward.top();
            Backward.pop();
            System.out.println("Went Back to "  + currentPage);
        }
        }
    public void forwardHistory(){
    if (Forward.isEmpty()) {
        System.out.println("Edge Case: Forward history is empty! Cannot go Forward.");
    }
    else {
        Backward.push(currentPage);
        currentPage = Forward.top();
        Forward.pop();
        System.out.println("Went Forward to "  + currentPage);
    }
    }
    public void visitPage () {
        System.out.print("Enter Page URL or Title: ");
        String page = Sc.in.next();
        Backward.push(currentPage);
        currentPage = page;
        System.out.println("Visited: " + currentPage);
    }

    public String getCurrentPage() {
        return currentPage;
    }

}
