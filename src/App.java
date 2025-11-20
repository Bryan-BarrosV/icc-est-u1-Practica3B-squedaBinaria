import controllers.SearchMethods;
import controllers.SortingMethods;
import controllers.Controller;
import views.View;

public class App {
    public static void main(String[] args) throws Exception {
        View views = new View();
        SortingMethods sortingMethods = new SortingMethods();
        SearchMethods searchMethods = new SearchMethods();
        Controller controller = new Controller(views, sortingMethods, searchMethods);
        controller.start();
        System.out.println(views);
    }
}
