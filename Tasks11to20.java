void main() {
    Scanner azizlox = new Scanner(System.in);

//     ЗАДАЧА 11

    int[] eleventh = {2,4,6,8,1,3,5,7};
    int sum = 0;
    for(int i = 0; i < eleventh.length; i++){
        if (i % 2 != 0){
            sum += eleventh[i];
        }
    }
    System.out.println("Sum is " + sum);

    // ЗАДАЧА 12

    int[] twelve = new int[10];
    int devisibleby3 = 0;
    for(int i = 0; i < twelve.length; i++){
        twelve[i] = azizlox.nextInt();
    }
    for(int i = 0; i < twelve.length; i++){
        if (twelve[i] % 3 == 0){
            devisibleby3++;
        }
    }
    System.out.print("Count: " + devisibleby3);

    // ЗАДАЧА 13

    int[] thirteen = {2,0,0,8,1,3,5,4};
    for(int i : thirteen){
        System.out.print(i + " ");
    }
    boolean found = false;
    System.out.print("Search: ");
    int search = azizlox.nextInt();
    for(int i = 0; i < thirteen.length; i++){
        if (thirteen[i] == search){
            found = true;
            System.out.println("Found at index " + i);
            break;
        }
    }
    if(!found){
        System.out.println("Not found");
    }

    // ЗАДАЧА 14

    int[] fourteen = {11,4,2,18,1,13,15};
    for(int i : fourteen){
        System.out.print(i + " ");
    }
    System.out.print("Limit: ");
    int limit = azizlox.nextInt();
    for(int i = 0; i < fourteen.length; i++){
        if (fourteen[i] > limit){
            fourteen[i] = limit;
        }
        System.out.print(fourteen[i] + " ");
    }
    System.out.println("\nLimit: "+limit );

    // ЗАДАЧА 15

    int[] fifteen = new int[5];
    int summary = 0;
    int avg = 0;
    System.out.println("Введите 5 элементов: ");
    for(int i = 0; i < fifteen.length; i++){
        fifteen[i] = azizlox.nextInt();
    }
    for(int i :fifteen){
        System.out.print(i + " ");
    }
    for(int i = 0; i < fifteen.length; i++){
        summary += fifteen[i];
        avg = summary/5;
    }
    System.out.println("\nTotal: "+summary);
    System.out.println("Average: "+avg);

    // ЗАДАЧА 16

    int[] sixteen = new int[6];
    int countPassed = 0;
    for (int i = 0; i < sixteen.length; i++) {
        sixteen[i] = azizlox.nextInt();
        if (sixteen[i] >= 60 && sixteen[i] <= 100) {
            countPassed++;
        }
    }
    System.out.print("Passed: " + countPassed);
    System.out.println("");

    // ЗАДАЧА 17

    int[] seventeen = {1, 3, 5, 2, 4, 6};
    int[] doubleseventeen = new int[seventeen.length];
    for (int i = 0; i < seventeen.length; i++) {
        System.out.print(seventeen[i] + " ");
    }
    for (int i = 0; i < seventeen.length; i++) {
        doubleseventeen[i] = seventeen[i] * 2;
    }
    System.out.println(" ");
    for (int i = 0; i < doubleseventeen.length; i++) {
        System.out.print(doubleseventeen[i] + " ");
    }
    System.out.println(" ");

    // ЗАДАЧА 18

    int[] eigtheen = {6, 2, 3, 8, 7, 6};
    int[] eigtheen2 = {6, 2, 3, 8, 7, 6};
    int match = 0;
    for (int i = 0; i < eigtheen.length; i++) {
        {
            if (eigtheen[i] == eigtheen2[i]) {
                match++;

            }
        }
    }
    System.out.println("\nMatches: " + match);
    System.out.println(" ");

    // ЗАДАЧА 19

    int[][] nineteen1 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
    };
    System.out.println("Your matrix: ");
    for (int i = 0; i < nineteen1.length; i++) {
        for (int j = 0; j < nineteen1[i].length; j++) {
            System.out.print(nineteen1[i][j] + " ");
        }
        System.out.println();
    }

    for (int i = 0; i < nineteen1.length; i++) {
        int row1 = 0;
        for (int j = 0; j < nineteen1[i].length; j++) {
            row1 += nineteen1[i][j];
        }
        System.out.print(row1+" ");
    }
    System.out.println(" ");

    // ЗАДАЧА 20

    System.out.println(" ");
    System.out.println("Your matrix: ");
    int[][] twenty = {
            {5, 2, 3, 1},
            {1, 2, 3, 4},
            {9, 1, 11, 12}
    };
    for (int i = 0; i < twenty.length; i++) {
        for (int j = 0; j < twenty[i].length; j++) {
            System.out.print(twenty[i][j] + " ");
        }
        System.out.println();
    }
    System.out.print("Largest in each row: ");
    for (int i = 0; i < twenty.length; i++) {
        int largest = twenty[i][0];
        for (int j = 0; j < twenty[i].length; j++) {
            if(twenty[i][j] > largest) {
                largest = twenty[i][j];
            }
        }
        System.out.print(largest + " ");
    }
}