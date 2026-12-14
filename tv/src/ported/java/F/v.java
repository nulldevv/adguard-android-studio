package F;

/** FirewallStrategies.kt */
public abstract class v extends F.A {
    public static final F.v$a j;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType i;

    static {
        F.v$a item = new F.v$a((kotlin.jvm.internal.h) null);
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

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        F.v$a item = F.v.j;
        String text = F.v$a.c(item, this);
        F.v$b item2 = new F.v$b(this);
        view.a(text, (kotlin.jvm.functions.Function1) item2);
    }
}
