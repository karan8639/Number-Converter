import java.util.HashMap;
import java.util.Scanner;



public class NumberConverter {
	
	
	
	static void decimalconverter(){
		System.out.println("\n\n\n\t\t\t+----------------------------------------------+\n\t\t\t|             decimal converter                |\n\t\t\t+----------------------------------------------+\n\n");

                    System.out.print("Enter an decimal number :");
                    int decimalNumber = input.nextInt();

                    System.out.println("binary :" + Integer.toBinaryString(decimalNumber));
                    System.out.println("Octal :" + Integer.toOctalString(decimalNumber));
                    System.out.println("hexadecimal :" + Integer.toHexString(decimalNumber));
		
	}
	static void binaryconverter(){
		
		 System.out.println("\n\n\n\t\t\t+----------------------------------------------+\n\t\t\t|             binary  converter                |\n\t\t\t+----------------------------------------------+\n\n");

                    System.out.print("Enter an binary number :");
                    int binaryNumber = input.nextInt();
                    int inNumber = 0;

                    while (binaryNumber != 0) {

                        int sNumber = binaryNumber % 10;
                        binaryNumber /= 10;
                        int x = 1;

                        int sumNumber = sNumber * x;

                        inNumber = inNumber + sumNumber;

                        x *= 2;

                    }

                    System.out.println("decimal :" + inNumber);
                    System.out.println("Octal :" + Integer.toOctalString(inNumber));
                    System.out.println("hexadecimal :" + Integer.toHexString(inNumber));

		
		
		
	}
	
	static void octalconverter(){
		
		
	
	 System.out.println("\n\n\n\t\t\t+----------------------------------------------+\n\t\t\t|             octal   converter                |\n\t\t\t+----------------------------------------------+\n\n");

                    System.out.print("Enter an octal number :");
                    int ocNumber = input.nextInt(8);

                    System.out.println("binary :" + Integer.toBinaryString(ocNumber));
                    System.out.println("decimal :" + ocNumber);
                    System.out.println("hexadecimal :" + Integer.toHexString(ocNumber));
	
	}
	static void hexadecimalconverter(){
		
		
		 System.out.println("\n\n\n\t\t\t+----------------------------------------------+\n\t\t\t|             hxdecimal  converter              |\n\t\t\t+----------------------------------------------+\n\n");

                    System.out.print("Enter an hexadecimal number :");

                    int dcNumber = input.nextInt(16);

                    System.out.println("binary :" + Integer.toBinaryString(dcNumber));
                    System.out.println("Octal :" + Integer.toOctalString(dcNumber));
                    System.out.println("decimal :" + dcNumber);
		
		
	}
	
	static void  romanconverter(){
		
		
		   System.out.println("\n\n\n\t\t\t+----------------------------------------------+\n\t\t\t|             roman number   converter         |\n\t\t\t+----------------------------------------------+\n\n");

                    System.out.println("\t[01] decimal  number  to roman number:");
                    System.out.println("\t[02] roman number to decimal  number :");
                    System.out.print("\nEnter an option :");
                    int op = input.nextInt();

                    switch (op) {
                        case 1: {

                            System.out.println("\n\n\n\t\t\t+----------------------------------------------------+\n\t\t\t|     Decimal number to roman number   converter     |\n\t\t\t+----------------------------------------------------+\n\n");

                           

                            System.out.print("Enter a decimal number: ");
                            int num = input.nextInt();

                            String[] romanSymbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
                            int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};

                            StringBuilder roman = new StringBuilder();

                            for (int i = 0; i < values.length; i++) {
                                while (num >= values[i]) {
                                    roman.append(romanSymbols[i]);
                                    num -= values[i];
                                }
                            }

                            System.out.println("Roman nnumber : " + roman);

                            break;
                        }

                        case 2: {

                            System.out.println("\n\n\n\t\t\t+---------------------------------------------------+\n\t\t\t|     roman number to decimal number   converter    |\n\t\t\t+---------------------------------------------------+\n\n");

                          

                            System.out.print("Enter a Roman numeral: ");
                            String roman = input.next().toUpperCase();

                            HashMap<Character, Integer> romanMap = new HashMap<>();
                            romanMap.put('I', 1);
                            romanMap.put('V', 5);
                            romanMap.put('X', 10);
                            romanMap.put('L', 50);
                            romanMap.put('C', 100);
                            romanMap.put('D', 500);
                            romanMap.put('M', 1000);

                            int decimal = 0;
                            int prevValue = 0;

                            for (int i = roman.length() - 1; i >= 0; i--) {
                                int currentValue = romanMap.get(roman.charAt(i));

                                if (currentValue < prevValue) {
                                    decimal -= currentValue;
                                } else {
                                    decimal += currentValue;
                                }
                                prevValue = currentValue;
                            }
                            System.out.println("Decimal number: " + decimal);

                            break;
                        }
                        default: {
                            System.out.print("invalid input ");
                            break;
                        }

                    
                    break;
}
                
                default : {
                    System.out.print("invalid input");
                    break;
				}
                }

            }
}
}

    public static void main(String args[]) {
        Scanner input = new Scanner(System.in);

        String tx;
        
        
        
        //===============================================menu===================================================
        
        
        do {
            System.out.println("\n\n                                   __   ______             __");
            System.out.println("                                  |  \\ /      \\           |  \\");
            System.out.println("                                   \\$$|  $$$$$$\\  ______  | $$  _______");
            System.out.println("                                  |  \\| $$   \\$$ |      \\ | $$ /       \\");
            System.out.println("                                  | $$| $$        \\$$$$$$\\| $$|  $$$$$$$");
            System.out.println("				  | $$| $$   __  /      $$| $$| $$");
            System.out.println("				  | $$| $$__/  \\|  $$$$$$$| $$| $$_____");
            System.out.println("				  | $$ \\$$    $$ \\$$    $$| $$ \\$$     \\");
            System.out.println("				   \\$$  \\$$$$$$   \\$$$$$$$ \\$$  \\$$$$$$$\n\n\n");
            System.out.println(" _   _		             _	                       _____                                          _");
            System.out.println("| \\ | |                     | |                      / ____|                                        | |");
            System.out.println("|  \\| |  _   _   _ __ ____  | |__     ___   _ __    | |        ___    _ __   __    __   ___   _ __  | |_    ___   _ __");
            System.out.println("| . ` | | | | | | '_ ` _  \\ | '_ \\   / - \\ | '__|   | |       / _ \\  | '_ \\  \\ \\  / /  / _ \\ | '__| | __|  / _ \\ | '__|");
            System.out.println("| |\\  | | |_| | | | | | | | | |_) | |  __/ | |      | |____  | (_) | | | | |  \\ \\/ /  |  __/ | |    | |_  |  __/ | |");
            System.out.println("|_| \\_|  \\__,_| |_| |_| |_| |_.__/   \\___| |_|       \\_____|  \\___/  |_| |_|   \\__/    \\___| |_|     \\__|  \\___| |_|\n\n");
            System.out.println("========================================================================================================================\n\n");

            System.out.println("\t[01] Decimal converter\n");
            System.out.println("\t[02] Binary coverter\n");
            System.out.println("\t[03] Octal converter\n");
            System.out.println("\t[04] Hexadecimal converter\n");
            System.out.println("\t[05] Roman number converter\n\n");

            System.out.print("Enter the option ->");
            int optionNumber = input.nextInt();

            switch (optionNumber) {
				
				
                case 1: {
					decimalconverter();
					break;
				}
                case 2: {
                    
                    binaryconverter();
                         break;
					 }

                case 3: {
					octalconverter();
					break;
				}

                   

                case 4: {
					hexadecimalconverter();
					break;
				}
                 

                case 5: {
					romanconverter();
					break;
				}
}
                  

            System.out.print("\n\ndo you want o go home page (Y/N)->");
            tx = input.next().toUpperCase();
        } while (!tx.equals("N") && tx.equals("Y"));
    }

}
