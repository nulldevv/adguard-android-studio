package P7;

/** ArrayMapOwner.kt */
public abstract class a$a {
    public final int a;

    public a$a(int value) {
        this.a = value;
    }

    public final Object c(P7.a thisRef) {
        kotlin.jvm.internal.p.f((Object) thisRef, "thisRef");
        P7.c item = thisRef.a();
        int value = this.a;
        return item.get(value);
    }
}
