
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainApp extends Application {

    private BorderPane root;
    private final double SIDEBAR_WIDTH = 160;

    @Override
    public void start(Stage stage) {
        root = new BorderPane();

        // Sidebar
        VBox sidebar = new VBox(8);
        sidebar.setPadding(new Insets(12));
        sidebar.setPrefWidth(SIDEBAR_WIDTH);
        Label title = new Label("VaxRecord");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Button dashBtn = new Button("Dashboard");
        Button patientsBtn = new Button("Patients");
        Button addPatientBtn = new Button("Add Patient");
        Button addCentreBtn = new Button("Add Centre");
        Button vaccineBtn = new Button("Vaccine");
        Button visitBtn = new Button("Visit");
        Button takesBtn = new Button("Vaccinations");
        Button displayAllBtn = new Button("Display All Tables");

        dashBtn.setMaxWidth(Double.MAX_VALUE);
        patientsBtn.setMaxWidth(Double.MAX_VALUE);
        addPatientBtn.setMaxWidth(Double.MAX_VALUE);
        addCentreBtn.setMaxWidth(Double.MAX_VALUE);
        vaccineBtn.setMaxWidth(Double.MAX_VALUE);
        visitBtn.setMaxWidth(Double.MAX_VALUE);
        takesBtn.setMaxWidth(Double.MAX_VALUE);
        displayAllBtn.setMaxWidth(Double.MAX_VALUE);

        sidebar.getChildren().addAll(title, dashBtn, patientsBtn, addPatientBtn, addCentreBtn, vaccineBtn, visitBtn, takesBtn, displayAllBtn);

        root.setLeft(sidebar);
  

        // default center
        root.setCenter(DashboardView.createView());

        // actions
        dashBtn.setOnAction(e -> root.setCenter(DashboardView.createView()));
        patientsBtn.setOnAction(e -> root.setCenter(DisplayTablesView.createPatientsView()));
        addPatientBtn.setOnAction(e -> root.setCenter(AddPatientView.createView(() -> root.setCenter(DisplayTablesView.createPatientsView()))));
        addCentreBtn.setOnAction(e -> root.setCenter(AddHealthCentreView.createView(() -> root.setCenter(DisplayTablesView.createCentresView()))));
        vaccineBtn.setOnAction(e -> root.setCenter(DisplayTablesView.createVaccinesView()));
        visitBtn.setOnAction(e -> root.setCenter(AddVisitView.createView(() -> root.setCenter(DisplayTablesView.createVisitsView()))));
        takesBtn.setOnAction(e -> root.setCenter(AddTakesView.createView(() -> root.setCenter(DisplayTablesView.createTakesView()))));
        displayAllBtn.setOnAction(e -> root.setCenter(DisplayTablesView.createAllTabs()));

        Scene scene = new Scene(root, 600, 400);
        stage.setScene(scene);
        stage.setTitle("VaxRecord");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
