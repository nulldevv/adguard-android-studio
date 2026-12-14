package k0;

/** TimelineZipTerminal.kt */
public final class g$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public g$b(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final Boolean a(r4.i it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it.b();
        if (flag) {
            return Boolean.valueOf(false);
        }
        kotlin.jvm.functions.Function1 function1 = this.e;
        Object object = function1.invoke((Object) it);
        Boolean item = (Boolean) object;
        boolean flag2 = item.booleanValue();
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        r4.i item = (r4.i) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
