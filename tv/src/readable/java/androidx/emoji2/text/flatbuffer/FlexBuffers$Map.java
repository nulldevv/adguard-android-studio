package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.FlexBuffers$KeyVector;
import androidx.emoji2.text.flatbuffer.FlexBuffers$Reference;
import androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector;
import androidx.emoji2.text.flatbuffer.FlexBuffers$Vector;
import java.nio.charset.StandardCharsets;

/** FlexBuffers.java */
public class FlexBuffers$Map extends FlexBuffers$Vector {
    private static final FlexBuffers$Map EMPTY_MAP = new FlexBuffers$Map(FlexBuffers.access$000(), 1, 1);

    public FlexBuffers$Map(ReadBuf readBuf, int number, int number2) {
        super(readBuf, number, number2);
    }

    private int binarySearch(FlexBuffers$KeyVector keyVector, byte[] bytes) {
        int number = keyVector.size() - 1;
        int number2 = 0;

        while (number2 <= number) {
            int number3 = number2 + number >>> 1;
            int number4 = keyVector.get(number3).compareTo(bytes);
            if (number4 < 0) {
                number2 = number3 + 1;
            } else {
                if (number4 <= 0) {
                    return number3;
                }

                number = number3 - 1;
            }
        }

        return -(number2 + 1);
    }

    public static FlexBuffers$Map empty() {
        return EMPTY_MAP;
    }

    public FlexBuffers$Reference get(String text) {
        return this.get(text.getBytes(StandardCharsets.UTF_8));
    }

    public FlexBuffers$Reference get(byte[] bytes) {
        FlexBuffers$KeyVector keyVector = this.keys();
        int number = keyVector.size();
        int number2 = this.binarySearch(keyVector, bytes);
        return number2 >= 0 && number2 < number ? this.get(number2) : FlexBuffers$Reference.access$600();
    }

    public FlexBuffers$KeyVector keys() {
        int number = super.end - super.byteWidth * 3;
        ReadBuf readBuf = super.bb;
        int number2 = FlexBuffers.access$200(readBuf, number, super.byteWidth);
        ReadBuf readBuf2 = super.bb;
        int number3 = super.byteWidth;
        return new FlexBuffers$KeyVector(new FlexBuffers$TypedVector(readBuf, number2, FlexBuffers.access$100(readBuf2, number + number3, number3), 4));
    }

    public StringBuilder toString(StringBuilder builder) {
        builder.append("{ ");
        FlexBuffers$KeyVector keyVector = this.keys();
        int number = this.size();
        FlexBuffers$Vector vector = this.values();

        for (int index = 0; index < number; index++) {
            builder.append('"');
            builder.append(keyVector.get(index).toString());
            builder.append("\" : ");
            builder.append(vector.get(index).toString());
            if (index != number - 1) {
                builder.append(", ");
            }
        }

        builder.append(" }");
        return builder;
    }

    public FlexBuffers$Vector values() {
        return new FlexBuffers$Vector(super.bb, super.end, super.byteWidth);
    }
}
