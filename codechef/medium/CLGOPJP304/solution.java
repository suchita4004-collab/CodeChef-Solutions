import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class Multiplier extends Thread {
    
    private List<Integer> inputList;
    private List<Integer> outputList;
    private int startIndex;
    private int stepSize;

    public Multiplier(List<Integer> inputList, List<Integer> outputList, int startIndex,int stepSize) {
        this.inputList =inputList;
        this.outputList=outputList;
        this.startIndex=startIndex;
        this.stepSize=stepSize;
    }
        

    @Override
    public void run() {
        for (int i =startIndex; i<inputList.size(); i += stepSize){
            outputList.set(i, inputList.get(i)*2);
            Thread.yield();
        }
        
    }
}

class Codechef {
    public static void main(String[] args) {
        List<Integer> inputList = new ArrayList<>();
        List<Integer> outputList = new ArrayList<>();

        // Initialize the inputList
        for (int i = 1; i <= 6; i++) {
            inputList.add(i);
        
        }

        // Initialize the outputList with the same size as the inputList
        for (int i = 0; i < 6; i++) {
            outputList.add(0);
        }

        Multiplier evenMultiplier = new Multiplier(inputList, outputList, 0,2);
        Multiplier oddMultiplier = new Multiplier(inputList, outputList, 1,2);

        evenMultiplier.start();
        oddMultiplier.start();

        try {
            evenMultiplier.join();
            oddMultiplier.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Print the outputList
        System.out.println("Output List: " + outputList);
    }
}
