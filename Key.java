

public class Key{

//Data members
   public static int numKeys=0;
   private int ID;
   private String original;
   private String code;
   private boolean isSet;   //validation
   

                   //---Methods----:

//method1 key:
   public Key(){
      numKeys++;
      ID=numKeys;   
      original="";
      code="";
      isSet=false;
   } 

//method2 setKey:
   public boolean setKey(String o,String c){
      if (validKey(o,c)==true){ //call validKey
         original=o;
         code=c;
         isSet=true;
         return true;
      }
      else{
         original="";
         code="";
         isSet= false;
         return false;
      }
   }

//method3 validKey:
   private boolean validKey(String o,String c){
      if (o.length() != c.length() )
         return false;
      return true;  
           
   
   }



//method4 displayMe
   public void displayMe(){
      if(isSet==false){
         System.out.println("+-------+");
         System.out.println("|Key# "+ID+" |");
         System.out.println("|not set|");
      
      }
      else{
         System.out.println("+-------+");
         System.out.println("|Key# "+ID+" |");
         System.out.println("|  set  |");
         System.out.println("|---+---|");
         System.out.println("| O | C |");
         System.out.println("|---+---|");
      
         for(int i=0;i<original.length();i++)
            System.out.println("| " +original.charAt(i)+ " | " +code.charAt(i)+ " |");
      
         System.out.println("+-------+");
      }
   }
   public boolean getIsSet(){
      return isSet;
   }
   
   public String getOriginal(){ 
      return original; 
   
   }
   
   public String getCode(){ 
      return code; 
   
   }
   public int getID(){ 
      return ID ; 
   }

}//end class Key
