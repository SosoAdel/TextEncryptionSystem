

public class SecureSentence{
   private String sentence;
   private Key keyUsed;  //from class key
   private boolean encrypted;

                   //---Methods----:

//method1 :
   public SecureSentence() {
      sentence="";
      keyUsed=null;
      encrypted=false;
   }

//method2 :
   public void setSentence(String s){
      sentence= s;
      encrypted=false;
      keyUsed=null;
   }

//method3 :
   public void setSentence(String s,Key key){
      sentence= s;
      encrypted=true;
      keyUsed=key;
   }

//method4 :
   public void encrypted(Key key){
      if (encrypted==true){
         System.out.println("Sentence is already encrypted.");
         return; //since meyhodbis void
      }
      if (key.getIsSet()==false){ //from class Key,since IsSet private
         System.out.println("Key is not set");
         return;
      }
      String temp = "";
      for (int i = 0; i < sentence.length(); i++) {
         char ch = sentence.charAt(i);
         int loc = key.getOriginal().indexOf(ch);
         if (loc != -1)
            temp = temp + key.getCode().charAt(loc);
         else
            temp = temp + ch;
      }
      sentence=temp;
      encrypted=true;
      keyUsed=key;
      System.out.println("Encrypted sentence: "+sentence);
   }
//method5:
   public void decrypt(){
      if (encrypted==false){
         System.out.println("Sentence is not encrypted.");
         return;
      }
   
      String temp = "";
      for (int i = 0; i < sentence.length(); i++) {
         char ch = sentence.charAt(i);
         int loc = keyUsed.getCode().indexOf(ch);
         if (loc != -1)
            temp = temp + keyUsed.getOriginal().charAt(loc);
         else
            temp = temp + ch;
      }
      sentence=temp;
      encrypted=false;
                
      System.out.println("Decrypted sentence: "+sentence);
   }




//method6:
   public void displayMe(){
      System.out.println("Sentence:"+sentence);
      System.out.println("Encrypted:"+encrypted);
      if (keyUsed!=null){
         System.out.println("Key Used: ");
         keyUsed.displayMe();
      }
      else
         System.out.println("Key Used: None");
   }

//method7:
   public boolean isEncrypted(){
      return encrypted;
   }
}//end class SecureSentence
