package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.ReadWriteBuf;
import androidx.emoji2.text.flatbuffer.Utf8Safe;
import java.util.Arrays;

public class ArrayReadWriteBuf implements ReadWriteBuf {
    private byte[] buffer;
    private int writePos;

    public ArrayReadWriteBuf() {
        this(10);
    }

    public ArrayReadWriteBuf(int n2) {
        this(new byte[n2]);
    }

    public ArrayReadWriteBuf(byte[] byArray) {
        this.buffer = byArray;
        this.writePos = 0;
    }

    public ArrayReadWriteBuf(byte[] byArray, int n2) {
        this.buffer = byArray;
        this.writePos = n2;
    }

    public byte[] data() {
        return this.buffer;
    }

    public byte get(int n2) {
        return this.buffer[n2];
    }

    public boolean getBoolean(int n2) {
        boolean bl = this.buffer[n2] != 0;
        return bl;
    }

    public double getDouble(int n2) {
        return Double.longBitsToDouble(this.getLong(n2));
    }

    public float getFloat(int n2) {
        return Float.intBitsToFloat(this.getInt(n2));
    }

    public int getInt(int n2) {
        byte[] byArray = this.buffer;
        byte by = byArray[n2 + 3];
        byte by2 = byArray[n2 + 2];
        byte by3 = byArray[n2 + 1];
        return byArray[n2] & 0xFF | (by << 24 | (by2 & 0xFF) << 16 | (by3 & 0xFF) << 8);
    }

    public long getLong(int n2) {
        byte[] byArray = this.buffer;
        return (long)byArray[n2] & 0xFFL | ((long)byArray[n2 + 1] & 0xFFL) << 8 | ((long)byArray[n2 + 2] & 0xFFL) << 16 | ((long)byArray[n2 + 3] & 0xFFL) << 24 | ((long)byArray[n2 + 4] & 0xFFL) << 32 | ((long)byArray[n2 + 5] & 0xFFL) << 40 | ((long)byArray[n2 + 6] & 0xFFL) << 48 | (long)byArray[n2 + 7] << 56;
    }

    public short getShort(int n2) {
        byte[] byArray = this.buffer;
        byte by = byArray[n2 + 1];
        return (short)(byArray[n2] & 0xFF | by << 8);
    }

    public String getString(int n2, int n3) {
        return Utf8Safe.decodeUtf8Array(this.buffer, n2, n3);
    }

    public int limit() {
        return this.writePos;
    }

    public void put(byte by) {
        this.set(this.writePos, by);
        ++this.writePos;
    }

    public void put(byte[] byArray, int n2, int n3) {
        this.set(this.writePos, byArray, n2, n3);
        this.writePos += n3;
    }

    public void putBoolean(boolean bl) {
        this.setBoolean(this.writePos, bl);
        ++this.writePos;
    }

    public void putDouble(double d4) {
        this.setDouble(this.writePos, d4);
        this.writePos += 8;
    }

    public void putFloat(float f3) {
        this.setFloat(this.writePos, f3);
        this.writePos += 4;
    }

    public void putInt(int n2) {
        this.setInt(this.writePos, n2);
        this.writePos += 4;
    }

    public void putLong(long l2) {
        this.setLong(this.writePos, l2);
        this.writePos += 8;
    }

    public void putShort(short s2) {
        this.setShort(this.writePos, s2);
        this.writePos += 2;
    }

    public boolean requestCapacity(int n2) {
        byte[] byArray = this.buffer;
        if (byArray.length > n2) {
            return true;
        }
        n2 = byArray.length;
        this.buffer = Arrays.copyOf(byArray, n2 + (n2 >> 1));
        return true;
    }

    public void set(int n2, byte by) {
        this.requestCapacity(n2 + 1);
        this.buffer[n2] = by;
    }

    public void set(int n2, byte[] byArray, int n3, int n4) {
        this.requestCapacity(n4 - n3 + n2);
        System.arraycopy(byArray, n3, this.buffer, n2, n4);
    }

    public void setBoolean(int n2, boolean bl) {
        this.set(n2, (byte)(bl ? 1 : 0));
    }

    public void setDouble(int n2, double d4) {
        this.requestCapacity(n2 + 8);
        long l2 = Double.doubleToRawLongBits(d4);
        int n3 = (int)l2;
        byte[] byArray = this.buffer;
        byArray[n2] = (byte)(n3 & 0xFF);
        byArray[n2 + 1] = (byte)(n3 >> 8 & 0xFF);
        byArray[n2 + 2] = (byte)(n3 >> 16 & 0xFF);
        byArray[n2 + 3] = (byte)(n3 >> 24 & 0xFF);
        n3 = (int)(l2 >> 32);
        byArray[n2 + 4] = (byte)(n3 & 0xFF);
        byArray[n2 + 5] = (byte)(n3 >> 8 & 0xFF);
        byArray[n2 + 6] = (byte)(n3 >> 16 & 0xFF);
        byArray[n2 + 7] = (byte)(n3 >> 24 & 0xFF);
    }

    public void setFloat(int n2, float f3) {
        this.requestCapacity(n2 + 4);
        int n3 = Float.floatToRawIntBits(f3);
        byte[] byArray = this.buffer;
        byArray[n2] = (byte)(n3 & 0xFF);
        byArray[n2 + 1] = (byte)(n3 >> 8 & 0xFF);
        byArray[n2 + 2] = (byte)(n3 >> 16 & 0xFF);
        byArray[n2 + 3] = (byte)(n3 >> 24 & 0xFF);
    }

    public void setInt(int n2, int n3) {
        this.requestCapacity(n2 + 4);
        byte[] byArray = this.buffer;
        byArray[n2] = (byte)(n3 & 0xFF);
        byArray[n2 + 1] = (byte)(n3 >> 8 & 0xFF);
        byArray[n2 + 2] = (byte)(n3 >> 16 & 0xFF);
        byArray[n2 + 3] = (byte)(n3 >> 24 & 0xFF);
    }

    public void setLong(int n2, long l2) {
        this.requestCapacity(n2 + 8);
        int n3 = (int)l2;
        byte[] byArray = this.buffer;
        byArray[n2] = (byte)(n3 & 0xFF);
        byArray[n2 + 1] = (byte)(n3 >> 8 & 0xFF);
        byArray[n2 + 2] = (byte)(n3 >> 16 & 0xFF);
        byArray[n2 + 3] = (byte)(n3 >> 24 & 0xFF);
        n3 = (int)(l2 >> 32);
        byArray[n2 + 4] = (byte)(n3 & 0xFF);
        byArray[n2 + 5] = (byte)(n3 >> 8 & 0xFF);
        byArray[n2 + 6] = (byte)(n3 >> 16 & 0xFF);
        byArray[n2 + 7] = (byte)(n3 >> 24 & 0xFF);
    }

    public void setShort(int n2, short s2) {
        this.requestCapacity(n2 + 2);
        byte[] byArray = this.buffer;
        byArray[n2] = (byte)(s2 & 0xFF);
        byArray[n2 + 1] = (byte)(s2 >> 8 & 0xFF);
    }

    public int writePosition() {
        return this.writePos;
    }
}
