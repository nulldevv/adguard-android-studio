package o2;

/** LowLevelSettingActions.kt */
public final class O$t$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final o2.O$b i;

    public O$t$b(int value, o2.O$b item) {
        super(1);
        this.e = value;
        this.i = item;
    }

    public final void a(C4.e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$invoke");
        item.i(true);
        i5.d item2 = item.d();
        int value = this.e;
        o2.O$b item3 = this.i;
        o2.O$t$b$a item4 = new o2.O$t$b$a(value, item3);
        item2.j((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        C4.e item = (C4.e) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
