package w2;

/** RelatedToLicenseExtensions.kt */
public final class i$a$b$b$a extends kotlin.jvm.internal.r implements t7.a {
    public final kotlin.jvm.functions.Function1 e;
    public final String i;
    public final m3.N j;
    public final kotlin.jvm.internal.G k;
    public final com.adguard.mobile.multikit.common.ui.view.ConstructButton l;
    public final android.app.Activity m;
    public final y4.p n;
    public final String o;
    public final z.e p;

    public i$a$b$b$a(kotlin.jvm.functions.Function1 function1, String text, m3.N item, kotlin.jvm.internal.G item2, com.adguard.mobile.multikit.common.ui.view.ConstructButton constructButton, android.app.Activity activity, y4.p item3, String text2, z.e item4) {
        super(0);
        this.e = function1;
        this.i = text;
        this.j = item;
        this.k = item2;
        this.l = constructButton;
        this.m = activity;
        this.n = item3;
        this.o = text2;
        this.p = item4;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        kotlin.jvm.functions.Function1 function1 = this.e;
        String text = this.i;
        Object object = function1.invoke((Object) text);
        N0.f item = (N0.f) object;
        m3.N item2 = this.j;
        m3.L item3 = item2.a();
        kotlin.jvm.internal.G item4 = this.k;
        com.adguard.mobile.multikit.common.ui.view.ConstructButton constructButton = this.l;
        android.app.Activity activity = this.m;
        y4.p item5 = this.n;
        String text2 = this.o;
        z.e item6 = this.p;
        w2.i$a$b$b$a$a item7 = new w2.i$a$b$b$a$a(item4, constructButton, item, activity, item5, text2, item6);
        m3.M.a(item3, (t7.a) item7);
    }
}
