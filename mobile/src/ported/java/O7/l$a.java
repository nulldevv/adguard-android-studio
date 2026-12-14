package O7;

/** RuntimeSourceElementFactory.kt */
public final class l$a implements Y7.a {
    public final P7.p b;

    public l$a(P7.p javaElement) {
        kotlin.jvm.internal.p.g((Object) javaElement, "javaElement");
        this.b = javaElement;
    }

    public J7.c0 a() {
        J7.c0 item = J7.c0.a;
        kotlin.jvm.internal.p.f((Object) item, "NO_SOURCE_FILE");
        return item;
    }

    public Z7.l b() {
        P7.p item = this.d();
        return item;
    }

    public P7.p d() {
        return this.b;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = O7.l$a.class;
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append(": ");
        P7.p item = this.d();
        stringBuilder.append((Object) item);
        return stringBuilder.toString();
    }
}
