package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.FlexBuffers$Reference;
import androidx.emoji2.text.flatbuffer.FlexBuffers$Sized;
import androidx.emoji2.text.flatbuffer.FlexBuffers$Unsigned;

/** FlexBuffers.java */
public class FlexBuffers$Vector extends FlexBuffers$Sized {
    private static final FlexBuffers$Vector EMPTY_VECTOR = new FlexBuffers$Vector(FlexBuffers.access$000(), 1, 1);

    public FlexBuffers$Vector(ReadBuf readBuf, int number, int number2) {
        super(readBuf, number, number2);
    }

    public static FlexBuffers$Vector empty() {
        return EMPTY_VECTOR;
    }

    public FlexBuffers$Reference get(int number) {
        long number2 = this.size();
        long number3 = number;
        if (number3 >= number2) {
            return FlexBuffers$Reference.access$600();
        } else {
            int number4 = FlexBuffers$Unsigned.byteToUnsignedInt(super.bb.get((int)(super.end + number2 * super.byteWidth + number3)));
            int number5 = super.end;
            int number6 = super.byteWidth;
            return new FlexBuffers$Reference(super.bb, number5 + number * number6, super.byteWidth, number4);
        }
    }

    public boolean isEmpty() {
        boolean flag = this == EMPTY_VECTOR;

        return flag;
    }

    public int size() {
        return super.size();
    }

    public String toString() {
        return super.toString();
    }

    public StringBuilder toString(StringBuilder builder) {
        builder.append("[ ");
        int number = this.size();

        for (int index = 0; index < number; index++) {
            this.get(index).toString(builder);
            if (index != number - 1) {
                builder.append(", ");
            }
        }

        builder.append(" ]");
        return builder;
    }
}
