
package hw2;

import java.io.*;
import java.net.*;

public class CalculatorTCPClient {

    public static void main(String[] args) throws IOException {

        Socket socket = new Socket("localhost", 9090);

        PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

        BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

        BufferedReader userInput = new BufferedReader(
                new InputStreamReader(System.in));

        String expression;

        System.out.println("Enter an expression or exit:");

        while ((expression = userInput.readLine()) != null) {

            out.println(expression);

            if (expression.equals("exit")) {
                break;
            }

            String result = in.readLine();

            System.out.println(expression + " = " + result);

            System.out.println("Enter an expression or exit:");
        }

        in.close();
        out.close();
        userInput.close();
        socket.close();
    }
}
