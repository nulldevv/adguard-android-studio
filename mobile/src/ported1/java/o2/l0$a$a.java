package o2;
import y4.b;
import o2.k0;
import e7.E;
import e.f;
import D4.s;
import D4.i;

/** RootSettingActions.kt */
public final class l0$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;

    public l0$a$a(kotlin.jvm.internal.G item) {
        super(1);
        this.e = item;
    }

    public static void a(kotlin.jvm.internal.G item, android.view.View view, b item2) {
        o2.l0$a$a.c(item, view, item2);
    }

    public static final void c(kotlin.jvm.internal.G item, android.view.View view, b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$neverAskCheckbox");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.U6;
        android.view.View view2 = view.findViewById(value);
        item.e = view2;
    }

    public final void b(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        kotlin.jvm.internal.G item2 = this.e;
        k0 item3 = new k0(item2);
        item.a((i) item3);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
