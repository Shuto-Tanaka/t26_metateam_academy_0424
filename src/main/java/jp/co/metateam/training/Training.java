package jp.co.metateam.training;

public class Training {
    public static void main(String[] args) {
        // 問1
        int weight = 10;
        int currentweight = 30;
        int increase = currentWeight - weight;

        System.out.println(increase);

        // 問2 
        int n = 50; // カードの総枚数
        int m = 3;  // 人数
        int p = 10; // 1人あたりに配る枚数

        int remainingCards = n - (m * p);

        System.out.println(remainingCards);


        // 問3
        String[] messages = {"book", "pen", "car", "computer"};
        int max = messages[0].length();
        int min = messages[0].length();

        for (int i = 1; i < messages.length; i++) {
            int len = messages[i].length();
            if (len > max) {max = len;}
            if (len < min) {min = len;}
        }

        System.out.println(maxLen - minLen);

    }
}
