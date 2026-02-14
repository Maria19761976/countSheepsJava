
public class SheepCounter {

    public static void main(String[] args) {

        Boolean[] list1 = {
                true, true, true, false, true, true, true, true, true,
                false, true, false, true, false, false, true, true,
                true, true, true, false, false, true, true
        };

        Boolean[] list2 = {
                false, false, false
        };

        countSheep(list1);
        countSheep(list2);
    }

    public static void countSheep(Boolean[] flock) {

        int sheepCounter = 0;

        for (Boolean animal : flock) {
            if (animal) {
                sheepCounter++;
            }
        }

        if (sheepCounter > 0) {
            System.out.println("There are " + sheepCounter + " sheep in total");
        }

        if (sheepCounter == 0) {
            System.out.println("UPS!!! Wolfs eaten Sheeps");
        }
    }
}

