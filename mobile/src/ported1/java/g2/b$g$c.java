package g2;
import y4.b;
import g2.v;
import e7.E;
import e.f;
import D4.s;
import D4.i;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$g$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final kotlin.jvm.internal.G i;

    public b$g$c(kotlin.jvm.internal.G item, kotlin.jvm.internal.G item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public static void a(kotlin.jvm.internal.G item, kotlin.jvm.internal.G item2, android.view.View view, b item3) {
        g2.b$g$c.c(item, item2, view, item3);
    }

    public static final void c(kotlin.jvm.internal.G item, kotlin.jvm.internal.G item2, android.view.View view, b dialog) {
        kotlin.jvm.internal.p.g((Object) item, "$username");
        kotlin.jvm.internal.p.g((Object) item2, "$password");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        int value = f.S9;
        android.view.View view2 = view.findViewById(value);
        item.e = view2;
        int value2 = f.n7;
        android.view.View view3 = view.findViewById(value2);
        item2.e = view3;
    }

    public final void b(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        kotlin.jvm.internal.G item2 = this.e;
        kotlin.jvm.internal.G item3 = this.i;
        v item4 = new v(item2, item3);
        item.a((i) item4);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
