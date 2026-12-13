package androidx.emoji2.text.flatbuffer;

/* JADX INFO: loaded from: classes.dex */
interface ReadWriteBuf extends ReadBuf {
    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    int limit();

    void put(byte b9);

    void put(byte[] bArr, int i9, int i10);

    void putBoolean(boolean z9);

    void putDouble(double d9);

    void putFloat(float f9);

    void putInt(int i9);

    void putLong(long j9);

    void putShort(short s9);

    boolean requestCapacity(int i9);

    void set(int i9, byte b9);

    void set(int i9, byte[] bArr, int i10, int i11);

    void setBoolean(int i9, boolean z9);

    void setDouble(int i9, double d9);

    void setFloat(int i9, float f9);

    void setInt(int i9, int i10);

    void setLong(int i9, long j9);

    void setShort(int i9, short s9);

    int writePosition();
}
