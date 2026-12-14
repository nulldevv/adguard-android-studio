package q7;

/** FileReadWrite.kt */
public final class e extends java.io.ByteArrayOutputStream {
    public e(int value) {
        super(value);
    }

    public final byte[] f() {
        byte[] array = this.buf;
        kotlin.jvm.internal.p.f((Object) array, "buf");
        return array;
    }
}
