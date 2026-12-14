package H8;

/** ArrayMapOwner.kt */
public abstract class a$a {
    public final int a;

    public a$a(int value) {
        this.a = value;
    }

    public final Object c(H8.a thisRef) {
        kotlin.jvm.internal.p.g((Object) thisRef, "thisRef");
        H8.c item = thisRef.a();
        int value = this.a;
        return item.get(value);
    }
}
