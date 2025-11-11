// src/Main.java
// Added comments only by copilot — original code logic unchanged.
// The program reads a number of dice from standard input, rolls that many dice,
// prints an ASCII die for each roll and the total sum.

//--- Utility imports would normally appear here if needed ---//
// (Do not add or change code — imports assumed to be present elsewhere)

void main() {
    //--- Utils ---//
    // Scanner for reading user input and Random for dice rolls
    Scanner input = new Scanner(System.in);
    Random random = new Random();

    //--- Variables ---//
    int numOfDice;
    int total = 0;


    while(true) {
        // Prompt the user for the number of dice to roll
        System.out.print("Enter the # of dice: ");

        //--- An if statement that forces the user to enter an int ---//
        // If the next token is not an integer, notify the user and continue the loop
        if (!input.hasNextInt()) {
            System.out.println("# of dice must be an integer");
            input.next(); // clear invalid input
            continue;
        }
        numOfDice = input.nextInt();

        //--- An if statement that checks if the user typed a number less or equal to 0 ---//
        // Reject non-positive numbers and repeat the prompt
        if (numOfDice <= 0) {
            System.out.println("# of dice must be greater than 0!");
        } else {
            // Valid input — exit the input loop
            break;
        }

    }

    // Roll the requested number of dice, print each die and accumulate the total
    for(int i = 0; i < numOfDice; i++){
        int roll = random.nextInt(1, 7); // generate a value in [1,6]
        printDie(roll);
        System.out.println("You rolled: " + roll);
        total += roll;
    }
    System.out.println("Total: " + total);
}

// printDie renders an ASCII art representation of a die face for values 1..6
void printDie(int roll){
    String dice1 = """
             -------
            |       |
            |   ⚫   |
            |       |
             -------
            """;
    String dice2 = """
             -------
            |⚫      |
            |       |
            |      ⚫|
             -------
            """;
    String dice3 = """
             -------
            |⚫      |
            |   ⚫   |
            |      ⚫|
             -------
            """;
    String dice4 = """
             -------
            |⚫     ⚫|
            |       |
            |⚫     ⚫|
             -------
            """;
    String dice5 = """
             -------
            |⚫     ⚫|
            |   ⚫   |
            |⚫     ⚫|
             -------
            """;
    String dice6 = """
             -------
            |⚫     ⚫|
            |⚫     ⚫|
            |⚫     ⚫|
             -------
            """;
    // Select the correct ASCII die to print based on roll
    switch(roll){
        case 1 -> System.out.println(dice1);
        case 2 -> System.out.println(dice2);
        case 3 -> System.out.println(dice3);
        case 4 -> System.out.println(dice4);
        case 5 -> System.out.println(dice5);
        case 6 -> System.out.println(dice6);
    }

}
