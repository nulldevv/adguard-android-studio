package T0;

/** ProtectionManager.kt */
public final class g$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;

    public g$i(T0.g item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T0.g item = this.e;
        T0.i$d item2 = T0.i$d.Stopped;
        T0.i$d item3 = T0.i$d.Paused;
        T0.i$d[] array = new T0.i$d[] {item2, item3};
        boolean flag = T0.g.j(item, array);
        T0.g item4 = this.e;
        if (flag) {
            return Boolean.valueOf(flag);
        }
        C3.a item5 = T0.g.v();
        T0.i item6 = T0.g.C(item4);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can\'t process the \'check the current configuration to restart\' request, current state: ");
        stringBuilder.append((Object) item6);
        String text = stringBuilder.toString();
        item5.info(text);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
