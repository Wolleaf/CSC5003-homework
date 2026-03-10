package h1.q3;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.StreamTokenizer;
import java.util.*;

public class Main {

    static StreamTokenizer st = new StreamTokenizer(new BufferedReader(new InputStreamReader(System.in)));

    static int nextInt() throws Exception {
        st.nextToken();
        return (int) st.nval;
    }

    public static void main(String[] args) throws Exception {
        int n = nextInt();
        int r = nextInt();
        int q = nextInt();
        Player[] players = new Player[2 * n];
        for (int i = 0; i < 2 * n; i++) {
            players[i] = new Player();
            players[i].id = i + 1;
            players[i].score = nextInt();
        }
        for (int i = 0; i < 2 * n; i++) {
            players[i].value = nextInt();
        }

        Arrays.sort(players);
        List<Player> winList = new ArrayList<>(n);
        List<Player> loseList = new ArrayList<>(n);
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < n; j++) {
                int first = 2 * j;
                int second = 2 * j + 1;
                if (players[first].value < players[second].value) {
                    players[second].score++;
                    winList.add(players[second]);
                    loseList.add(players[first]);
                } else {
                    players[first].score++;
                    winList.add(players[first]);
                    loseList.add(players[second]);
                }
            }
            int first = 0;
            int second = 0;
            int index = 0;
            while (first < n && second < n) {
                if (winList.get(first).compareTo(loseList.get(second)) < 0 ) {
                    players[index] = winList.get(first);
                    first++;
                } else {
                    players[index] = loseList.get(second);
                    second++;
                }
                index++;
            }
            while (first < n) {
                players[index] = winList.get(first);
                first++;
                index++;
            }
            while (second < n) {
                players[index] = loseList.get(second);
                second++;
                index++;
            }
            winList.clear();
            loseList.clear();
        }
        System.out.println(players[q - 1].id);
    }

    static class Player implements Comparable<Player> {
        int id;
        int score;
        int value;

        @Override
        public int compareTo(Player o) {
            if (this.score == o.score) {
                return this.id - o.id;
            }
            return o.score - this.score;
        }
    }
}
