package r6;

/** CoroutineContextImpl.kt */
public abstract class a implements r6.g$b {
    private final r6.g$c key;

    public a(r6.g$c key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        this.key = key;
    }

    public Object fold(Object object, kotlin.jvm.functions.Function2 function2) {
        return r6.g$b$a.a((r6.g$b) this, object, function2);
    }

    public r6.g$b get(r6.g$c item) {
        return r6.g$b$a.b((r6.g$b) this, item);
    }

    public r6.g$c getKey() {
        return this.key;
    }

    public r6.g minusKey(r6.g$c item) {
        return r6.g$b$a.c((r6.g$b) this, item);
    }

    public r6.g plus(r6.g item) {
        return r6.g$b$a.d((r6.g$b) this, item);
    }
}
