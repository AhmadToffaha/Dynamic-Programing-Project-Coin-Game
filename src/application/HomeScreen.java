package application;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class HomeScreen {
	
	HBox hb;
	GridPane gp=new GridPane();
	ImageView img1,img2;
	Button bt1,bt2;
	VBox vb=new VBox(100);
	Button music;

	public HomeScreen( dp dp,dpScene ds) {

		Image imgBack = new Image("oneVsone.png");
		ImageView imgB = new ImageView(imgBack);
		
		Image imgBack2 = new Image("Pc.png");
		ImageView imgB2 = new ImageView(imgBack2);
		
		 bt1=new Button();
		 bt2=new Button();
		 music=new Button();
			
			Image musicI = new Image("sound.png");
			ImageView MusicV = new ImageView(musicI);
			
			MusicV.setFitWidth(50);
			MusicV.setFitHeight(30);
			music.setGraphic(MusicV);
			music.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");
		
		imgB.setFitWidth(120);
		imgB.setFitHeight(100);
		bt1.setGraphic(imgB);
		bt1.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");
		
		
		imgB2.setFitWidth(120);
		imgB2.setFitHeight(100);
		bt2.setGraphic(imgB2);
		bt2.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");

		HBox hb2=new HBox(10);
		hb2.getChildren().add(music);
		hb2.setAlignment(Pos.TOP_LEFT);
		Label lb=new Label("𝑪𝒉𝒐𝒐𝒔𝒆 𝒕𝒉𝒆 𝒎𝒐𝒅𝒆!!");
		hb=new HBox(150);
		lb.setFont(Font.font(30));
		lb.setTextFill(Color.web("#FFF8D9"));
	
		hb.getChildren().addAll(bt1,bt2);
		hb.setAlignment(Pos.CENTER);
		 
		vb.getChildren().addAll(hb2,lb,hb);
		vb.setAlignment(Pos.TOP_CENTER);
		
		bt2.setOnAction(e->{
			
		});
		
	}

	



	public Button getMusic() {
		return music;
	}





	public void setMusic(Button music) {
		this.music = music;
	}





	public Button getBt1() {
		return bt1;
	}





	public void setBt1(Button bt1) {
		this.bt1 = bt1;
	}





	public Button getBt2() {
		return bt2;
	}





	public void setBt2(Button bt2) {
		this.bt2 = bt2;
	}





	public ImageView getImg1() {
		return img1;
	}


	public void setImg1(ImageView img1) {
		this.img1 = img1;
	}


	public ImageView getImg2() {
		return img2;
	}


	public void setImg2(ImageView img2) {
		this.img2 = img2;
	}


	public GridPane getGp() {
		return gp;
	}
	public void setGp(GridPane gp) {
		this.gp = gp;
	}

	public HBox getHb() {
		return hb;
	}
	public void setHb(HBox hb) {
		this.hb = hb;
	}
	public VBox getVb() {
		return vb;
	}
	public void setVb(VBox vb) {
		this.vb = vb;
	}
}
