package h1.q1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String word = scanner.nextLine();
        word = " " + word.toLowerCase() + " ";

        String line = scanner.nextLine();
        line = line.toLowerCase();
        line = " " + line.toLowerCase() + " ";

        int cnt = 0;
        int tempIndex = -1;
        while (true) {
            tempIndex = line.indexOf(word, tempIndex + 1);
            if (tempIndex == -1) {
                break;
            }
            cnt++;
        }

        int firstIndex = 0;
        firstIndex = line.indexOf(word);
        if (cnt == 0) {
            System.out.println(-1);
        } else {
            System.out.print(cnt + " " + firstIndex);
        }
    }
}
