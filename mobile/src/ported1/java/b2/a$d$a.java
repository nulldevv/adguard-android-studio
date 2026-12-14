package b2;
import y4.b;
import e7.E;
import e.f;
import b2.h;
import b2.a$a;
import D4.s;
import D4.i;

/** AdGuardVPNIntegrationSupport.kt */
public final class a$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a$a e;

    public a$d$a(a$a item) {
        super(1);
        this.e = item;
    }

    public static void a(a$a item, android.view.View view, b item2) {
        b2.a$d$a.c(item, view, item2);
    }

    public static final void c(a$a item, android.view.View view, b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$strategy");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.V5;
        android.view.View view2 = view.findViewById(value);
        android.widget.ImageView imageView = (android.widget.ImageView) view2;
        int value2 = item.b();
        imageView.setImageResource(value2);
        int value3 = f.z9;
        android.view.View view3 = view.findViewById(value3);
        android.widget.TextView textView = (android.widget.TextView) view3;
        int value4 = item.d();
        textView.setText(value4);
        int value5 = f.m9;
        android.view.View view4 = view.findViewById(value5);
        android.widget.TextView textView2 = (android.widget.TextView) view4;
        int value6 = item.c();
        textView2.setText(value6);
    }

    public final void b(s item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$customView");
        a$a item2 = this.e;
        h item3 = new h(item2);
        item.a((i) item3);
    }

    public Object invoke(Object object) {
        s item = (s) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
