package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class ByteVector extends BaseVector {
    public ByteVector __assign(int i9, ByteBuffer byteBuffer) {
        __reset(i9, 1, byteBuffer);
        return this;
    }

    public byte get(int i9) {
        return this.f7545bb.get(__element(i9));
    }

    public int getAsUnsigned(int i9) {
        return get(i9) & 255;
    }
}
