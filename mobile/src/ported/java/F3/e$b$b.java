package F3;

/** ConnectivityManager.kt */
public final class e$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.net.Network e;

    public e$b$b(android.net.Network network) {
        super(1);
        this.e = network;
    }

    public final Boolean a(F3.k it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        Object object = it.k();
        android.net.Network network = this.e;
        boolean flag = kotlin.jvm.internal.p.b(object, (Object) network);
        if (!flag) {
            return Boolean.valueOf(flag);
        }
        it.i();
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        F3.k item = (F3.k) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
