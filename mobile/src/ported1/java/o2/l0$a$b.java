package o2;

/** RootSettingActions.kt */
public final class l0$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final android.app.Activity i;
    public final kotlin.jvm.functions.Function1 j;

    public l0$a$b(kotlin.jvm.internal.G item, android.app.Activity activity, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = activity;
        this.j = function1;
    }

    public final void a(D4.g item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        kotlin.jvm.internal.G item2 = this.e;
        android.app.Activity activity = this.i;
        kotlin.jvm.functions.Function1 function1 = this.j;
        o2.l0$a$b$a item3 = new o2.l0$a$b$a(item2, activity, function1);
        item.m((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        D4.g item = (D4.g) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
