package o2;
import y4.p;
import y4.d$b;
import o2.U;
import i5.d;
import e7.E;
import e.l;
import E4.i;
import D4.j;

/** LowLevelSettingActions.kt */
public final class O$u$b$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;
    public final kotlin.jvm.internal.D i;
    public final int j;
    public final int k;

    public O$u$b$c$a(kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, int value, int value2) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = value;
        this.k = value2;
    }

    public static void a(kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, int value, int value2, p item3, j item4) {
        o2.O$u$b$c$a.c(item, item2, value, value2, item3, item4);
    }

    public static final void c(kotlin.jvm.internal.D item, kotlin.jvm.internal.D item2, int value, int value2, p dialog, j item3) {
        kotlin.jvm.internal.p.g((Object) item, "$started");
        kotlin.jvm.internal.p.g((Object) item2, "$hasUsageStatsPermission");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item3, "<anonymous parameter 1>");
        item.e = true;
        boolean flag = item2.e;
        if (!flag) {
            dialog.e(value2);
            return;
        }
        dialog.e(value);
    }

    public final void b(i item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.c();
        int value = l.y5;
        item2.h(value);
        kotlin.jvm.internal.D item3 = this.e;
        kotlin.jvm.internal.D item4 = this.i;
        int value2 = this.j;
        int value3 = this.k;
        U item5 = new U(item3, item4, value2, value3);
        item.d((d$b) item5);
    }

    public Object invoke(Object object) {
        i item = (i) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
