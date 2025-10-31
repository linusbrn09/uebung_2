package h3;

public class H3_main {
	public static void main(String[] args) {
		int i = 5;
		int j = 12;
		int k = -10;
		if (i>j && i <= 200 && j<=100) {
			k = 1;
		}
		if (i>j && i > 200 && j<=100) {
			k = 2;
		}
		if (i>j && i > 200 && j>100) {
			k = 3;
		}
		if (i<=j && i <= 200 && j<=100) {
			k = 4;
		}
	}

}
