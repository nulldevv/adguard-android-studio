package b2;
import t7.o;
import g5.k;
import e7.E;
import e.l;
import e.f;
import b2.j;
import N4.e0$a;
import N4.P$b;

/** RelatedToImportExportSettingsExtensions.kt */
public final class k$a extends kotlin.jvm.internal.r implements o {
    public final String e;

    public k$a(String text) {
        super(3);
        this.e = text;
    }

    public static void a(android.view.View view, String text, android.view.View view2) {
        b2.k$a.c(view, text, view2);
    }

    public static final void c(android.view.View view, String text, android.view.View view2) {
        kotlin.jvm.internal.p.g((Object) view, "$view");
        kotlin.jvm.internal.p.g((Object) text, "$filterPolicyLink");
        k item = k.a;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        k.F(item, context, text, (android.view.View) null, false, 12, (Object) null);
    }

    public final void b(e0$a item, android.view.View view, P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        int value = f.M3;
        android.view.View view2 = view.findViewById(value);
        android.widget.TextView textView = (android.widget.TextView) view2;
        android.content.Context context = view.getContext();
        kotlin.jvm.internal.p.f((Object) context, "getContext(...)");
        int value2 = l.C1;
        Object[] array = new Object[] {"filterPolicy"};
        if (value2 != 0) {
            Object[] array2 = java.util.Arrays.copyOf(array, 1);
            String text = context.getString(value2, array2);
            android.text.Spanned spanned = androidx.core.text.HtmlCompat.fromHtml(text, 63);
            textView.setText((CharSequence) spanned);
            String text2 = this.e;
            j item3 = new j(view, text2);
            ((android.view.View) textView).setOnClickListener((android.view.View.OnClickListener) item3);
            return;
        }
        textView.setText((CharSequence) null);
        String text3 = this.e;
        j item4 = new j(view, text3);
        ((android.view.View) textView).setOnClickListener((android.view.View.OnClickListener) item4);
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
