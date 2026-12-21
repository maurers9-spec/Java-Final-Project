
package adventure;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class AdventureGame extends Application
    implements EventHandler<ActionEvent> {

    private Game game = new Game();

    private Label[][] cells =
        new Label[Game.SIZE][Game.SIZE];

    private Label location = new Label();
    private Label stats = new Label();
    private Label status = new Label();
    private Label message = new Label();

    private Button north = new Button("North");
    private Button south = new Button("South");
    private Button east = new Button("East");
    private Button west = new Button("West");
    private Button fightButton = new Button("Fight");
    private Button runButton = new Button("Run Away");
    private Button searchButton = new Button("Search for Gold");
    private Button sleepButton = new Button("Sleep");

    @Override
    public void start(Stage stage) {

        Label title = new Label("Dungeon Adventure");

        title.setStyle(
            "-fx-font-size: 24px; -fx-font-weight: bold;"
        );

        GridPane map = new GridPane();

        map.setHgap(3);
        map.setVgap(3);

        for (int r = 0; r < Game.SIZE; r++) {
            for (int c = 0; c < Game.SIZE; c++) {

                Label cell = new Label();

                cell.setMinSize(30, 30);
                cell.setAlignment(Pos.CENTER);

                cells[r][c] = cell;

                map.add(cell, c, r);
            }
        }

        GridPane directions = new GridPane();

        directions.setHgap(5);
        directions.setVgap(5);
        directions.setAlignment(Pos.CENTER);

        directions.add(north, 1, 0);
        directions.add(west, 0, 1);
        directions.add(east, 2, 1);
        directions.add(south, 1, 2);

        north.setOnAction(this);
        south.setOnAction(this);
        east.setOnAction(this);
        west.setOnAction(this);

        fightButton.setOnAction(this);
        runButton.setOnAction(this);
        searchButton.setOnAction(this);
        sleepButton.setOnAction(this);

        status.setWrapText(true);
        status.setMaxWidth(250);

        VBox controls = new VBox(
            15,
            new Label("Navigation"),
            directions,
            location,
            status,
            fightButton,
            runButton,
            searchButton,
            sleepButton
        );

        controls.setAlignment(Pos.TOP_CENTER);
        controls.setPrefWidth(260);

        HBox content = new HBox(20, map, controls);

        Label legend = new Label(
            "P = Player    X = Blocked    . = Open"
        );

        message.setText("Welcome to the dungeon!");
        message.setWrapText(true);

        VBox root = new VBox(
            15,
            title,
            stats,
            content,
            legend,
            message
        );

        root.setPadding(new Insets(20));

        refresh();

        Scene scene = new Scene(root, 680, 680);

        stage.setTitle("Dungeon Adventure");
        stage.setScene(scene);
        stage.show();
    }

        @Override
public void handle(ActionEvent event) {

    if (event.getSource() == north) {

        move(-1, 0);
    }
    else if (event.getSource() == south) {

        move(1, 0);
    }
    else if (event.getSource() == east) {

        move(0, 1);
    }
    else if (event.getSource() == west) {

        move(0, -1);
    }
    else if (event.getSource() == fightButton) {

        message.setText(game.fight());

        refresh();
    }
    else if (event.getSource() == runButton) {

        message.setText(game.runAway());

        refresh();
    }
    else if (event.getSource() == searchButton) {

        message.setText(game.searchRoom());

        refresh();
    }
    else if (event.getSource() == sleepButton) {

        message.setText(game.sleep());

        refresh();
    }
}
        
    private void move(int dr, int dc) {

        message.setText(game.move(dr, dc));

        refresh();
    }

    private void refresh() {

        for (int r = 0; r < Game.SIZE; r++) {
            for (int c = 0; c < Game.SIZE; c++) {

                Label cell = cells[r][c];

                if (r == game.getRow()
                    && c == game.getColumn()) {

                    cell.setText("P");

                    cell.setStyle(
                        "-fx-background-color: blue;"
                        + "-fx-text-fill: white;"
                    );
                }
                else if (game.getRoom(r, c).isBlocked()) {

                    cell.setText("X");

                    cell.setStyle(
                        "-fx-background-color: gray;"
                        + "-fx-text-fill: white;"
                    );
                }
                else {

                    cell.setText(".");

                    cell.setStyle(
                        "-fx-background-color: lightgray;"
                    );
                }
            }
        }

        Player player = game.getPlayer();

        stats.setText(
            "HP: " + player.getHitPoints() + "/20"
            + "    Strength: " + player.getStrength()
            + "    Dexterity: " + player.getDexterity()
            + "    Intelligence: " + player.getIntelligence()
            + "    Gold: " + player.getTotalGold()
        );

        location.setText(
            "Location: " + game.getLocation()
        );

        status.setText(game.describeRoom());

        north.setDisable(!game.canMove(-1, 0));
        south.setDisable(!game.canMove(1, 0));
        east.setDisable(!game.canMove(0, 1));
        west.setDisable(!game.canMove(0, -1));
        fightButton.setDisable(
    game.isGameOver() || !game.hasMonster()
);

runButton.setDisable(
    game.isGameOver() || !game.hasMonster()
);
        
searchButton.setDisable(
    game.isGameOver() || game.hasMonster()
);

sleepButton.setDisable(
    game.isGameOver() || game.hasMonster()
);
    }

    public static void main(String[] args) {
        launch(args);
    }
}
