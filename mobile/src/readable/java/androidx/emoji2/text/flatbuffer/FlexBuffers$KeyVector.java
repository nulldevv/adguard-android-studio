package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.FlexBuffers$Key;
import androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector;

/** FlexBuffers.java */
public class FlexBuffers$KeyVector {
    private final FlexBuffers$TypedVector vec;

    public FlexBuffers$KeyVector(FlexBuffers$TypedVector vec) {
        this.vec = vec;
    }

    public FlexBuffers$Key get(int number) {
        if (number >= this.size()) {
            return FlexBuffers$Key.access$700();
        } else {
            FlexBuffers$TypedVector vec = this.vec;
            int number2 = vec.end;
            int number3 = vec.byteWidth;
            vec = this.vec;
            ReadBuf readBuf = vec.bb;
            return new FlexBuffers$Key(readBuf, FlexBuffers.access$200(readBuf, number2 + number * number3, vec.byteWidth), 1);
        }
    }

    public int size() {
        return this.vec.size();
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append('[');

        for (int index = 0; index < this.vec.size(); index++) {
            this.vec.get(index).toString(builder);
            if (index != this.vec.size() - 1) {
                builder.append(", ");
            }
        }

        builder.append("]");
        return builder.toString();
    }
}
