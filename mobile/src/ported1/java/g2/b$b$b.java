package g2;
import g2.b;
import e.l;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$b$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final String e;
    public final android.webkit.WebView i;

    public b$b$b(String text, android.webkit.WebView webView) {
        super(1);
        this.e = text;
        this.i = webView;
    }

    public final CharSequence a(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "$this$null");
        int value = l.Ss;
        String text = this.e;
        if (text != null) {
            String text2 = b.a(text, "");
            Object[] array = new Object[] {text2};
            String text3 = context.getString(value, array);
            kotlin.jvm.internal.p.f((Object) text3, "getString(...)");
            return text3;
        }
        android.webkit.WebView webView = this.i;
        if (webView == null) {
            String text4 = b.a((String) null, "");
            Object[] array2 = new Object[] {text4};
            String text5 = context.getString(value, array2);
            kotlin.jvm.internal.p.f((Object) text5, "getString(...)");
            return text5;
        }
        String text6 = webView.getUrl();
        String text7 = b.a(text6, "");
        Object[] array3 = new Object[] {text7};
        String text8 = context.getString(value, array3);
        kotlin.jvm.internal.p.f((Object) text8, "getString(...)");
        return text8;
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        CharSequence charSequence = this.a(context);
        return charSequence;
    }
}
