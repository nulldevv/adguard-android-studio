package K2;

/** DnsServersManager.kt */
public final class d$g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public d$g$a(int value) {
        super(1);
        this.e = value;
    }

    public final Boolean a(L2.b it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        int value = it.a();
        int value2 = this.e;
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        L2.b item = (L2.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
