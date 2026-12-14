package b8;

/** KotlinClassFinder.kt */
public final class r$a$b extends b8.r$a {
    public final b8.t a;
    public final byte[] b;

    public r$a$b(b8.t kotlinJvmBinaryClass, byte[] array) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
        this.a = kotlinJvmBinaryClass;
        this.b = array;
    }

    public r$a$b(b8.t item, byte[] array, int value, kotlin.jvm.internal.h item2) {
        this(item, ((value & 2) != 0 ? null : array));
    }

    public final b8.t b() {
        return this.a;
    }
}
