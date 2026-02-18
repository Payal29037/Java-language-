public class Lasagna {
     public int expectedMinutesInOven(){
         return 40;   // TODO: define the 'expectedMinutesInOven()' method
     }
    public int remainingMinutesInOven(int actualMinutesInOven){
        return expectedMinutesInOven()-actualMinutesInOven;  // TODO: define the 'remainingMinutesInOven()' method
    }
    public int preparationTimeInMinutes(int numberOfLayers){
        return numberOfLayers*2;     // TODO: define the 'preparationTimeInMinutes()' method   
    }
    public int totalTimeInMinutes(int numberOfLayers, int numberOfMinutes){
        return preparationTimeInMinutes(numberOfLayers)+ numberOfMinutes;    // TODO: define the 'totalTimeInMinutes()' method
    }
    
public static void main(String[] args){
    Lasagna lasagna = new Lasagna();
    System.out.println(lasagna.expectedMinutesInOven());
    System.out.println(lasagna.remainingMinutesInOven(30));
    System.out.println(lasagna.preparationTimeInMinutes(2));
    System.out.println(lasagna.totalTimeInMinutes(3,20));
 }
}


  

