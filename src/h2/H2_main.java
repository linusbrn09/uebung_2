package h2;

public class H2_main {
	public static void main(String[] args)
	{
		int i = 2;
		int j = 12;
		int k = 52;
		int min = 1;
		int max = 1;
		
		if (i >j && i >k) {
			max = i;
		}
		if (j >i && j >k) {
			max = j;
		}
		if (k >j && k >i) {
			max = k;
		}
		if (i<j && i<k) {
			min = i;
		}
		if (j<i && j<k) {
			min = j;
		}
		if (k<j && k<i) {
			min = k;
		}
	}
}
