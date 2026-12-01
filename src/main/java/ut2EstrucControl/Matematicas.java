package ut2EstrucControl;

public class Matematicas {
	public static int factorial(int num) {
		if(num == 0) {
			num = 1;
		}else {
			for(int i = num; i > 1; i--) {
				num = num * (i-1);
			}
		}
		return num;
	}
}
