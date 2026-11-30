
package hw2;

import java.io.*;
import java.net.*;

public class CalculatorTCPServer {

    public static void main(String[] args) throws IOException {

        ServerSocket serverSocket = new ServerSocket(9090);
        System.out.println("Server is listening on port 9090");

        while (true) {

            Socket clientSocket = serverSocket.accept();
            System.out.println("New client connected");

            PrintWriter out = new PrintWriter(
                    clientSocket.getOutputStream(), true);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(clientSocket.getInputStream()));

            double ans = 0;
            boolean hasAns = false;

            String inputLine;

            while ((inputLine = in.readLine()) != null) {

                if (inputLine.equals("exit")) {
                    break;
                }

                System.out.println("Received: " + inputLine);

                String[] parts = inputLine.split(" ", -1);

                if (parts.length != 3) {
                    out.println("Error: Invalid expression");
                    continue;
                }

                String operator = parts[1];

                if (!operator.equals("+") &&
                    !operator.equals("-") &&
                    !operator.equals("*") &&
                    !operator.equals("/")) {

                    out.println("Error: Invalid expression");
                    continue;
                }

                try {
                    double num1 = 0;
                    double num2 = 0;
                    double result = 0;

                    if (!parts[0].equals("ANS")) {
                        num1 = Double.parseDouble(parts[0]);
                    }

                    if (!parts[2].equals("ANS")) {
                        num2 = Double.parseDouble(parts[2]);
                    }

                    if (parts[0].equals("ANS") ||
                        parts[2].equals("ANS")) {

                        if (!hasAns) {
                            out.println("Error: No previous result");
                            continue;
                        }

                        if (parts[0].equals("ANS")) {
                            num1 = ans;
                        }

                        if (parts[2].equals("ANS")) {
                            num2 = ans;
                        }
                    }

                    switch (operator) {

                        case "+":
                            result = num1 + num2;
                            break;

                        case "-":
                            result = num1 - num2;
                            break;

                        case "*":
                            result = num1 * num2;
                            break;

                        case "/":
                            if (num2 == 0) {
                                out.println("Error: Division by zero");
                                continue;
                            }

                            result = num1 / num2;
                            break;
                    }

                    ans = result;
                    hasAns = true;

                    out.println(result);

                } catch (NumberFormatException e) {
                    out.println("Error: Invalid expression");
                }
            }

            in.close();
            out.close();
            clientSocket.close();

            System.out.println("Client disconnected");
        }
    }
}
