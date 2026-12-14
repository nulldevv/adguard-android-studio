package o2;

/** LowLevelSettingActions.kt */
public final class O$u$b$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;
    public final kotlin.jvm.internal.D i;
    public final int j;
    public final int k;

    public O$u$b$c(kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, int value, int value2) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = value;
        this.k = value2;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        kotlin.jvm.internal.D item2 = this.e;
        kotlin.jvm.internal.D item3 = this.i;
        int value = this.j;
        int value2 = this.k;
        o2.O$u$b$c$a item4 = new o2.O$u$b$c$a(item2, item3, value, value2);
        item.q((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
