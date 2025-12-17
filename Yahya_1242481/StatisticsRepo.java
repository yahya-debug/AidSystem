package Yahya_1242481;

import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

import java.util.ArrayList;
import java.util.GregorianCalendar;

public class StatisticsRepo {
    private VBox VB;
    private HBox top;
    private AidManager am;
    StatisticsRepo(AidManager am) {
        this.am = am;
        VB = new VBox();
        VB.setSpacing(10);
        VB.setPadding(new  Insets(20));
        top = new HBox(20);
        top.getChildren().addAll(Left(), Right(), Bottom());
        VB.getChildren().addAll(top);
    }
    public VBox Left() {
        VBox vb = new VBox(15);
        vb.getChildren().addAll(num_fam_city(), total_aid_distributed());
        return vb;
    }
    public VBox Right() {
        VBox vb = new VBox(15);
        vb.getChildren().addAll(most_served_city(), count_cat());
        return vb;
    }
    public VBox Bottom() {
        VBox box = Box();
        Label title = new Label("Beneficiaries Served Between Two Dates");
        title.setTextFill(Color.ORCHID);
        title.setFont(new Font("Arial Rounded MT Bold", 20));
        HBox hb = new HBox(10);
        DatePicker start_date = new DatePicker(), end_date = new DatePicker();
        hb.getChildren().addAll(start_date, end_date);
        Button btn = new Button("Generate");
        btn.setBackground(new Background(new BackgroundFill(Color.ORCHID, new CornerRadii(5), null)));
        btn.setPadding(new  Insets(8));
        btn.setOnAction(e -> {
            ObservableList<Beneficiary> Ben = am.BS_D(new GregorianCalendar(start_date.getValue().getYear(), start_date.getValue().getMonthValue()-1, start_date.getValue().getDayOfMonth()), new GregorianCalendar(end_date.getValue().getYear(), end_date.getValue().getMonthValue()-1, end_date.getValue().getDayOfMonth()));
            TableView<Beneficiary> table = new TableView<>();
            TableColumn<Beneficiary, String> name = new TableColumn<>("Name"), city = new TableColumn<>("City"), type = new TableColumn<>("Type");
            TableColumn<Beneficiary, Long> id = new TableColumn<>("ID");
            name.setCellValueFactory(new PropertyValueFactory<>("name"));
            city.setCellValueFactory(new PropertyValueFactory<>("city"));
            type.setCellValueFactory(new PropertyValueFactory<>("type"));
            id.setCellValueFactory(new PropertyValueFactory<>("id"));
            table.getColumns().addAll(id, name, city, type);
            table.setItems(Ben);
            box.getChildren().addAll(table);
        });
        box.getChildren().addAll(title, hb, btn);
        return box;
    }
    public VBox num_fam_city() {
        VBox box = Box();
        Label title = new Label("Number of Families Served in a City");
        title.setTextFill(Color.ORCHID);
        title.setFont(new Font("Arial Rounded MT Bold", 20));
        TextField tf = new TextField();
        tf.setPromptText("City");
        BorderPane bottom = new BorderPane();
        Button btn = new Button("Generate");
        btn.setBackground(new Background(new BackgroundFill(Color.ORCHID, new CornerRadii(5), null)));
        btn.setPadding(new  Insets(8));
        bottom.setRight(btn);
        btn.setOnAction(e -> {
            try {
                int out = am.NoF_City(tf.getText());
                StackPane sp = new StackPane();
                sp.setPadding(new Insets(10));
                sp.setBackground(new Background(new BackgroundFill(Color.ORCHID, new CornerRadii(5), null)));
                sp.getChildren().add(gridLabel("Number of Families Served in " + tf.getText() + " is " + out));
                box.getChildren().addAll(sp);
            } catch (CityNotServedException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage(), ButtonType.OK).show();
            }
        });
        box.getChildren().addAll(title, tf, bottom);
        return box;
    }
    public VBox total_aid_distributed() {
        VBox box = Box();
        StackPane sp = new StackPane();
        sp.setPadding(new Insets(10));
        sp.setBackground(new Background(new BackgroundFill(Color.ORCHID, new CornerRadii(5), null)));
        sp.getChildren().add(gridLabel("Total Aids Distribted: " + am.getD().size()));
        box.getChildren().addAll(sp);
        return box;
    }
    public VBox most_served_city() {
        VBox box = Box();
        StackPane sp = new StackPane();
        sp.setPadding(new Insets(10));
        sp.setBackground(new Background(new BackgroundFill(Color.ORCHID, new CornerRadii(5), null)));
        sp.getChildren().add(gridLabel("Most Served City: " + am.MSC()));
        box.getChildren().addAll(sp);
        return box;
    }
    public VBox count_cat() {
        VBox box = Box();
        Label title = new Label("Number of Items per Category");
        title.setTextFill(Color.ORCHID);
        title.setFont(new Font("Arial Rounded MT Bold", 20));
        GridPane gp = new GridPane();
        gp.setHgap(10);
        gp.setVgap(10);
        gp.add(gridLabel("Food Packages:"), 0, 0);
        gp.add(gridText(am.CI_Category().get(0).split("->")[1].trim()), 1, 0);
        gp.add(gridLabel("Medical Kist:"), 0, 1);
        gp.add(gridText(am.CI_Category().get(1).split("->")[1]), 1, 1);
        gp.add(gridLabel("Winter Bags:"), 0, 2);
        gp.add(gridText(am.CI_Category().get(2).split("->")[1]), 1, 2);
        gp.add(gridLabel("Emergency Kits:"), 0, 3);
        gp.add(gridText(am.CI_Category().get(3).split("->")[1]), 1, 3);
        box.getChildren().addAll(title, gp);
        return box;
    }
    public Text gridText(String t) {
        Text txt = new Text(t);
        txt.setFont(new Font("Arial", 13));
        return txt;
    }
    public Label gridLabel(String t) {
        Label l = new Label(t);
        l.setFont(new Font("Arial Rounded MT Bold", 13));
        return l;
    }
    public VBox Box() {
        VBox vb = new VBox(7);
        vb.setPadding(new Insets(15));
        vb.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(10), null)));
        vb.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.SOLID, new CornerRadii(10), null)));
        return vb;
    }

    public VBox getVB() {
        return VB;
    }
}
