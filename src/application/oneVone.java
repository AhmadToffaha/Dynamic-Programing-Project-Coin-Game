package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Optional;
import java.util.Random;
import java.util.Scanner;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class oneVone {
	int Range;
	GridPane gp = new GridPane();
	Button Manual, File;
	TextField addTxt, enterTxt;
	File file;
	VBox vb = new VBox(30);
	int size = 0;
	Boolean Flag = false;
	int counter = 0;
	Button Back = new Button();;

	int player1 = 0;
	int player2 = 0;

	String play1 = "";
	String play2 = "";

	public oneVone(Stage primaryStage) {
		Manual = new Button();
		Image imgBack11 = new Image("BackButton.png");
		ImageView imgB11 = new ImageView(imgBack11);
		imgB11.setFitWidth(135);
		imgB11.setFitHeight(65);
		Back.setGraphic(imgB11);
		Back.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");
		HBox hbBack = new HBox();
		hbBack.getChildren().add(Back);
		hbBack.setAlignment(Pos.BASELINE_CENTER);

		File = new Button();
		File.setMinWidth(80);
		File.setMinHeight(30);
		Button Random = new Button();
		Random.setMinWidth(80);
		Random.setMinHeight(30);
		addTxt = new TextField();
		enterTxt = new TextField();
		Label lb = new Label("𝑪𝒉𝒐𝒐𝒔𝒆 𝒕𝒉𝒆 𝒘𝒂𝒚 𝑻𝒐 𝑷𝒍𝒂𝒚 !");
		lb.setFont(Font.font(22));
		lb.setTextFill(Color.web("#FFF8D9"));

		Manual.setLayoutX(5);
		Manual.setLayoutY(290);
		Manual.setPrefSize(135, 65);
		Manual.setStyle("-fx-effect: dropshadow(one-pass-box, black, 2, 0, 0, 0);");

		Random.setLayoutX(5);
		Random.setLayoutY(290);
		Random.setPrefSize(135, 65);
		Random.setStyle("-fx-effect: dropshadow(one-pass-box, black, 2, 0, 0, 0);");

		File.setLayoutX(5);
		File.setLayoutY(290);
		File.setPrefSize(135, 65);
		File.setStyle("-fx-effect: dropshadow(one-pass-box, black, 2, 0, 0, 0);");
		Image image2 = new Image("Manual.png");

		BackgroundImage backgroundImage = new BackgroundImage(image2, BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
				new BackgroundSize(120, 80, false, false, false, false));

		Image image3 = new Image("File.png");

		BackgroundImage backgroundImage3 = new BackgroundImage(image3, BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
				new BackgroundSize(120, 80, false, false, false, false));

		Image image4 = new Image("Random.png");

		BackgroundImage backgroundImage4 = new BackgroundImage(image4, BackgroundRepeat.NO_REPEAT,
				BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
				new BackgroundSize(120, 80, false, false, false, false));
		Manual.setBackground(new Background(backgroundImage));
		File.setBackground(new Background(backgroundImage3));
		Random.setBackground(new Background(backgroundImage4));
		gp.addRow(0, Manual);
		gp.addRow(1, File);
		gp.addRow(2, Random);
		gp.setVgap(10);
		gp.setHgap(10);
		gp.setAlignment(Pos.CENTER);

		vb.getChildren().addAll(lb, gp, hbBack);
		vb.setAlignment(Pos.CENTER);

		File.setOnAction(e -> {

			BorderPane root1 = new BorderPane();
			Stage sh = new Stage();
			Image image = new Image("BackGround.png");
			root1.setStyle("-fx-background-image: url(\"BackGround.png\");" + "-fx-background-size: cover;");
			MenuBar br = new MenuBar();
			Menu mn = new Menu("File");
			MenuItem Open = new MenuItem("Open");

			GridPane gp = new GridPane();

			TextField txt3 = new TextField();
			txt3.setEditable(false);

			Button back = new Button();
			Image imgBack = new Image("BackButton.png");
			ImageView imgB = new ImageView(imgBack);
			imgB.setFitWidth(90);
			imgB.setFitHeight(80);
			back.setGraphic(imgB);
			back.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");
			HBox BackHb = new HBox();
			BackHb.getChildren().add(back);
			BackHb.setAlignment(Pos.BASELINE_LEFT);

			Button Turn = new Button();
			Image[] imgTurn = new Image[1];
			imgTurn[0] = new Image("PlayerOnepng.png");
			ImageView[] imgT = new ImageView[1];
			imgT[0] = new ImageView(imgTurn[0]);
			imgT[0].setFitWidth(100);
			imgT[0].setFitHeight(90);
			Turn.setGraphic(imgT[0]);
			Turn.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");

			Turn.setLayoutX(5);
			Turn.setLayoutY(290);
			Turn.setPrefSize(135, 65);

			HBox hb = new HBox(5);
			hb.setAlignment(Pos.CENTER_RIGHT);

			HBox PlayHb = new HBox(5);
			PlayHb.setAlignment(Pos.CENTER_RIGHT);

			Label[] result = new Label[3];

			VBox vb = new VBox(5);

			gp.addRow(0, PlayHb);
			gp.addRow(1, hb);
			gp.addRow(2, vb);
			gp.addRow(4, BackHb);

			gp.setAlignment(Pos.CENTER);
			gp.setHgap(10);
			gp.setVgap(10);
			root1.setCenter(gp);

			mn.getItems().addAll(Open);
			br.getMenus().add(mn);
			Open.setOnAction(x -> {
				try {
					FileChooser fls = new FileChooser();
					file = fls.showOpenDialog(sh);
					try {
						int arr[] = Read();
						try {
							if (size % 2 == 0) {
								for (int i = 0; i < arr.length; i++) {
									Button bt = new Button(String.valueOf(arr[i]));
									bt.setPrefWidth(50);
									hb.getChildren().add(bt);
									hb.setAlignment(Pos.CENTER_RIGHT);
									bt.setDisable(true);
									if (i == 0) {
										bt.setDisable(false);

									}
									if (i == size - 1) {
										bt.setDisable(false);
										PlayHb.getChildren().add(imgT[0]);

									}
									bt.setOnAction(b -> {
										if (Flag == false) {
											play1 += bt.getText() + ",";
											player1 += Integer.valueOf(bt.getText());
											imgTurn[0] = new Image("PlayerTwopng.png");
											imgT[0] = new ImageView(imgTurn[0]);
											imgT[0].setFitWidth(100);
											imgT[0].setFitHeight(90);
											Turn.setGraphic(imgT[0]);
											Turn.setStyle(
													"-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");
											PlayHb.getChildren().set(0, Turn);
											hb.getChildren().remove(bt);
											if (hb.getChildren().size() != 0) {
												hb.getChildren().get(hb.getChildren().size() - 1).setDisable(false);
												hb.getChildren().get(0).setDisable(false);
											}
											Flag = true;

										} else {
											play2 += bt.getText() + ",";
											player2 += Integer.valueOf(bt.getText());
											imgTurn[0] = new Image("PlayerOnepng.png");
											imgT[0] = new ImageView(imgTurn[0]);
											imgT[0].setFitWidth(100);
											imgT[0].setFitHeight(90);
											Turn.setGraphic(imgT[0]);
											Turn.setStyle(
													"-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");
											PlayHb.getChildren().set(0, Turn);
											hb.getChildren().remove(bt);
											if (hb.getChildren().size() != 0) {
												hb.getChildren().get(hb.getChildren().size() - 1).setDisable(false);
												hb.getChildren().get(0).setDisable(false);
											}
											if (hb.getChildren().size() == 0) {
												result[0] = new Label("Player 1 result :" + player1 + " "
														+ "choosen coins are : " + play1);
												result[1] = new Label("Player 2 result :" + player2 + " "
														+ "choosen coins are : " + play2);
												if (player1 > player2) {
													result[2] = new Label("Player 1 Won!!");
												} else if (player1 < player2) {
													result[2] = new Label("Player 2 Won!!");

												} else {
													result[2] = new Label("Draw!!");

												}
												result[0].setFont(Font.font(22));
												result[0].setTextFill(Color.BLACK);

												result[1].setFont(Font.font(22));
												result[1].setTextFill(Color.BLACK);

												result[2].setFont(Font.font(22));
												result[2].setTextFill(Color.BLACK);
												vb.getChildren().addAll(result[0], result[1], result[2]);
												vb.setAlignment(Pos.CENTER_RIGHT);
											}
											Flag = false;
										}

									});
								}
							} else {
								Alert alr = new Alert(AlertType.ERROR);
								alr.setTitle("Error");
								alr.setContentText("The size Shall be even!!");
								Optional<ButtonType> res = alr.showAndWait();

							}
						} catch (Exception ex) {
							Alert alr = new Alert(AlertType.ERROR);
							alr.setTitle("Error");
							alr.setContentText("Enter ValidValue");
							Optional<ButtonType> res = alr.showAndWait();
						}

					} catch (FileNotFoundException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}

				} catch (Exception ex) {

				}

			});
			back.setOnAction(m -> {
				BorderPane root11 = new BorderPane();
				root11.setCenter(getVb());
				Scene scn = new Scene(root11, 1300, 700);

				scn.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
				Image image11 = new Image("BackGround.png");
				root11.setStyle("-fx-background-image: url(\"BackGround.png\");" + "-fx-background-size: cover;");
				primaryStage.setScene(scn);

			});

			root1.setTop(br);
			Scene scn = new Scene(root1, 1300, 700);
			scn.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

			primaryStage.setScene(scn);
			primaryStage.show();
		});

		/////////////////////////////////////////////////////////////////////////////////////////
		// Manual Button
		///////////////////////////////////////////////////////////////////////////////////////
		Manual.setOnAction(e -> {
			BorderPane root1 = new BorderPane();
			Stage sh = new Stage();
			Image image = new Image("BackGround.png");
			root1.setStyle("-fx-background-image: url(\"BackGround.png\");" + "-fx-background-size: cover;");
			GridPane gp = new GridPane();
			TextField txt1 = new TextField();
			TextField txt2 = new TextField();
			TextField txt3 = new TextField();
			txt3.setMaxWidth(25);
			txt3.setEditable(false);
			Label lbSize = new Label("𝑷𝒍𝒆𝒂𝒔𝒆 𝒆𝒏𝒕𝒆𝒓 𝒕𝒉𝒆 𝒔𝒊𝒛𝒆!");
			lbSize.setFont(Font.font(17));
			lbSize.setTextFill(Color.web("#FFF8D9"));

			Label lbCoins = new Label("𝑷𝒍𝒆𝒂𝒔𝒆 𝒆𝒏𝒕𝒆𝒓 𝒕𝒉𝒆 𝒏𝒖𝒎𝒃𝒆𝒓𝒔!");
			lbCoins.setFont(Font.font(17));
			lbCoins.setTextFill(Color.web("#FFF8D9"));

			Button enter = new Button();
			Button Add = new Button();
			Button back = new Button();
			Image imgBack = new Image("BackButton.png");
			ImageView imgB = new ImageView(imgBack);
			imgB.setFitWidth(100);
			imgB.setFitHeight(90);
			back.setGraphic(imgB);
			back.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");

			Button Turn = new Button();
			Image[] imgTurn = new Image[1];
			imgTurn[0] = new Image("PlayerOnepng.png");
			ImageView[] imgT = new ImageView[1];
			imgT[0] = new ImageView(imgTurn[0]);
			imgT[0].setFitWidth(100);
			imgT[0].setFitHeight(90);
			Turn.setGraphic(imgT[0]);
			Turn.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");

			Turn.setLayoutX(5);
			Turn.setLayoutY(290);
			Turn.setPrefSize(135, 65);

			HBox BackHb = new HBox();
			BackHb.getChildren().add(back);
			BackHb.setAlignment(Pos.TOP_LEFT);

			Add.setDisable(true);

			Image imageEnter = new Image("Enter.png");

			BackgroundImage backgroundEnter = new BackgroundImage(imageEnter, BackgroundRepeat.NO_REPEAT,
					BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
					new BackgroundSize(100, 65, false, false, false, false));
			enter.setLayoutX(5);
			enter.setLayoutY(290);
			enter.setPrefSize(135, 65);
			enter.setStyle("-fx-effect: dropshadow(one-pass-box, black, 2, 0, 0, 0);");
			enter.setBackground(new Background(backgroundEnter));

			Image imageAdd = new Image("Addd.png");

			BackgroundImage backgroundAdd = new BackgroundImage(imageAdd, BackgroundRepeat.NO_REPEAT,
					BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
					new BackgroundSize(100, 65, false, false, false, false));
			Add.setLayoutX(5);
			Add.setLayoutY(290);
			Add.setPrefSize(135, 65);
			Add.setStyle("-fx-effect: dropshadow(one-pass-box, black, 2, 0, 0, 0);");
			Add.setBackground(new Background(backgroundAdd));

			HBox hb = new HBox(5);
			HBox PlayHb = new HBox(5);
			PlayHb.setAlignment(Pos.CENTER_RIGHT);
			Label[] result = new Label[3];
			VBox vb = new VBox(5);

			hb.setAlignment(Pos.CENTER_RIGHT);
			gp.addRow(0, lbSize, txt1, enter);
			gp.addRow(1, lbCoins, txt2, Add, PlayHb);
			gp.addRow(2, hb);
			gp.addRow(3, vb);
			gp.addRow(4, BackHb);

			gp.setAlignment(Pos.CENTER);
			gp.setHgap(10);
			gp.setVgap(10);
			root1.setCenter(gp);
			enter.setOnAction(x -> {
				try {
					if (Integer.parseInt(txt1.getText()) % 2 == 0) {
						size = Integer.parseInt(txt1.getText());
						System.out.println(size);
						Add.setDisable(false);
						enter.setDisable(true);
					} else {
						Alert alr = new Alert(AlertType.ERROR);
						alr.setTitle("Error");
						alr.setContentText("The size Shall be even!!");
						Optional<ButtonType> res = alr.showAndWait();

					}
				} catch (Exception ex) {
					Alert alr = new Alert(AlertType.ERROR);
					alr.setTitle("Error");
					alr.setContentText("Enter ValidValue");
					Optional<ButtonType> res = alr.showAndWait();
				}
			});
			back.setOnAction(m -> {
				BorderPane root11 = new BorderPane();
				root11.setCenter(getVb());
				Scene scn = new Scene(root11, 1300, 700);

				counter = 0;
				size = 0;
				player1 = 0;
				player2 = 0;

				play1 = "";
				play2 = "";
				scn.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
				Image image11 = new Image("BackGround.png");
				root11.setStyle("-fx-background-image: url(\"BackGround.png\");" + "-fx-background-size: cover;");
				primaryStage.setScene(scn);

			});

			Add.setOnAction(v -> {
				try {
					String str = txt2.getText().replace(" ", "");
					if (counter < size) {
						Button bt = new Button(str);
						bt.setPrefWidth(50);
						hb.getChildren().add(bt);
						bt.setDisable(true);
					
						if (counter == size - 1) {
							bt.setDisable(false);
							Add.setDisable(true);
							PlayHb.getChildren().add(imgT[0]);
							hb.getChildren().get(0).setDisable(false);
						}
						counter++;

						bt.setOnAction(a -> {
							if (Flag == false) {
								play1 += bt.getText() + ",";
								player1 += Integer.valueOf(bt.getText());
								imgTurn[0] = new Image("PlayerTwopng.png");
								imgT[0] = new ImageView(imgTurn[0]);
								imgT[0].setFitWidth(100);
								imgT[0].setFitHeight(90);
								Turn.setGraphic(imgT[0]);
								Turn.setStyle(
										"-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");
								PlayHb.getChildren().set(0, Turn);
								hb.getChildren().remove(bt);
								if (hb.getChildren().size() != 0) {
									hb.getChildren().get(hb.getChildren().size() - 1).setDisable(false);
									hb.getChildren().get(0).setDisable(false);
								}
								Flag = true;

							} else {
								play2 += bt.getText() + ",";
								player2 += Integer.valueOf(bt.getText());
								imgTurn[0] = new Image("PlayerOnepng.png");
								imgT[0] = new ImageView(imgTurn[0]);
								imgT[0].setFitWidth(100);
								imgT[0].setFitHeight(90);
								Turn.setGraphic(imgT[0]);
								Turn.setStyle(
										"-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");
								PlayHb.getChildren().set(0, Turn);
								hb.getChildren().remove(bt);
								if (hb.getChildren().size() != 0) {
									hb.getChildren().get(hb.getChildren().size() - 1).setDisable(false);
									hb.getChildren().get(0).setDisable(false);
								}
								if (hb.getChildren().size() == 0) {
									result[0] = new Label(
											"Player 1 result :" + player1 + " " + "choosen coins are : " + play1);
									result[1] = new Label(
											"Player 2 result :" + player2 + " " + "choosen coins are : " + play2);
									if (player1 > player2) {
										result[2] = new Label("Player 1 Won!!");
									} else if (player1 < player2) {
										result[2] = new Label("Player 2 Won!!");

									} else {
										result[2] = new Label("Draw!!");

									}
									result[0].setFont(Font.font(22));
									result[0].setTextFill(Color.BLACK);

									result[1].setFont(Font.font(22));
									result[1].setTextFill(Color.BLACK);

									result[2].setFont(Font.font(22));
									result[2].setTextFill(Color.BLACK);
									vb.getChildren().addAll(result[0], result[1], result[2]);
									vb.setAlignment(Pos.CENTER_RIGHT);
								}
								Flag = false;
							}

						});
					}

				} catch (Exception ex) {

				}
			});

			Scene scn = new Scene(root1, 1300, 700);
			scn.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

			primaryStage.setScene(scn);
			primaryStage.show();
		});

		/////////////////////////////////////////////////////////////////////////////////////////
		// Random Button
		////////////////////////////////////////////////////////////////////////////////////////
		Random.setOnAction(e -> {
			Random[] rand = new Random[1];
			TextField range = new TextField();
			BorderPane root1 = new BorderPane();
			Stage sh = new Stage();
			Button back = new Button();
			Image imgBack = new Image("BackButton.png");
			ImageView imgB = new ImageView(imgBack);
			imgB.setFitWidth(100);
			imgB.setFitHeight(90);
			back.setGraphic(imgB);
			back.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");

			Button entRange = new Button();
			Image imgRange = new Image("Enter.png");
			ImageView imgR = new ImageView(imgRange);
			imgR.setFitWidth(100);
			imgR.setFitHeight(65);
			entRange.setGraphic(imgR);
			entRange.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");

			Button Turn = new Button();
			Image[] imgTurn = new Image[1];
			imgTurn[0] = new Image("PlayerOnepng.png");
			ImageView[] imgT = new ImageView[1];
			imgT[0] = new ImageView(imgTurn[0]);
			imgT[0].setFitWidth(100);
			imgT[0].setFitHeight(90);
			Turn.setGraphic(imgT[0]);
			Turn.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");
			Label[] result = new Label[3];

			Image image = new Image("BackGround.png");
			root1.setStyle("-fx-background-image: url(\"BackGround.png\");" + "-fx-background-size: cover;");

			GridPane gp = new GridPane();
			TextField txt1 = new TextField();
			TextField txt2 = new TextField();
			txt2.setEditable(false);
			Label lbSize = new Label("𝑷𝒍𝒆𝒂𝒔𝒆 𝒆𝒏𝒕𝒆𝒓 𝒕𝒉𝒆 𝒔𝒊𝒛𝒆!");
			lbSize.setFont(Font.font(17));
			lbSize.setTextFill(Color.web("#FFF8D9"));

			Button enter = new Button();
			VBox vb = new VBox(5);

			Image imageEnter = new Image("Enter.png");

			BackgroundImage backgroundEnter = new BackgroundImage(imageEnter, BackgroundRepeat.NO_REPEAT,
					BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
					new BackgroundSize(100, 65, false, false, false, false));
			enter.setLayoutX(5);
			enter.setLayoutY(290);
			enter.setPrefSize(135, 65);
			enter.setStyle("-fx-effect: dropshadow(one-pass-box, black, 2, 0, 0, 0);");
			enter.setBackground(new Background(backgroundEnter));

			HBox hb = new HBox(5);
			HBox BackHb = new HBox();

			HBox PlayHb = new HBox(5);
			PlayHb.setAlignment(Pos.CENTER_RIGHT);

			BackHb.getChildren().add(back);
			BackHb.setAlignment(Pos.BASELINE_LEFT);
			hb.setAlignment(Pos.CENTER);
			Label rg = new Label("enter the range");
			rg.setFont(Font.font(17));
			rg.setTextFill(Color.web("#FFF8D9"));
			gp.addRow(0, rg, range, entRange);
			gp.addRow(1, lbSize, txt1, enter, PlayHb);
			gp.addRow(2, hb);
			gp.addRow(3, vb);
			gp.addRow(4, BackHb);
			gp.setAlignment(Pos.CENTER);
			gp.setHgap(10);
			gp.setVgap(5);
			root1.setCenter(gp);

			entRange.setOnAction(x -> {
				Range = Integer.valueOf(range.getText());
				rand[0] = new Random();
				entRange.setDisable(true);

			});

			enter.setOnAction(x -> {
				try {
					if (Integer.parseInt(txt1.getText()) % 2 == 0) {
						size = Integer.parseInt(txt1.getText());
						enter.setDisable(true);
						for (int i = 0; i < size; i++) {
							int RandomS = rand[0].nextInt(Range);
							Button bt = new Button(String.valueOf(RandomS));
							bt.setPrefWidth(50);
							hb.getChildren().add(bt);
							hb.setAlignment(Pos.CENTER_RIGHT);
							bt.setDisable(true);
							if (i == 0) {
								bt.setDisable(false);

							}
							if (i == size - 1) {
								bt.setDisable(false);
								PlayHb.getChildren().add(imgT[0]);

							}
							bt.setOnAction(b -> {
								if (Flag == false) {
									play1 += bt.getText() + ",";
									player1 += Integer.valueOf(bt.getText());
									imgTurn[0] = new Image("PlayerTwopng.png");
									imgT[0] = new ImageView(imgTurn[0]);
									imgT[0].setFitWidth(100);
									imgT[0].setFitHeight(90);
									Turn.setGraphic(imgT[0]);
									Turn.setStyle(
											"-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");
									PlayHb.getChildren().set(0, Turn);
									hb.getChildren().remove(bt);
									if (hb.getChildren().size() != 0) {
										hb.getChildren().get(hb.getChildren().size() - 1).setDisable(false);
										hb.getChildren().get(0).setDisable(false);
									}
									Flag = true;

								} else {
									play2 += bt.getText() + ",";
									player2 += Integer.valueOf(bt.getText());
									imgTurn[0] = new Image("PlayerOnepng.png");
									imgT[0] = new ImageView(imgTurn[0]);
									imgT[0].setFitWidth(100);
									imgT[0].setFitHeight(90);
									Turn.setGraphic(imgT[0]);
									Turn.setStyle(
											"-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");
									PlayHb.getChildren().set(0, Turn);
									hb.getChildren().remove(bt);
									if (hb.getChildren().size() != 0) {
										hb.getChildren().get(hb.getChildren().size() - 1).setDisable(false);
										hb.getChildren().get(0).setDisable(false);
									}
									if (hb.getChildren().size() == 0) {
										result[0] = new Label(
												"Player 1 result :" + player1 + " " + "choosen coins are : " + play1);
										result[1] = new Label(
												"Player 2 result :" + player2 + " " + "choosen coins are : " + play2);
										if (player1 > player2) {
											result[2] = new Label("Player 1 Won!!");
										} else if (player1 < player2) {
											result[2] = new Label("Player 2 Won!!");

										} else {
											result[2] = new Label("Draw!!");

										}
										result[0].setFont(Font.font(22));
										result[0].setTextFill(Color.BLACK);

										result[1].setFont(Font.font(22));
										result[1].setTextFill(Color.BLACK);

										result[2].setFont(Font.font(22));
										result[2].setTextFill(Color.BLACK);
										vb.getChildren().addAll(result[0], result[1], result[2]);
										vb.setAlignment(Pos.CENTER_RIGHT);
									}
									Flag = false;
								}

							});
						}
					} else {
						Alert alr = new Alert(AlertType.ERROR);
						alr.setTitle("Error");
						alr.setContentText("The size Shall be even!!");
						Optional<ButtonType> res = alr.showAndWait();

					}
				} catch (Exception ex) {
					Alert alr = new Alert(AlertType.ERROR);
					alr.setTitle("Error");
					alr.setContentText("Enter ValidValue");
					Optional<ButtonType> res = alr.showAndWait();
				}
			});
			back.setOnAction(m -> {
				BorderPane root11 = new BorderPane();
				root11.setCenter(getVb());
				Scene scn = new Scene(root11, 1300, 700);

				counter = 0;
				size = 0;
				player1 = 0;
				player2 = 0;

				play1 = "";
				play2 = "";
				scn.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
				Image image11 = new Image("BackGround.png");
				root11.setStyle("-fx-background-image: url(\"BackGround.png\");" + "-fx-background-size: cover;");
				primaryStage.setScene(scn);

			});

			Scene scn = new Scene(root1, 1300, 700);
			scn.getStylesheets().add(getClass().getResource("application.css").toExternalForm());

			primaryStage.setScene(scn);
			primaryStage.show();
		});

	}

	public int[] Read() throws FileNotFoundException {
		int arr[];
		Scanner in = new Scanner(file);

		String st = in.nextLine();
		if (Integer.parseInt(st) % 2 != 0) {
			return null;
		}
		size = Integer.parseInt(st);
		String line = in.nextLine();
		String[] tokens = line.split(",");
		arr = new int[tokens.length];
		for (int i = 0; i < tokens.length; i++) {
			arr[i] = Integer.parseInt(tokens[i]);
		}
		return arr;

	}

	public GridPane getGp() {
		return gp;
	}

	public void setGp(GridPane gp) {
		this.gp = gp;
	}

	public Button getAdd() {
		return File;
	}

	public void setAdd(Button add) {
		this.File = add;
	}

	public Button getManual() {
		return Manual;
	}

	public void setManual(Button manual) {
		Manual = manual;
	}

	public void setFile(File file) {
		this.file = file;
	}

	public VBox getVb() {
		return vb;
	}

	public void setVb(VBox vb) {
		this.vb = vb;
	}

	public Button getEnter() {
		return Manual;
	}

	public void setEnter(Button enter) {
		this.Manual = enter;
	}

	public TextField getAddTxt() {
		return addTxt;
	}

	public void setAddTxt(TextField addTxt) {
		this.addTxt = addTxt;
	}

	public TextField getEnterTxt() {
		return enterTxt;
	}

	public void setEnterTxt(TextField enterTxt) {
		this.enterTxt = enterTxt;
	}
}
