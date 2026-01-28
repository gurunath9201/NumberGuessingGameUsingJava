import java.util.*;
class NumberGuessingGame
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		Random r=new Random();
		
		int minNo=1;
		int maxNo=100;
		int maxAttempts=10;
		
		boolean playAgain=true;
		
		System.out.println("***** NUMBER GUESSING GAME *****");
		while(playAgain)
		{
			int secretNo=r.nextInt(maxNo-minNo+1)+minNo;
			int attempts=0;
			boolean guessedCorrectly=false;
			
			System.out.println("I am Thinking Of a Number Between "+minNo+" and "+maxNo+"!");
			System.out.println("You have "+maxAttempts+" attempts to guess it.");
			
			while(attempts<maxAttempts && !guessedCorrectly)
			{
				attempts++;
				System.out.println("Attempt:"+attempts+"/"+maxAttempts+" - Enter Your Guess:");
				
				int guess;
				try
				{
					guess=sc.nextInt();
				}catch(Exception e)
				{	
					System.out.println("Please Enter a valid Number");
					sc.nextInt();
					attempts--;
					continue;
				}
				
				if(guess<secretNo)
				{
					System.out.println("Too Low! Try a Higher Number.");
				}
				else if(guess>secretNo)
				{
					System.out.println("Too High! Try a Lower Number.");
				}
				else
				{
					guessedCorrectly=true;
					System.out.println("Correct! You Guessed The Number "+secretNo+" in "+attempts+" attempts!");
				}
			}
			if(!guessedCorrectly)
			{
				System.out.println("Game Over! You have used all "+maxAttempts+" attempts.");
				System.out.println("The Secret Number Was:"+secretNo);
			}
			System.out.println("Do You Want to Play Again? (yes/no):");
			String response=sc.next().toLowerCase();
			if(!response.equals("yes") && !response.equals("y"))
			{
				playAgain=false;
				System.out.println("Thanks for Playing! GoodBye!");
			}
		}
	}
}