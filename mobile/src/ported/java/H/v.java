package H;

/** FirewallStrategies.kt */
public abstract class v extends H.A {
    public static final H.v$a j;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType i;

    static {
        H.v$a item = new H.v$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public v(com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType, String text) {
        super(text, (kotlin.jvm.internal.h) null);
        this.i = networkType;
    }

    public v(com.adguard.mobile.multikit.common.management.connectivity.NetworkType networkType, String text, kotlin.jvm.internal.h item) {
        this(networkType, text);
    }

    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType b() {
        return this.i;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        H.v$a item = H.v.j;
        String text = H.v$a.c(item, this);
        H.v$b item2 = new H.v$b(this);
        view.b(text, (kotlin.jvm.functions.Function1) item2);
    }
}
