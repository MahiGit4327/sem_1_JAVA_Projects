 import java.util.*;
 
 class MoneyManagementSystem1{
	 
	 String name;
	 String password;
	 int total_in=0;
	 int total_ex=0;
	 int saving;
	 static int in_n;  //I want to use this variable in a static method
	 static int ex_n;
	 static int bu_n;
	 
	 void login(){
		 Scanner sc=new Scanner(System.in);
		 System.out.println("Enter your name");
		 name=sc.nextLine();
		 int number;
		 int alpha;
		 int symbol;
		 boolean b;
		 do{
		   System.out.println("Enter password");
		   password=sc.nextLine();
		   number=0;
		   alpha=0;
		   symbol=0;
		   b=true;
		   
		   if(password.length()!=4){
			   System.out.println("please enter 4 digit password");
			   b=false;
			   
		   }//end of if
		   else{
		       for(int i=0;i<password.length();i++){
			       if(password.charAt(i)>='0'&&password.charAt(i)<='9'){
				      number++; 
			       }//end of if
			       else if(password.charAt(i)>='a'&&password.charAt(i)<='z'){
				       alpha++;
			       }//end of else if
			       else{
				       symbol++;
			       }//end of else
		       }//end of for loop
		       if(number==2&&alpha==1&&symbol==1){
		           System.out.println("Login succcess");
			       b=true;
		       }//end of if
		       else{
			       System.out.println("please enter valid password");
				   b=false;
		       }//end of else
		   }//end of main else
		 }while(b==false);
		 
		 
	 }//end of login() method
	 
	 String[] income_category;
	 double[] income_amount;
	 String[] income_date;
	 
	 void setIncome(){
		 income_category=new String[in_n];
		 income_amount=new double[in_n];
		 income_date=new String[in_n];
		 
		 for(int i=0;i<in_n;i++){
		    Scanner sc=new Scanner(System.in);
		    System.out.println("Enter Income Category(e.g.,Checking,Saving)");
		    income_category[i]=sc.nextLine();
		    System.out.println("Enter Income Amount(enter only positive amount)");
		    income_amount[i]=sc.nextDouble();
		    sc.nextLine();
		    System.out.println("Enter Date(e.g.,date-month-year)");
	        income_date[i]=sc.nextLine();
		 }//end of for loop
			
	}//end of setIncome() method
	
	 String[] expanse_category;
	 double[] expanse_amount;
	 String[] expanse_date;	
	 
	 
	 void setExpense(){
		 expanse_category=new String[ex_n];
		 expanse_amount=new double[ex_n];
		 expanse_date=new String[ex_n];
		 
		 for(int i=0;i<ex_n;i++){
		    Scanner sc=new Scanner(System.in);
		 
		    System.out.println("Enter Expense Category(e.g.,Groceries,Bills)");
		    expanse_category[i]=sc.nextLine();
		    System.out.println("Enter Expense Amount(enter only positive amount)");
		    expanse_amount[i]=sc.nextDouble();
		    sc.nextLine();
		    System.out.println("Enter Date(e.g.,date-month-year)");
		    expanse_date[i]=sc.nextLine();	
			
			total_ex+=expanse_amount[i];
			
			System.out.println();
			System.out.println("Now, Your Money for expance is: " +(total_in-(saving+total_ex)));
			System.out.println("Now, Your Total Money with saving is: " +(total_in-total_ex));
			
			if(total_ex>(total_in-saving)){
				System.out.println("Now, you should not more expance money becuse your money is over for expance");
			}//end of if
		 }//end of for loop
		 
		 if(total_ex>total_in){
			 System.out.println("your dubt is:" +(total_ex-total_in));
		 }//end of if

	 }//end of setExpense() method
	 
	 void setSavings(){
		 Scanner sc=new Scanner(System.in);
		 for(int i=0;i<income_category.length;i++){
				total_in+=income_amount[i];
		 }//end of for loop
			System.out.println("how much saving amount you want to set from in " +total_in+ " Rupees income");
			saving=sc.nextInt();
	 }//end of setSaving() method
	 
	 void viewBalance(){
		 
		 System.out.println("Your balance is: " +(total_in-total_ex));
	 }//end of viewBalance() method
	 
	 String[] budget_category;
	 double[] budget_amount;
	 
	 void setBudget(){
		 budget_category=new String[bu_n];
	     budget_amount=new double[bu_n];
		 
		 for(int i=0;i<bu_n;i++){
		    Scanner sc=new Scanner(System.in);
		 
		    System.out.println("Enter Budget Category(e.g.,Groceries,Entertainment)");
		    budget_category[i]=sc.nextLine();
		    System.out.println("Enter Budget Limit(enter only positive amount)");
		    budget_amount[i]=sc.nextDouble();
		 }//end of for loop
		
	 }//end of setBudget() method
	 
	 void showReport(MoneyManagementSystem1 m1){
		 Scanner sc=new Scanner(System.in);
		 
		 System.out.println();
		 System.out.println("Your income is:");
		 for(int i=0;i<income_category.length;i++){
		 System.out.println(income_date[i]+ " | Income | " +income_category[i]+ " | " +income_amount[i]);
		 }//end of for loop
		 System.out.println("Your Total income is : " +total_in);
		 
		 System.out.println();
		 System.out.println("Your Expanse is:");
		 for(int j=0;j<expanse_category.length;j++){
		 		 System.out.println(expanse_date[j]+ " | Expanse | " +expanse_category[j]+ " | " 
				 +expanse_amount[j]);
		 }//end of for loop
		 System.out.println("Your Total Expanse is : " +total_ex);
		 
	}//end of showReport() method
	 
	 void budgetStatus(MoneyManagementSystem1 m1){
		 
		 for(int i=0;i<expanse_category.length;i++){
			 for(int j=0;j<budget_category.length;j++){
				 
				
				 if(expanse_category[i].equals(budget_category[j])){
			 
			          if(expanse_amount[i]>budget_amount[j]){
				          System.out.println("Your Expanse amount for " +expanse_category[i]+ "is more than set budget by you.");
				          System.out.println("you should have decrease your Expanse for " +expanse_category[i]+ ".");
			          }//end of if
			 
			          else{
				          System.out.println("Don't worry your budget is well manage for " +expanse_category[i]);
			          }//end of else
					  break;
		         }//end of main if
				 else{
					 System.out.println("Not set any buget for " +expanse_category[i]);
				 }//end of else
			 }//end of second for loop
		 }//end of first for loop
		 
		 
	 } //end of budget_Status() method
	 
	public static void main(String[] args){
		
		Scanner sc=new Scanner(System.in);
		MoneyManagementSystem1 m1=new MoneyManagementSystem1();
		System.out.println("Money Management System");
		System.out.println();
		
		m1.login();

		boolean b=true;
		
		do{
			
		b=true;	
		System.out.println("please select any option");
		System.out.println("1.Add Income");
		System.out.println("2.Add saving");
		System.out.println("3.Add Expense");
		System.out.println("4.View Balances");
		System.out.println("5.Set Budget");
		System.out.println("6.Show Reports");
		System.out.println("7.Check Budget Status");
		System.out.println("8.Exit");
		
		int choice=sc.nextInt();
		sc.nextLine();
		
		switch(choice){
			
			case 1:
			System.out.println("how many income category you want to store(enter positive number)");
		    in_n=sc.nextInt();
			m1.setIncome();
			b=false;
			break;
		
			case 2:
            m1.setSavings();
			b=false;
			break;
			
			case 3:
			System.out.println("how many expance category you want to store(enter positive number)");
		    ex_n=sc.nextInt();
            m1.setExpense();
			b=false;
			break;
			
			case 4:
			m1.viewBalance();
			b=false;
			break;
			
			case 5:
			System.out.println("how many budget category you want to set(enter positive number)");
		    bu_n=sc.nextInt();
			m1.setBudget();
			b=false;
			break;
			
			case 6:
			m1.showReport(m1);
			b=false;
			break;
			
			case 7:
			m1.budgetStatus(m1);
			b=false;
			break;
			
			case 8:
			System.out.println("Thank you for visit. GOOD BY...");
			b=true;
			
			default:
			System.out.println("please enter valid number between 1 to 8");
			b=false;
			
			
		}//end of switch
		}while(b==false);
	}//end of psvm method
 }//end of class