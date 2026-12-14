package H3;

/** DnsServersManager.kt */
public final class d$e$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final I3.b i;

    public d$e$a(int value, I3.b item) {
        super(1);
        this.e = value;
        this.i = item;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int value = this.e;
        if (value < 0) {
            I3.b item = this.i;
            it.add((Object) item);
            return;
        }
        int value2 = it.size();
        if (value >= value2) {
            I3.b item2 = this.i;
            it.add((Object) item2);
            return;
        }
        int value3 = this.e;
        I3.b item3 = this.i;
        it.add(value3, (Object) item3);
    }
}
