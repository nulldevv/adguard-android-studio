package g2;
import y4.d$b;
import y4.b;
import v2.p$g;
import i5.d;
import g2.w;
import e7.E;
import e.l;
import D4.j;
import D4.e;

/** RelatedToPrivateBrowserDialogsExtensions.kt */
public final class b$g$d$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final kotlin.jvm.internal.G i;
    public final kotlin.jvm.internal.G j;
    public final kotlin.jvm.internal.D k;

    public b$g$d$a(kotlin.jvm.functions.Function1 function1, kotlin.jvm.internal.G item, kotlin.jvm.internal.G item2, kotlin.jvm.internal.D item3) {
        super(1);
        this.e = function1;
        this.i = item;
        this.j = item2;
        this.k = item3;
    }

    public static void a(kotlin.jvm.functions.Function1 function1, kotlin.jvm.internal.G item, kotlin.jvm.internal.G item2, kotlin.jvm.internal.D item3, b item4, j item5) {
        g2.b$g$d$a.c(function1, item, item2, item3, item4, item5);
    }

    public static final void c(kotlin.jvm.functions.Function1 function1, kotlin.jvm.internal.G item, kotlin.jvm.internal.G item2, kotlin.jvm.internal.D item3, b dialog, j item4) {
        kotlin.jvm.internal.p.g((Object) function1, "$handler");
        kotlin.jvm.internal.p.g((Object) item, "$username");
        kotlin.jvm.internal.p.g((Object) item2, "$password");
        kotlin.jvm.internal.p.g((Object) item3, "$resultUsed");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.internal.p.g((Object) item4, "<anonymous parameter 1>");
        Object object = item.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object;
        if (constructLEIT == null) {
            Object object2 = item2.e;
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object2;
            if (constructLEIT2 == null) {
                p$g item5 = new p$g((String) null, (String) null);
                function1.invoke((Object) item5);
                item3.e = true;
                ((y4.d) dialog).dismiss();
                return;
            }
            String text = constructLEIT2.getTrimmedText();
            p$g item6 = new p$g((String) null, text);
            function1.invoke((Object) item6);
            item3.e = true;
            ((y4.d) dialog).dismiss();
            return;
        }
        String text2 = constructLEIT.getTrimmedText();
        Object object3 = item2.e;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT3 = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) object3;
        if (constructLEIT3 == null) {
            p$g item7 = new p$g(text2, (String) null);
            function1.invoke((Object) item7);
            item3.e = true;
            ((y4.d) dialog).dismiss();
            return;
        }
        String text3 = constructLEIT3.getTrimmedText();
        p$g item8 = new p$g(text2, text3);
        function1.invoke((Object) item8);
        item3.e = true;
        ((y4.d) dialog).dismiss();
    }

    public final void b(e item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$positive");
        d item2 = item.d();
        int value = l.Ts;
        item2.h(value);
        kotlin.jvm.functions.Function1 function1 = this.e;
        kotlin.jvm.internal.G item3 = this.i;
        kotlin.jvm.internal.G item4 = this.j;
        kotlin.jvm.internal.D item5 = this.k;
        w item6 = new w(function1, item3, item4, item5);
        item.e((d$b) item6);
    }

    public Object invoke(Object object) {
        e item = (e) object;
        this.b(item);
        E item2 = E.a;
        return item2;
    }
}
