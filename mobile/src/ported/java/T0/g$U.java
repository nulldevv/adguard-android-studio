package T0;

/** ProtectionManager.kt */
public final class g$U extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;

    public g$U(T0.g item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T0.g item = this.e;
        T0.i$d item2 = T0.i$d.Started;
        T0.i$d[] array = new T0.i$d[] {item2};
        boolean flag = T0.g.i(item, array);
        T0.g item3 = this.e;
        if (flag) {
            return Boolean.valueOf(flag);
        }
        C3.a item4 = T0.g.v();
        T0.i item5 = T0.g.C(item3);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Can\'t process the \'check settings after the connectivity changed\' request, current state: ");
        stringBuilder.append((Object) item5);
        String text = stringBuilder.toString();
        item4.info(text);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
