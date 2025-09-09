package application;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class dp {
	private int[][] Cdp;
	public int arr[];
	int size;
	int choise[][];
	GridPane gp = new GridPane();

	// default constructer
	public dp() {
	}

//argument constructer
	public dp(int arr[], int n) {
		Cdp = new int[n][n];
		this.arr = arr;
		this.size = n;
		choise = new int[n][n];
	}

	public int OptSol() {

		// initial value when there is one coin
		for (int i = 0; i < size; i++) {
			Cdp[i][i] = arr[i];

		}

		for (int len = 2; len <= size; len++) {
			for (int i = 0; i <= size - len; i++) {
				int j = i + len - 1;
				// 0 so when there is only two coins we get the max
				int x = 0, y = 0, z = 0;

				if (i + 2 <= j) {
					x = Cdp[i + 2][j];
				}

				if (i + 1 <= j - 1) {
					y = Cdp[i + 1][j - 1];
				}

				if (i <= j - 2) {
					z = Cdp[i][j - 2];
				}

				int chooseFirst = arr[i] + Min(x, y);
				int chooseLast = arr[j] + Min(y, z);

				Cdp[i][j] = Max(chooseFirst, chooseLast);
				if (chooseFirst > chooseLast) {
					choise[i][j] = i;
				} else if (chooseFirst == chooseLast) {
					if (arr[i] > arr[j]) {
						choise[i][j] = i;

					} else {
						choise[i][j] = j;

					}

				} else {
					choise[i][j] = j;
				}
			}
		}

		return Cdp[0][size - 1];

	}

	// store the selected coins in a string then split the string
	// based on i for the first player and i+1 for the scound player
	public String[] getCoins() {
		int i = 0, j = size - 1;
		String str = new String();
		String result[] = new String[2];
		result[0] = "";
		result[1] = "";
		while (i <= j) {
			if (choise[i][j] == i) {
				str += arr[i] + ",";
				i++;
			} else {
				str += arr[j] + ",";
				j--;
			}
		}
		String tokens[] = str.split(",");

		for (int e = 0; e < tokens.length; e++) {
			result[0] += tokens[e] + ",";
			e++;
		}
		for (int e = 1; e < tokens.length; e++) {
			result[1] += tokens[e] + ",";
			e++;
		}

		return result;
	}

	public int Max(int a, int b) {
		if (a > b) {
			return a;
		}
		return b;

	}

	public int Min(int a, int b) {
		if (a > b) {
			return b;
		}
		return a;

	}

	// print the table by adding each value
	public GridPane PrintTableF() {
		String str;
		GridPane gp = new GridPane();
		GridPane Ogp = new GridPane();
		int st = 0;
		int en = Cdp.length;
		int key = Cdp.length;
		int coin = arr.length - 1;
		Label lb6 = new Label("i/j");
		lb6.setStyle("-fx-font-size: 25; -fx-text-fill: #FFF8D9; -fx-background-color: #d17979;"
				+ " -fx-padding: 10px; -fx-border-color: black; -fx-border-width: 2px;");
		lb6.setPrefSize(100, 80);
		Ogp.add(lb6, 0, 0);
		while (st < en && st == 0 && coin >= 0) {
			Label lb1 = new Label(String.valueOf(key - 1) + "->" + arr[coin]);
			lb1.setStyle("-fx-font-size: 25; -fx-text-fill: #FFF8D9; -fx-background-color:#d17979;"
					+ " -fx-padding: 10px; -fx-border-color: black; -fx-border-width: 2px;");
			lb1.setPrefSize(100, 80);

			Ogp.add(lb1, st, en);
			Ogp.setVgap(5);
			Ogp.setHgap(5);
			key--;
			en--;
			coin--;
		}
		st = Cdp.length;
		key = Cdp.length;
		coin = arr.length - 1;
		while (st > en && en == 0 && coin >= 0) {

			Label lb1 = new Label(String.valueOf(key - 1) + "->" + arr[coin]);
			lb1.setStyle("-fx-font-size: 25; -fx-text-fill: #FFF8D9; -fx-background-color: #d17979;"
					+ " -fx-padding: 10px; -fx-border-color: black; -fx-border-width: 2px;");
			lb1.setPrefSize(100, 80);

			Ogp.add(lb1, st, en);
			Ogp.setVgap(5);
			Ogp.setHgap(5);
			key--;
			st--;
			coin--;
		}
		for (int j = 0; j < Cdp.length; j++) {
			for (int k = 0; k < Cdp[j].length; k++) {
				str = String.valueOf(Cdp[j][k]);
				Label lb1 = new Label(str);
				lb1.setStyle("-fx-font-size: 25; -fx-text-fill: #FFF8D9; -fx-background-color: gold;"
						+ " -fx-padding: 10px; -fx-border-color: black; -fx-border-width: 2px;");
				lb1.setPrefSize(100, 80);

				Ogp.add(lb1, k + 1, j + 1);
				Ogp.setVgap(5);
				Ogp.setHgap(5);

			}

		}
		Ogp.setAlignment(Pos.CENTER);
		return Ogp;
	}

	public GridPane getGp() {
		return gp;
	}

	public int[][] getCdp() {
		return Cdp;
	}

	public void setCdp(int[][] cdp) {
		Cdp = cdp;
	}

	public int[] getArr() {
		return arr;
	}

	public void setArr(int[] arr) {
		this.arr = arr;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
		this.Cdp = new int[size][size];
		this.choise = new int[size][size];

	}

	public void setGp(GridPane gp) {
		this.gp = gp;
	}

}
