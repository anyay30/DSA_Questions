import java.util.*;

public class  tcs{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = Integer.parseInt(sc.nextLine().trim());
        String sMark = sc.nextLine().trim();
        List<String> shuffled = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            shuffled.add(sc.nextLine());
        }
        String oMark = sc.nextLine().trim();
        List<String> original = new ArrayList<>();
        for (int i = 0; i < N; i++) {
            original.add(sc.nextLine());
        }

        int max = 0;

        for (int start = 0; start < N; start++) {
            for (int end = start + 1; end <= N; end++) {
                List<String> segment = shuffled.subList(start, end);
                
                for (int p = 0; p <= N - segment.size(); p++) {
                    boolean match = true;
                    for (int k = 0; k < segment.size(); k++) {
                        if (!segment.get(k).equals(original.get(p + k))) {
                            match = false;
                            break;
                        }
                    }
                    if (match && segment.size() > max) {
                        max = segment.size();
                    }
                }
            }
        }
        System.out.println(N - max);
    }
}
