package H8;

/** ArrayMapOwner.kt */
public abstract class a implements Iterable, u7.a {
    public a() {}

    public abstract H8.c a();

    public abstract H8.s b();

    public abstract void c(String text, Object object);

    public final void d(kotlin.reflect.KClass tClass, Object value) {
        kotlin.jvm.internal.p.g((Object) tClass, "tClass");
        kotlin.jvm.internal.p.g(value, "value");
        String text = tClass.d();
        kotlin.jvm.internal.p.d((Object) text);
        this.c(text, value);
    }

    public final boolean isEmpty() {
        H8.c item = this.a();
        int value = item.a();
        if (value != 0) {
            return false;
        }
        return true;
    }

    public final java.util.Iterator iterator() {
        H8.c item = this.a();
        return item.iterator();
    }
}
