package main;

import controller.PhoneController;
import view.HomeFrame;
import controller.PhoneController;
import controller.AuthController;


public class Main {
    public static PhoneController controller = new PhoneController();
    public static AuthController auth = new AuthController();


    public static void main(String[] args) {
        // load sample data at startup
        controller.loadSampleData();

       java.awt.EventQueue.invokeLater(() -> {
    new view.LoginFrame().setVisible(true);
});
    }
}
