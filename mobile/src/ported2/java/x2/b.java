package x2;

/** PromotionBanner.kt */
public final class b {
    public final android.view.View a;
    public final android.widget.TextView b;
    public final android.widget.TextView c;

    public b(android.view.View banner, t7.a onClose) {
        kotlin.jvm.internal.p.g((Object) banner, "banner");
        kotlin.jvm.internal.p.g((Object) onClose, "onClose");
        this.a = banner;
        int value = e.f.z9;
        android.view.View view = banner.findViewById(value);
        kotlin.jvm.internal.p.f((Object) view, "findViewById(...)");
        android.widget.TextView textView = (android.widget.TextView) view;
        this.b = textView;
        int value2 = e.f.i9;
        android.view.View view2 = banner.findViewById(value2);
        kotlin.jvm.internal.p.f((Object) view2, "findViewById(...)");
        android.widget.TextView textView2 = (android.widget.TextView) view2;
        this.c = textView2;
        int value3 = e.f.A7;
        android.view.View view3 = banner.findViewById(value3);
        x2.a item = new x2.a(onClose);
        view3.setOnClickListener((android.view.View.OnClickListener) item);
    }

    public static void a(t7.a item, android.view.View view) {
        x2.b.b(item, view);
    }

    public static final void b(t7.a item, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) item, "$onClose");
        item.invoke();
    }

    public final void c(R0.a item) {
        if (item != null) {
            android.widget.TextView textView = this.b;
            String text = item.d();
            textView.setText((CharSequence) text);
            android.widget.TextView textView2 = this.c;
            String text2 = item.c();
            textView2.setText((CharSequence) text2);
            android.view.View view = this.a;
            W4.r.c(view);
            return;
        }
        android.view.View view2 = this.a;
        W4.r.b(view2, false, 1, (Object) null);
    }
}
