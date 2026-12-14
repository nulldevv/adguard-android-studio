package j7;

/** KotlinJvmBinarySourceElement.kt */
public final class v implements G7.f {
    public final j7.t b;
    public final E7.t c;
    public final boolean d;
    public final G7.e e;

    public v(j7.t binaryClass, E7.t item, boolean flag, G7.e abiStability) {
        kotlin.jvm.internal.p.f((Object) binaryClass, "binaryClass");
        kotlin.jvm.internal.p.f((Object) abiStability, "abiStability");
        this.b = binaryClass;
        this.c = item;
        this.d = flag;
        this.e = abiStability;
    }

    public R6.c0 a() {
        R6.c0 item = R6.c0.a;
        kotlin.jvm.internal.p.e((Object) item, "NO_SOURCE_FILE");
        return item;
    }

    public String c() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Class \'");
        j7.t item = this.b;
        q7.b item2 = item.j();
        q7.c item3 = item2.b();
        String text = item3.b();
        stringBuilder.append(text);
        stringBuilder.append((char) 39);
        return stringBuilder.toString();
    }

    public final j7.t d() {
        return this.b;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = j7.v.class;
        String text = type.getSimpleName();
        stringBuilder.append(text);
        stringBuilder.append(": ");
        j7.t item = this.b;
        stringBuilder.append((Object) item);
        return stringBuilder.toString();
    }
}
