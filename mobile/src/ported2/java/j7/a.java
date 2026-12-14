package j7;

/** CoroutineContextImpl.kt */
public abstract class a implements j7.g$b {
    private final j7.g$c key;

    public a(j7.g$c key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        this.key = key;
    }

    public Object fold(Object object, kotlin.jvm.functions.Function2 function2) {
        return j7.g$b$a.a((j7.g$b) this, object, function2);
    }

    public j7.g$b get(j7.g$c item) {
        return j7.g$b$a.b((j7.g$b) this, item);
    }

    public j7.g$c getKey() {
        return this.key;
    }

    public j7.g minusKey(j7.g$c item) {
        return j7.g$b$a.c((j7.g$b) this, item);
    }

    public j7.g plus(j7.g item) {
        return j7.g$b$a.d((j7.g$b) this, item);
    }
}
