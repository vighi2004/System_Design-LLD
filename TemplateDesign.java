//Designing Templat design pattern for machine learning model...
public class TemplateDesign{
    abstract static  class ModelTrainer{
        abstract public void load(String path);
        abstract public void preprocess();
        abstract public void train();
        abstract public void eval();
        abstract public void save();
        public void TrainPipeline(String path){
             load(path);
             preprocess();
             train();
             eval();
             save();
        }
    }
    public static class DecisionTree extends ModelTrainer{
        @Override 
        public void load(String path){
            System.out.println("DecisionTree model path is :"+path);
        }
        @Override 
        public void preprocess(){
            System.out.println("DecisionTree model is preprocessing/...");
        }
        @Override 
        public void train(){
            System.out.println("DecisionTree model is trained sucessfully!");
        }
        @Override 
        public void eval(){
            System.out.println("DecisionTree model is 99% accuracy received!");
        }
        @Override 
        public void save(){
            System.out.println("DecisionTree model saved as model.h5");
        }
    }
    public static class RandomForest extends ModelTrainer{
        @Override 
        public void preprocess(){
            System.out.println("RandomForest model is preprocessing/...");
        }
        @Override 
        public void train(){
            System.out.println("RandomForest model is trained sucessfully!");
        }
        @Override 
        public void eval(){
            System.out.println("RandomForest model is 99% accuracy received!");
        }
        @Override 
        public void save(){
            System.out.println("RandomForest model saved as model.h5");
        }
        @Override 
        public void load(String path){
            System.out.println("RandomForest model path is :"+path);
        }
    }
    public static void main(String[] args) {
        ModelTrainer mt= new DecisionTree();
        mt.TrainPipeline("Kaggle/decisiotree.mp5");
        mt=new RandomForest();
        mt.TrainPipeline("kaggle/randomforest.mp5");
    }
}