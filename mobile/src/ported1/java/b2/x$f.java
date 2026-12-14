package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final N2.a e;
    public final android.net.Uri i;
    public final String j;
    public final androidx.activity.ComponentActivity k;
    public final kotlin.jvm.functions.Function1 l;

    public x$f(N2.a item, android.net.Uri uri, String text, androidx.activity.ComponentActivity componentActivity, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = uri;
        this.j = text;
        this.k = componentActivity;
        this.l = function1;
    }

    public static void a(C5.c item, kotlin.jvm.internal.G item2, N2.a item3, kotlin.jvm.internal.G item4, C5.c item5, kotlin.jvm.internal.G item6, int value, int value2, int value3, int value4, int value5, y4.p item7) {
        b2.x$f.d(item, item2, item3, item4, item5, item6, value, value2, value3, value4, value5, item7);
    }

    public static void b(N2.a item, C5.c item2, kotlin.jvm.internal.G item3, y4.p item4) {
        b2.x$f.e(item, item2, item3, item4);
    }

    public static final void d(C5.c item, kotlin.jvm.internal.G item2, N2.a item3, kotlin.jvm.internal.G item4, C5.c item5, kotlin.jvm.internal.G item6, int value, int value2, int value3, int value4, int value5, y4.p item7) {
        kotlin.jvm.internal.p.g((Object) item, "$dialogHolder");
        kotlin.jvm.internal.p.g((Object) item2, "$currentActId");
        kotlin.jvm.internal.p.g((Object) item3, "$exportViewModel");
        kotlin.jvm.internal.p.g((Object) item4, "$currentState");
        kotlin.jvm.internal.p.g((Object) item5, "$buttonViewsWeakHolder");
        kotlin.jvm.internal.p.g((Object) item6, "$recyclerAssistant");
        kotlin.jvm.internal.p.g((Object) item7, "dialog");
        Object object = item.a();
        boolean flag = kotlin.jvm.internal.p.b((Object) item7, object);
        if (flag) {
            item.b((Object) item7);
            boolean flag2 = item7 instanceof androidx.lifecycle.LifecycleOwner;
            if (!flag2) {
                if (0 != 0) {
                    B3.b item8 = com.adguard.mobile.multikit.common.ui.extension.j.a((androidx.lifecycle.LifecycleOwner) null);
                    b2.x$f$a item9 = new b2.x$f$a(item4, item5, item6, value, value2, value3, value4, value5, item2, item);
                    ((M5.b) item3).i(item8, (kotlin.jvm.functions.Function1) item9);
                    O2.d$c item10 = O2.d$c.a;
                    item3.z((O2.d) item10);
                    return;
                }
                return;
            }
            androidx.lifecycle.LifecycleOwner lifecycleOwner = (androidx.lifecycle.LifecycleOwner) item7;
            if (lifecycleOwner != null) {
                B3.b item11 = com.adguard.mobile.multikit.common.ui.extension.j.a(lifecycleOwner);
                b2.x$f$a item12 = new b2.x$f$a(item4, item5, item6, value, value2, value3, value4, value5, item2, item);
                ((M5.b) item3).i(item11, (kotlin.jvm.functions.Function1) item12);
                O2.d$c item13 = O2.d$c.a;
                item3.z((O2.d) item13);
                return;
            }
            return;
        }
        item2.e = null;
        item.b((Object) item7);
        boolean flag3 = item7 instanceof androidx.lifecycle.LifecycleOwner;
        if (!flag3) {
            if (0 != 0) {
                B3.b item14 = com.adguard.mobile.multikit.common.ui.extension.j.a((androidx.lifecycle.LifecycleOwner) null);
                b2.x$f$a item15 = new b2.x$f$a(item4, item5, item6, value, value2, value3, value4, value5, item2, item);
                ((M5.b) item3).i(item14, (kotlin.jvm.functions.Function1) item15);
                O2.d$c item16 = O2.d$c.a;
                item3.z((O2.d) item16);
                return;
            }
            return;
        }
        androidx.lifecycle.LifecycleOwner lifecycleOwner2 = (androidx.lifecycle.LifecycleOwner) item7;
        if (lifecycleOwner2 != null) {
            B3.b item17 = com.adguard.mobile.multikit.common.ui.extension.j.a(lifecycleOwner2);
            b2.x$f$a item18 = new b2.x$f$a(item4, item5, item6, value, value2, value3, value4, value5, item2, item);
            ((M5.b) item3).i(item17, (kotlin.jvm.functions.Function1) item18);
            O2.d$c item19 = O2.d$c.a;
            item3.z((O2.d) item19);
            return;
        }
    }

    public static final void e(N2.a item, C5.c item2, kotlin.jvm.internal.G item3, y4.p it) {
        kotlin.jvm.internal.p.g((Object) item, "$exportViewModel");
        kotlin.jvm.internal.p.g((Object) item2, "$dialogHolder");
        kotlin.jvm.internal.p.g((Object) item3, "$currentActId");
        kotlin.jvm.internal.p.g((Object) it, "it");
        O2.d$b item4 = O2.d$b.a;
        item.z((O2.d) item4);
        item2.b((Object) null);
        item3.e = null;
    }

    public final void c(C4.h item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$sceneDialog");
        int value = item.e();
        int value2 = item.e();
        int value3 = item.e();
        int value4 = item.e();
        int value5 = item.e();
        kotlin.jvm.internal.G item2 = new kotlin.jvm.internal.G();
        kotlin.jvm.internal.G item3 = new kotlin.jvm.internal.G();
        kotlin.jvm.internal.G item4 = new kotlin.jvm.internal.G();
        C5.c item5 = new C5.c((Object) null, 1, (kotlin.jvm.internal.h) null);
        C5.c item6 = new C5.c((Object) null, 1, (kotlin.jvm.internal.h) null);
        y4.l item7 = y4.l.Close;
        item.k(item7);
        N2.a item8 = this.e;
        b2.z item9 = new b2.z(item6, item3, item8, item2, item5, item4, value2, value3, value4, value5, value);
        item.i((y4.d$f) item9);
        N2.a item10 = this.e;
        b2.x$f$b item11 = new b2.x$f$b(item10);
        item.j((kotlin.jvm.functions.Function1) item11);
        N2.a item12 = this.e;
        b2.A item13 = new b2.A(item12, item6, item3);
        item.g((y4.d$c) item13);
        N2.a item14 = this.e;
        android.net.Uri uri = this.i;
        b2.x$f$c item15 = new b2.x$f$c(item14, uri);
        item.a(value, "Initialising", (kotlin.jvm.functions.Function1) item15);
        N2.a item16 = this.e;
        b2.x$f$d item17 = new b2.x$f$d(item5, item4, item2, item16);
        item.a(value2, "Choose categories", (kotlin.jvm.functions.Function1) item17);
        String text = this.j;
        androidx.activity.ComponentActivity componentActivity = this.k;
        android.net.Uri uri2 = this.i;
        b2.x$f$e item18 = new b2.x$f$e(text, componentActivity, uri2);
        item.a(value3, "Settings exported successfully", (kotlin.jvm.functions.Function1) item18);
        kotlin.jvm.functions.Function1 function1 = this.l;
        b2.x$f$f item19 = new b2.x$f$f(function1);
        item.a(value5, "Unable to export", (kotlin.jvm.functions.Function1) item19);
        kotlin.jvm.functions.Function1 function12 = this.l;
        b2.x$f$g item20 = new b2.x$f$g(function12);
        item.a(value4, "Couldn\'t compress", (kotlin.jvm.functions.Function1) item20);
    }

    public Object invoke(Object object) {
        C4.h item = (C4.h) object;
        this.c(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
