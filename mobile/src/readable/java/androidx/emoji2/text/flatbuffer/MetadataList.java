package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.MetadataItem$Vector;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public final class MetadataList extends Table {
    public static void ValidateVersion() {
        Constants.FLATBUFFERS_1_12_0();
    }

    public static int access$000(int number, ByteBuffer byteBuffer) {
        return Table.__indirect(number, byteBuffer);
    }

    public static void addList(FlatBufferBuilder flatBufferBuilder, int number) {
        flatBufferBuilder.addOffset(1, number, 0);
    }

    public static void addSourceSha(FlatBufferBuilder flatBufferBuilder, int number) {
        flatBufferBuilder.addOffset(2, number, 0);
    }

    public static void addVersion(FlatBufferBuilder flatBufferBuilder, int number) {
        flatBufferBuilder.addInt(0, number, 0);
    }

    public static int createListVector(FlatBufferBuilder flatBufferBuilder, int[] indices) {
        flatBufferBuilder.startVector(4, indices.length, 4);

        for (int index = indices.length - 1; index >= 0; index--) {
            flatBufferBuilder.addOffset(indices[index]);
        }

        return flatBufferBuilder.endVector();
    }

    public static int createMetadataList(FlatBufferBuilder flatBufferBuilder, int number, int number2, int number3) {
        flatBufferBuilder.startTable(3);
        addSourceSha(flatBufferBuilder, number3);
        addList(flatBufferBuilder, number2);
        addVersion(flatBufferBuilder, number);
        return endMetadataList(flatBufferBuilder);
    }

    public static int endMetadataList(FlatBufferBuilder flatBufferBuilder) {
        return flatBufferBuilder.endTable();
    }

    public static void finishMetadataListBuffer(FlatBufferBuilder flatBufferBuilder, int number) {
        flatBufferBuilder.finish(number);
    }

    public static void finishSizePrefixedMetadataListBuffer(FlatBufferBuilder flatBufferBuilder, int number) {
        flatBufferBuilder.finishSizePrefixed(number);
    }

    public static MetadataList getRootAsMetadataList(ByteBuffer byteBuffer) {
        return getRootAsMetadataList(byteBuffer, new MetadataList());
    }

    public static MetadataList getRootAsMetadataList(ByteBuffer byteBuffer, MetadataList metadataList) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return metadataList.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }

    public static void startListVector(FlatBufferBuilder flatBufferBuilder, int number) {
        flatBufferBuilder.startVector(4, number, 4);
    }

    public static void startMetadataList(FlatBufferBuilder flatBufferBuilder) {
        flatBufferBuilder.startTable(3);
    }

    public MetadataList __assign(int number, ByteBuffer byteBuffer) {
        this.__init(number, byteBuffer);
        return this;
    }

    public void __init(int number, ByteBuffer byteBuffer) {
        this.__reset(number, byteBuffer);
    }

    public MetadataItem list(int number) {
        return this.list(new MetadataItem(), number);
    }

    public MetadataItem list(MetadataItem metadataItem, int number) {
        int number2 = this.__offset(6);
        if (number2 != 0) {
            metadataItem = metadataItem.__assign(this.__indirect(this.__vector(number2) + number * 4), super.bb);
        } else {
            metadataItem = null;
        }

        return metadataItem;
    }

    public int listLength() {
        int number = this.__offset(6);
        if (number != 0) {
            number = this.__vector_len(number);
        } else {
            number = 0;
        }

        return number;
    }

    public MetadataItem$Vector listVector() {
        return this.listVector(new MetadataItem$Vector());
    }

    public MetadataItem$Vector listVector(MetadataItem$Vector vector) {
        int number = this.__offset(6);
        if (number != 0) {
            vector = vector.__assign(this.__vector(number), 4, super.bb);
        } else {
            vector = null;
        }

        return vector;
    }

    public String sourceSha() {
        int number = this.__offset(8);
        String text;
        if (number != 0) {
            text = this.__string(number + super.bb_pos);
        } else {
            text = null;
        }

        return text;
    }

    public ByteBuffer sourceShaAsByteBuffer() {
        return this.__vector_as_bytebuffer(8, 1);
    }

    public ByteBuffer sourceShaInByteBuffer(ByteBuffer byteBuffer) {
        return this.__vector_in_bytebuffer(byteBuffer, 8, 1);
    }

    public int version() {
        int number = this.__offset(4);
        if (number != 0) {
            number = super.bb.getInt(number + super.bb_pos);
        } else {
            number = 0;
        }

        return number;
    }
}
