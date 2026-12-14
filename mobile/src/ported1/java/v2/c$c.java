package v2;

/** BrowserEngine.kt */
public final class c$c {
    public final String a;
    public final s1.a b;
    public final v2.g c;
    public final v2.e d;
    public kotlin.jvm.functions.Function1 e;

    public c$c(String uid, s1.a browserSession, v2.g webViewClient, v2.e webChromeClient, kotlin.jvm.functions.Function1 function1) {
        kotlin.jvm.internal.p.g((Object) uid, "uid");
        kotlin.jvm.internal.p.g((Object) browserSession, "browserSession");
        kotlin.jvm.internal.p.g((Object) webViewClient, "webViewClient");
        kotlin.jvm.internal.p.g((Object) webChromeClient, "webChromeClient");
        this.a = uid;
        this.b = browserSession;
        this.c = webViewClient;
        this.d = webChromeClient;
        this.e = function1;
    }

    public final kotlin.jvm.functions.Function1 a() {
        return this.e;
    }

    public final s1.a b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public final v2.e d() {
        return this.d;
    }

    public final v2.g e() {
        return this.c;
    }

    public final void f(kotlin.jvm.functions.Function1 function1) {
        this.e = function1;
    }
}
