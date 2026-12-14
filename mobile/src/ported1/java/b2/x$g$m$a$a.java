package b2;
import y4.p;
import y4.d$b;
import i5.d;
import e7.E;
import e.l;
import b2.Z;
import O2.i$e;
import N2.b;
import E4.i;
import D4.j;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$m$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;
    public final kotlin.jvm.internal.G i;
    public final b j;

    public x$g$m$a$a(kotlin.jvm.internal.D item, kotlin.jvm.internal.G item2, b item3) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public static void a(kotlin.jvm.internal.D item, kotlin.jvm.internal.G item2, b item3, p item4, j item5) {
        b2.x$g$m$a$a.c(item, item2, item3, item4, item5);
    }

    public static final void c(kotlin.jvm.internal.D item, kotlin.jvm.internal.G item2, b item3, p dialog, j item4) {
        kotlin.jvm.internal.p.g((Object) item, "$usageAccessUnavailableForSamsungPay");
        kotlin.jvm.internal.p.g((Object) item2, "$currentActId");
        kotlin.jvm.internal.p.g((Object) item3, "$importViewModel");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item4, "<anonymous parameter 1>");
        boolean flag = item.e;
        if (!flag) {
            item2.e = null;
            i$e item5 = i$e.a;
            item3.k0((O2.i) item5);
            return;
        }
        ((y4.d) dialog).dismiss();
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.RE;
        item2.h(value);
        kotlin.jvm.internal.D item3 = this.e;
        kotlin.jvm.internal.G item4 = this.i;
        b item5 = this.j;
        Z item6 = new Z(item3, item4, item5);
        item.d((d$b) item6);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
