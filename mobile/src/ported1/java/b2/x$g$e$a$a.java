package b2;
import y4.p;
import y4.d$b;
import i5.d;
import e7.E;
import e.l;
import b2.L;
import O2.i$o;
import N2.b;
import J.q;
import E4.i;
import D4.j;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$e$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final b e;

    public x$g$e$a$a(b item) {
        super(1);
        this.e = item;
    }

    public static void a(b item, p item2, j item3) {
        b2.x$g$e$a$a.c(item, item2, item3);
    }

    private static final void c(b item, p dialog, j progress) {
        kotlin.jvm.internal.p.g((Object) item, "$importViewModel");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) progress, "progress");
        progress.start();
        i$o item2 = i$o.a;
        item.k0((O2.i) item2);
        com.adguard.android.ui.activity.HttpsCaActivationActivity$a item3 = com.adguard.android.ui.activity.HttpsCaActivationActivity.x;
        android.app.Activity activity = (android.app.Activity) dialog;
        com.adguard.android.ui.activity.HttpsCaActivationActivity$a.c(item3, activity, false, (q) null, 6, (Object) null);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.Kl;
        item2.h(value);
        b item3 = this.e;
        L item4 = new L(item3);
        item.d((d$b) item4);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
