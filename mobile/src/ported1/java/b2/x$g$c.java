package b2;
import e7.E;
import e.l;
import b2.x$g$c$a;
import b2.x;
import b2.p0;
import F4.c;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public x$g$c(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final void a(c item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$defaultAct");
        int value = l.sm;
        int value2 = l.rm;
        p0 item2 = p0.Import;
        kotlin.jvm.functions.Function1 function1 = this.e;
        x.a(item, value, value2, item2, function1);
        x$g$c$a item3 = x$g$c$a.e;
        item.d((kotlin.jvm.functions.Function1) item3);
    }

    public Object invoke(Object object) {
        c item = (c) object;
        this.a(item);
        E item2 = E.a;
        return item2;
    }
}
