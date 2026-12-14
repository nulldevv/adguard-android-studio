package androidx.emoji2.text.flatbuffer;

/** ReadWriteBuf.java */
interface ReadWriteBuf extends androidx.emoji2.text.flatbuffer.ReadBuf {
    int limit();

    void put(byte value);

    void put(byte[] array, int value, int value2);

    void putBoolean(boolean flag);

    void putDouble(double value);

    void putFloat(float value);

    void putInt(int value);

    void putLong(long value);

    void putShort(short value);

    boolean requestCapacity(int value);

    void set(int value, byte value2);

    void set(int value, byte[] array, int value2, int value3);

    void setBoolean(int value, boolean flag);

    void setDouble(int value, double value2);

    void setFloat(int value, float value2);

    void setInt(int value, int value2);

    void setLong(int value, long value2);

    void setShort(int value, short value2);

    int writePosition();
}
