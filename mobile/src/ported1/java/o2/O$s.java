package o2;

/** LowLevelSettingActions.kt */
public final class O$s extends kotlin.jvm.internal.r implements t7.a {
    public final kotlin.jvm.functions.Function1 e;
    public final Object i;
    public final t7.a j;
    public final y4.b k;
    public final C5.c l;
    public final android.content.Context m;

    public O$s(kotlin.jvm.functions.Function1 function1, Object object, t7.a item, y4.b item2, C5.c item3, android.content.Context context) {
        super(0);
        this.e = function1;
        this.i = object;
        this.j = item;
        this.k = item2;
        this.l = item3;
        this.m = context;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        kotlin.jvm.functions.Function1 function1 = this.e;
        Object object = this.i;
        Object object2 = function1.invoke(object);
        o2.O$e item = (o2.O$e) object2;
        o2.O item2 = o2.O.a;
        m3.N item3 = o2.O.b(item2);
        m3.L item4 = item3.a();
        t7.a item5 = this.j;
        y4.b item6 = this.k;
        C5.c item7 = this.l;
        android.content.Context context = this.m;
        o2.O$s$a item8 = new o2.O$s$a(item, item5, item6, item7, context);
        m3.M.a(item4, (t7.a) item8);
    }
}
