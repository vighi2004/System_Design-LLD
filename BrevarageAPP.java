//satisfying cafe required making templatre for some poecdures and doing it.
public  class BrevarageAPP {
    abstract static class cafe{
        abstract public void variantName(String name);
        abstract public void boil();
        abstract public void Ingredient();
        abstract public void pour();
        public void BTemplate(String name){
            variantName(name);
            boil();
            Ingredient();
            pour();
        }
        abstract public void AdditionalIngredient(String name);
        abstract public  void  SpecificRequirements(String name);
    }
    public static class Tea extends cafe{
        @Override 
        public void variantName(String name) {
            System.out.println("Making :"+name);
        }
        @Override
        public void boil() {
            System.out.println("Boiling water before making..");
        }
        @Override
        public void Ingredient() {
            System.out.println("Adding ingredients that is chai powder");
        }
        @Override
        public void pour() {
            System.out.println("Poring brevarage into cup");
        }
        @Override
        public void AdditionalIngredient(String name) {
            System.out.println("Adding customer additional ingredients in there beverage:"+name);
        }
        @Override
        public void SpecificRequirements(String name) {
            System.out.println("Satisfying customer requirements....");
            System.out.println("Making "+name);
        }
    }

    public static class Coffee extends cafe{
        @Override 
        public void variantName(String name) {
            System.out.println("Making :"+name);
        }
        @Override
        public void boil() {
            System.out.println("Boiling water before making..");
        }
        @Override
        public void Ingredient() {
            System.out.println("Adding basic ingredients that is caffeine");
        }
        @Override
        public void pour() {
            System.out.println("Poring brevarage into cup");
        }
        @Override
        public void AdditionalIngredient(String name) {
            System.out.println("Adding customer additional ingredients in there beverage:"+name);    
        }
         @Override
        public void SpecificRequirements(String name) {
            System.out.println("Satisfying customer requirements....");
            System.out.println("Making "+name);
        }
    }
    public static class MasalaChai extends cafe{
        @Override 
        public void variantName(String name) {
            System.out.println("Making :"+name);
        }
        @Override
        public void boil() {
            System.out.println("Boiling water before making..");
        }
        @Override
        public void Ingredient() {
            System.out.println("Adding basic ingredients that is masala");
        }
        @Override
        public void pour() {
            System.out.println("Poring brevarage into cup");
        }
        @Override
        public void AdditionalIngredient(String name) {
            System.out.println("Adding customer additional ingredients in there beverage:"+name);    
        }
         @Override
        public void SpecificRequirements(String name) {
            System.out.println("Satisfying customer requirements....");
            System.out.println("Making "+name);
        }
    }
    public static void main(String[] args) {
        System.out.println("---Customer 1---");
         cafe c1=new Coffee();
         c1.BTemplate("coffee");
         c1.AdditionalIngredient("coffee powder");
         c1.SpecificRequirements("Without Sugar");
         
         System.out.println("---Customer 2---");
         cafe c2=new Tea();
         c2.BTemplate("Tea");
         c2.SpecificRequirements("With Sugar");

         System.out.println("NEW BEVERAGE AT CAFE MASALA CHAI!!!");
         System.out.println("---Customer 3---");
         cafe c3=new MasalaChai();
         c3.BTemplate("Masala Chai");
         c3.AdditionalIngredient("ginger and cardamam");
         c3.SpecificRequirements("Less spicy");
    }
}
