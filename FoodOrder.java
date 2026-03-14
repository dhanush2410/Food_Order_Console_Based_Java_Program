import java.util.*;
class FoodOrder
{
	static Scanner sc = new Scanner(System.in);
	public static void main(String[] args) throws Exception
	{
		boolean exit = true;
		do
		{
		//create the food court
		System.out.println("\t\t----------------------------- WELCOME TO DHANUSH FOOD HUB ----------------------------");
		Thread.sleep(500);
		System.out.println("\t\tSHOP LIST: ");
		Thread.sleep(500);
		System.out.println("\t\t1.A2B\n\t\t2.Nahdi Mandi\n\t\t3.SS Biriyani\n\t\t4.Exit");
		System.out.println("\t\t--------------------------------------------------------------------------------------");
		Thread.sleep(500);
		System.out.print("\t\tEnter the shop: ");
		int shop = sc.nextInt();
		switch (shop)
		{
//A2B SHOP
		case 1->
		{//A2B shop
			Thread.sleep(1000);
			System.out.println("\t\t----------------------------------- WELCOME TO A2B -----------------------------------");
			Thread.sleep(500);
			System.out.println("\t\tMenu of A2B:   \t\tPrice");
			System.out.println("\t\t1.Idly         \t\t30");
			System.out.println("\t\t2.Pongal       \t\t45");
			System.out.println("\t\t3.Poori        \t\t40");
			System.out.println("\t\t--------------------------------------------------------------------------------------");
			Thread.sleep(500);
			System.out.print("\t\tOrder the food: ");
			int order_food = sc.nextInt();//ordering food
			switch (order_food)
			{
			case 1->
			{//Idly
				Thread.sleep(500);
				System.out.print("\t\tEnter the Quantity: ");
				int quantity = sc.nextInt();
			    double bill = quantity*30;
				Thread.sleep(500);
				System.out.println("\t\tTotal amount: "+bill);
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				Thread.sleep(500);
				System.out.println("\t\tOrder Confirmation: ");
				System.out.println("\t\t1.Order\n\t\t2.Cancel");
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				Thread.sleep(500);
				System.out.print("\t\tEnter here: ");
				int confirmation = sc.nextInt();
				if (confirmation == 1)
				{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					Thread.sleep(500);
					System.out.print("\t\tRedirect to payment gateway");
					System.out.print(".");
					Thread.sleep(100);
					System.out.print(".");
					Thread.sleep(200);
					System.out.print(".");
					Thread.sleep(350);
					System.out.print(".");
					Thread.sleep(400);
					System.out.println(".");
					System.out.println("\t\t1.G-Pay\n\t\t2.Phone-Pay");
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					Thread.sleep(500);
					System.out.print("\t\tEnter Paymet Way: ");
					int way = sc.nextInt();
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					switch (way)
					{
					case 1->
					{//G-pay
						Thread.sleep(500);
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							Thread.sleep(500);
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp)
							{
								Thread.sleep(500);
								System.out.println("\t\tPaymet Successful\n\t\tOrder Placed.");
							}
							else{
								System.out.println("\t\tPayment FailedOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}
						
						
					}
					case 2->
					{//Phone-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							Thread.sleep(500);
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							Thread.sleep(500);
							if(otp == user_otp)
							{
								System.out.println("\t\tPayment Successful\n\t\tOrder Placed.");
							}
							else
							{
								System.out.println("\t\tPayment Failed\n\t\tOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}					
					 }
					 default ->
			         {
			            System.out.println("\t\t--------------------------------------------------------------------------------------");
				        System.out.println("\t\tInvalid output");
						System.out.print("\t\tTry Again");
						System.out.print(".");
				     	Thread.sleep(100);
					    System.out.print(".");
				    	Thread.sleep(200);
				     	System.out.print(".");
				    	Thread.sleep(350);
				     	System.out.print(".");
					    Thread.sleep(400);
					    System.out.println(".");
			         }
				  }
					
				}
				else if (confirmation == 2)
				{
					System.out.println("\t\tYour Order Cancelled successfully");
				}
				else{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
				    System.out.println("\t\tInvalid output");
					System.out.print("\t\tTry Again");
					System.out.print(".");
				    Thread.sleep(100);
				    System.out.print(".");
			    	Thread.sleep(200);
			     	System.out.print(".");
			    	Thread.sleep(350);
			     	System.out.print(".");
					Thread.sleep(400);
				    System.out.println(".");
				}
			}
			case 2->
			{//Pongal
				System.out.print("\t\tEnter the Quantity: ");
				int quantity = sc.nextInt();
			    double bill = quantity*45;
				System.out.println("\t\tTotal amount: "+bill);
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.println("\t\tOrder Confirmation: ");
				System.out.println("\t\t1.Order\n\t\t2.Cancel");
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.print("\t\tEnter here: ");
				int confirmation = sc.nextInt();
				if (confirmation == 1)
				{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.print("\t\tRedirect to payment gateway");
					System.out.print(".");
					Thread.sleep(100);
					System.out.print(".");
					Thread.sleep(200);
					System.out.print(".");
					Thread.sleep(350);
					System.out.print(".");
					Thread.sleep(400);
					System.out.println(".");
					System.out.println("\t\t1.G-Pay\n\t\t2.Phone-Pay");
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.print("\t\tEnter Paymet Way: ");
					int way = sc.nextInt();
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					switch (way)
					{
					case 1->
					{//G-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp){
								System.out.println("\t\tPaymet Successful\n\t\tOrder Placed.");
							}
							else{
								System.out.println("\t\tPayment FailedOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}
						
						
					}
					case 2->
					{//Phone-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp)
							{
								System.out.println("\t\tPayment Successful\n\t\tOrder Placed.");
							}
							else
							{
								System.out.println("\t\tPayment Failed\n\t\tOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}					
					 }	
					 default ->
			         {
			            System.out.println("\t\t--------------------------------------------------------------------------------------");
				        System.out.println("\t\tInvalid output");
						System.out.print("\t\tTry Again");
						System.out.print(".");
				     	Thread.sleep(100);
					    System.out.print(".");
				    	Thread.sleep(200);
				     	System.out.print(".");
				    	Thread.sleep(350);
				     	System.out.print(".");
					    Thread.sleep(400);
					    System.out.println(".");
			         }
				  }
					
				}
				else if (confirmation == 2)
				{
					System.out.println("\t\tYour Order Cancelled successfully");
				}
				else{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
				    System.out.println("\t\tInvalid output");
					System.out.print("\t\tTry Again");
					System.out.print(".");
				    Thread.sleep(100);
				    System.out.print(".");
			    	Thread.sleep(200);
			     	System.out.print(".");
			    	Thread.sleep(350);
			     	System.out.print(".");
					Thread.sleep(400);
				    System.out.println(".");
				}
			}
			case 3->
			{//Poori
				System.out.print("\t\tEnter the Quantity: ");
				int quantity = sc.nextInt();
			    double bill = quantity*40;
				System.out.println("\t\tTotal amount: "+bill);
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.println("\t\tOrder Confirmation: ");
				System.out.println("\t\t1.Order\n\t\t2.Cancel");
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.print("\t\tEnter here: ");
				int confirmation = sc.nextInt();
				if (confirmation == 1)
				{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.print("\t\tRedirect to payment gateway");
					System.out.print(".");
					Thread.sleep(100);
					System.out.print(".");
					Thread.sleep(200);
					System.out.print(".");
					Thread.sleep(350);
					System.out.print(".");
					Thread.sleep(400);
					System.out.println(".");
					System.out.println("\t\t1.G-Pay\n\t\t2.Phone-Pay");
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.print("\t\tEnter Paymet Way: ");
					int way = sc.nextInt();
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					switch (way)
					{
					case 1->
					{//G-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp){
								System.out.println("\t\tPaymet Successful\n\t\tOrder Placed.");
							}
							else{
								System.out.println("\t\tPayment FailedOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}
						
						
					}
					case 2->
					{//Phone-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp)
							{
								System.out.println("\t\tPayment Successful\n\t\tOrder Placed.");
							}
							else
							{
								System.out.println("\t\tPayment Failed\n\t\tOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}					
					 }	
					 default ->
			         {
			            System.out.println("\t\t--------------------------------------------------------------------------------------");
				        System.out.println("\t\tInvalid output");
						System.out.print("\t\tTry Again");
						System.out.print(".");
				     	Thread.sleep(100);
					    System.out.print(".");
				    	Thread.sleep(200);
				     	System.out.print(".");
				    	Thread.sleep(350);
				     	System.out.print(".");
					    Thread.sleep(400);
					    System.out.println(".");
			         }
				  }
					
				}
				else if (confirmation == 2)
				{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.println("\t\tYour Order Cancelled successfully");
				}
				else{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
				    System.out.println("\t\tInvalid output");
					System.out.print("\t\tTry Again");
					System.out.print(".");
				    Thread.sleep(100);
				    System.out.print(".");
			    	Thread.sleep(200);
			     	System.out.print(".");
			    	Thread.sleep(350);
			     	System.out.print(".");
				    Thread.sleep(400);
				    System.out.println(".");
				}
			 }
			 default ->
			 {
			    System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.println("\t\tInvalid output");
				System.out.print("\t\tTry Again");
				System.out.print(".");
				Thread.sleep(100);
			    System.out.print(".");
		    	Thread.sleep(200);
				System.out.print(".");
		    	Thread.sleep(350);
			    System.out.print(".");
			    Thread.sleep(400);
			    System.out.println(".");
			 }
			
			
			}
		 System.out.println("\n\t\t***************************************THANK YOU**************************************\n\n");
		}
		case 2->
//NAHDI MANDI SHOP
		{
			Thread.sleep(1000);
			System.out.println("\t\t------------------------------- WELCOME TO NAHDI MANDI -------------------------------");
			Thread.sleep(500);
			System.out.println("\t\tMenu of Nahdi Mandi:        \t\tPrice");
			System.out.println("\t\t----------------------------------------------");
			System.out.println("\t\t1.Mutton Madfoon Mandi      \t\t470");
			System.out.println("\t\t2.Grilled mutton Mandi      \t\t480");
			System.out.println("\t\t3.Arabic shawaya Mandi      \t\t220");
			System.out.println("\t\t--------------------------------------------------------------------------------------");
			Thread.sleep(500);
			System.out.print("\t\tOrder the food: ");
			int order_food = sc.nextInt();//ordering food
			switch (order_food)
			{
			case 1->
			{//Mutton Madfoon Mandi
				Thread.sleep(500);
				System.out.print("\t\tEnter the Quantity: ");
				int quantity = sc.nextInt();
			    double bill = quantity*470;
				Thread.sleep(500);
				System.out.println("\t\tTotal amount: "+bill);
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				Thread.sleep(500);
				System.out.println("\t\tOrder Confirmation: ");
				System.out.println("\t\t1.Order\n\t\t2.Cancel");
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				Thread.sleep(500);
				System.out.print("\t\tEnter here: ");
				int confirmation = sc.nextInt();
				if (confirmation == 1)
				{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					Thread.sleep(500);
					System.out.print("\t\tRedirect to payment gateway");
					System.out.print(".");
					Thread.sleep(100);
					System.out.print(".");
					Thread.sleep(200);
					System.out.print(".");
					Thread.sleep(350);
					System.out.print(".");
					Thread.sleep(400);
					System.out.println(".");
					System.out.println("\t\t1.G-Pay\n\t\t2.Phone-Pay");
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					Thread.sleep(500);
					System.out.print("\t\tEnter Paymet Way: ");
					int way = sc.nextInt();
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					switch (way)
					{
					case 1->
					{//G-pay
						Thread.sleep(500);
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							Thread.sleep(500);
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp)
							{
								Thread.sleep(500);
								System.out.println("\t\tPaymet Successful\n\t\tOrder Placed.");
							}
							else{
								System.out.println("\t\tPayment FailedOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}
						
						
					}
					case 2->
					{//Phone-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							Thread.sleep(500);
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							Thread.sleep(500);
							if(otp == user_otp)
							{
								System.out.println("\t\tPayment Successful\n\t\tOrder Placed.");
							}
							else
							{
								System.out.println("\t\tPayment Failed\n\t\tOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}					
					 }	
					 default ->
			         {
			            System.out.println("\t\t--------------------------------------------------------------------------------------");
				        System.out.println("\t\tInvalid output");
						System.out.print("\t\tTry Again");
						System.out.print(".");
				     	Thread.sleep(100);
					    System.out.print(".");
				    	Thread.sleep(200);
				     	System.out.print(".");
				    	Thread.sleep(350);
				     	System.out.print(".");
					    Thread.sleep(400);
					    System.out.println(".");
			         }
				  }
					
				}
				else if (confirmation == 2)
				{
					System.out.println("\t\tYour Order Cancelled successfully");
				}
				else{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
				    System.out.println("\t\tInvalid output");
					System.out.print("\t\tTry Again");
					System.out.print(".");
				   	Thread.sleep(100);
				    System.out.print(".");
				   	Thread.sleep(200);
			     	System.out.print(".");
				   	Thread.sleep(350);
				   	System.out.print(".");
				    Thread.sleep(400);
				    System.out.println(".");
				}
			}
			case 2->
			{//Grilled mutton Mandi
				System.out.print("\t\tEnter the Quantity: ");
				int quantity = sc.nextInt();
			    double bill = quantity*480;
				System.out.println("\t\tTotal amount: "+bill);
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.println("\t\tOrder Confirmation: ");
				System.out.println("\t\t1.Order\n\t\t2.Cancel");
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.print("\t\tEnter here: ");
				int confirmation = sc.nextInt();
				if (confirmation == 1)
				{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.print("\t\tRedirect to payment gateway");
					System.out.print(".");
					Thread.sleep(100);
					System.out.print(".");
					Thread.sleep(200);
					System.out.print(".");
					Thread.sleep(350);
					System.out.print(".");
					Thread.sleep(400);
					System.out.println(".");
					System.out.println("\t\t1.G-Pay\n\t\t2.Phone-Pay");
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.print("\t\tEnter Paymet Way: ");
					int way = sc.nextInt();
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					switch (way)
					{
					case 1->
					{//G-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp){
								System.out.println("\t\tPaymet Successful\n\t\tOrder Placed.");
							}
							else{
								System.out.println("\t\tPayment FailedOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}
						
						
					}
					case 2->
					{//Phone-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp)
							{
								System.out.println("\t\tPayment Successful\n\t\tOrder Placed.");
							}
							else
							{
								System.out.println("\t\tPayment Failed\n\t\tOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}					
					 }	
					 default ->
			         {
			            System.out.println("\t\t--------------------------------------------------------------------------------------");
				        System.out.println("\t\tInvalid output");
						System.out.print("\t\tTry Again");
						System.out.print(".");
				     	Thread.sleep(100);
					    System.out.print(".");
				    	Thread.sleep(200);
				     	System.out.print(".");
				    	Thread.sleep(350);
				     	System.out.print(".");
					    Thread.sleep(400);
					    System.out.println(".");
			         }
				  }
					
				}
				else if (confirmation == 2)
				{
					System.out.println("\t\tYour Order Cancelled successfully");
				}
				else{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
				    System.out.println("\t\tInvalid output");
					System.out.print("\t\tTry Again");
					System.out.print(".");
				    Thread.sleep(100);
				    System.out.print(".");
				   	Thread.sleep(200);
			     	System.out.print(".");
			    	Thread.sleep(350);
				   	System.out.print(".");
				    Thread.sleep(400);
				    System.out.println(".");
				}
				
			}
			
			case 3->
			{//Arabic shawaya Mandi 
				System.out.print("\t\tEnter the Quantity: ");
				int quantity = sc.nextInt();
			    double bill = quantity*220;
				System.out.println("\t\tTotal amount: "+bill);
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.println("\t\tOrder Confirmation: ");
				System.out.println("\t\t1.Order\n\t\t2.Cancel");
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.print("\t\tEnter here: ");
				int confirmation = sc.nextInt();
				if (confirmation == 1)
				{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.print("\t\tRedirect to payment gateway");
					System.out.print(".");
					Thread.sleep(100);
					System.out.print(".");
					Thread.sleep(200);
					System.out.print(".");
					Thread.sleep(350);
					System.out.print(".");
					Thread.sleep(400);
					System.out.println(".");
					System.out.println("\t\t1.G-Pay\n\t\t2.Phone-Pay");
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.print("\t\tEnter Paymet Way: ");
					int way = sc.nextInt();
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					switch (way)
					{
					case 1->
					{//G-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp){
								System.out.println("\t\tPaymet Successful\n\t\tOrder Placed.");
							}
							else{
								System.out.println("\t\tPayment FailedOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}
						
						
					}
					case 2->
					{//Phone-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp)
							{
								System.out.println("\t\tPayment Successful\n\t\tOrder Placed.");
							}
							else
							{
								System.out.println("\t\tPayment Failed\n\t\tOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}					
					 }	
					 default ->
			         {
			            System.out.println("\t\t--------------------------------------------------------------------------------------");
				        System.out.println("\t\tInvalid output");
						System.out.print("\t\tTry Again");
						System.out.print(".");
				     	Thread.sleep(100);
					    System.out.print(".");
				    	Thread.sleep(200);
				     	System.out.print(".");
				    	Thread.sleep(350);
				     	System.out.print(".");
					    Thread.sleep(400);
					    System.out.println(".");
			         }
				  }
					
				}
				else if (confirmation == 2)
				{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.println("\t\tYour Order Cancelled successfully");
				}
				else{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
				    System.out.println("\t\tInvalid output");
					System.out.print("\t\tTry Again");
					System.out.print(".");
				   	Thread.sleep(100);
				    System.out.print(".");
				   	Thread.sleep(200);
				   	System.out.print(".");
				   	Thread.sleep(350);
				   	System.out.print(".");
				    Thread.sleep(400);
				    System.out.println(".");
				}
			 }
			 default ->
			 {
			    System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.println("\t\tInvalid output");
				System.out.print("\t\tTry Again");
				System.out.print(".");
				Thread.sleep(100);
     		    System.out.print(".");
		    	Thread.sleep(200);
		     	System.out.print(".");
		    	Thread.sleep(350);
		     	System.out.print(".");
			    Thread.sleep(400);
			    System.out.println(".");
			 }
			
			}
			 System.out.println("\n\t\t***************************************THANK YOU**************************************\n\n");
		}
		case 3->
//SS BIRIYANI
		{
			Thread.sleep(500);
			System.out.println("\t\t------------------------------- WELCOME TO SS BIRYANI -------------------------------");
			Thread.sleep(500);
			System.out.println("\t\tMenu of SS Biryani:        \t\tPrice");
			System.out.println("\t\t----------------------------------------------");
			System.out.println("\t\t1.Chicken Dum Biryani      \t\t190");
			System.out.println("\t\t2.Mutton Dum Biryani       \t\t240");
			System.out.println("\t\t3.Chicken 65               \t\t180");
			System.out.println("\t\t--------------------------------------------------------------------------------------");
			Thread.sleep(500);
			System.out.print("\t\tOrder the food: ");
			int order_food = sc.nextInt();//ordering food
			switch (order_food)
			{
			case 1->
			{//Chicken Dum Biryani
				Thread.sleep(500);
				System.out.print("\t\tEnter the Quantity: ");
				int quantity = sc.nextInt();
			    double bill = quantity*190;
				Thread.sleep(500);
				System.out.println("\t\tTotal amount: "+bill);
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				Thread.sleep(500);
				System.out.println("\t\tOrder Confirmation: ");
				System.out.println("\t\t1.Order\n\t\t2.Cancel");
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				Thread.sleep(500);
				System.out.print("\t\tEnter here: ");
				int confirmation = sc.nextInt();
				if (confirmation == 1)
				{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					Thread.sleep(500);
					System.out.print("\t\tRedirect to payment gateway");
					System.out.print(".");
					Thread.sleep(100);
					System.out.print(".");
					Thread.sleep(200);
					System.out.print(".");
					Thread.sleep(350);
					System.out.print(".");
					Thread.sleep(400);
					System.out.println(".");
					System.out.println("\t\t1.G-Pay\n\t\t2.Phone-Pay");
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					Thread.sleep(500);
					System.out.print("\t\tEnter Paymet Way: ");
					int way = sc.nextInt();
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					switch (way)
					{
					case 1->
					{//G-pay
						Thread.sleep(500);
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							Thread.sleep(500);
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp)
							{
								Thread.sleep(500);
								System.out.println("\t\tPaymet Successful\n\t\tOrder Placed.");
							}
							else{
								System.out.println("\t\tPayment FailedOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}
						
						
					}
					case 2->
					{//Phone-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							Thread.sleep(500);
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							Thread.sleep(500);
							if(otp == user_otp)
							{
								System.out.println("\t\tPayment Successful\n\t\tOrder Placed.");
							}
							else
							{
								System.out.println("\t\tPayment Failed\n\t\tOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}					
					 }	
					 default ->
			         {
			            System.out.println("\t\t--------------------------------------------------------------------------------------");
				        System.out.println("\t\tInvalid output");
						System.out.print("\t\tTry Again");
						System.out.print(".");
				     	Thread.sleep(100);
					    System.out.print(".");
				    	Thread.sleep(200);
				     	System.out.print(".");
				    	Thread.sleep(350);
				     	System.out.print(".");
					    Thread.sleep(400);
					    System.out.println(".");
			         }
				  }
					
				}
				else if (confirmation == 2)
				{
					System.out.println("\t\tYour Order Cancelled successfully");
				}
				else{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
				    System.out.println("\t\tInvalid output");
				    System.out.print("\t\tTry Again"); 
					System.out.print(".");
				    Thread.sleep(100);
				    System.out.print(".");
				   	Thread.sleep(200);
				   	System.out.print(".");
			    	Thread.sleep(350);
			     	System.out.print(".");
				    Thread.sleep(400);
				    System.out.println(".");
				}
			}
			case 2->
			{//Mutton Dum Biryani
				System.out.print("\t\tEnter the Quantity: ");
				int quantity = sc.nextInt();
			    double bill = quantity*240;
				System.out.println("\t\tTotal amount: "+bill);
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.println("\t\tOrder Confirmation: ");
				System.out.println("\t\t1.Order\n\t\t2.Cancel");
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.print("\t\tEnter here: ");
				int confirmation = sc.nextInt();
				if (confirmation == 1)
				{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.print("\t\tRedirect to payment gateway");
					System.out.print(".");
					Thread.sleep(100);
					System.out.print(".");
					Thread.sleep(200);
					System.out.print(".");
					Thread.sleep(350);
					System.out.print(".");
					Thread.sleep(400);
					System.out.println(".");
					System.out.println("\t\t1.G-Pay\n\t\t2.Phone-Pay");
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.print("\t\tEnter Paymet Way: ");
					int way = sc.nextInt();
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					switch (way)
					{
					case 1->
					{//G-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp){
								System.out.println("\t\tPaymet Successful\n\t\tOrder Placed.");
							}
							else{
								System.out.println("\t\tPayment FailedOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}
						
						
					}
					case 2->
					{//Phone-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp)
							{
								System.out.println("\t\tPayment Successful\n\t\tOrder Placed.");
							}
							else
							{
								System.out.println("\t\tPayment Failed\n\t\tOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}					
					 }	
					 default ->
			         {
			            System.out.println("\t\t--------------------------------------------------------------------------------------");
				        System.out.println("\t\tInvalid output");
					    System.out.print("\t\tTry Again");
						System.out.print(".");
					    Thread.sleep(100);
					    System.out.print(".");
					    Thread.sleep(200);
					    System.out.print(".");
					    Thread.sleep(350);
					    System.out.print(".");
					    Thread.sleep(400);
					    System.out.println(".");
			         }
				  }
					
				}
				else if (confirmation == 2)
				{
					System.out.println("\t\tYour Order Cancelled successfully");
				}
				else{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
				    System.out.println("\t\tInvalid output");
					System.out.print("\t\tTry Again");
					System.out.print(".");
			        Thread.sleep(100);
			        System.out.print(".");
				    Thread.sleep(200);
				    System.out.print(".");
				    Thread.sleep(350);
				    System.out.print(".");
				    Thread.sleep(400);
				    System.out.println(".");
				}
			}
			case 3->
			{//Chicken 65
				System.out.print("\t\tEnter the Quantity: ");
				int quantity = sc.nextInt();
			    double bill = quantity*180;
				System.out.println("\t\tTotal amount: "+bill);
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.println("\t\tOrder Confirmation: ");
				System.out.println("\t\t1.Order\n\t\t2.Cancel");
				System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.print("\t\tEnter here: ");
				int confirmation = sc.nextInt();
				if (confirmation == 1)
				{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.print("\t\tRedirect to payment gateway");
					System.out.print(".");
					Thread.sleep(100);
					System.out.print(".");
					Thread.sleep(200);
					System.out.print(".");
					Thread.sleep(350);
					System.out.print(".");
					Thread.sleep(400);
					System.out.println(".");
					System.out.println("\t\t1.G-Pay\n\t\t2.Phone-Pay");
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.print("\t\tEnter Paymet Way: ");
					int way = sc.nextInt();
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					switch (way)
					{
					case 1->
					{//G-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp){
								System.out.println("\t\tPaymet Successful\n\t\tOrder Placed.");
							}
							else{
								System.out.println("\t\tPayment FailedOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}
						
						
					}
					case 2->
					{//Phone-pay
						System.out.println("\t\tToatl amount: "+bill);
						System.out.print("\t\tEnter the bill amount: ");
						int user_bill = sc.nextInt();
						System.out.println("\t\t--------------------------------------------------------------------------------------");
						if (bill == user_bill)
						{
							System.out.print("\t\tGenerate OTP: ");
							Thread.sleep(2000);
							int otp = (int)(Math.random()*99999+99999);
							System.out.println(otp);
							System.out.print("\t\tEnter the otp: ");
							int user_otp = sc.nextInt();
							System.out.println("\t\t--------------------------------------------------------------------------------------");
							if(otp == user_otp)
							{
								System.out.println("\t\tPayment Successful\n\t\tOrder Placed.");
							}
							else
							{
								System.out.println("\t\tPayment Failed\n\t\tOrder Cancelled");
							}
						}
						else
						{
							System.out.println("\t\tOrder Failed");
						}					
					 }	
					 default ->
		            	{
			            System.out.println("\t\t--------------------------------------------------------------------------------------");
				        System.out.println("\t\tInvalid output");
						System.out.print("\t\tTry Again");
						System.out.print(".");
					    Thread.sleep(100);
					    System.out.print(".");
					    Thread.sleep(200);
					    System.out.print(".");
					    Thread.sleep(350);
					    System.out.print(".");
					    Thread.sleep(400);
					    System.out.println(".");
		            	}
				  }
					
				}
				else if (confirmation == 2)
				{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
					System.out.println("\t\tYour Order Cancelled successfully");
				}
				else{
					System.out.println("\t\t--------------------------------------------------------------------------------------");
				    System.out.println("\t\tInvalid output");
					System.out.print("\t\tTry Again");
					System.out.print(".");
					Thread.sleep(100);
					System.out.print(".");
					Thread.sleep(200);
					System.out.print(".");
					Thread.sleep(350);
					System.out.print(".");
					Thread.sleep(400);
					System.out.println(".");
				}
			  System.out.println("\n\t\t************************************** THANK YOU *************************************\n\n");
			 }
			default ->
			{
			    System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.println("\t\tInvalid output");
				System.out.print("\t\tTry Again");
			    System.out.print(".");
				Thread.sleep(100);
				System.out.print(".");
				Thread.sleep(200);
				System.out.print(".");
				Thread.sleep(350);
				System.out.print(".");
				Thread.sleep(400);
				System.out.println(".");
			}
			
			}
		}
		case 4->{
			 exit = false;
			 System.out.println("\n\t\t************************************** THANK YOU *************************************\n\n");
		}
		default ->
			{
			    System.out.println("\t\t--------------------------------------------------------------------------------------");
				System.out.println("\t\tInvalid output");
				System.out.print("\t\tTry Again");
				System.out.print(".");
				Thread.sleep(100);
				System.out.print(".");
				Thread.sleep(200);
				System.out.print(".");
				Thread.sleep(350);
				System.out.print(".");
				Thread.sleep(400);
				System.out.println(".");

			}
		}
		}while(exit);
	}
}
