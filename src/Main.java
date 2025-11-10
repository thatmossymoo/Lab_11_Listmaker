import java.util.ArrayList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        boolean done = false;
        ArrayList<String> myArrList = new ArrayList<>();
        Scanner in = new Scanner(System.in);
        String userInput;
        System.out.println("Menu:");
        System.out.println("---------------------------------");
        System.out.println("A – Add an item to the list");
        System.out.println("D – Delete an item from the list");
        System.out.println("I – Insert an item into the list");
        System.out.println("P – Display the list");
        System.out.println("Q - Quit");
        while (!done) {
            System.out.println("---------------------------------");
            System.out.println("Your current list:");
            listDisplay(myArrList);
            System.out.println("---------------------------------");
            userInput = SafeInput.getRegExString(in, "Choose an option from the menu", "[AaDdIiPpQq]");
            userInput = userInput.toUpperCase();
            switch (userInput) {
                case "A":
                    addList(in, myArrList);
                    break;
                case "D":
                    delList(in, myArrList);
                    break;
                case "I":
                    insertList(in, myArrList);
                    break;
                case "P":
                    printDisplay(myArrList);
                    break;
                case "Q":
                    done = SafeInput.getYNConfirm(in, "Are you sure you want to quit?");
                    break;

            }
        }

    }

    private static void addList(Scanner in, ArrayList<String> myArrList) {

        String add = SafeInput.getNonZeroLenString(in, "Input String you would like to add");
        myArrList.add(add);

    }

    private static void delList(Scanner in, ArrayList<String> myArrList) {

        int size = myArrList.size() - 1;
        int toDel;
        if (myArrList.size() == 0) {
            System.out.println("Nothing to delete!");
        } else {
            toDel = SafeInput.getRangedInt(in, "Which item would you like to delete?", 0, size);
            myArrList.remove(toDel);
        }

    }

    private static void insertList(Scanner in, ArrayList<String> myArrList) {

        int size = myArrList.size();
        int whereInsert;
        String toInsert;
        whereInsert = SafeInput.getRangedInt(in, "Where would you like to insert?", 0, size);
        toInsert = SafeInput.getNonZeroLenString(in, "Input string you would like to insert");
        myArrList.add(whereInsert, toInsert);
    }


    private static void listDisplay(ArrayList<String> myArrList) {

        for (int x = 0; x < myArrList.size(); x++) {
            System.out.println(x + ". " + myArrList.get(x));
        }

    }

    private static void printDisplay(ArrayList<String> myArrList) {

        for (int x = 0; x < myArrList.size(); x++) {
            System.out.println(myArrList.get(x));
        }

    }
}
