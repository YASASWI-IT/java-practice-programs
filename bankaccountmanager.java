import java.util.Scanner;
public class bankaccountmanager{
	String accountholder;
	int accountnumber;
	Double balance;
	static final  Double MIN_BALANCE = 100.0;
	bankaccountmanager(String acchold,int accno,Double bal){
		accountholder=acchold;
		accountnumber=accno;
		balance=bal;
	}
	public void deposit(Double amount){
		balance+=amount;
		System.out.println("deposit$"+amount);
	}
	public boolean withdrawl(Double amount){
		if(balance>amount && (balance-amount)>MIN_BALANCE)
		{
			balance-=amount;
			System.out.println("withdrawl$"+amount);
		}
		else{
			System.out.println("insufficient funds");
		}
	}
	public void display(){
		System.out.println("ammont summary");
		System.out.println("accountholder"+accountholder);
		System.out.println("accountnumber"+accountnumber);
		System.out.println("balance"+balance);
	}
	public static void main(String[] args){
		Scanner s=new Scanner(System.in);
		System.out.println("enter accountholder name:");
		String acchold=s.next();
		System.out.println("enter accountnumber:");
		int accno=s.nextInt();
		System.out.println("enter balance:");
		float bal=s.nextfloat();
		bankaccountmanager myaccount=new bankaccountmanager(acchold,accno,bal);
		int choice=s.nextInt();
		boolean running=true;
		while(running){
			System.out.println("===banking operators===");
			System.out.println("\n1.deposit\n2.withdrawl\n3.display\n4.exit");
			System.out.println("enter your choice:");
			switch(choice){
				case 1:
				   System.out.println("enter amount:");
				   float amount=s.nextfloat();
				   deposit(amount);
				   break;
				case 2:
				    System.out.println("enter amount:");
				    float amount=s.nextfloat();	
				    withdrawl(amount);
				    break;
				case 3:
				    display();
				    break;
				case 4:
				    running=false;
				    System.out.println("thank you for using bankaccountmanager");
				    break;
				default:
				    System.out.println("enter a valid choice:");
				    break;
			}
		}
	}
}

	