package b8;

/** KotlinJvmBinarySourceElement.kt */
public final class v implements y8.f {
    public final b8.t b;
    public final w8.t c;
    public final boolean d;
    public final y8.e e;

    public v(b8.t binaryClass, w8.t item, boolean flag, y8.e abiStability) {
        kotlin.jvm.internal.p.g((Object) binaryClass, "binaryClass");
        kotlin.jvm.internal.p.g((Object) abiStability, "abiStability");
        this.b = binaryClass;
        this.c = item;
        this.d = flag;
        this.e = abiStability;
    }

    public J7.c0 a() {
        J7.c0 item = J7.c0.a;
        kotlin.jvm.internal.p.f((Object) item, "NO_SOURCE_FILE");
        return item;
    }

    public String c() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Class \'");
        b8.t item = this.b;
        i8.b item2 = item.j();
        i8.c item3 = item2.b();
        String text = item3.b();
        stringBuilder.append(text);
        stringBuilder.append((char) 39);
        return stringBuilder.toString();
    }

    public final b8.t d() {
        return this.b;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = b8.v.class;
        String text = type.getSimpleName();
        stringBuilder.append(text);
        stringBuilder.append(": ");
        b8.t item = this.b;
        stringBuilder.append((Object) item);
        return stringBuilder.toString();
    }
}
