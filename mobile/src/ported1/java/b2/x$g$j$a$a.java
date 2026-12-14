package b2;
import y4.p;
import y4.d$b;
import t7.a;
import i5.d;
import g5.k;
import e7.E;
import e.l;
import b2.x$g$j$a$a$a;
import b2.V;
import O2.i$k;
import N2.b;
import E4.i;
import D4.j;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$j$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;
    public final b i;
    public final androidx.activity.ComponentActivity j;

    public x$g$j$a$a(kotlin.jvm.internal.D item, b item2, androidx.activity.ComponentActivity componentActivity) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = componentActivity;
    }

    public static void a(kotlin.jvm.internal.D item, b item2, androidx.activity.ComponentActivity componentActivity, p item3, j item4) {
        b2.x$g$j$a$a.c(item, item2, componentActivity, item3, item4);
    }

    public static final void c(kotlin.jvm.internal.D item, b item2, androidx.activity.ComponentActivity componentActivity, p item3, j item4) {
        kotlin.jvm.internal.p.g((Object) item, "$leavingForSettings");
        kotlin.jvm.internal.p.g((Object) item2, "$importViewModel");
        kotlin.jvm.internal.p.g((Object) componentActivity, "$activity");
        kotlin.jvm.internal.p.g((Object) item3, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) item4, "<anonymous parameter 1>");
        item.e = true;
        i$k item5 = i$k.a;
        item2.k0((O2.i) item5);
        k item6 = k.a;
        x$g$j$a$a$a item7 = new x$g$j$a$a$a(item, item2);
        k.i(item6, (android.content.Context) componentActivity, (a) item7, (a) null, 4, (Object) null);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.dm;
        item2.h(value);
        kotlin.jvm.internal.D item3 = this.e;
        b item4 = this.i;
        androidx.activity.ComponentActivity componentActivity = this.j;
        V item5 = new V(item3, item4, componentActivity);
        item.d((d$b) item5);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
