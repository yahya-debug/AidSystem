package Yahya_1242481;

import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;


public class BeneficiaryScreen {
    private SplitPane SP;
    private TableView beneficiaryTable;
    private TableColumn<Beneficiary, Long> ID;
    private TableColumn<Beneficiary, String> name, city, type;
    private Label specifiedL = gridLabel("Number Of Family Members: ");
    private TextField specifiedT = gridTextField("Number of Family Members");
    private AidManager am;
    public BeneficiaryScreen(AidManager am) {
        this.am = am;
        SP = new SplitPane();
//        am.addBeneficiary(new Family(1, "yahyya", "Gaza", 3));
        SP.getItems().addAll(Left(am.getB()), Right());
        SP.setDividerPositions(0.66);
        SP.setBackground(new Background(new BackgroundFill(Color.rgb(244, 244, 235),null,null)));
    }
    public VBox Left(ObservableList<Beneficiary> list) {
        VBox vb  = new VBox(15);
        vb.setPadding(new Insets(10));
        Label title = new Label("Beneficiaries");
        title.setTextFill(Color.ORCHID);
        title.setFont(new Font("Arial Rounded MT Bold", 23));
        title.setTextAlignment(TextAlignment.CENTER);
        beneficiaryTable = new TableView<>();
        ID = new TableColumn<>("ID");
        ID.setCellValueFactory(new PropertyValueFactory<>("id"));
        name = new TableColumn<>("Name");
        name.setCellValueFactory(new PropertyValueFactory<>("name"));
        city = new TableColumn<>("City");
        city.setCellValueFactory(new PropertyValueFactory<>("city"));
        type = new TableColumn<>("Type");
        type.setCellValueFactory(new PropertyValueFactory<>("type"));
        beneficiaryTable.getColumns().addAll(ID, name, city, type);
        beneficiaryTable.setItems(list);
        beneficiaryTable.setFocusTraversable(false);
        beneficiaryTable.setOnMouseClicked(new EV());
        vb.getChildren().addAll(title, beneficiaryTable);
        return vb;
    }

    public VBox Right() {
        VBox vb = new VBox(15);
        vb.setPadding(new Insets(10));
        vb.getChildren().addAll(Register(), seacrh());
        return vb;
    }
    public VBox Register() {
        VBox box = Box();
        Label title = new Label("Register a New Beneficiary");
        title.setTextFill(Color.ORCHID);
        title.setFont(new Font("Arial Rounded MT Bold", 20));
        GridPane gp = new GridPane();
        gp.setPadding(new Insets(10));
        gp.setVgap(10);
        gp.setHgap(7);
        gp.add(gridLabel("ID:"), 0, 0);
        TextField id = gridTextField("Beneficiary ID");
        gp.add(id, 1, 0);
        gp.add(gridLabel("Name:"), 0, 1);
        TextField name = gridTextField("Beneficiary name");
        gp.add(name, 1, 1);
        gp.add(gridLabel("City:"), 0, 2);
        TextField city = gridTextField("Beneficiary city");
        gp.add(city, 1, 2);
        RadioButton f = new RadioButton("Family"), i = new RadioButton("Individual");
        HBox hb = new HBox(10);
        hb.getChildren().addAll(f, i);
        ToggleGroup tg = new ToggleGroup();
        f.setToggleGroup(tg);
        i.setToggleGroup(tg);
        gp.add(gridLabel("Type:"), 0, 3);
        gp.add(hb, 1, 3);
        f.setOnAction(e->{
            clearRow(gp, 4);
            if (f.isSelected()) {
                specifiedL = gridLabel("Number Of Family Members: ");
                specifiedT = gridTextField("Number of Family Members");
                gp.add(specifiedL, 0, 4);
                gp.add(specifiedT, 1, 4);
            } else if (i.isSelected()) {
                specifiedL = gridLabel("Individual Status: ");
                specifiedT = gridTextField("Individual Status");
                gp.add(specifiedL, 0, 4);
                gp.add(specifiedT, 1, 4);
            }
        });
        i.setOnAction(e->{
            clearRow(gp, 4);
            if (f.isSelected()) {
                gp.add(specifiedL, 0, 4);
                gp.add(specifiedT, 1, 4);
            } else if (i.isSelected()) {
                specifiedL = gridLabel("Individual Status: ");
                specifiedT = gridTextField("Individual Status");
                gp.add(specifiedL, 0, 4);
                gp.add(specifiedT, 1, 4);
            }
        });
        BorderPane bottom = new BorderPane();
        bottom.setPadding(new Insets(10));
        HBox hb1 = new HBox(10);
        Button add =  new Button("Add"), clear = new Button("Clear");
        add.setPadding(new  Insets(8, 15, 8, 15));
        clear.setPadding(new  Insets(8, 15, 8, 15));
        add.setBackground(new Background(new BackgroundFill(Color.ORCHID, new CornerRadii(5), null)));
        clear.setBackground(new Background(new BackgroundFill(Color.DARKGRAY, new CornerRadii(5), null)));
        hb1.getChildren().addAll(clear, add);
        bottom.setRight(hb1);
        add.setOnAction(e->{
            try {
                if (f.isSelected()) {
                    if (id.getText().trim().isEmpty() || name.getText().trim().isEmpty() || city.getText().trim().isEmpty() || specifiedT.getText().trim().isEmpty()) {
                        new Alert(Alert.AlertType.ERROR, "Please fill all the fields", ButtonType.OK).show();
                        return;
                    }
                    am.addBeneficiary(new Family(Long.parseLong(id.getText()), name.getText(), city.getText(), Integer.parseInt(specifiedT.getText())));
                } else if (i.isSelected()) {
                    am.addBeneficiary(new Individual(Long.parseLong(id.getText()), name.getText(), city.getText(), specifiedT.getText()));
                }
            } catch (DuplicateRegistrationException ex) {
                new Alert(Alert.AlertType.ERROR, "Duplicate Registration ID", ButtonType.OK).showAndWait();
                return;
            } catch (CityNotServedException ex) {
                new Alert(Alert.AlertType.ERROR, "City Not Served", ButtonType.OK).showAndWait();
                return;
            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR, "Number Format Error", ButtonType.OK).show();
                return;
            }
        });
        clear.setOnAction(e->{
            id.clear();
            name.clear();
            city.clear();
            specifiedT.clear();
            f.setSelected(false);
            i.setSelected(false);
            clearRow(gp, 4);
        });
        box.getChildren().addAll(title, gp, bottom);
        return box;
    }
    public VBox seacrh() {
        VBox box = Box();
        Label title = new Label("Search For Beneficiary By ID");
        title.setTextFill(Color.ORCHID);
        title.setFont(new Font("Arial Rounded MT Bold", 20));
        TextField tf = new TextField();
        tf.setPromptText("Search By ID");
        Button btn = new Button("Search");
        btn.setBackground(new Background(new BackgroundFill(Color.ORCHID, new  CornerRadii(5), null)));
        btn.setPadding(new  Insets(8));
//        btn.setFont(new Font("Arial Rounded MT Bold", 15));
        BorderPane center = new BorderPane();
        center.setRight(btn);
        VBox vb = new VBox(15, tf, center);
        box.getChildren().addAll(title, vb);
        StackPane babybox = new StackPane();
        btn.setOnAction(e -> {
            if (tf.getText().trim().isEmpty()) {
                new  Alert(Alert.AlertType.ERROR, "Empty Field", ButtonType.OK).show();
            }
            try {
                Beneficiary B = am.findBeneficiary(Long.parseLong(tf.getText()));
                babybox.getChildren().clear();
                if (B == null) {
                    StackPane sp = new StackPane();
                    sp.setPadding(new  Insets(10));
                    sp.setBackground(new Background(new BackgroundFill(Color.ORCHID, new  CornerRadii(5), null)));
                    sp.getChildren().add(gridLabel("Beneficiary not Found"));
                    babybox.getChildren().add(sp);
                    box.getChildren().add(babybox);
                    return;
                }
                GridPane gp = new GridPane();
                gp.setPadding(new Insets(10));
                gp.setBackground(new Background(new BackgroundFill(Color.ORCHID, new  CornerRadii(5), null)));
                gp.setVgap(7);
                gp.setHgap(7);
                gp.add(gridLabel("Beneficiary ID: "), 0, 0);
                gp.add(gridText(String.valueOf(B.getId())), 1, 0);
                gp.add(gridLabel("Beneficiary Name: "), 0, 1);
                gp.add(gridText(B.getName()), 1, 1);
                gp.add(gridLabel("Beneficiary City: "), 0, 2);
                gp.add(gridText((B.getCity())), 1, 2);
                gp.add(gridLabel("Beneficiary Type: "), 0, 3);
                gp.add(gridText(B.getType()), 1, 3);
                if (B instanceof Family) {
                    gp.add(gridLabel("Number Of Family Members: "), 0, 4);
                    gp.add(gridText(String.valueOf(((Family)B).getMembersCount())), 1, 4);
                } else {
                    gp.add(gridLabel("Individual Status: "), 0, 4);
                    gp.add(gridText(((Individual)B).getStatus()), 1, 4);
                }
                babybox.getChildren().addAll(gp);
                box.getChildren().add(babybox);
            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR, "Invalid ID", ButtonType.OK).show();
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
        txt.setFont(new Font("Arial", 13));
        txt.setPromptText(t);
        return txt;
    }
    public VBox Box() {
        VBox vb = new VBox(7);
        vb.setBackground(new Background(new BackgroundFill(Color.WHITE, new CornerRadii(10), null)));
        vb.setBorder(new Border(new BorderStroke(Color.WHITE, BorderStrokeStyle.SOLID, new CornerRadii(10), new BorderWidths(1))));
        vb.setPadding(new Insets(15));
        return vb;
    }

    public SplitPane getSP() {
        return SP;
    }
    public void clearRow(GridPane gp, int r /*row*/) {
        gp.getChildren().removeIf(node -> {
            Integer row = GridPane.getRowIndex(node);
            return row == r && row != null;
        });
    }
    class EV implements EventHandler<MouseEvent> {
        @Override
        public void handle(MouseEvent event) {
            beneficiaryTable.setFocusTraversable(false);
        }
    }
}
