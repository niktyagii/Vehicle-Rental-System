import Service.RentalService;
import Gui.LoginFrame;

public class Main {
    public static void main(String[] args) {

        RentalService service = new RentalService();

        new LoginFrame(service);
    }
}