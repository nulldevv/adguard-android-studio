package j7;

/** KotlinClassFinder.kt */
public final class r$a$b extends j7.r$a {
    public final j7.t a;
    public final byte[] b;

    public r$a$b(j7.t kotlinJvmBinaryClass, byte[] array) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
        this.a = kotlinJvmBinaryClass;
        this.b = array;
    }

    public r$a$b(j7.t item, byte[] array, int value, kotlin.jvm.internal.h item2) {
        this(item, ((value & 2) != 0 ? null : array));
    }

    public final j7.t b() {
        return this.a;
    }
}
