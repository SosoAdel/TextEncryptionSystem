


import java.util.Scanner;

public class Project2 {

   static int systemPin;

   static Scanner input = new Scanner(System.in);

   public static void main(String[] args) {
   
      System.out.println("===== Project CSC111 =====");
      setPin();
      Key key1= new Key();
      Key key2 = new Key();
      Key key3 = new Key();
   
      SecureSentence sentence1 = new SecureSentence(); // 
      SecureSentence sentence2 = new SecureSentence();
      SecureSentence current = null;
   
      int choice;
      do {
         choice = menu();
         switch (choice) {
            case 1: //ChangeKey
            
               System.out.print("Enter PIN: ");
               int tempPin = input.nextInt();
               if ( pinMatches(tempPin) == false) {
                  System.out.println("Invalid PIN!");
                  break;// out from switch
               }
            
               System.out.print("Which key (1-3)? ");
               int keyNum = input.nextInt();
               if (keyNum < 1 || keyNum > 3) {
                  System.out.println("Invalid key number");
                  break;
               }
            
               System.out.print("Enter origin characters: ");
               input.nextLine();
               String origin = input.nextLine();
               System.out.print("Enter code characters: ");
               String code = input.nextLine();
            
               if( keyNum == 1 && key1.setKey(origin, code))
                  System.out.println("Key set successfully!");
               else
                  if( keyNum == 2 && key2.setKey(origin, code))
                     System.out.println("Key set successfully!");
                  else
                     if( keyNum == 3 && key3.setKey(origin, code))
                        System.out.println("Key set successfully!");
                     else
                        System.out.println("Invalid key!");
               break;
         
            case 2://displayAllKeys
               System.out.print("Enter PIN: ");
               tempPin = input.nextInt();
               if (pinMatches(tempPin) == false) {
                  System.out.println("Invalid PIN!");
                  break; // out from switch
               }
            
               System.out.println("Number of keys: " + Key.numKeys);// static and public
               key1.displayMe();
               key2.displayMe();
               key3.displayMe();
            
               break;
            case 3: //selectSecureSentence
            
               System.out.print("Select SecureSentence (1-2): ");
               int sentenceNum = input.nextInt();
               if (sentenceNum == 1) {
                  current = sentence1;
                  System.out.println("SecureSentence 1 selected");
               } else if (sentenceNum == 2) {
                  current = sentence2;
                  System.out.println("SecureSentence 2 selected");
               } else 
                  System.out.println("Invalid selection");
               break;
         
            case 4:  //enterSentence
               if (current == null) {
                  System.out.println("No SecureSentence selected");
                  break;
               }
            
               System.out.print("Enter a sentence: ");
               input.nextLine();
               String s = input.nextLine();
            
               System.out.print("Is this sentence already encrypted? (y/n): ");
               String ansr = input.next();
            
               if (ansr.equalsIgnoreCase("y")) {
                  System.out.print("Enter key ID used for encryption: ");
                  int keyId = input.nextInt();
               
                  Key foundKey = null;
                  if (key1.getID() == keyId && key1.getIsSet()== true)
                     current.setSentence( s , key1 ) ; 
                  else 
                     if (key2.getID() == keyId && key2.getIsSet()== true) 
                        current.setSentence( s , key2 ) ;
                     else 
                        if (key3.getID() == keyId && key3.getIsSet()== true) 
                           current.setSentence( s , key3 ) ;
                        else 
                           System.out.println("Invalid key ID or key not set");
               
               }// end if 
               else 
                  current.setSentence(s);
               break;
            case 5:  //displaySentence
               if (current == null) {
                  System.out.println("No SecureSentence selected");
                  break;
               }
               current.displayMe();
            
               break;
            case 6:  //encryptSentence
            
               if (current == null) {
                  System.out.println("No SecureSentence selected");
                  break;
               }
            
               System.out.print("Enter key number (1-3): ");
               keyNum = input.nextInt();
               if (keyNum < 1 || keyNum > 3) {
                  System.out.println("Invalid key number");
                  break; 
               }
            
               Key selectedKey;
               if (keyNum == 1)  current.encrypted(key1);
               else 
                  if (keyNum == 2) current.encrypted(key2);
                  else 
                     current.encrypted(key3);
               break;
         
            case 7://decryptSentence
            
               if (current == null) {
                  System.out.println("No SecureSentence selected");
                  break;
               }
               current.decrypt();
            
               break;
            case 8://displayAllSentences
               if (sentence1 == current) 
                  System.out.println("Sentence 1 is current  :");
               else
                  System.out.println("Sentence 1  :");
            
               sentence1.displayMe();
            
               if (sentence2 == current) 
                  System.out.println("Sentence 2 is current  :");
               else
                  System.out.println("Sentence 2  :");
               sentence2.displayMe();
            
               break;
            case 9:
               System.out.println("Thank you for using Encryption System. Goodbye!");
               break;
            default:
               System.out.println("Invalid choice");
         }
      } while (choice != 9);
   }  // end main 

   private static void setPin() {
      boolean valid  ;
      String tempPin ; 
      do {
         System.out.print("Set pin (4 digit and not start with 0): ");
         tempPin = input.next();
         valid = true;
      
         if (tempPin.length() != 4 || tempPin.charAt(0) == '0') {
            valid = false;
            System.out.println("Invalid PIN");
            continue ; // go to while condition
         }
         for (int i = 0 ;i < tempPin.length() ; i++) {
            if (tempPin.charAt(i) < '0' || tempPin.charAt(i) > '9') { // if(! Character.isDigit( tempPin.charAt(i) ) 
               valid = false;
               System.out.println("Invalid PIN!");
               break ; 
            }// end if statment
         }// end for
      } while (valid == false);
   
      systemPin = Integer.parseInt(  tempPin ) ; 
      System.out.println("Pin set successfully");
   }

   public static boolean pinMatches(int pin) {
      if( pin == systemPin )
         return true; 
      else
         return false; 
   }

   private static int menu() {
      int choice ; 
      System.out.println("\n******* Menu *******");
      System.out.println("1. Set/Change a key");
      System.out.println("2. Display all keys");
      System.out.println("3. Select a SecureSentence object to process");
      System.out.println("4. Enter a sentence for current SecureSentence object");
      System.out.println("5. Display sentence of current SecureSentence object");
      System.out.println("6. Encrypt sentence of current SecureSentence object and display it");
      System.out.println("7. Decrypt sentence of current SecureSentence object and display it");
      System.out.println("8. Display all SecureSentence objects");
      System.out.println("9. Exit the system");
      System.out.print("Enter your choice: ");
      choice =  input.nextInt();
      return choice ; 
   }

}

