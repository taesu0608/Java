package codingTest.LeetCode;

public class no2914 {
    public static void main(String[] args) {
        String s = "110111";
        int cnt = 0;
        for (int i = 0; i < s.length(); i += 2) {
            if (s.charAt(i) != s.charAt(i + 1)) {cnt++;}
        }

        System.out.println(cnt);
    }
}
