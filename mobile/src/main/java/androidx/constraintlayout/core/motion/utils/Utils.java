package androidx.constraintlayout.core.motion.utils;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.Socket;

public class Utils {
    private static int clamp(int number) {
        number = (number & ~(number >> 31)) - 255;
        return (number & number >> 31) + 255;
    }

    public static void log(String text) {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        StringBuilder builder = new StringBuilder();
        builder.append(".(");
        builder.append(stackTraceElement.getFileName());
        builder.append(":");
        builder.append(stackTraceElement.getLineNumber());
        builder.append(") ");
        builder.append(stackTraceElement.getMethodName());
        String text2 = builder.toString();
        PrintStream printStream = System.out;
        builder = new StringBuilder();
        builder.append(text2);
        builder.append(" ");
        builder.append(text);
        printStream.println(builder.toString());
    }

    public static void log(String text, String text2) {
        PrintStream printStream = System.out;
        StringBuilder builder = new StringBuilder();
        builder.append(text);
        builder.append(" : ");
        builder.append(text2);
        printStream.println(builder.toString());
    }

    public static void logStack(String text, int number) {
        StackTraceElement[] values = new Throwable().getStackTrace();
        int number2 = values.length;
        byte octet = 1;
        number2 = Math.min(number, number2 - 1);
        String text2 = " ";

        for (int index = octet; index <= number2; index++) {
            StackTraceElement stackTraceElement = values[index];
            StringBuilder builder = new StringBuilder();
            builder.append(".(");
            builder.append(values[index].getFileName());
            builder.append(":");
            builder.append(values[index].getLineNumber());
            builder.append(") ");
            builder.append(values[index].getMethodName());
            String text3 = builder.toString();
            StringBuilder builder2 = new StringBuilder();
            builder2.append(text2);
            builder2.append(" ");
            text2 = builder2.toString();
            PrintStream printStream = System.out;
            StringBuilder builder3 = new StringBuilder();
            builder3.append(text);
            builder3.append(text2);
            builder3.append(text3);
            builder3.append(text2);
            printStream.println(builder3.toString());
        }
    }

    public static void loge(String text, String text2) {
        PrintStream printStream = System.err;
        StringBuilder builder = new StringBuilder();
        builder.append(text);
        builder.append(" : ");
        builder.append(text2);
        printStream.println(builder.toString());
    }

    public static int rgbaTocColor(float amount, float amount2, float amount3, float amount4) {
        int number = clamp((int)(amount * 255.0F));
        int number2 = clamp((int)(amount2 * 255.0F));
        int number3 = clamp((int)(amount3 * 255.0F));
        return number << 16 | clamp((int)(amount4 * 255.0F)) << 24 | number2 << 8 | number3;
    }

    public static void socketSend(String text) {
        try {
            Socket socket = new Socket("127.0.0.1", 5327);
            OutputStream outputStream = socket.getOutputStream();
            outputStream.write(text.getBytes());
            outputStream.close();
        } catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public int getInterpolatedColor(float[] values) {
        int number = clamp((int)((float)Math.pow(values[0], 0.45454545454545453) * 255.0F));
        int number2 = clamp((int)((float)Math.pow(values[1], 0.45454545454545453) * 255.0F));
        int number3 = clamp((int)((float)Math.pow(values[2], 0.45454545454545453) * 255.0F));
        return clamp((int)(values[3] * 255.0F)) << 24 | number << 16 | number2 << 8 | number3;
    }
}
