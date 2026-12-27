package Lec1;

public class Lotter_Game2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 981;
		if (n >= 100 && n <= 200) {
			System.out.println("Bike");
			if(n<=171) {
				System.out.println("Hero");
			}
			else {
				System.out.println("KTM");
			}
		} 
		else if (n >= 282 && n <= 473) {
			System.out.println("MacBook");
			if(n<=343) {
				System.out.println("M1");
			}
			else {
				System.out.println("M2");
			}
		} 
		else if (n >= 50 && n <= 93) {
			System.out.println("Cycle");
			if(n<=72) {
				System.out.println("ATLAS");
			}
			else {
				System.out.println("AVON");
			}
		} 
		else if (n >= 789 && n <= 989) {
			System.out.println("Kurkure");
			if(n<=893) {
				System.out.println("Red Kurkure");
			}
			else {
				System.out.println("Green Kurkure");
			}
		} 
		else {
			System.out.println("Happy BirthDay!!");
		}
	}

}
