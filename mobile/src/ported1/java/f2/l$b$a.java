package f2;
import t7.o;
import f2.m;
import f2.l$a;
import f2.l;
import e7.E;
import e.f;
import N4.e0$a;
import N4.P$b;

/** BrowserSearchClearableFragment.kt */
public final class l$b$a extends kotlin.jvm.internal.r implements o {
    public final String e;
    public final l i;

    public l$b$a(String text, l item) {
        super(3);
        this.e = text;
        this.i = item;
    }

    public static void a(l item, android.view.View view) {
        f2.l$b$a.c(item, view);
    }

    public static final void c(l item, android.view.View view) {
        kotlin.jvm.internal.p.g((Object) item, "this$0");
        l$a item2 = l$a.Immediately;
        item.z(item2);
    }

    public final void b(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.z9;
        android.view.View view2 = item.b(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        if (textView != null) {
            String text = this.e;
            textView.setText((CharSequence) text);
            int value2 = f.g2;
            android.view.View view3 = item.b(value2);
            android.widget.ImageView imageView = (android.widget.ImageView) view3;
            if (imageView == null) {
                return;
            }
            l item3 = this.i;
            m item4 = new m(item3);
            ((android.view.View) imageView).setOnClickListener((android.view.View.OnClickListener) item4);
            return;
        }
        int value3 = f.g2;
        android.view.View view4 = item.b(value3);
        android.widget.ImageView imageView2 = (android.widget.ImageView) view4;
        if (imageView2 == null) {
            return;
        }
        l item5 = this.i;
        m item6 = new m(item5);
        ((android.view.View) imageView2).setOnClickListener((android.view.View.OnClickListener) item6);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        e0$a item = (e0$a) object;
        android.view.View view = (android.view.View) object2;
        P$b item2 = (P$b) object3;
        this.b(item, view, item2);
        E item3 = E.a;
        return item3;
    }
}
