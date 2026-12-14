package F;

/** FirewallStrategies.kt */
public abstract class w extends F.A {
    public static final F.w$a k;
    public final com.adguard.mobile.multikit.common.management.connectivity.NetworkType i;
    public final int j;

    static {
        F.w$a item = new F.w$a((kotlin.jvm.internal.h) null);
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

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        F.w$a item = F.w.k;
        String text = F.w$a.c(item, this);
        F.w$b item2 = new F.w$b(this);
        view.a(text, (kotlin.jvm.functions.Function1) item2);
    }
}
