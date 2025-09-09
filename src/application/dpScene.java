package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Optional;
import java.util.Random;
import java.util.Scanner;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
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

public class dpScene {
	GridPane gp = new GridPane();
	Button Manual, File;
	TextField addTxt, enterTxt;
	File file;
	dp dp = new dp();
	VBox vb = new VBox(30);
	int counter;
	int arr[];
	Button Back = new Button();;
	int fileNumbers[];

	public dpScene(dp dp, Stage primaryStage) {
		this.dp = dp;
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

			Label choosen = new Label("Choosen coinse are");
			BorderPane root1 = new BorderPane();
			Stage sh = new Stage();
			Image image = new Image("Back.png");
			root1.setStyle("-fx-background-image: url(\"Back.png\");" + "-fx-background-size: cover;");
			MenuBar br = new MenuBar();
			Menu mn = new Menu("File");
			MenuItem Open = new MenuItem("Open");

			GridPane gp = new GridPane();

			TextField txt3 = new TextField();
			txt3.setEditable(false);

			Button PrintTable = new Button();
			Button Calc = new Button();
			Calc.setDisable(true);
			PrintTable.setDisable(true);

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
			Image imagePlay = new Image("Playy.png");
			
			txt3.setPrefWidth(60);

			choosen.setFont(Font.font(17));
			choosen.setTextFill(Color.web("#FFF8D9"));

			BackgroundImage backgroundPlay = new BackgroundImage(imagePlay, BackgroundRepeat.NO_REPEAT,
					BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
					new BackgroundSize(100, 65, false, false, false, false));
			Calc.setLayoutX(5);
			Calc.setLayoutY(290);
			Calc.setPrefSize(135, 65);
			Calc.setStyle("-fx-effect: dropshadow(one-pass-box, black, 2, 0, 0, 0);");
			Calc.setBackground(new Background(backgroundPlay));

			Image imagePrint = new Image("Print.png");

			BackgroundImage backgroundPrint = new BackgroundImage(imagePrint, BackgroundRepeat.NO_REPEAT,
					BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
					new BackgroundSize(100, 65, false, false, false, false));
			PrintTable.setLayoutX(5);
			PrintTable.setLayoutY(290);
			PrintTable.setPrefSize(135, 65);
			PrintTable.setStyle("-fx-effect: dropshadow(one-pass-box, black, 2, 0, 0, 0);");
			PrintTable.setBackground(new Background(backgroundPrint));
			HBox hb = new HBox(5);
			Label coins = new Label("The coins Are : ");
			hb.getChildren().add(coins);
			coins.setFont(Font.font(17));
			coins.setTextFill(Color.web("#FFF8D9"));
			gp.addRow(0, hb);
			gp.addRow(1, Calc, txt3);
			gp.addRow(2, choosen);
			gp.addRow(3, PrintTable);
			gp.addRow(4, BackHb);

			gp.setAlignment(Pos.CENTER);
			gp.setHgap(10);
			gp.setVgap(10);
			root1.setCenter(gp);

			PrintTable.setOnAction(v -> {
				try {
					BorderPane root2 = new BorderPane();
					Stage sh1 = new Stage();
					root2.setCenter(dp.PrintTableF());
					Scene scn = new Scene(root2, 900, 550);
					sh1.setScene(scn);
					sh1.show();
				} catch (Exception ex) {

				}
			});
			Calc.setOnAction(n -> {
				try {

					txt3.setText(String.valueOf(dp.OptSol()));
					choosen.setText("Choosen coinse For player 1 are: " + ":" + dp.getCoins()[0]
							+"\n"+"Choosen coinse For player 2 are: " + ":" + dp.getCoins()[1]);
					} catch (Exception ex) {

				}

			});
			mn.getItems().addAll(Open);
			br.getMenus().add(mn);
			Open.setOnAction(x -> {
				try {
					FileChooser fls = new FileChooser();
					file = fls.showOpenDialog(sh);
					try {
						dp.setArr(Read());
						Calc.setDisable(false);
						PrintTable.setDisable(false);
						for (int i = 0; i < fileNumbers.length; i++) {
							TextField txt = new TextField();
							txt.setPrefWidth(50);
							hb.getChildren().add(txt);
							txt.setText(String.valueOf(fileNumbers[i]));
							txt.setEditable(false);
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
				Image image11 = new Image("Back.png");
				root11.setStyle("-fx-background-image: url(\"Back.png\");" + "-fx-background-size: cover;");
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
			Label choosen = new Label("Choosen coinse are");
			BorderPane root1 = new BorderPane();
			Stage sh = new Stage();
			Image image = new Image("Back.png");
			root1.setStyle("-fx-background-image: url(\"Back.png\");" + "-fx-background-size: cover;");
			GridPane gp = new GridPane();
			TextField txt1 = new TextField();
			TextField txt2 = new TextField();
			TextField txt3 = new TextField();
			txt3.setMaxWidth(60);
			txt3.setEditable(false);
			Label lbSize = new Label("𝑷𝒍𝒆𝒂𝒔𝒆 𝒆𝒏𝒕𝒆𝒓 𝒕𝒉𝒆 𝒔𝒊𝒛𝒆!");
			lbSize.setFont(Font.font(17));
			lbSize.setTextFill(Color.web("#FFF8D9"));

			choosen.setFont(Font.font(17));
			choosen.setTextFill(Color.web("#FFF8D9"));

			Label lbCoins = new Label("𝑷𝒍𝒆𝒂𝒔𝒆 𝒆𝒏𝒕𝒆𝒓 𝒕𝒉𝒆 𝒏𝒖𝒎𝒃𝒆𝒓𝒔!");
			lbCoins.setFont(Font.font(17));
			lbCoins.setTextFill(Color.web("#FFF8D9"));

			Button enter = new Button();
			Button Add = new Button();
			Button PrintTable = new Button();
			Button Calc = new Button();
			Button back = new Button();
			Image imgBack = new Image("BackButton.png");
			ImageView imgB = new ImageView(imgBack);
			imgB.setFitWidth(100);
			imgB.setFitHeight(90);
			back.setGraphic(imgB);
			back.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");

			HBox BackHb = new HBox();
			BackHb.getChildren().add(back);
			BackHb.setAlignment(Pos.TOP_LEFT);

			Add.setDisable(true);
			PrintTable.setDisable(true);
			Calc.setDisable(true);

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

			Image imagePlay = new Image("Playy.png");

			BackgroundImage backgroundPlay = new BackgroundImage(imagePlay, BackgroundRepeat.NO_REPEAT,
					BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
					new BackgroundSize(100, 65, false, false, false, false));
			Calc.setLayoutX(5);
			Calc.setLayoutY(290);
			Calc.setPrefSize(135, 65);
			Calc.setStyle("-fx-effect: dropshadow(one-pass-box, black, 2, 0, 0, 0);");
			Calc.setBackground(new Background(backgroundPlay));

			Image imagePrint = new Image("Print.png");

			BackgroundImage backgroundPrint = new BackgroundImage(imagePrint, BackgroundRepeat.NO_REPEAT,
					BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
					new BackgroundSize(100, 65, false, false, false, false));
			PrintTable.setLayoutX(5);
			PrintTable.setLayoutY(290);
			PrintTable.setPrefSize(135, 65);
			PrintTable.setStyle("-fx-effect: dropshadow(one-pass-box, black, 2, 0, 0, 0);");
			PrintTable.setBackground(new Background(backgroundPrint));
			HBox hb = new HBox(5);
			hb.setAlignment(Pos.CENTER);
			gp.addRow(0, lbSize, txt1, enter);
			gp.addRow(1, lbCoins, txt2, Add);
			gp.addRow(2, hb);
			gp.addRow(3, new Label(" "), txt3, Calc);
			gp.addRow(4, choosen);
			gp.addRow(5, new Label(" "), PrintTable);
			gp.addRow(6, BackHb);

			gp.setAlignment(Pos.CENTER);
			gp.setHgap(10);
			gp.setVgap(10);
			root1.setCenter(gp);

			enter.setOnAction(x -> {
				try {

					if (Integer.parseInt(txt1.getText()) % 2 == 0) {
						dp.setSize(Integer.parseInt(txt1.getText()));
						arr = new int[dp.getSize()];
						Add.setDisable(false);
						enter.setDisable(true);
						PrintTable.setDisable(false);
						Calc.setDisable(false);
						counter = 0;
					} else {
						Alert alr = new Alert(AlertType.ERROR);
						alr.setTitle("Error");
						alr.setContentText("The size Shall be even!!");
						Optional<ButtonType> res = alr.showAndWait();

					}
				} catch (NumberFormatException ex) {
					Alert alr = new Alert(AlertType.ERROR);
					alr.setTitle("Error");
					alr.setContentText("Enter A value greater than 0");
					Optional<ButtonType> res = alr.showAndWait();
				} catch (IllegalArgumentException ex) {
					Alert alr = new Alert(AlertType.ERROR);
					alr.setTitle("Error");
					alr.setContentText("Enter A value greater than 0");
					Optional<ButtonType> res = alr.showAndWait();
				} catch (Exception ex) {

				}
			});
			back.setOnAction(m -> {
				BorderPane root11 = new BorderPane();
				root11.setCenter(getVb());
				Scene scn = new Scene(root11, 1300, 700);

				scn.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
				Image image11 = new Image("Back.png");
				root11.setStyle("-fx-background-image: url(\"Back.png\");" + "-fx-background-size: cover;");
				primaryStage.setScene(scn);

			});

			Add.setOnAction(v -> {
				try {
					String str = txt2.getText().replace(" ", "");
					if (Integer.parseInt(str) <= 0) {
						throw new NumberFormatException();

					}
					if (counter == dp.getSize() - 1) {
						arr[counter] = Integer.parseInt(str);
						TextField txt = new TextField();
						txt.setPrefWidth(50);
						hb.getChildren().add(txt);
						txt.setText(str);
						txt.setEditable(false);
						Add.setDisable(true);

					}
					if (counter < dp.getSize() - 1) {
						arr[counter] = Integer.parseInt(str);
						TextField txt = new TextField();
						txt.setMaxWidth(60);
						txt.setPrefWidth(50);
						txt.setMinWidth(25);
						hb.getChildren().add(txt);
						txt.setText(str);
						txt.setEditable(false);
						counter++;
					}
					txt2.setText("");
					dp.setArr(arr);

				} catch (NumberFormatException ex) {
					Alert alr = new Alert(AlertType.ERROR);
					alr.setTitle("Error");
					alr.setContentText("Enter A value greater than 0");
					Optional<ButtonType> res = alr.showAndWait();
				} catch (Exception ex) {

				}
			});
			PrintTable.setOnAction(v -> {
				try {
					BorderPane root2 = new BorderPane();
					Stage sh1 = new Stage();
					root2.setCenter(dp.PrintTableF());
					Scene scn = new Scene(root2, 900, 550);
					sh1.setScene(scn);
					sh1.show();
				} catch (Exception ex) {

				}
			});
			Calc.setOnAction(n -> {
				try {
					txt3.setText(String.valueOf(dp.OptSol()));
					choosen.setText("Choosen coinse For player 1 are: " + ":" + dp.getCoins()[0]
							+"\n"+"Choosen coinse For player 2 are: " + ":" + dp.getCoins()[1]);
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
		///////////////////////////////////////////////////////////////////////////////////////
		Random.setOnAction(e -> {
			int[] rsize = new int[2];
			Random[] rand = new Random[1];
			TextField range = new TextField();
			TextField rangeS = new TextField();
			BorderPane root1 = new BorderPane();
			Stage sh = new Stage();
			Button back = new Button();
			Image imgBack = new Image("BackButton.png");
			ImageView imgB = new ImageView(imgBack);
			imgB.setFitWidth(100);
			imgB.setFitHeight(90);
			back.setGraphic(imgB);
			back.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");

			Image image = new Image("Back.png");
			root1.setStyle("-fx-background-image: url(\"Back.png\");" + "-fx-background-size: cover;");

			Button entRangeEnd = new Button();
			Image imgRange = new Image("Enter.png");
			ImageView imgR = new ImageView(imgRange);
			imgR.setFitWidth(100);
			imgR.setFitHeight(65);
			entRangeEnd.setGraphic(imgR);
			entRangeEnd.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");

			Button entRangeStart = new Button();
			Image imgRangeStart = new Image("Enter.png");
			ImageView imgRS = new ImageView(imgRangeStart);
			imgRS.setFitWidth(100);
			imgRS.setFitHeight(65);
			entRangeStart.setGraphic(imgRS);
			entRangeStart.setStyle("-fx-background-color: transparent; -fx-padding: 0; -fx-border-color: transparent;");

			Label choosen = new Label("Choosen coinse are");
			choosen.setFont(Font.font(17));
			choosen.setTextFill(Color.web("#FFF8D9"));

			GridPane gp = new GridPane();
			TextField txt1 = new TextField();
			TextField txt2 = new TextField();
			TextField txt3 = new TextField();
			TextField txt4 = new TextField();
			txt2.setEditable(false);
			txt3.setEditable(false);
			txt4.setEditable(false);
			Label lbSize = new Label("𝑷𝒍𝒆𝒂𝒔𝒆 𝒆𝒏𝒕𝒆𝒓 𝒕𝒉𝒆 𝒔𝒊𝒛𝒆!");
			lbSize.setFont(Font.font(17));
			lbSize.setTextFill(Color.web("#FFF8D9"));

			txt3.setPrefWidth(60);
			
			Label lbCoins = new Label("𝑻𝒉𝒆 𝒏𝒖𝒎𝒃𝒆𝒓𝒔 𝒂𝒓𝒆!");
			lbCoins.setFont(Font.font(17));
			lbCoins.setTextFill(Color.web("#FFF8D9"));

			Button enter = new Button();
			Button PrintTable = new Button();
			Button Calc = new Button();

			PrintTable.setDisable(true);
			Calc.setDisable(true);

			Image imageEnter = new Image("Enter.png");

			BackgroundImage backgroundEnter = new BackgroundImage(imageEnter, BackgroundRepeat.NO_REPEAT,
					BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
					new BackgroundSize(100, 65, false, false, false, false));
			enter.setLayoutX(5);
			enter.setLayoutY(290);
			enter.setPrefSize(135, 65);
			enter.setStyle("-fx-effect: dropshadow(one-pass-box, black, 2, 0, 0, 0);");
			enter.setBackground(new Background(backgroundEnter));

			Image imagePlay = new Image("Playy.png");

			BackgroundImage backgroundPlay = new BackgroundImage(imagePlay, BackgroundRepeat.NO_REPEAT,
					BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
					new BackgroundSize(100, 65, false, false, false, false));
			Calc.setLayoutX(5);
			Calc.setLayoutY(290);
			Calc.setPrefSize(135, 65);
			Calc.setStyle("-fx-effect: dropshadow(one-pass-box, black, 2, 0, 0, 0);");
			Calc.setBackground(new Background(backgroundPlay));

			Image imagePrint = new Image("Print.png");

			BackgroundImage backgroundPrint = new BackgroundImage(imagePrint, BackgroundRepeat.NO_REPEAT,
					BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER,
					new BackgroundSize(100, 65, false, false, false, false));
			PrintTable.setLayoutX(5);
			PrintTable.setLayoutY(290);
			PrintTable.setPrefSize(135, 65);
			PrintTable.setStyle("-fx-effect: dropshadow(one-pass-box, black, 2, 0, 0, 0);");
			PrintTable.setBackground(new Background(backgroundPrint));
			HBox hb = new HBox(5);
			HBox BackHb = new HBox();
			BackHb.getChildren().add(back);
			BackHb.setAlignment(Pos.BASELINE_LEFT);
			hb.setAlignment(Pos.CENTER);

			Label rg = new Label("enter the End range");
			rg.setFont(Font.font(17));
			rg.setTextFill(Color.web("#FFF8D9"));
			Label rgS = new Label("enter the Start range");
			rgS.setFont(Font.font(17));
			rgS.setTextFill(Color.web("#FFF8D9"));

			gp.addRow(0, rgS, rangeS, entRangeStart);
			gp.addRow(1, rg, range, entRangeEnd);
			gp.addRow(2, lbSize, txt1, enter);
			gp.addRow(3, lbCoins, hb);
			gp.addRow(4, new Label(" "), txt3, Calc);
			gp.addRow(5, new Label(" "), choosen);
			gp.addRow(6, new Label(" "), PrintTable);
			gp.addRow(7, BackHb);
			gp.setAlignment(Pos.CENTER);
			gp.setHgap(10);
			gp.setVgap(5);
			root1.setCenter(gp);

			entRangeStart.setOnAction(m -> {
				try {
					rsize[0] = Integer.parseInt(rangeS.getText());
					entRangeStart.setDisable(true);
				} catch (Exception ex) {

				}
			});
			entRangeEnd.setOnAction(w -> {
				try {
				
					rsize[1] = Integer.parseInt(range.getText());
					if(rsize[1]<rsize[0]) {
						throw new Exception();
					}
					rand[0] = new Random();
					
					

					entRangeEnd.setDisable(true);
				} catch (Exception ex) {
					Alert alr = new Alert(AlertType.ERROR);
					alr.setTitle("Error");
					alr.setContentText("Enter a vlid input");
					Optional<ButtonType> res = alr.showAndWait();
				}
			});
			enter.setOnAction(x -> {
				try {
					if (Integer.parseInt(txt1.getText()) % 2 == 0) {
						dp.setSize(Integer.parseInt(txt1.getText()));
						int size = Integer.parseInt(txt1.getText());
						int arr[] = new int[size];
						dp.setSize(size);
						hb.getChildren().clear();
						for (int i = 0; i < size; i++) {
							int randomInt = rand[0].nextInt(rsize[0], rsize[1]);
							arr[i] = randomInt;
							TextField txt = new TextField();
							txt.setPrefWidth(50);
							hb.getChildren().add(txt);
							txt.setText(String.valueOf(randomInt));
							txt.setEditable(false);

						}
						dp.setArr(arr);
						Calc.setDisable(false);
						PrintTable.setDisable(false);
					} else {
						Alert alr = new Alert(AlertType.ERROR);
						alr.setTitle("Error");
						alr.setContentText("The size Shall be even!!");
						Optional<ButtonType> res = alr.showAndWait();

					}

				} catch (Exception ex) {

				}
			});
			Calc.setOnAction(n -> {
				txt3.setText(String.valueOf(dp.OptSol()));
				choosen.setText("Choosen coinse For player 1 are: " + ":" + dp.getCoins()[0]
						+"\n"+"Choosen coinse For player 2 are: " + ":" + dp.getCoins()[1]);
				Calc.setDisable(true);

			});
			PrintTable.setOnAction(v -> {
				BorderPane root2 = new BorderPane();
				Stage sh1 = new Stage();
				root2.setCenter(dp.PrintTableF());
				Scene scn = new Scene(root2, 900, 550);
				sh1.setScene(scn);
				sh1.show();
			});
			back.setOnAction(m -> {
				BorderPane root11 = new BorderPane();
				root11.setCenter(getVb());
				Scene scn = new Scene(root11, 1300, 700);

				scn.getStylesheets().add(getClass().getResource("application.css").toExternalForm());
				Image image11 = new Image("Back.png");
				root11.setStyle("-fx-background-image: url(\"Back.png\");" + "-fx-background-size: cover;");
				primaryStage.setScene(scn);

			});

			root1.setCenter(gp);
			root1.setStyle("-fx-background-image: url(\"Back.png\");" + "-fx-background-size: cover;");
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
		dp.setSize(Integer.parseInt(st));
		String line = in.nextLine();
		String[] tokens = line.split(",");
		fileNumbers = new int[tokens.length];
		arr = new int[tokens.length];
		for (int i = 0; i < tokens.length; i++) {
			arr[i] = Integer.parseInt(tokens[i]);
			fileNumbers[i] = Integer.parseInt(tokens[i]);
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

	public dp getDp() {
		return dp;
	}

	public void setDp(dp dp) {
		this.dp = dp;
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
