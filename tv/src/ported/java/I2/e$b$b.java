package I2;

/** ConnectivityManager.kt */
public final class e$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.net.Network e;

    public e$b$b(android.net.Network network) {
        super(1);
        this.e = network;
    }

    public final Boolean a(I2.k it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        Object object = it.k();
        android.net.Network network = this.e;
        boolean flag = kotlin.jvm.internal.p.a(object, (Object) network);
        if (!flag) {
            return Boolean.valueOf(flag);
        }
        it.i();
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        I2.k item = (I2.k) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
