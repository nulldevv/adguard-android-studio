package v2;

import android.webkit.JsPromptResult;
import android.webkit.WebView;
import v2.p;

/** PrivateBrowserDialog.kt */
@kotlin.Metadata(
    d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004H\u00d6\u0001\u00a2\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u00d6\u0001\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u00d6\u0003\u00a2\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006\u00a2\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f\u00a8\u0006 "},
    d2 = {"Lv2/p$e;", "Lv2/p;", "Landroid/webkit/WebView;", "view", "", "url", "jsMessage", "defaultValue", "Landroid/webkit/JsPromptResult;", "result", "<init>", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsPromptResult;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/webkit/WebView;", "e", "()Landroid/webkit/WebView;", "b", "Ljava/lang/String;", "d", "c", "Landroid/webkit/JsPromptResult;", "()Landroid/webkit/JsPromptResult;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class p$e extends p {
    public final WebView a;
    public final String b;
    public final String c;
    public final String d;
    public final JsPromptResult e;

    public p$e(WebView webView, String string2, String string3, String string4, JsPromptResult jsPromptResult) {
        super(null);
        this.a = webView;
        this.b = string2;
        this.c = string3;
        this.d = string4;
        this.e = jsPromptResult;
    }

    public final String a() {
        return this.d;
    }

    public final String b() {
        return this.c;
    }

    public final JsPromptResult c() {
        return this.e;
    }

    public final String d() {
        return this.b;
    }

    public final WebView e() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof p$e)) {
            return false;
        }
        object = (p$e)((Object)object);
        if (!kotlin.jvm.internal.p.b(this.a, ((p$e)((Object)object)).a)) {
            return false;
        }
        if (!kotlin.jvm.internal.p.b(this.b, ((p$e)((Object)object)).b)) {
            return false;
        }
        if (!kotlin.jvm.internal.p.b(this.c, ((p$e)((Object)object)).c)) {
            return false;
        }
        if (!kotlin.jvm.internal.p.b(this.d, ((p$e)((Object)object)).d)) {
            return false;
        }
        return kotlin.jvm.internal.p.b(this.e, ((p$e)((Object)object)).e);
    }

    public int hashCode() {
        Object object = this.a;
        int n2 = 0;
        int n3 = object == null ? 0 : object.hashCode();
        object = this.b;
        int n4 = object == null ? 0 : ((String)object).hashCode();
        object = this.c;
        int n5 = object == null ? 0 : ((String)object).hashCode();
        object = this.d;
        int n6 = object == null ? 0 : ((String)object).hashCode();
        object = this.e;
        if (object != null) {
            n2 = object.hashCode();
        }
        return (((n3 * 31 + n4) * 31 + n5) * 31 + n6) * 31 + n2;
    }

    public String toString() {
        WebView webView = this.a;
        String string2 = this.b;
        String string3 = this.c;
        String string4 = this.d;
        JsPromptResult jsPromptResult = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("JsPrompt(view=");
        stringBuilder.append(webView);
        stringBuilder.append(", url=");
        stringBuilder.append(string2);
        stringBuilder.append(", jsMessage=");
        stringBuilder.append(string3);
        stringBuilder.append(", defaultValue=");
        stringBuilder.append(string4);
        stringBuilder.append(", result=");
        stringBuilder.append(jsPromptResult);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
