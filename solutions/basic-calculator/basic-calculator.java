import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int calculate(String s) {
        Deque<Integer> values = new ArrayDeque<>();
        Deque<Character> ops = new ArrayDeque<>();

        int n = s.length();
        boolean expectOperand = true;

        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);

            if (c == ' ') {
                continue;
            }

            if (Character.isDigit(c)) {
                int num = 0;
                while (i < n && Character.isDigit(s.charAt(i))) {
                    num = num * 10 + (s.charAt(i) - '0');
                    i++;
                }
                i--;
                values.push(num);
                expectOperand = false;
            } else if (c == '(') {
                ops.push(c);
                expectOperand = true;
            } else if (c == ')') {
                while (!ops.isEmpty() && ops.peek() != '(') {
                    applyTop(values, ops.pop());
                }
                if (!ops.isEmpty() && ops.peek() == '(') {
                    ops.pop();
                }
                expectOperand = false;
            } else if (c == '+' || c == '-') {
                if (c == '-' && expectOperand) {
                    values.push(0);
                }

                while (!ops.isEmpty() && precedence(ops.peek()) >= precedence(c)) {
                    applyTop(values, ops.pop());
                }
                ops.push(c);
                expectOperand = true;
            }
        }

        while (!ops.isEmpty()) {
            applyTop(values, ops.pop());
        }

        return values.isEmpty() ? 0 : values.pop();
    }

    private int precedence(char op) {
        if (op == '+' || op == '-') {
            return 1;
        }
        return 0;
    }

    private void applyTop(Deque<Integer> values, char op) {
        int b = values.pop();
        int a = values.pop();
        if (op == '+') {
            values.push(a + b);
        } else if (op == '-') {
            values.push(a - b);
        }
    }
}