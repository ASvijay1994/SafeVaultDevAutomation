package day1;

public class MethodWithX_ReturnType2_Calling {
	
	
	static double getROI() {
		int p=55000,t=2;
		float r=5.5f;
		double roi=(p*r*t)/100;
		System.out.println("principle amount is:"+p);
		System.out.println("Duration is:"+t);
		return roi;
		
		
	}
	
	static double getROI(int p,int t,float r) {
		double roi=(p*r*t)/100;
		System.out.println("principle amount is:"+p);
		System.out.println("Duration is:"+t);
		System.out.println("Interest paid by you:"+roi);
		return roi;
	}
	
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
System.out.println("Program Starts");
MethodWithX_ReturnType2_Calling .getROI();
MethodWithX_ReturnType2_Calling .getROI(10,20,7.6f);
System.out.println("********** Using parameter *******");
int amount =95000;
float roi=4.5f;
int duaration=2;
double interest= getROI(amount,duaration,roi);
double finalAmount=amount+interest;
System.out.println("Total Amount paid by you:"+finalAmount);
	}

}
