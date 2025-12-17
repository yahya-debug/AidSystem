package Yahya_1242481;

import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

public class AidItemScreen {
    private SplitPane SP;
    private TableView aidsTable;
    private TableColumn<AidItem, Long> code;
    private TableColumn<AidItem, String> des, cat; // description, category
    private AidManager am;

    public AidItemScreen(AidManager am) {
        this.am = am;
        SP = new SplitPane();
        SP.setDividerPositions(0.6);
        SP.setBackground(new Background(new BackgroundFill(Color.rgb(244, 244, 235), null, null)));
        SP.getItems().addAll(Left(am.getAI()), Right());
    }
    public VBox Left(ObservableList<AidItem> list) {
        VBox vb = new VBox(15);
        vb.setPadding(new Insets(10));
        Label title = new Label("Aid Items");
        title.setTextFill(Color.ORCHID);
        title.setFont(new Font("Arial Rounded MT Bold", 23));
        title.setTextAlignment(TextAlignment.CENTER);
        aidsTable = new TableView<AidItem>();
        code = new TableColumn<>("Code");
        code.setCellValueFactory(new PropertyValueFactory<>("code"));
        des = new TableColumn<>("Description");
        des.setCellValueFactory(new PropertyValueFactory<>("description"));
        cat = new TableColumn<>("Category");
        cat.setCellValueFactory(new PropertyValueFactory<>("category"));
        aidsTable.getColumns().addAll(code, des, cat);
        aidsTable.setItems(list);
        aidsTable.setFocusTraversable(false);
        aidsTable.setOnMouseClicked(e -> {
            aidsTable.setFocusTraversable(false);
        });
        vb.getChildren().addAll(title, aidsTable);
        return vb;
    }
    public VBox Right() {
        VBox vb = new VBox(15);
        vb.setPadding(new Insets(10));
        vb.getChildren().addAll(Add(), Search());
        return vb;
    }
    public VBox Add() {
        VBox box = Box();
        Label title = new Label("Add Aid Item");
        title.setTextFill(Color.ORCHID);
        title.setFont(new Font("Arial Rounded MT Bold", 20));
        GridPane gp = new GridPane();
        gp.setPadding(new Insets(10));
        gp.setVgap(10);
        gp.setHgap(7);
        gp.add(gridLabel("Code:"), 0, 0);
        TextField code = gridTextField("Aid Item Code");
        gp.add(code, 1, 0);
        gp.add(gridLabel("Description:"), 0, 1);
//        TextField description = gridTextField("Aid Item Description");
        TextArea description = new TextArea();
        description.setWrapText(true);
        description.setPrefSize(300, 150);
        description.setMaxWidth(250);
        gp.add(description, 1, 1);
        gp.add(gridLabel("Category:"), 0, 2);
        RadioButton f = new RadioButton("Food Package"), w = new RadioButton("Winter Bag"), em = new RadioButton("Emergency Kit"), m = new RadioButton("Medical Kit");
        HBox hb = new HBox(10);
        hb.getChildren().addAll(f, w, em, m);
        ToggleGroup tg = new ToggleGroup();
        f.setToggleGroup(tg);
        w.setToggleGroup(tg);
        em.setToggleGroup(tg);
        m.setToggleGroup(tg);
        gp.add(hb, 1, 2);
        BorderPane bottom = new BorderPane();
        bottom.setPadding(new Insets(10));
        HBox hb1 = new HBox(10);
        Button add = new Button("Add"), cancel = new Button("Cancel");
        add.setPadding(new Insets(8, 15, 8, 15));
        cancel.setPadding(new Insets(8, 15, 8, 15));
        add.setBackground(new Background(new BackgroundFill(Color.ORCHID, new CornerRadii(5), null)));
        cancel.setBackground(new Background(new BackgroundFill(Color.DARKGRAY, new CornerRadii(5), null)));
        hb1.getChildren().addAll(cancel, add);
        bottom.setRight(hb1);
        box.getChildren().addAll(title, gp, bottom);
        add.setOnAction(e ->{
            try {
                if (f.isSelected())
                    am.addItem(new FoodPackage(Long.parseLong(code.getText()), description.getText()));
                else if (w.isSelected())
                    am.addItem(new WinterBag(Long.parseLong(code.getText()), description.getText()));
                else if (em.isSelected())
                    am.addItem(new EmergencyKit(Long.parseLong(code.getText()), description.getText()));
                else if (m.isSelected())
                    am.addItem(new MedicalKit(Long.parseLong(code.getText()), description.getText()));
            } catch (DuplicateRegistrationException ex) {
                new Alert(Alert.AlertType.ERROR, "Duplicate Registration ID", ButtonType.OK).showAndWait();
                return;
            }
        });
        return box;
    }
    public VBox Search() {
        VBox box = Box();
        Label title = new Label("Search For an Aid Item By Code");
        title.setTextFill(Color.ORCHID);
        title.setFont(new Font("Arial Rounded MT Bold", 20));
        TextField tf = new TextField();
        tf.setPromptText("Code");
        BorderPane bottom = new BorderPane();
        Button btn = new Button("Search");
        btn.setBackground(new Background(new BackgroundFill(Color.ORCHID, new CornerRadii(5), null)));
        btn.setPadding(new Insets(8));
        bottom.setRight(btn);
        VBox vb = new VBox(15, tf, bottom);
        box.getChildren().addAll(title, vb);
        StackPane babybox = new StackPane();
        btn.setOnAction(e -> {
            if (tf.getText().trim().isEmpty())
                new Alert(Alert.AlertType.ERROR, "Empty Field", ButtonType.OK).show();
            try {
                AidItem ai = am.findAidItem(Long.parseLong(tf.getText()));
                babybox.getChildren().clear();
                if (ai == null) {
                    StackPane sp = new StackPane();
                    sp.setPadding(new Insets(10));
                    sp.setBackground(new Background(new BackgroundFill(Color.ORCHID, new CornerRadii(5), null)));
                    sp.getChildren().add(gridLabel("Aid Item Not Found"));
                    babybox.getChildren().add(sp);
                    box.getChildren().addAll(babybox);
                    return;
                }
                GridPane gp = new GridPane();
                gp.setPadding(new Insets(10));
                gp.setBackground(new Background(new BackgroundFill(Color.ORCHID, new CornerRadii(5), null)));
                gp.setVgap(7);
                gp.setHgap(7);
                gp.add(gridLabel("Item Code:"), 0, 0);
                gp.add(gridText(String.valueOf(ai.getCode())), 1, 0);
                gp.add(gridLabel("Description:"), 0, 1);
                gp.add(gridText(String.valueOf(ai.getDescription())), 1, 1);
                gp.add(gridLabel("Category:"), 0, 2);
                gp.add(gridText(ai.getCategory()), 1, 2);
                babybox.getChildren().addAll(gp);
                box.getChildren().add(babybox);
            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR, "Invalid Code", ButtonType.OK).show();
                return;
            }
        });
        return box;
    }
    public Label gridLabel(String t) {
        Label l = new Label(t);
        l.setFont(new Font("Arial Rounded MT Bold", 13));
        return l;
    }
    public Text gridText(String t) {
        Text txt = new Text(t);
        txt.setFont(new Font("Arial", 13));
        return txt;
    }
    public TextField gridTextField(String t) {
        TextField txt = new TextField();
        txt.setPromptText(t);
        txt.setFont(new Font("Arial", 13));
        return txt;
    }
    public VBox Box() {
        VBox vb = new VBox(7);
        vb.setPadding(new Insets(15));
        vb.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(10), null)));
        vb.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.SOLID, new CornerRadii(10), null)));
        return vb;
    }
    public SplitPane getSP() {
        return SP;
    }
}
