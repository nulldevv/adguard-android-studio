package w2;

/** RelatedToLicenseExtensions.kt */
public final class i$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final M5.a e;
    public final z.e i;
    public final t7.a j;
    public final android.app.Activity k;
    public final String l;
    public final String m;
    public final kotlin.jvm.functions.Function1 n;
    public final String o;

    public i$a(M5.a item, z.e item2, t7.a item3, android.app.Activity activity, String text, String text2, kotlin.jvm.functions.Function1 function1, String text3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
        this.k = activity;
        this.l = text;
        this.m = text2;
        this.n = function1;
        this.o = text3;
    }

    public static void a(M5.a item, z.e item2, z.e item3, y4.p item4) {
        w2.i$a.c(item, item2, item3, item4);
    }

    public static final void c(M5.a item, z.e item2, z.e item3, y4.p it) {
        kotlin.jvm.internal.p.g((Object) item, "$telemetry");
        kotlin.jvm.internal.p.g((Object) item2, "$alreadyPurchasedDialogPage");
        kotlin.jvm.internal.p.g((Object) item3, "$refPage");
        kotlin.jvm.internal.p.g((Object) it, "it");
        item.b((J3.k) item2, (J3.k) item3);
    }

    public final void b(C4.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$sceneDialog");
        int value = item.e();
        int value2 = item.e();
        z.e item2 = z.e.AlreadyPurchasedDialog;
        z.e item3 = z.e.EnterActivationCodeDialog;
        M5.a item4 = this.e;
        z.e item5 = this.i;
        w2.e item6 = new w2.e(item4, item2, item5);
        item.i((y4.d$f) item6);
        M5.a item7 = this.e;
        t7.a item8 = this.j;
        android.app.Activity activity = this.k;
        String text = this.l;
        w2.i$a$a item9 = new w2.i$a$a(item7, item2, item3, value2, item8, activity, text);
        item.a(value, "Already purchased act", (kotlin.jvm.functions.Function1) item9);
        String text2 = this.m;
        M5.a item10 = this.e;
        kotlin.jvm.functions.Function1 function1 = this.n;
        android.app.Activity activity2 = this.k;
        String text3 = this.o;
        z.e item11 = this.i;
        w2.i$a$b item12 = new w2.i$a$b(text2, item10, item3, function1, activity2, text3, item11);
        item.a(value2, "Enter activation code act", (kotlin.jvm.functions.Function1) item12);
    }

    public Object invoke(Object object) {
        C4.h item = (C4.h) object;
        this.b(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
