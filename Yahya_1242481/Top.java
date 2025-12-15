package Yahya_1242481;

import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.geometry.Pos;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class Top {
    private javafx.scene.layout.BorderPane top;
    MenuBar_ MB = new MenuBar_();
    public Top() {
        top = new BorderPane();
        BorderPane hb = new BorderPane();
        top.setTop(MB.getMB());
        Text txt = new Text("Aid Manager System");
        txt.setFont(new Font("Bauhaus 93", 35));
        Text txt2 = new Text("Yahya 1242481");
        txt2.setFont(new Font("Bauhaus 93", 22));
        hb.setLeft(txt);
        txt.setFill(Color.ORCHID);
        hb.setRight(txt2);
        txt2.setFill(Color.ORCHID);
        hb.setPadding(new Insets(15));
        top.setBottom(hb);
    }

    public MenuBar_ getMB() {
        return MB;
    }

    public BorderPane getTop() {
        return top;
    }
}
