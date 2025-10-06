import java.util.Scanner;
public class CheckAlcApp {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		DrinkServiceCheck drink = new DrinkServiceCheck();
		String title = drink.showTitle();
		System.out.println(title);
		
		System.out.println("生まれた西暦を入力してください");
		int year = sc.nextInt();
		sc.nextLine();
		int age = drink.ageCalc(year);
		System.out.println("今年は"+ age +"歳になる年です");
		
				
	//運転
		System.out.println("本日、運転をしているか回答してください");
		System.out.println("はい(Y)  または  いいえ(N)");
		
		String driver = sc.nextLine();
		
		boolean AlcServe = drink.lastCheck(age,driver);
		
		if( AlcServe==true ) {
			System.out.println("アルコール飲料の提供ができます");
			
		}else {
			System.out.println("ソフトドリンクのみ提供ができます");
		}
		
		
		
	}
	
	

}
