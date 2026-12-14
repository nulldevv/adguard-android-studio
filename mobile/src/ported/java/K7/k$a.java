package K7;

/** Annotations.kt */
public final class k$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final i8.c e;

    public k$a(i8.c item) {
        super(1);
        this.e = item;
    }

    public final K7.c a(K7.g it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        i8.c item = this.e;
        return it.f(item);
    }

    public Object invoke(Object object) {
        K7.g item = (K7.g) object;
        K7.c item2 = this.a(item);
        return item2;
    }
}
