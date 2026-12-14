package b2;

/** RelatedToLoggingLevelExtensions.kt */
public final class l0$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.android.storage.LogLevel e;
    public final android.app.Activity i;
    public final kotlin.jvm.functions.Function1 j;

    public l0$b$a(com.adguard.android.storage.LogLevel logLevel, android.app.Activity activity, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = logLevel;
        this.i = activity;
        this.j = function1;
    }

    public final void a(D4.q item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$recycler");
        m7.a item2 = com.adguard.android.storage.LogLevel.getEntries();
        java.util.List list = f7.q.Z0((Iterable) item2);
        item.f(list);
        com.adguard.android.storage.LogLevel logLevel = this.e;
        item.e((Object) logLevel);
        android.app.Activity activity = this.i;
        b2.l0$b$a$a item3 = new b2.l0$b$a$a(activity);
        item.c((kotlin.jvm.functions.Function2) item3);
        com.adguard.android.storage.LogLevel logLevel2 = this.e;
        kotlin.jvm.functions.Function1 function1 = this.j;
        b2.l0$b$a$b item4 = new b2.l0$b$a$b(logLevel2, function1);
        item.d((kotlin.jvm.functions.Function2) item4);
    }

    public Object invoke(Object object) {
        D4.q item = (D4.q) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
