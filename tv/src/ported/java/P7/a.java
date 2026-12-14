package P7;

/** ArrayMapOwner.kt */
public abstract class a implements Iterable, C6.a {
    public a() {}

    public abstract P7.c a();

    public abstract P7.s b();

    public abstract void c(String text, Object object);

    public final void d(kotlin.reflect.KClass tClass, Object value) {
        kotlin.jvm.internal.p.f((Object) tClass, "tClass");
        kotlin.jvm.internal.p.f(value, "value");
        String text = tClass.b();
        kotlin.jvm.internal.p.c((Object) text);
        this.c(text, value);
    }

    public final boolean isEmpty() {
        P7.c item = this.a();
        int value = item.a();
        if (value != 0) {
            return false;
        }
        return true;
    }

    public final java.util.Iterator iterator() {
        P7.c item = this.a();
        return item.iterator();
    }
}
