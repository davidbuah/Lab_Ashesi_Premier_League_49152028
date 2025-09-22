import java.util.Scanner;
public class PlayerSelection {
    public static void main(String[] args) {
        //Declaring the variables to be used throughout.
        String name;
        int age, jerseyNumber;
        float height, weight;

        //Accepting input for the name of the player
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter player's name: ");
        name = input.nextLine();

        //Accepting input for the age of the player
        Scanner myAge = new Scanner(System.in);
        System.out.println("Please enter your age");
        age = myAge.nextInt();

        //Accepting input for the height of the player
        Scanner myHeight = new Scanner(System.in);
        System.out.println("Please enter your height in meters: ");
        height = myHeight.nextFloat();

        //Accepting input for the weight of the player
        Scanner myWeight = new Scanner(System.in);
        System.out.println("Please enter player's weight in pounds: ");
        weight = myWeight.nextFloat();

        //Accepting input for the Jersey number of the player
        Scanner myNum = new Scanner(System.in);
        System.out.println("Please enter player's jersey number: ");
        jerseyNumber = myNum.nextInt();

        //Displaying all the inputs
        System.out.println("Player Name-" + name);
        System.out.println("Age-" + age);
        System.out.println("Height-" + height + "m");
        System.out.println("Weight-" + weight + "lbs");
        System.out.println("Jersey Number-" + jerseyNumber);


        final double POUND = 0.45359237d;
        final int METER = 100;
        double newWeight = weight * POUND;
        float newHeight = height * METER;
        int weight2 = (int) newWeight;



        System.out.println("Player Name-" + name);
        System.out.println("Age-" + age);
        if(age<20){
            System.out.println(age+ " -Rising Star");
        }
        else if(age>=20 && age<=30){
            System.out.println(age+" -Prime Player");
        }
        else{
            System.out.println(age +" -Veteran");
        }
        System.out.println("Height-" + newHeight + "cm");
        System.out.println("Weight-" + weight2 + "kg");
        System.out.println("Jersey Number-" + jerseyNumber);
        // Using switch to find the position of player
        switch(jerseyNumber){
            case 1:
                System.out.println("Goalkeeper");
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Defender");
                break;
            case 6:
            case 8:
                System.out.println("Midfielder");
                break;
            case 7:
            case 11:
                System.out.println("Winger");
                break;
            case 9:
                System.out.println("Striker");
                break;
            case 10:
                System.out.println("Playmaker");
                break;
            default:
                System.out.println("Player position not known");
        }


        //Checking Player's eligibility
        if (age>=18 && age<=35 && weight2>=90){
            System.out.println("Eligible");
        }
        else{
            System.out.println("Not Eligible.");
        }

        //Line up decision
        if (age>=20 && age<=30){
            if (weight2<80){
                System.out.println("Starting line up");
            }
        }
        else{
            System.out.println("Bench");
        }

        String eligibility=(age>=18 && age<=35 && weight2>=90)?"Play":"Rest";
        System.out.println("Final Decision " + eligibility);
        String attacker=(jerseyNumber==10 || jerseyNumber==7 || jerseyNumber==11 || jerseyNumber==9)?"Yes":"No";
        System.out.println("Attacker: "+ attacker);
    }
}