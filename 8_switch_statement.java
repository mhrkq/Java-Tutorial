class switch_statement {
    public static void main(String[] args) {
        
        // #15 SWITCH STATEMENT

        int n = 3;

        switch(n){
            case 1:
                System.out.println("Monday"); // Adding break statements prevents the fall-through behavior 
                break;
            case 2:
                System.out.println("Tueday"); // and ensures that only the code associated 
                break;
            case 3:
                System.out.println("Wednesday"); // with the matched case is executed.
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
            default:
                System.out.println("Enter a valid number"); // if none of the cases match
        }

        // CHANGES IN SWITCH STATEMENT !! change : with arrow -> don't need to add break; anymore !!

        String day = "Monday";
        String result = "";

        switch(day)
        {
            case "Saturday", "Sunday" -> result = "9am";

            case "Monday" -> result = "7am";
            
            default -> result = "8am";
            
        }

        System.out.println(result);

        String resulta = switch(day) // another way
        {
            case "Saturday", "Sunday" -> "9am";

            case "Monday" -> "7am";
            
            default -> "8am";
            
        };

        System.out.println(resulta);
    }
}
