package Yahya_1242481;


import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.paint.Color;


public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        try {
            AidManager am = new AidManager();
            BorderPane root = new BorderPane();
            Top t = new Top();
            root.setTop(t.getTop());
            root.setBottom(Bottom());
            Scene scene = new Scene(root,400,400);
            root.setBackground(new Background(new BackgroundFill(Color.rgb(244, 244, 235),null,null)));
            root.setCenter(new Dashboard(am).getDash());
            t.getMB().getDash().setOnAction(e -> {
                root.setCenter(new Dashboard(am).getDash());
            });
            t.getMB().getB().setOnAction(e -> {
                root.setCenter(new StackPane(new BeneficiaryScreen(am).getSP()));
            });
            t.getMB().getAI().setOnAction(e -> {
                root.setCenter(new StackPane(new AidItemScreen(am).getSP()));
            });
            t.getMB().getD().setOnAction(e -> {
                root.setCenter(new DistributionScreen(am).getSP());
            });
            t.getMB().getSr().setOnAction(e -> {
                root.setCenter(new StatisticsRepo(am).getVB());
            });
            t.getMB().getFo().setOnAction(e -> {
                root.setCenter(new FileOper(am).getSP());
            });
//            scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
            primaryStage.setScene(scene);
            primaryStage.setTitle("Aid Manager System");
            primaryStage.setMaximized(true);
            primaryStage.show();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public GridPane Bottom() {
        GridPane gp = new GridPane();
        gp.setVgap(10);
        gp.setPadding(new Insets(10));
        Text tit = new Text("Contact Us");
        tit.setFill(Color.WHITE);
        tit.setFont(new Font("Arial Rounded MT Bold", 17));
        gp.add(tit, 0, 0, 4, 1);
        Text t1 = new Text("0597417232");
        t1.setFill(Color.WHITE);
        gp.add(t1, 1, 1, 5, 1);
//        gp.setMinHeight(150);
        Text t2 = new Text("yahyaoqab5@gmail.com");
        t2.setFill(Color.WHITE);
        gp.add(t2, 5, 1, 4, 1);
        gp.setBackground(new Background(new BackgroundFill(Color.ORCHID, null, null)));
        return gp;
    }
}

