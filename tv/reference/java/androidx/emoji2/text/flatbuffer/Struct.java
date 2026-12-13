package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class Struct {

    /* JADX INFO: renamed from: bb */
    protected ByteBuffer f7550bb;
    protected int bb_pos;

    public void __reset(int i9, ByteBuffer byteBuffer) {
        this.f7550bb = byteBuffer;
        if (byteBuffer != null) {
            this.bb_pos = i9;
        } else {
            this.bb_pos = 0;
        }
    }

    public void __reset() {
        __reset(0, null);
    }
}
