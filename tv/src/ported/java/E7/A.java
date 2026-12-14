package E7;

/** ProtoContainer.kt */
public abstract class A {
    public final n7.c a;
    public final n7.g b;
    public final R6.b0 c;

    public A(n7.c item, n7.g item2, R6.b0 item3) {
        this.a = item;
        this.b = item2;
        this.c = item3;
    }

    public A(n7.c item, n7.g item2, R6.b0 item3, kotlin.jvm.internal.h item4) {
        this(item, item2, item3);
    }

    public abstract q7.c a();

    public final n7.c b() {
        return this.a;
    }

    public final R6.b0 c() {
        return this.c;
    }

    public final n7.g d() {
        return this.b;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.getClass();
        String text = type.getSimpleName();
        stringBuilder.append(text);
        stringBuilder.append(": ");
        q7.c item = this.a();
        stringBuilder.append((Object) item);
        return stringBuilder.toString();
    }
}
