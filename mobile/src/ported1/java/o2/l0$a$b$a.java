package o2;
import y4.d$b;
import y4.b;
import o2.m0;
import o2.l0;
import i5.d;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** RootSettingActions.kt */
public final class l0$a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final android.app.Activity i;
    public final kotlin.jvm.functions.Function1 j;

    public l0$a$b$a(kotlin.jvm.internal.G item, android.app.Activity activity, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = activity;
        this.j = function1;
    }

    public static void a(kotlin.jvm.internal.G item, android.app.Activity activity, kotlin.jvm.functions.Function1 function1, b item2, j item3) {
        o2.l0$a$b$a.c(item, activity, function1, item2, item3);
    }

    public static final void c(kotlin.jvm.internal.G item, android.app.Activity activity, kotlin.jvm.functions.Function1 function1, b item2, j progress) {
        kotlin.jvm.internal.p.g((Object) item, "$neverAskCheckbox");
        kotlin.jvm.internal.p.g((Object) activity, "$activity");
        kotlin.jvm.internal.p.g((Object) function1, "$onExitConfirmed");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) progress, "progress");
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI constructCTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) object;
        if (constructCTI == null) {
            progress.start();
            l0 item3 = l0.a;
            l0.a(item3, activity);
            function1.invoke((Object) null);
            return;
        }
        boolean flag = constructCTI.isChecked();
        Boolean item4 = Boolean.valueOf(flag);
        progress.start();
        l0 item5 = l0.a;
        l0.a(item5, activity);
        function1.invoke((Object) item4);
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$negative");
        d item2 = item.d();
        int value = l.Rj;
        item2.h(value);
        kotlin.jvm.internal.G item3 = this.e;
        android.app.Activity activity = this.i;
        kotlin.jvm.functions.Function1 function1 = this.j;
        m0 item4 = new m0(item3, activity, function1);
        item.e((d$b) item4);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
