package N0;

/** ProtectionManager.kt */
public final class g$M0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;

    public g$M0(N0.g item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        N0.i$d item2 = N0.i$d.Stopped;
        N0.i$d[] array = new N0.i$d[] {item2};
        boolean flag = N0.g.j(item, array);
        N0.g item3 = this.e;
        if (flag) {
            return Boolean.valueOf(flag);
        }
        F2.a item4 = N0.g.v();
        N0.i item5 = N0.g.C(item3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can\'t process the \'stop\' request, current state: ");
        stringBuilder.append((Object) item5);
        String text = stringBuilder.toString();
        item4.info(text);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
