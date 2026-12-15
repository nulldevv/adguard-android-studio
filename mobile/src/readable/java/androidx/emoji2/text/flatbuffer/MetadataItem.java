package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class MetadataItem extends Table {
    public static void ValidateVersion() {
        Constants.FLATBUFFERS_1_12_0();
    }

    public static int access$000(int number, ByteBuffer byteBuffer) {
        return Table.__indirect(number, byteBuffer);
    }

    public static void addCodepoints(FlatBufferBuilder flatBufferBuilder, int number) {
        flatBufferBuilder.addOffset(6, number, 0);
    }

    public static void addCompatAdded(FlatBufferBuilder flatBufferBuilder, short number) {
        flatBufferBuilder.addShort(3, number, 0);
    }

    public static void addEmojiStyle(FlatBufferBuilder flatBufferBuilder, boolean flag) {
        flatBufferBuilder.addBoolean(1, flag, false);
    }

    public static void addHeight(FlatBufferBuilder flatBufferBuilder, short number) {
        flatBufferBuilder.addShort(5, number, 0);
    }

    public static void addId(FlatBufferBuilder flatBufferBuilder, int number) {
        flatBufferBuilder.addInt(0, number, 0);
    }

    public static void addSdkAdded(FlatBufferBuilder flatBufferBuilder, short number) {
        flatBufferBuilder.addShort(2, number, 0);
    }

    public static void addWidth(FlatBufferBuilder flatBufferBuilder, short number) {
        flatBufferBuilder.addShort(4, number, 0);
    }

    public static int createCodepointsVector(FlatBufferBuilder flatBufferBuilder, int[] indices) {
        flatBufferBuilder.startVector(4, indices.length, 4);

        for (int index = indices.length - 1; index >= 0; index--) {
            flatBufferBuilder.addInt(indices[index]);
        }

        return flatBufferBuilder.endVector();
    }

    public static int createMetadataItem(FlatBufferBuilder flatBufferBuilder, int number, boolean flag, short number2, short number3, short number4, short number5, int number6) {
        flatBufferBuilder.startTable(7);
        addCodepoints(flatBufferBuilder, number6);
        addId(flatBufferBuilder, number);
        addHeight(flatBufferBuilder, number5);
        addWidth(flatBufferBuilder, number4);
        addCompatAdded(flatBufferBuilder, number3);
        addSdkAdded(flatBufferBuilder, number2);
        addEmojiStyle(flatBufferBuilder, flag);
        return endMetadataItem(flatBufferBuilder);
    }

    public static int endMetadataItem(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endTable();
    }

    public static MetadataItem getRootAsMetadataItem(ByteBuffer byteBuffer) {
        return getRootAsMetadataItem(byteBuffer, new MetadataItem());
    }

    public static MetadataItem getRootAsMetadataItem(ByteBuffer byteBuffer, MetadataItem metadataItem) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return metadataItem.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public static void startCodepointsVector(FlatBufferBuilder flatBufferBuilder, int number) {
        flatBufferBuilder.startVector(4, number, 4);
    }

    public static void startMetadataItem(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startTable(7);
    }

    public MetadataItem __assign(int number, ByteBuffer byteBuffer) {
        this.__init(number, byteBuffer);
        return this;
    }

    public void __init(int number, ByteBuffer byteBuffer) {
        this.__reset(number, byteBuffer);
    }

    public int codepoints(int number) {
        int number2 = this.__offset(16);
        if (number2 != 0) {
            number = super.bb.getInt(this.__vector(number2) + number * 4);
        } else {
            number = 0;
        }

        return number;
    }

    public ByteBuffer codepointsAsByteBuffer() {
        return this.__vector_as_bytebuffer(16, 4);
    }

    public ByteBuffer codepointsInByteBuffer(ByteBuffer byteBuffer) {
        return this.__vector_in_bytebuffer(byteBuffer, 16, 4);
    }

    public int codepointsLength() {
        int number = this.__offset(16);
        if (number != 0) {
            number = this.__vector_len(number);
        } else {
            number = 0;
        }

        return number;
    }

    public IntVector codepointsVector() {
        return this.codepointsVector(new IntVector());
    }

    public IntVector codepointsVector(IntVector intVector) {
        int number = this.__offset(16);
        if (number != 0) {
            intVector = intVector.__assign(this.__vector(number), super.bb);
        } else {
            intVector = null;
        }

        return intVector;
    }

    public short compatAdded() {
        int number = this.__offset(10);
        short number2;
        if (number != 0) {
            number2 = super.bb.getShort(number + super.bb_pos);
        } else {
            number2 = 0;
        }

        return number2;
    }

    public boolean emojiStyle() {
        int number = this.__offset(6);
        boolean flag = false;
        boolean flag2 = flag;
        if (number != 0) {
            flag2 = flag;
            if (super.bb.get(number + super.bb_pos) != 0) {
                flag2 = true;
            }
        }

        return flag2;
    }

    public short height() {
        int number = this.__offset(14);
        short number2;
        if (number != 0) {
            number2 = super.bb.getShort(number + super.bb_pos);
        } else {
            number2 = 0;
        }

        return number2;
    }

    public int id() {
        int number = this.__offset(4);
        if (number != 0) {
            number = super.bb.getInt(number + super.bb_pos);
        } else {
            number = 0;
        }

        return number;
    }

    public short sdkAdded() {
        int number = this.__offset(8);
        short number2;
        if (number != 0) {
            number2 = super.bb.getShort(number + super.bb_pos);
        } else {
            number2 = 0;
        }

        return number2;
    }

    public short width() {
        int number = this.__offset(12);
        short number2;
        if (number != 0) {
            number2 = super.bb.getShort(number + super.bb_pos);
        } else {
            number2 = 0;
        }

        return number2;
    }
}
