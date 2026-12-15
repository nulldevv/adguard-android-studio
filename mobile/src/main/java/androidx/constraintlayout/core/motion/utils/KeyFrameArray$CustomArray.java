package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import java.io.PrintStream;
import java.util.Arrays;

/** KeyFrameArray.java */
public class KeyFrameArray$CustomArray {
    private static final int EMPTY = 999;
    int count;
    int[] keys = new int[101];
    CustomAttribute[] values = new CustomAttribute[101];

    public KeyFrameArray$CustomArray() {
        this.clear();
    }

    public void append(int number, CustomAttribute customAttribute) {
        if (this.values[number] != null) {
            this.remove(number);
        }

        this.values[number] = customAttribute;
        int[] keys = this.keys;
        int number2 = this.count++;
        keys[number2] = number;
        Arrays.sort(keys);
    }

    public void clear() {
        Arrays.fill(this.keys, 999);
        Arrays.fill(this.values, null);
        this.count = 0;
    }

    public void dump() {
        PrintStream printStream = System.out;
        StringBuilder builder = new StringBuilder();
        builder.append("V: ");
        builder.append(Arrays.toString(Arrays.copyOf(this.keys, this.count)));
        printStream.println(builder.toString());
        printStream.print("K: [");

        for (int index = 0; index < this.count; index++) {
            printStream = System.out;
            StringBuilder builder2 = new StringBuilder();
            String text;
            if (index == 0) {
                text = "";
            } else {
                text = ", ";
            }

            builder2.append(text);
            builder2.append(this.valueAt(index));
            printStream.print(builder2.toString());
        }

        System.out.println("]");
    }

    public int keyAt(int number) {
        return this.keys[number];
    }

    public void remove(int number) {
        this.values[number] = null;
        int number2 = 0;
        int number3 = 0;

        while (true) {
            int count = this.count;
            if (number2 >= count) {
                this.count = count - 1;
                return;
            }

            int[] keys = this.keys;
            count = number3;
            if (number == keys[number2]) {
                keys[number2] = 999;
                count = number3 + 1;
            }

            if (number2 != count) {
                keys[number2] = keys[count];
            }

            number3 = count + 1;
            number2++;
        }
    }

    public int size() {
        return this.count;
    }

    public CustomAttribute valueAt(int number) {
        return this.values[this.keys[number]];
    }
}
