import java.util.Arrays;
import java.util.Scanner;

public class Main {
    static Scanner scan = new Scanner(System.in);
    static char[][] seats = new char[5][6];
    static String[] movieNames = {"Superman", "Avatar", "Minecraft", "Inside Out", "F1"};

    //bonus setup part
    static void customSetup(){
        int rows,cols,n;
        do {
            System.out.println("Enter number of rows (1-9): ");
            rows = scan.nextInt();
        }while (rows < 1 || rows > 9);
        do {
            System.out.println("Enter number of columns (1-9): ");
            cols = scan.nextInt();
        }while (cols < 1 || cols > 9);
        seats = new char[rows][cols];

        do {
            System.out.println("Enter number of movies: ");
            n = scan.nextInt();
        }while (n<1);
        scan.nextLine();
        movieNames = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter movie " + (i+1) + " name: ");
            movieNames[i] = scan.nextLine();
        }
    }

    static void initSeats(){
        for (char[] seat : seats) {
            Arrays.fill(seat, 'O');
        }
    }

    static void printMenu() {
        System.out.println("----- CINEMA BOOKING -----");
        System.out.println("1. Display seats");
        System.out.println("2. Book Seat");
        System.out.println("3. Cancel Booking");
        System.out.println("4. Show all movies");
        System.out.println("5. Show number of available and booked seats");
        System.out.println("0. Exit");
    }

    //features
    static void displaySeats(){
        System.out.println("O = Available, X = Booked");
        System.out.println();
        System.out.print("    ");
        for (int j=1;j<=seats[0].length;j++) System.out.print(j+" ");
        System.out.println();
        for (int i =0;i<seats.length;i++){
            System.out.print("R" + (i + 1)+ "  ");
            for (int j=0;j<seats[i].length;j++)
                System.out.print(seats[i][j]+" ");
            System.out.println();
        }
        if(isAlmostFull()) System.out.println("Almost full");
    }

    static void bookSeat(){
        System.out.println("Enter seat number (eg 12 = row 1, seat 2): ");
        int num = scan.nextInt();
        int row = num / 10;
        int col = num % 10;

        if (num < 0 || row < 1 || col < 1 || row > seats.length || col > seats[0].length) {
            System.out.println("Invalid Seat.");
        }else if (seats[row-1][col-1] == 'X'){
            System.out.println("Seat is already booked.");
        }else{
            seats[row-1][col-1] = 'X';
            System.out.println("Seat booked successfully.");
            if (isAlmostFull()) System.out.println("Almost full");
        }
    }

    static void cancelBooking(){
        System.out.print("Enter seat number (eg 12 = row 1, seat 2): ");
        int num = scan.nextInt();
        int row = num / 10;
        int col = num % 10;

        if (num < 0 || row < 1 || row > seats.length || col < 1 || col > seats[0].length) {
            System.out.println("Invalid Seat.");
        } else if (seats[row - 1][col - 1] == 'O') {
            System.out.println("This seat is not booked.");
        } else {
            seats[row - 1][col - 1] = 'O';
            System.out.println("Booking cancelled.");
        }
    }

    static void showMovies(){
        System.out.println("Movies: ");
        for (int i=0;i<movieNames.length;i++){
            System.out.println((i + 1)+ ". " + movieNames[i]);
        }
        System.out.println();
    }

    static void showStats(){
        int booked = countBooked();
        int total = seats.length * seats[0].length;
        System.out.println("Booked seats: " + booked);
        System.out.println("Available seats: " + (total-booked));

        System.out.print("Booked list: ");
        if(booked == 0) System.out.println("None");
        else {
            for (int i = 0; i < seats.length; i++) {
                for (int j = 0; j < seats[i].length; j++) {
                    if (seats[i][j] == 'X') {
                        System.out.print((i + 1) + "" + (j + 1) + " ");
                    }
                }
            }
        }
        System.out.println();

        if(isAlmostFull()) System.out.println("Almost full");
    }


    //helpers
    static boolean isAlmostFull(){
        int total = seats.length * seats[0].length;
        return (countBooked() * 100 / total) > 80;
    }

    static int countBooked(){
        int count = 0;
        for (char[] seat : seats) {
            for (int j = 0; j < seat.length; j++) {
                if (seat[j] == 'X') count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        //bonus part
        System.out.println("Custom rows, columns, movies? (y/n): ");
        String choice = scan.next();
        if (choice.equalsIgnoreCase("y")) {
            customSetup();
        }
        initSeats();

        int menuChoice = 0;
        do{
            printMenu();
            System.out.println("Enter your choice: ");
            menuChoice = scan.nextInt();
            switch (menuChoice) {
                case 1: displaySeats(); break;
                case 2: bookSeat();break;
                case 3: cancelBooking(); break;
                case 4: showMovies(); break;
                case 5: showStats(); break;
                case 0:
                    System.out.println("Thank your for visiting. Goodbye!"); break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }while(menuChoice != 0);

    }
}