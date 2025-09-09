package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;

public class Main extends Application {
	boolean Flag=false;


	@Override
	public void start(Stage primaryStage) {
		try {
			 dp dp = new dp();
			 dpScene ds = new dpScene(dp,primaryStage);
			 HomeScreen hs=new HomeScreen(dp,ds);
			 oneVone ov=new oneVone(primaryStage);
			BorderPane root = new BorderPane();
			Scene scene = new Scene(root, 1300, 700);
			root.setCenter(hs.getVb());
	        String musicFile = "file:///C:/Users/a4_4/Downloads/Mario.mp3"; // Adjust the filename

			Media media = new Media(musicFile);
	        
	        // Create a MediaPlayer object to control playback
	        MediaPlayer mediaPlayer = new MediaPlayer(media);
	        mediaPlayer.setVolume(0.2);
	        
	        // Play the music
	        mediaPlayer.play();
			
			ds.Back.setOnAction(e->{
				try {
				root.setCenter(hs.getVb());
				primaryStage.setScene(scene);
				}catch(Exception ex) {
					
				}
			});
			ov.Back.setOnAction(e->{
				try {
				root.setCenter(hs.getVb());
				Image image = new Image("Back.png");
				root.setStyle("-fx-background-image: url(\"Back.png\");" + "-fx-background-size: cover;");
				primaryStage.setScene(scene);
				}catch(Exception ex) {
					
				}

			});
			hs.getBt2().setOnAction(e->{
				root.setCenter(ds.getVb());
			});
			hs.getBt1().setOnAction(e->{
				root.setCenter(ov.getVb());
				Image image = new Image("BackGround.png");
				root.setStyle("-fx-background-image: url(\"BackGround.png\");" + "-fx-background-size: cover;");
			});
			hs.getMusic().setOnAction(e->{
				if(Flag==false) {
				mediaPlayer.pause();
				Image musicI = new Image("mute.png");
				ImageView MusicV = new ImageView(musicI);
				MusicV.setFitWidth(50);
				MusicV.setFitHeight(30);
				hs.getMusic().setGraphic(MusicV);
				Flag=true;
				}
				else {
					mediaPlayer.play();
					Image musicI = new Image("sound.png");
					ImageView MusicV = new ImageView(musicI);
					MusicV.setFitWidth(50);
					MusicV.setFitHeight(30);
					hs.getMusic().setGraphic(MusicV);
					Flag=false;
				}
			});
			
			scene.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
			Image image = new Image("Back.png");
			root.setStyle("-fx-background-image: url(\"Back.png\");" + "-fx-background-size: cover;");
			primaryStage.setScene(scene);
			primaryStage.setTitle("Coin Game-Project I");
			primaryStage.show();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		launch(args);
	}
}
