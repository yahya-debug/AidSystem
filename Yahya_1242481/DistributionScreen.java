package Yahya_1242481;

import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;

import java.time.LocalDate;
import java.util.GregorianCalendar;

public class DistributionScreen {
    private SplitPane SP;
    private TableView distributionTable;
    private TableColumn<DistributionEvent, Long> code;
    private TableColumn<DistributionEvent, String> description, category;
    private TableColumn<DistributionEvent, Long> id;
    private TableColumn<DistributionEvent, String> name, type, city;
    private TableColumn<DistributionEvent, GregorianCalendar> date;
    private AidManager am;
    public DistributionScreen(AidManager am) {
        this.am = am;
        SP = new SplitPane();
        SP.setDividerPositions(0.6);
        SP.setBackground(new Background(new BackgroundFill(Color.rgb(244, 244, 235), null, null)));
        SP.getItems().addAll(Left(am.getD()), Right());
    }
    public VBox Left(ObservableList<DistributionEvent> list) {
        VBox vb = new VBox(15);
        vb.setPadding(new Insets(10));
        Label title = new Label("Aid Distributions");
        title.setTextFill(Color.ORCHID);
        title.setFont(new Font("Arial Rounded MT Bold", 23));
        title.setTextAlignment(TextAlignment.CENTER);
        distributionTable = new TableView<>();
        id =  new TableColumn<>("Beneficiary ID");
        id.setCellValueFactory(new PropertyValueFactory<>("id"));
        name =  new TableColumn<>("Beneficiary Name");
        name.setCellValueFactory(new PropertyValueFactory<>("name"));
        category =  new TableColumn<>("Item Category");
        category.setCellValueFactory(new PropertyValueFactory<>("category"));
        city = new TableColumn<>("City");
        city.setCellValueFactory(new PropertyValueFactory<>("city"));
        date = new TableColumn<>("Date");
        date.setCellValueFactory(new PropertyValueFactory<>("date"));
        type = new TableColumn<>("Beneficiary Type");
        type.setCellValueFactory(new PropertyValueFactory<>("type"));
        code = new TableColumn<>("Item Code");
        code.setCellValueFactory(new PropertyValueFactory<>("code"));
        description = new TableColumn<>("Aid Description");
        description.setCellValueFactory(new PropertyValueFactory<>("description"));
        distributionTable.getColumns().addAll(id, name, code, category, city, date, type, description);
        distributionTable.setItems(list);
        vb.getChildren().addAll(title, distributionTable);
        return vb;
    }
    public VBox Right() {
        VBox vb = new VBox(15);
        vb.setPadding(new Insets(10));
        VBox box = Box();
        Label title = new Label("Add Distribution");
        title.setTextFill(Color.ORCHID);
        title.setFont(new Font("Arial Rounded MT Bold", 20));
        GridPane gp = new GridPane();
        gp.setVgap(10);
        gp.setHgap(7);
        gp.setPadding(new Insets(10));
        gp.add(gridLabel("Beneficiary"), 0, 0);
        ComboBox<Beneficiary> cb = new ComboBox<>(am.getB());
        gp.add(cb, 1, 0);
        gp.add(gridLabel("Aid Item"), 0, 1);
        ComboBox<AidItem> cb1 = new ComboBox<>(am.getAI());
        gp.add(cb1, 1, 1);
        gp.add(gridLabel("Date"), 0, 2);
        DatePicker dp = new DatePicker();
        gp.add(dp, 1, 2);
        BorderPane bottom = new BorderPane();
        Button add = new Button("Add");
        add.setPadding(new Insets(8, 15, 8, 15));
        add.setBackground(new Background(new BackgroundFill(Color.ORCHID, new CornerRadii(5), null)));
        bottom.setRight(add);
        box.getChildren().addAll(title, gp, bottom);
        vb.getChildren().addAll(box);
        add.setOnAction(e -> {
            Beneficiary b = cb.getSelectionModel().getSelectedItem();
            AidItem ai = cb1.getSelectionModel().getSelectedItem();
            LocalDate d = dp.getValue();
            if (b == null || ai == null || d == null)
                new Alert(Alert.AlertType.ERROR, "Must select in each field").show();
            GregorianCalendar gc = new GregorianCalendar(d.getYear(), d.getMonthValue()-1,  d.getDayOfMonth());
            try {
                am.addDistributionEvent(ai.getCode(), b.getId(), gc);
            } catch (ItemNotFoundException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage(), ButtonType.OK).show();
            }
        });
        return vb;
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
    public SplitPane getSP() {
        return SP;
    }
}
