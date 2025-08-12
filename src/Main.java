//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import com.sun.media.sound.RIFFInvalidDataException;
import sun.awt.image.GifImageDecoder;

import java.util.Stack;

/**
 * Collection
 *  Stack LIFO
 *  Queue FIFO
 */

public class Main {

    public static void main(String[] args) {
        MyStack<Character> brackets = new MyStack<>();
        String s = "({[()]})";
        for (int i = 0; i < s.length(); i++) {
            char b = s.charAt(i);
            if (brackets.isEmpty()) {
                brackets.push(b);
                continue;
            }
            char top = brackets.pop();
            if (b == ')' && top == '(') {
                continue;
            }
            if (b == ']' && top == '[') {
                continue;
            }
            if (b == '}' && top == '{') {
                continue;
            }
            brackets.push(top);
            brackets.push(b);
        }
        System.out.println(brackets.isEmpty());



        System.out.println("****************");
        // Калькулятор

        String m = "2+3-1";
        MyStack<Character> calc = new MyStack<>();
        for (char c : m.toCharArray()) {
            calc.push(c);
            if (calc.size() == 3) {
                int op1 = calc.pop() - '0';          // отнимаем не 0, а код нуля, для возврата реального значения
                char operator = calc.pop();
                int op2 = calc.pop() - '0';
                if (operator == '+') {
                    int sum = op1 + op2 + '0';
                    calc.push((char) sum);
                }
                if (operator == '-') {
                    int diff = op2 - op1 + '0';
                    calc.push((char) diff);
                }
            }
        }
        int res = calc.pop() - '0';     // преобразование char в int
        System.out.println(res);

        System.out.println("****************");

        MyStack<Integer> it = new MyStack<>();
        it.push(5);
        it.push(10);
        it.push(6);
        it.push(-2);
        for (int v : it) {
            System.out.println(v);
        }
    }
}