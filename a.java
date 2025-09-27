import java.util.Stack;

public class a {
    public static void reverse(Stack<Integer> s) {
        if (!s.isEmpty()) {
            int x = s.pop();
            reverse(s);
            insertBottom(s, x);
        }
    }
    
    static void insertBottom(Stack<Integer> s, int x) {
        if (s.isEmpty()) {
            s.push(x);
        } else {
            int temp = s.pop();
            insertBottom(s, x);
            s.push(temp);
        }
    }
}
