package Yahya_1242481;

import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

import java.io.IOException;

public class FileOper {
    private StackPane SP;
    private AidManager am;
    public FileOper(AidManager am) {
        this.am = am;
        VBox vb  = new VBox(10);
        SP = new StackPane();
        vb.getChildren().addAll(Button("Save To Text", "ST"), Button("Load From Text", "LT"), Button("Save To Binary", "SB"), Button("Load From Binary", "LB"));
        SP.getChildren().add(vb);
    }
    public StackPane Button(String s, String method) {
        StackPane sp = new StackPane();
        Button b = new Button(s);
        b.setBackground(new Background(new BackgroundFill(Color.ORCHID, new CornerRadii(10), null)));
        b.setPadding(new Insets(20));
        b.setFont(new Font("Arial Rounded MT Bold", 26));
        sp.getChildren().add(b);
        b.setOnAction(e -> {

            try {
                switch (method) {
                    case "ST":
                        am.SaveTXT();
                        new Alert(Alert.AlertType.CONFIRMATION, "File Saved", ButtonType.YES, ButtonType.NO).showAndWait();
                        break;
                    case "LT":
                        am.LoadTXT();
                        new Alert(Alert.AlertType.CONFIRMATION, "File Loaded", ButtonType.YES, ButtonType.NO).showAndWait();
                        break;
                    case "SB":
                        am.SaveB();
                        new Alert(Alert.AlertType.CONFIRMATION, "File Saved", ButtonType.YES, ButtonType.NO).showAndWait();
                        break;
                    case "LB":
                        am.LoadB();
                        new Alert(Alert.AlertType.CONFIRMATION, "File Loaded", ButtonType.YES, ButtonType.NO).showAndWait();
                        break;
                }
            } catch (IOException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage(), ButtonType.OK).show();
            } catch (DuplicateRegistrationException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage(), ButtonType.OK).show();
            } catch (CityNotServedException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage(), ButtonType.OK).show();
            } catch (ClassNotFoundException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage(), ButtonType.OK).show();
            } catch (ItemNotFoundException ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage(), ButtonType.OK).show();
            }
        });
        return sp;
    }
    public StackPane getSP() {
        return SP;
    }
}
