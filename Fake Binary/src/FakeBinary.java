import java.util.Scanner;
public class FakeBinary
	{
		static Scanner userStringInput = new Scanner(System.in);
		static Scanner userintInput = new Scanner(System.in);
		static String stringnumber;
		static int number;

		public static void main(String[] args)
			{
				typeNumber ();
				putSting ();
				
				

			}

		

		

		private static void putSting()
			{
				String [] wordArray =  stringnumber.split("");
				for(int i = 0 ; i < stringnumber.length(); i++)
					{
						int number = Integer.parseInt(wordArray[i]);
						if (number >= 5)
							{
								System.out.print("1");
							}
						else if (number < 5)
							{
								System.out.print("0");
							}
						else 
							{
								
							}
							
							
						
					}
			}

		private static void typeNumber()
			{
			
				System.out.println("Hello!, type out any length of numbers and I will print it back out in binary!");
				System.out.println("Good eveneing");
				 stringnumber = userStringInput.nextLine();
			}

	}
