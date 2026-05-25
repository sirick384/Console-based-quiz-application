import java.util.Scanner;

public class quiz_tried {
	Scanner sc=new Scanner(System.in);
	int amount=0;
	int lifeline=3;
	int ff=1;
	int ap=1;
	int skip=1;
	boolean usedff=false;
	boolean usedap=false;
	boolean usedskip=false;
	int cur_amount = 0;
	int safe_amount=0;
	//int safe_amount1=0;
	public void question1() {
		System.out.println("Q1. Who invented Java?");
		System.out.println("Enter your choice:");
		System.out.println("1.James Gosling");
		System.out.println("2.Bjarne Stroustrup");
		System.out.println("3.Dennis Ritchie");
		System.out.println("4.Tim Berners-Lee");
		System.out.println("5.Lifeline");
		System.out.println("6.Quit");
		int useropt=sc.nextInt();
		if(useropt==1) {
			System.out.println("Yayy!! Your answer is correct!..");
			amount=amount+1000;
			System.out.println("Your earned money is "+amount);
		}
		else if(useropt==5){
			System.out.println("Choose lifeline");
			System.out.println("1.50-50\n 2.Audience Poll\n 3.Skip");
			if(lifeline>0) {
				int ll=sc.nextInt();
				if(ll==1) {
					if(usedff) {
						System.out.println("Already used.");
						return;
					}
					usedff=true;
					lifeline--;
					
					System.out.println("1.James Gosling\n 2.Bjarne Stroustrup");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==1) {
						System.out.println("Yayy!! Your answer is correct!..");
						amount=amount+1000;
						System.out.println("Your earned money is "+amount);
					}
					else {
						System.out.println("Wrong answer..");
						amount=0;
						System.out.println("Your earned money is "+amount);
						System.exit(1);
					}
				}
				else if(ll==2) {
					if(usedap) {
						System.out.println("Already used.");
						return;
					}
					usedap=true;
					lifeline--;
					System.out.println("1.James Gosling--->70%\n 2.Bjarne Stroustrup--->10%\n 3.Dennis Ritchie--->10%\n 4.Tim Berners-Lee--->10%");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==1) {
						System.out.println("Yayy!! Your answer is correct!..");
						amount=amount+1000;
						System.out.println("Your earned money is "+amount);
					}
					else {
						System.out.println("Wrong answer..");
						amount=0;
						System.out.println("Your earned money is 0");
						System.exit(1);
					}
				}
				else if(ll==3) {
					if(usedskip) {
						System.out.println("Already used.");
						return;
					}
					usedskip=true;
					lifeline--;
					return;
				}
				
			}
		}else if(useropt==6) {
			System.out.println("Exit from this game..");
			System.out.println("Your earned money is "+amount);
			System.exit(1);
		}
		else {
		
			System.out.println("Wrong answer..");
			System.out.println("Your earned money is 0");
			System.exit(1);
		}
	System.out.println("----------------------------");	
	}
		
		
	public void question2() {
		System.out.println("Q2. what is JRE");
		System.out.println("Enter your choice:");
		System.out.println("1.James runtime");
		System.out.println("2.Janardhan run envy");
		System.out.println("3.Java Runtime Environment");
		System.out.println("4.Jadeja Run Environemnt");
		System.out.println("5.Lifeline");
		System.out.println("6.Quit");
		int useropt=sc.nextInt();
		if(useropt==3) {
			System.out.println("Yayy!! Your answer is correct!..");
			amount=amount+1000;
			System.out.println("Your earned money is "+amount);
		}
		else if(useropt==5){
			System.out.println("Choose lifeline");
			System.out.println("1.50-50\n 2.Audience Poll\n 3.Skip");
			if(lifeline>0) {
				int ll=sc.nextInt();
				if(ll==1) {
					if(usedff) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question2();
						return;
					}
					usedff=true;
					lifeline--;
					
					System.out.println("1.Jadeja Run Environment\n 2.Java Runtime Environment");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==2) {
						System.out.println("Yayy!! Your answer is correct!..");
						amount=amount+1000;
						System.out.println("Your earned money is: "+amount);
					}
					else {
						System.out.println("Wrong answer..");
						System.out.println("Your earned money is 0");
						System.exit(1);
					}
				}
				else if(ll==2) {
					if(usedap) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question2();
						return;
					}
					usedap=true;
					lifeline--;
					
					System.out.println("1.James runtime--->10%\n 2.Janardhan run envy--->10%\n 3.Java Runtime Environment--->70%\n 4.Jadeja Run Environment--->10%");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==3) {
						System.out.println("Yayy!! Your answer is correct!..");
						amount=amount+1000;
						System.out.println("Your earned money is: "+amount);
					}
					else {
						System.out.println("Wrong answer..");
						System.out.println("Your earned money is 0");
						System.exit(1);
					}
				}
				else if(ll==3) {
					if(usedskip) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question2();
						
					}
					usedskip=true;
					lifeline--;
					return;
				}
			}
		}else if(useropt==6) {
			System.out.println("Exit from this game..");
			System.out.println("Your earned money is "+amount);
			System.exit(1);
		}
		else {
		
			System.out.println("Wrong answer..");
			System.out.println("Your earned money is 0");
			System.exit(1);
		}
		System.out.println("-----------------------");
	}
	public void question3() {
		System.out.println("Q3.GQT full form?");
		System.out.println("Enter your choice:");
		System.out.println("1.Quest Tech");
		System.out.println("2.Global Quest technologies");
		System.out.println("3.Global Quest Tech");
		System.out.println("4.Narendra Reddy G.R.");
		System.out.println("5.Lifeline");
		System.out.println("6.Quit");
		int useropt=sc.nextInt();
		if(useropt==2) {
			System.out.println("Yayy!! Your answer is correct!..");
			amount=amount+1000;
			System.out.println("Your earned money is "+amount);
		}
		else if(useropt==5){
			System.out.println("Choose lifeline");
			System.out.println("1.50-50\n 2.Audience Poll\n 3.Skip");
			if(lifeline>0) {
				int ll=sc.nextInt();
				if(ll==1) {
					if(usedff) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question3();
						return;
					}
					usedff=true;
					lifeline--;
					System.out.println("2.Global Quest technologies\n3.Global Quest Tech");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==2) {
						System.out.println("Yayy!! Your answer is correct!..");
						amount=amount+1000;
						System.out.println("Your earned money is "+amount);
					}
					else {
						System.out.println("Wrong answer..");
						System.out.println("Your earned money is 0");
						System.exit(1);
					}
				}
				else if(ll==2) {
					if(usedap) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question3();
						return;
					}
					usedap=true;
					lifeline--;
					System.out.println("1.Quest Tech--->5%\n 2.Global Quest technologies--->70%\n 3.Global Quest Tech--->20%\n 4.Narendra reddy G.R.--->5%");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==2) {
						System.out.println("Yayy!! Your answer is correct!..");
						amount=amount+1000;
						System.out.println("Your earned money is "+amount);
					}
					else {
						System.out.println("Wrong answer..");
						System.out.println("Your earned money is 0");
						System.exit(1);
					}
				}
				else if(ll==3) {
					if(usedskip) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question3();
					}
					usedskip=true;
					lifeline--;
					return;
				}
				
			}
		}else if(useropt==6) {
			System.out.println("Exit from this game..");
			System.out.println("Your earned money is "+amount);
			System.exit(1);
		}
		else {
		
			System.out.println("Wrong answer..");
			System.out.println("Your earned money is 0");
			System.exit(1);
		}
		System.out.println("---------------------------");
	}
	public void question4() {
		System.out.println("Q4.which state is called pink city in india?");
		System.out.println("Enter your choice:");
		System.out.println("1.Jaipur");
		System.out.println("2.Jodhpur");
		System.out.println("3.Delhi");
		System.out.println("4.Banglore");
		System.out.println("5.Lifeline");
		System.out.println("6.Quit");
		int useropt=sc.nextInt();
		if(useropt==1) {
			System.out.println("Yayy!! Your answer is correct!..");
			amount=amount+1000;
			System.out.println("Your earned money is "+amount);
		}
		else if(useropt==5){
			System.out.println("Choose lifeline");
			System.out.println("1.50-50\n2.Audience Poll\n3.Skip");
			if(lifeline>0) {
				int ll=sc.nextInt();
				if(ll==1) {
					if(usedff) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question4();
						return;
					}
					usedff=true;
					lifeline--;
					System.out.println("1.Jaipur\n 2.Jodhpur");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==1) {
						System.out.println("Yayy!! Your answer is correct!..");
						amount=amount+1000;
						System.out.println("Your earned money is "+amount);
					}
					else {
						System.out.println("Wrong answer..");
						System.out.println("Your earned money is 0");
						System.exit(1);
					}
				}
				else if(ll==2) {
					if(usedap) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question4();
						return;
					}
					usedap=true;
					lifeline--;
					System.out.println("1.Jaipur--->70%\n 2.Jodhpur--->10%\n 3.Delhi--->10%\n 4.Banglore--->10%");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==1) {
						System.out.println("Yayy!! Your answer is correct!..");
						amount=amount+1000;
						System.out.println("Your earned money is "+amount);
					}
					else {
						System.out.println("Wrong answer..");
						System.out.println("Your earned money is 0");
						System.exit(1);
					}
				}
				else if(ll==3) {
					if(usedskip) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question4();
					}
					usedskip=true;
					lifeline--;
					return;
				}
			}
		}else if(useropt==6) {
			System.out.println("Exit from this game..");
			System.out.println("Your earned money is "+amount);
			System.exit(1);
		}
		else {
		
			System.out.println("Wrong answer..");
			System.out.println("Your earned money is 0");
			System.exit(1);
		}
		System.out.println("---------------------------");
	}
	public void question5() {
		System.out.println("Q5. Who is PM of INDIA?");
		System.out.println("Enter your choice:");
		System.out.println("1.Narendra Modi");
		System.out.println("2.Rahul gandhi");
		System.out.println("3.Dennis Ritchie");
		System.out.println("4.Siddramayya");
		System.out.println("5.Lifeline");
		System.out.println("6.Quit");
		int useropt=sc.nextInt();
		if(useropt==1) {
			System.out.println("Yayy!! Your answer is correct!..");
			amount=amount+1000;
			System.out.println("Your earned money is "+amount);
		}
		else if(useropt==5){
			System.out.println("Choose lifeline");
			System.out.println("1.50-50\n 2.Audience Poll\n 3.Skip");
			if(lifeline>0) {
				int ll=sc.nextInt();
				if(ll==1) {
					if(usedff) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question5();
						return;
					}
					usedff=true;
					lifeline--;
					System.out.println("1.Narendra Modi\n 2.Siddramayya");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==1) {
						System.out.println("Yayy!! Your answer is correct!..");
						amount=amount+1000;
						System.out.println("Your earned money is "+amount);
					}
					else {
						System.out.println("Wrong answer..");
						System.out.println("Your earned money is 0");
						System.exit(1);
					}
				}
				else if(ll==2) {
					if(usedap) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question5();
						return;
					}
					usedap=true;
					lifeline--;
					System.out.println("1.Narendra Modi--->70%\n 2.Rahul Gandhi--->10%\n 3.Dennis Ritchie--->10%\n 4.Siddramayya--->10%");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==1) {
						System.out.println("Yayy!! Your answer is correct!..");
						amount=amount+1000;
						System.out.println("Your earned money is "+amount);
					}
					else {
						System.out.println("Wrong answer..");
						System.out.println("Your earned money is 0");
						System.exit(1);
					}
				}
				else if(ll==3) {
					if(usedskip) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question5();
					}
					usedskip=true;
					lifeline--;
					return;
				}	
			}
		}else if(useropt==6) {
			System.out.println("Exit from this game..");
			System.out.println("Your earned money is "+amount);
			System.exit(1);
		}
		else {
		
			System.out.println("Wrong answer..");
			System.out.println("Your earned money is 0");
			System.exit(1);
		}
		System.out.println("----------------------");
	}
	
	public void question6() {
		cur_amount=amount;
		System.out.println("Q6. When is Durandar 2 is released?");
		System.out.println("Enter your choice:");
		System.out.println("1.22nd March");
		System.out.println("2.20th March");
		System.out.println("3.17th March");
		System.out.println("4.19th March");
		System.out.println("5.Lifeline");
		System.out.println("6.Quit");
		int useropt=sc.nextInt();
		if(useropt==4) {
			System.out.println("Yayy!! Your answer is correct!..");
			cur_amount=cur_amount+1000;
			System.out.println("Your earned money is "+cur_amount);
		}
		else if(useropt==5){
			System.out.println("Choose lifeline");
			System.out.println("1.50-50\n 2.Audience Poll\n 3.Skip");
			if(lifeline>0) {
				int ll=sc.nextInt();
				if(ll==1) {
					if(usedff) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question6();
						return;
					}
					usedff=true;
					lifeline--;
					System.out.println("1.22nd March\n 4.19th March");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==4) {
						System.out.println("Yayy!! Your answer is correct!..");
						cur_amount=cur_amount+1000;
						System.out.println("Your earned money is "+cur_amount);
					}
					else {
						System.out.println("Wrong answer..");
						System.out.println("Your earned money is "+amount);
						System.exit(1);
					}
				}
				else if(ll==2) {
					if(usedap) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question6();
						return;
					}
					usedap=true;
					lifeline--;
					System.out.println("1.22nd March--->10%\n 2.20th March--->10%\n 3.17th March--->10%\n 4.19th March--->70%");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==4) {
						System.out.println("Yayy!! Your answer is correct!..");
						cur_amount=cur_amount+1000;
						System.out.println("Your earned money is "+cur_amount);
					}
					else {
						System.out.println("Wrong answer..");
						System.out.println("Your earned money is "+amount);
						System.exit(1);
					}
				}
				else if(ll==3) {
					if(usedskip) {
						System.out.println("Already used.");
						System.out.println("----------------------");
						question6();
					}
					usedskip=true;
					lifeline--;
					return;
				}	
			}
		}else if(useropt==6) {
			System.out.println("Exit from this game..");
			System.out.println("Your earned money is "+cur_amount);
			System.exit(1);
		}
		else {
		
			System.out.println("Wrong answer..");
			System.out.println("Your earned money is "+amount);
			System.exit(1);
		}
		System.out.println("--------------------------");
	}
	public void question7() {
		System.out.println("Q7. Who is Current President of INDIA?");
		System.out.println("Enter your choice:");
		System.out.println("1.Pranab Mukharji");
		System.out.println("2.Ram Nath Kovind");
		System.out.println("3.Prathibha Patil");
		System.out.println("4.Draupadi Murmu");
		System.out.println("5.Lifeline");
		System.out.println("6.Quit");
		int useropt=sc.nextInt();
		if(useropt==4) {
			System.out.println("Yayy!! Your answer is correct!..");
			cur_amount=cur_amount+1000;
			System.out.println("Your earned money is "+cur_amount);
		}
		else if(useropt==5){
			System.out.println("Choose lifeline");
			System.out.println("1.50-50\n 2.Audience Poll\n 3.Skip");
			if(lifeline>0) {
				int ll=sc.nextInt();
				if(ll==1) {
					if(usedff) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question7();
						return;
					}
					usedff=true;
					lifeline--;
					System.out.println("2.Ram Nath kovind\n 4.Draupadi Murmu");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==4) {
						System.out.println("Yayy!! Your answer is correct!..");
						cur_amount=cur_amount+1000;
						System.out.println("Your earned money is "+cur_amount);
					}
					else {
						System.out.println("Wrong answer..");
						System.out.println("Your earned money is "+amount);
						System.exit(1);
					}
				}
				else if(ll==2) {
					if(usedap) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question7();
						return;
					}
					usedap=true;
					lifeline--;
					System.out.println("1.Pranab Mukharji--->5%\n 2.Ram Nath Kovind--->10%\n 3.Prathibha Patil--->5%\n 4.Draupadi Murmu--->80%");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==4) {
						System.out.println("Yayy!! Your answer is correct!..");
						cur_amount=cur_amount+1000;
						System.out.println("Your earned money is "+cur_amount);
					}
					else {
						System.out.println("Wrong answer..");
						System.out.println("Your earned money is "+amount);
						System.exit(1);
					}
				}
				else if(ll==3) {
					if(usedskip) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question7();
					}
					usedskip=true;
					lifeline--;
					return;
				}
			}
		}else if(useropt==6) {
			System.out.println("Exit from this game..");
			System.out.println("Your earned money is "+cur_amount);
			System.exit(1);
		}
		else {
		
			System.out.println("Wrong answer..");
			System.out.println("Your earned money is 5000");
			System.exit(1);
		}
		System.out.println("--------------------------");
	}
	
	public void question8() {
		
		System.out.println("Q8.Who is Chota Bheem's best friend");
		System.out.println("Enter your choice:");
		System.out.println("1.Chutki");
		System.out.println("2.Jaggu");
		System.out.println("3.Raju");
		System.out.println("4.Khalia");
		System.out.println("5.Lifeline");
		System.out.println("6.Quit");
		int useropt=sc.nextInt();
		if(useropt==1) {
			System.out.println("Yayy!! Your answer is correct!..");
			cur_amount=cur_amount+1000;
			System.out.println("Your earned money is "+cur_amount);
		}
		else if(useropt==5){
			System.out.println("Choose lifeline");
			System.out.println("1.50-50\n 2.Audience Poll\n 3.Skip");
			if(lifeline>0) {
				int ll=sc.nextInt();
				if(ll==1) {
					if(usedff) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question8();
						return;
					}
					usedff=true;
					lifeline--;
					System.out.println("1.Chutki\n 2.Jaggu");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==1) {
						System.out.println("Yayy!! Your answer is correct!..");
						cur_amount=cur_amount+1000;
						System.out.println("Your earned money is "+cur_amount);
					}
					else {
						System.out.println("Wrong answer..");
						System.out.println("Your earned money is "+amount);
						System.exit(1);
					}
				}
				else if(ll==2) {
					if(usedap) {
						System.out.println("Already used");
						System.out.println("----------------------");
						question8();
						return;
					}
					usedap=true;
					lifeline--;
					System.out.println("1.Chutki--->70%\n 2.Jaggu--->10%\n 3.Raju--->10%\n 4.Khalia--->10%");
					System.out.println("Enter your choice:");
					useropt=sc.nextInt();
					if(useropt==1) {
						System.out.println("Yayy!! Your answer is correct!..");
						cur_amount=cur_amount+1000;
						System.out.println("Your earned money is "+cur_amount);
					}
					else {
						System.out.println("Wrong answer..");
						System.out.println("Your earned money is "+amount);
						System.exit(1);
					}
				}
				else if(ll==3) {
					if(usedskip) {
						System.out.println("Already used");
						System.out.println("------------------------");
						question8();
					}
					usedskip=true;
					lifeline--;
					return;
				}	
			}
		}else if(useropt==6) {
			System.out.println("Exit from this game..");
			System.out.println("Your earned money is "+cur_amount);
			System.exit(1);
		}
		else {
		
			System.out.println("Wrong answer..");
			System.out.println("Your earned money is "+amount);
			System.exit(1);
		}
		System.out.println("-------------------------");
	}
	
	public void question9() {
		safe_amount=cur_amount;
		System.out.println("Q9.Who is iphone's voice Assistant?");
		System.out.println("Enter your choice:");
		System.out.println("1.Alexa");
		System.out.println("2.Siri");
		System.out.println("3.Mari");
		System.out.println("4.Kuri");
		System.out.println("5.Lifeline");
		System.out.println("6.Quit");
		int useropt=sc.nextInt();
		if(useropt==2) {
			System.out.println("Yayy!! Your answer is correct!..");
			safe_amount=safe_amount+1000;
			System.out.println("Your earned money is "+safe_amount);
		}
		else if(useropt==5) {
			System.out.println("Lifeline cannot be used after Question 8");
			System.out.println("--------------------------");
			question9();
		}
		else if(useropt==6) {
			System.out.println("Exit from this game..");
			System.out.println("Your earned money is "+safe_amount);
			System.exit(1);
		}
		else {
			System.out.println("Wrong answer..");
			System.out.println("Your earned money is "+cur_amount);
			System.exit(1);
		}
		System.out.println("----------------------------");
	}
	
	public void question10() {
		System.out.println("Q10.Which is the capital city of INDIA");
		System.out.println("Enter your choice:");
		System.out.println("1.Banglore");
		System.out.println("2.Mysore");
		System.out.println("3.Shivamogga");
		System.out.println("4.Delhi");
		System.out.println("5.Lifeline");
		System.out.println("6.Quit");
		int useropt=sc.nextInt();
		if(useropt==4) {
			System.out.println("Yayy!! Your answer is correct!..");
			safe_amount=safe_amount+1000;
			System.out.println("Your earned money is "+safe_amount);
		}
		else if(useropt==5) {
			System.out.println("Lifeline cannot be used after Question 8");
			System.out.println("-----------------------------");
			question10();
		}
		else if (useropt==6) {
			System.out.println("Exit from this game..");
			System.out.println("Your earned money is "+safe_amount);
			System.exit(1);
		}
		else {
			System.out.println("Wrong answer..");
			System.out.println("Your earned money is "+cur_amount);
			System.exit(1);
		}
		System.out.println("--------------------------");
	}
	
	public static void main(String[] args) {
			quiz_tried q=new quiz_tried();
			q.question1();
			q.question2();
			q.question3();
			q.question4();
			q.question5();
			q.question6();
			q.question7();
			q.question8();
			q.question9();
			q.question10();

		}	
}
