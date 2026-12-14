package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$Q0 extends kotlin.jvm.internal.r implements t7.o {
    public final o2.a0 e;

    public a0$Q0(o2.a0 item) {
        super(3);
        this.e = item;
    }

    public final o2.O$a a(o2.z0 host, android.content.Context context, t7.a item) {
        kotlin.jvm.internal.p.g((Object) host, "host");
        kotlin.jvm.internal.p.g((Object) context, "context");
        o2.a0 item2 = this.e;
        Y0.c item3 = o2.a0.n(item2);
        return o2.a0.A(item2, host, context, item3);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        o2.z0 item = (o2.z0) object;
        android.content.Context context = (android.content.Context) object2;
        t7.a item2 = (t7.a) object3;
        o2.O$a item3 = this.a(item, context, item2);
        return item3;
    }
}
