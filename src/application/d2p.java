package application;

public class d2p {
	int arr[];
	int size;
	int player1, player2;
	String Choise1,Choise2;

	public String getChoise1() {
		return Choise1;
	}

	public void setChoise1(String choise1) {
		Choise1 = choise1;
	}

	public String getChoise2() {
		return Choise2;
	}

	public void setChoise2(String choise2) {
		Choise2 = choise2;
	}

	public d2p() {

	}

	public d2p(int[] aray, int n) {
		arr = new int[n];
		this.arr = aray;
		this.size = n;
		player1=0;
		player1=0;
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
	}

	public int getPlayer1() {
		return player1;
	}

	public void setPlayer1(int player1) {
		this.player1 = player1;
	}

	public int getPlayer2() {
		return player2;
	}

	public void setPlayer2(int player2) {
		this.player2 = player2;
	}
	
	

}
