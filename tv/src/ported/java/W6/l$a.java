package W6;

/** RuntimeSourceElementFactory.kt */
public final class l$a implements g7.a {
    public final X6.p b;

    public l$a(X6.p javaElement) {
        kotlin.jvm.internal.p.f((Object) javaElement, "javaElement");
        this.b = javaElement;
    }

    public R6.c0 a() {
        R6.c0 item = R6.c0.a;
        kotlin.jvm.internal.p.e((Object) item, "NO_SOURCE_FILE");
        return item;
    }

    public h7.l b() {
        X6.p item = this.d();
        return item;
    }

    public X6.p d() {
        return this.b;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = W6.l$a.class;
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append(": ");
        X6.p item = this.d();
        stringBuilder.append((Object) item);
        return stringBuilder.toString();
    }
}
