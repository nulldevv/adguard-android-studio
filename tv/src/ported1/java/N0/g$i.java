package N0;

/** ProtectionManager.kt */
public final class g$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N0.g e;

    public g$i(N0.g item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(r2.i it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        N0.g item = this.e;
        N0.i$d item2 = N0.i$d.Stopped;
        N0.i$d item3 = N0.i$d.Paused;
        N0.i$d[] array = new N0.i$d[] {item2, item3};
        boolean flag = N0.g.j(item, array);
        N0.g item4 = this.e;
        if (flag) {
            return Boolean.valueOf(flag);
        }
        F2.a item5 = N0.g.v();
        N0.i item6 = N0.g.C(item4);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can\'t process the \'check the current configuration to restart\' request, current state: ");
        stringBuilder.append((Object) item6);
        String text = stringBuilder.toString();
        item5.info(text);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        r2.i item = (r2.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
