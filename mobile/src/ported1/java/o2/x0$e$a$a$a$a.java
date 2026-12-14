package o2;

/** SettingConfirmations.kt */
public final class x0$e$a$a$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final kotlin.jvm.functions.Function2 e;
    public final boolean i;
    public final boolean j;

    public x0$e$a$a$a$a(kotlin.jvm.functions.Function2 function2, boolean flag, boolean flag2) {
        super(0);
        this.e = function2;
        this.i = flag;
        this.j = flag2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        kotlin.jvm.functions.Function2 function2 = this.e;
        boolean flag = this.i;
        Boolean item = Boolean.valueOf(flag);
        boolean flag2 = this.j;
        Boolean item2 = Boolean.valueOf(flag2);
        function2.invoke((Object) item, (Object) item2);
    }
}
