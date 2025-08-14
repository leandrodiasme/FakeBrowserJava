import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebHistory;
import javafx.stage.Stage;
import javafx.scene.layout.Priority;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;


public class FakeBrowser extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        TextField urlField = new TextField();
        urlField.setMaxWidth(Double.MAX_VALUE);
        Button backButton = new Button("<");
        WebView browser = new WebView();
        WebEngine engine = browser.getEngine();

        backButton.setOnAction(event -> {
            WebHistory history = engine.getHistory();
            if(history.getCurrentIndex() > 0){
                history.go(-1);
            }
        });


        // Load web page when user press enter

        urlField.setOnAction(e -> engine.load(formatUrl(urlField.getText())));

        HBox controls = new HBox(backButton, urlField);
        controls.setSpacing(5);
        HBox.setHgrow(urlField, Priority.ALWAYS);

        VBox vbox = new VBox(controls, browser);

        Scene scene = new Scene(vbox, 800, 600);
        stage.setScene(scene);
        stage.show();


    }

    public String formatUrl(String url){
        if(!url.startsWith("https://")){
            url = "https://" + url;
        }
        return url;
    }

    public static void main(String[] args) {
        launch(args);
    }

}
