package o2;
import y4.d$f;
import o2.l0$a$b;
import o2.l0$a$a;
import o2.j0;
import e7.E;
import e.g;
import C4.b;
import C4.a;

/** RootSettingActions.kt */
public final class l0$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.app.Activity e;
    public final kotlin.jvm.functions.Function1 i;
    public final t7.a j;

    public l0$a(android.app.Activity activity, kotlin.jvm.functions.Function1 function1, t7.a item) {
        super(1);
        this.e = activity;
        this.i = function1;
        this.j = item;
    }

    public static void a(t7.a item, y4.b item2) {
        o2.l0$a.c(item, item2);
    }

    private static final void c(t7.a item, y4.b it) {
        kotlin.jvm.internal.p.g((Object) item, "$onDialogShown");
        kotlin.jvm.internal.p.g((Object) it, "it");
        item.invoke();
    }

    public final void b(b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultDialog");
        kotlin.jvm.internal.G item2 = new kotlin.jvm.internal.G();
        int value = g.d5;
        l0$a$a item3 = new l0$a$a(item2);
        item.C(value, (kotlin.jvm.functions.Function1) item3);
        android.app.Activity activity = this.e;
        kotlin.jvm.functions.Function1 function1 = this.i;
        l0$a$b item4 = new l0$a$b(item2, activity, function1);
        item.A((kotlin.jvm.functions.Function1) item4);
        t7.a item5 = this.j;
        j0 item6 = new j0(item5);
        ((a) item).x((d$f) item6);
    }

    public Object invoke(Object object) {
        b item = (b) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
