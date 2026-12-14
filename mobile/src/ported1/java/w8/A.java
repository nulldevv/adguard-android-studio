package w8;

/** ProtoContainer.kt */
public abstract class A {
    public final f8.c a;
    public final f8.g b;
    public final J7.b0 c;

    public A(f8.c item, f8.g item2, J7.b0 item3) {
        this.a = item;
        this.b = item2;
        this.c = item3;
    }

    public A(f8.c item, f8.g item2, J7.b0 item3, kotlin.jvm.internal.h item4) {
        this(item, item2, item3);
    }

    public abstract i8.c a();

    public final f8.c b() {
        return this.a;
    }

    public final J7.b0 c() {
        return this.c;
    }

    public final f8.g d() {
        return this.b;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.getClass();
        String text = type.getSimpleName();
        stringBuilder.append(text);
        stringBuilder.append(": ");
        i8.c item = this.a();
        stringBuilder.append((Object) item);
        return stringBuilder.toString();
    }
}
