package androidx.emoji2.text.flatbuffer;

/** ReadBuf.java */
interface ReadBuf {
    byte[] data();

    byte get(int value);

    boolean getBoolean(int value);

    double getDouble(int value);

    float getFloat(int value);

    int getInt(int value);

    long getLong(int value);

    short getShort(int value);

    String getString(int value, int value2);

    int limit();
}
