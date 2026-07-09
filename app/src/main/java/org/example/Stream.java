package org.example;

import javafx.animation.PauseTransition;
import javafx.application.Application;
import javafx.embed.swing.SwingNode;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

import uk.co.caprica.vlcj.player.component.EmbeddedMediaPlayerComponent;

import javax.swing.SwingUtilities;
import java.io.File;

import org.example.Constants.StreamConstants;

public class Stream extends Application {

    @Override
    public void start(Stage stage) {

        // === VIDEO PATH ===
        // Replace this with your own video path.
        String videoPath = StreamConstants.videoPath;

        File file = new File(videoPath);

        // === VLCJ VIDEO PLAYER ===
        EmbeddedMediaPlayerComponent mediaPlayerComponent = new EmbeddedMediaPlayerComponent();

        SwingNode swingNode = new SwingNode();

        SwingUtilities.invokeLater(() -> {
            swingNode.setContent(mediaPlayerComponent);
        });

        swingNode.setLayoutX(0);
        swingNode.setLayoutY(0);
        swingNode.resize(1280, 720);
        // swingNode.setMinSize(1280, 720);
        // swingNode.setMaxSize(1280, 720);

        // === ROOT ===
        Pane root = new Pane();
        root.setStyle("-fx-background-color: black;");

        // === VIDEO ===
        swingNode.setLayoutX(0);
        swingNode.setLayoutY(0);

        // === OVERLAY TEXT ===
        Text apiStatus = new Text("API CONNECTED");
        apiStatus.setFill(Color.WHITE);
        apiStatus.setFont(Font.font("SF Mono", 32));
        apiStatus.setX(30);
        apiStatus.setY(680);

        Text qStatus = new Text("MATCH READY");
        qStatus.setFill(Color.WHITE);
        qStatus.setFont(Font.font("SF Mono", 32));
        qStatus.setX(850);
        qStatus.setY(60);

        Text qSubStatus = new Text("Qualification 42");
        qSubStatus.setFill(Color.LIGHTGRAY);
        qSubStatus.setFont(Font.font("SF Mono", 24));
        qSubStatus.setX(850);
        qSubStatus.setY(100);

        Rectangle qLine = new Rectangle(8, 100);
        qLine.setFill(Color.LIMEGREEN);
        qLine.setX(1240);
        qLine.setY(40);

        Text alliance = new Text("254 1114 1678 971 3476 4414");
        alliance.setFill(Color.WHITE);
        alliance.setFont(Font.font("SF Mono", 28));
        alliance.setX(520);
        alliance.setY(680);

        // === CACHE STATIC OVERLAYS ===
        Group overlayGroup = new Group(
                apiStatus,
                qStatus,
                qSubStatus,
                qLine,
                alliance
        );

        overlayGroup.setCache(true);

        root.getChildren().addAll(swingNode, overlayGroup);

        Scene scene = new Scene(root, 1280, 720, Color.BLACK);

        stage.setTitle("CTH Stream Renderer");
        stage.setScene(scene);
        stage.setFullScreen(true);
        stage.show();

        // === START PLAYBACK ===
        mediaPlayerComponent.mediaPlayer().media().play(file.getAbsolutePath());

        // === EXAMPLE DYNAMIC UPDATE ===
        PauseTransition delay = new PauseTransition(Duration.seconds(5));
        delay.setOnFinished(event -> {
            qStatus.setText("MATCH ACTIVE");
            qSubStatus.setText("Teleop Started");
            qLine.setFill(Color.ORANGE);
            apiStatus.setText("API LATENCY: 28ms");
        });
        delay.play();

        // === CLEAN SHUTDOWN ===
        stage.setOnCloseRequest(event -> {
            mediaPlayerComponent.mediaPlayer().controls().stop();
            mediaPlayerComponent.release();
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}