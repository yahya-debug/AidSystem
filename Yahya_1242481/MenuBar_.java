package Yahya_1242481;

import javafx.scene.control.*;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.paint.Color;

public class MenuBar_ {
    private MenuBar MB;
    private MenuItem dash, B, AI, D, sr, fo;

    public MenuItem getDash() {
        return dash;
    }

    public MenuItem getB() {
        return B;
    }

    public MenuItem getAI() {
        return AI;
    }

    public MenuItem getD() {
        return D;
    }

    public MenuItem getSr() {
        return sr;
    }

    public MenuItem getFo() {
        return fo;
    }

    MenuBar_() {
        MB = new MenuBar();
        Menu home = new Menu("Home");
        Menu manager = new Menu("Manager");
        Menu Report =  new Menu("Report");
        Menu file = new Menu("File");
        dash = new MenuItem("Dashboard");
        B = new  MenuItem("Beneficiary");
        AI = new MenuItem("Aid Items");
        D = new MenuItem("Distribution Events");
        sr = new MenuItem("Statistical Report");
        fo = new MenuItem("File Operations");
        home.getItems().addAll(dash);
        manager.getItems().addAll(B,AI,D);
        Report.getItems().addAll(sr);
        file.getItems().addAll(fo);
        MB.getMenus().addAll(home, manager, Report, file);
        MB.setBackground(new Background(new BackgroundFill(Color.rgb(244, 244, 235),null,null)));
    }
    public MenuBar getMB() {
        return MB;
    }

}
