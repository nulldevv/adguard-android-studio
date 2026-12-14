package o2;

/** LowLevelSettingsCatalog.kt */
public final class a0$u0 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final o2.a0 e;

    public a0$u0(o2.a0 item) {
        super(1);
        this.e = item;
    }

    public final o2.O$e a(java.util.List value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        o2.a0 item = this.e;
        Y0.c item2 = o2.a0.n(item);
        String text = f7.q.u0((Iterable) value, (CharSequence) "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 62, (Object) null);
        item2.b2(text);
        return null;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        o2.O$e item = this.a(list);
        return item;
    }
}
