import java.util.Stack;

public class StackRev {
    public static void main(String[] args) {
        Stack<Integer> original = new Stack<>();
        original.push(1);
        original.push(2);
        original.push(3);
        original.push(4);
        original.push(5);

        System.out.println("Original stack (bottom -> top): " + original);

        Stack<Integer> extra = new Stack<>();

        // Step 1: Move all elements to extra (this reverses order)
        while(!original.isEmpty()){
            extra.push(original.pop());
        }

        // Now 'extra' is the reversed stack
        System.out.println("Reversed stack (bottom -> top): " + extra);
    }
}
