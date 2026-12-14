package T0;

/** ProtectionManager.kt */
public final class g$x0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final T0.g e;

    public g$x0(T0.g item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(o3.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        T0.g item = this.e;
        boolean flag = T0.g.E(item);
        T0.g item2 = this.e;
        if (flag) {
            return Boolean.valueOf(flag);
        }
        C3.a item3 = T0.g.v();
        T0.i item4 = T0.g.C(item2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Pause timer expired but state is ");
        stringBuilder.append((Object) item4);
        stringBuilder.append(", skipping auto-resume");
        String text = stringBuilder.toString();
        item3.info(text);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        o3.i item = (o3.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
