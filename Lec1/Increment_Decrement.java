package Lec1;

public class Increment_Decrement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int n = 89;
//		System.out.println(n++);// n = n + 1;
//		System.out.println(n);

		int x = 6;
//		System.out.println(--x);// x = x - 1;
//		System.out.println(x);
//		int a = x++ + --x + x--;// 18
//		int a = --x - --x + x-- + ++x; // 9

		int a = x++ - ++x + --x;

		System.out.println(a);

	}

}
