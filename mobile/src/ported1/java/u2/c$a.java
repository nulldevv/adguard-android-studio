package u2;
import t7.o;
import e7.E;
import e.l;
import e.f;
import N4.e0$a;
import N4.P$b;

/** RelatedToAnnoyanceFiltersConsentExtensions.kt */
public final class c$a extends kotlin.jvm.internal.r implements o {
    public final int e;

    public c$a(int value) {
        super(3);
        this.e = value;
    }

    public final void a(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.J5;
        android.view.View view2 = view.findViewById(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        int value2 = this.e;
        if (value2 != 1) {
            int value3 = l.D1;
            android.content.Context context = view.getContext();
            String text = context.getString(value3);
            textView.setText((CharSequence) text);
            return;
        }
        int value4 = l.E1;
        android.content.Context context2 = view.getContext();
        String text2 = context2.getString(value4);
        textView.setText((CharSequence) text2);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.a(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}
