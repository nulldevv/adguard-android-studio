package f2;
import t7.o;
import e7.E;
import e.f;
import N4.e0$a;
import N4.P$b;

/** BrowserSearchClearableFragment.kt */
public final class l$e$a extends kotlin.jvm.internal.r implements o {
    public final String e;

    public l$e$a(String text) {
        super(3);
        this.e = text;
    }

    public final void a(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.z9;
        android.view.View view2 = item.b(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        if (textView != null) {
            String text = this.e;
            textView.setText((CharSequence) text);
            return;
        }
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
