package H3;

/** DnsServersManager.kt */
public final class d$i$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public d$i$a(int value) {
        super(1);
        this.e = value;
    }

    public final Boolean a(I3.b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = it.a();
        int value2 = this.e;
        if (value != value2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        I3.b item = (I3.b) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
