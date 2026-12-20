package Week4lab;

public class Tamagotchi {
    private int hunger;
    private int happiness;
    private int tiredness;
    private int dirtiness;
    
    public Tamagotchi() {
        hunger = 0;
        happiness = 0;
        tiredness = 0;
        dirtiness = 0;
    }
    
    public void feed() {
        hunger -= 5;
        keepFieldsInRange();
    }
    
    public void walk() {
        happiness += 3;
        tiredness += 2;
        keepFieldsInRange();
    }
    
    public void pet() {
        happiness += 5;
        keepFieldsInRange();
    }
    
    public void clean() {
        dirtiness = 0;
    }
    
    public String getMood() {
        if(tiredness == 10) {
            return "asleep";
        } else if(hunger >= 7) {
            return "hungry";
        } else if(tiredness >= 8) {
            return "tired";
        } else if(dirtiness >= 7) {
            return "dirty";
        } else if(happiness >= 7) {
            return "happy";
        } else if(happiness >= 3) {
            return "content";
        } else {
            return "sad";
        }
    }
    
    public void passTime() {
        if(tiredness == 10) {
            // if asleep, then wake up
            tiredness = 0;
        } else {
            // otherwise, become more tired
            tiredness++;
        }
        
        // if hungry, become less happy
        if(hunger >= 7) {
            happiness--;
        }
        
        // if dirty, become less happy
        if(dirtiness >= 7) {
            happiness--;
        }
        
        // become hungrier
        hunger++;
        
        // become dirtier
        dirtiness++;
        
        keepFieldsInRange();
    }
    
    // make sure the fields stay within the range 0--10
    private void keepFieldsInRange() {
        tiredness = clamp(tiredness);
        hunger = clamp(hunger);
        happiness = clamp(happiness);
        dirtiness = clamp(dirtiness);
    }
    
    // clamp an integer to the range 0--10
    private int clamp(int value) {
        if(value < 0) {
            return 0;
        } else if(value > 10) {
            return 10;
        } else {
            return value;
        }
    }

}
