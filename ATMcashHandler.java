//Designing Chain of responsibilty using example of cash handler.

public class ATMcashHandler {
   abstract static class  MoneyHandler{
       protected  MoneyHandler nextHandler;
       public MoneyHandler(){
        this.nextHandler=null;
       }
       void setNextHandler(MoneyHandler next){
        nextHandler=next;
       }
       abstract public void dispense(int amount);
   } 
   public static class ThousandHandler extends MoneyHandler{
       private int notes;
       public ThousandHandler(int notes){
        this.notes=notes;
       }
       @Override 
       public void dispense(int amount){
         if(notes>0){
            int require=amount/1000;
            if(require==0){
               System.out.println("1000 cash not required its small amount yours passing to 500 handler");
                nextHandler.dispense(amount);
            }
            if(require>notes){
              int need=amount-(notes*1000);
            
              System.out.println("Provided 1000 cash is: "+(amount-need)+" notes taken: "+notes);
              notes=0;
              System.out.println("Needed amount: "+need);
              nextHandler.dispense(need);
            }
            else{  
              System.out.println("provided 1000 cash of "+(require*1000)+" notes taken: "+require);  
              System.out.println("Transaction Succesfully Visit again!!!");
              notes-=require;
            }
         }
       else{
          System.out.println("1000 notes  not available");
          nextHandler.dispense(amount);
       }
   }
}
   public static class FiveHundredHandler extends MoneyHandler{
       private int notes;
       public FiveHundredHandler(int notes){
        this.notes=notes;
       }
       @Override 
       public void dispense(int amount){
          if(notes>0){
            int require=amount/500;
            if(require==0){
               System.out.println("500 cash not required its small amount yours passing to 100 handler");
                nextHandler.dispense(amount);
            }
            if(require>notes){
              int need=amount-(notes*500);
              System.out.println("Provided 500 cash is: "+(amount-need)+" notes taken: "+notes);
              notes=0;
              System.out.println("Needed amount: "+need);
              nextHandler.dispense(need);
            }
            else{  
              System.out.println("provided 500 cash: "+(require*500)+" notes taken: "+require);  
              System.out.println("Transaction Succesfully Visit again!!!");
              notes-=require;
            }
         }
       else{
          System.out.println("500 notes  not available");
          nextHandler.dispense(amount);
       }
       }
   }
   public static class HundredHandler extends  MoneyHandler{
      private int notes;
      public HundredHandler(int notes){
        this.notes=notes;
      }
      @Override
      public void dispense(int amount) {
          if(notes>0){
            int require=amount/100;
            if(require>notes){
              int need=amount-(notes*100);
              notes=0;
              System.out.println("Provided 100 cash is: "+(amount-need));
              System.out.println("Sorry!! We have provided as much possible amount due to less cash in ATM machine!!!");
            }
            else{  
              System.out.println("provided 100 cash of "+(require*100)+" notes taken: "+require);  
              System.out.println("Transaction Succesfully Visit again!!!");
              notes-=require;
            }
         }
       else{
          System.out.println("100 notes  not available");
          System.out.println("Sorry!! We have provided as much possible amount due to less cash in ATM machine!!!");
       }
      }
   }
   public static boolean verifyCash(int amount){
        if(amount%1000==0 || amount %500==0 || amount%100==0){
            System.out.println("Processing your payment...");
            return true;
        }    
        System.out.println("Cannot process your payment please choose amount in 100,500,1000 multiple!!!");
        return false;
      }
   public static void main(String[] args) {
        MoneyHandler th=new ThousandHandler(5);
        MoneyHandler five=new FiveHundredHandler(10);
        MoneyHandler hun=new HundredHandler(100);
        th.setNextHandler(five);
        five.setNextHandler(hun);
        System.out.println("ATM MACHINE IS READY....");
        System.out.println("---Customer1---");
        int c1=6000;
        if(verifyCash(c1)){
          th.dispense(c1);  
        }
        System.out.println();
        System.out.println("---Customer2---");
        int c2=6055;
        if(verifyCash(c2)){
          th.dispense(c2);  
        }

        System.out.println();
        System.out.println("---Customer3---");
        int c3=10000;
        if(verifyCash(c3)){
          th.dispense(c3);  
        }

   }
}
