package H;

/** FirewallStrategies.kt */
public abstract class w extends H.A {
    public static final H.w$a k;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType i;
    public final int j;

    static {
        H.w$a item = new H.w$a((kotlin.jvm.internal.h) null);
        k = item;
    }

    public w(com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType, int value, String text) {
        super(text, (kotlin.jvm.internal.h) null);
        this.i = networkType;
        this.j = value;
    }

    public w(com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType, int value, String text, kotlin.jvm.internal.h item) {
        this(networkType, value, text);
    }

    public final int b() {
        return this.j;
    }

    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType c() {
        return this.i;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        H.w$a item = H.w.k;
        String text = H.w$a.c(item, this);
        H.w$b item2 = new H.w$b(this);
        view.b(text, (kotlin.jvm.functions.Function1) item2);
    }
}
