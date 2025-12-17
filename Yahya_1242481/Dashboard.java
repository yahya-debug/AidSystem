package Yahya_1242481;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class Dashboard {
    private GridPane gp;
    private BorderPane Dash, n_b, n_ai, n_d, MSC; // number of beneficiaries, aid items, and distributions; Most served city.
    private AidManager am;
    Dashboard(AidManager am) {
        this.am = am;
        Dash = new BorderPane();
        Dash.setTop(Top());
        Dash.setCenter(Center());
//        BorderPane.setAlignment(g, Pos.TOP_CENTER);
    }
    public HBox Top() {
        HBox hb = new HBox();
        VBox sp = new VBox();
        Text title = new Text("Dashboard");
        Text title2 = new Text("Welcome to our Aid System");
        Text title3 = new Text("The Top Aid System In Palestine");
        title.setFont(new Font("Arial Rounded MT Bold", 40));
        title2.setFont(new Font("Arial Rounded MT Bold", 25));
        title3.setFont(new Font("Arial Rounded MT Bold", 20));
        hb.setAlignment(Pos.CENTER);
        sp.setAlignment(Pos.CENTER);
        title.setFill(Color.ORCHID);
        title2.setFill(Color.ORCHID);
        title3.setFill(Color.ORCHID);
        VBox.setMargin(sp, new Insets(10));
        sp.getChildren().addAll(title,  title2, title3);
        hb.getChildren().add(sp);
        return hb;
    }
    public GridPane Center() {
        gp = new GridPane(10, 10);
        n_b = new BorderPane();
        n_ai = new BorderPane();
        n_d = new BorderPane();
        MSC = new BorderPane();
        n_b.setLeft(createL("Number Of Beneficiaries: "));
        n_b.setRight(createV(String.valueOf(am.getB().size())));
        n_ai.setLeft(createL("Number Of Aid Items: "));
        n_ai.setRight(createV(String.valueOf(am.getAI().size())));
        n_d.setLeft(createL("Number Of Distributions: "));
        n_d.setRight(createV(String.valueOf(am.getD().size())));
        MSC.setLeft(createL("Most Served City: "));
        MSC.setRight(createV(am.MSC()));
        n_b.setPadding(new Insets(10));
        n_ai.setPadding(new Insets(10));
        n_d.setPadding(new Insets(10));
        MSC.setPadding(new Insets(10));
        n_b.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.SOLID, new CornerRadii(10), new BorderWidths(1))));
        n_ai.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.SOLID, new CornerRadii(10), new BorderWidths(1))));
        n_d.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.SOLID, new CornerRadii(10), new BorderWidths(1))));
        MSC.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.SOLID, new CornerRadii(10), new BorderWidths(1))));
        n_b.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(10), null)));
        n_ai.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(10), null)));
        n_d.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(10), null)));
        MSC.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(10), null)));
        gp.add(n_b, 0, 0, 2, 1);
        gp.add(n_ai, 0, 1);
        gp.add(n_d, 1, 1);
        gp.add(MSC, 0, 2, 2, 1);
        gp.setPadding(new Insets(15));
        gp.setAlignment(Pos.CENTER);
        return gp;
    }

    public HBox createL(String t) {
        HBox hb = new HBox();
        Label l = new Label(t);
        l.setFont(new Font("Arial Rounded MT Bold", 18));
        hb.getChildren().add(l);
        hb.setAlignment(Pos.CENTER_LEFT);
        return hb;
    }
    public HBox createV(String t) {
        HBox hb = new HBox();
        Text l = new Text(t);
        l.setFont(new Font("Arial", 15));
        hb.getChildren().add(l);
        hb.setAlignment(Pos.CENTER_LEFT);
        return hb;
    }

    public BorderPane getDash() {
        return Dash;
    }
}
