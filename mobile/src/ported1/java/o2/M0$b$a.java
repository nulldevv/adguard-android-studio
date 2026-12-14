package o2;

/** ToggleBehaviors.kt */
public final class M0$b$a extends kotlin.jvm.internal.r implements t7.a {
    public final kotlin.jvm.functions.Function1 e;
    public final boolean i;

    public M0$b$a(kotlin.jvm.functions.Function1 function1, boolean flag) {
        super(0);
        this.e = function1;
        this.i = flag;
    }

    public final o2.N0 a() {
        kotlin.jvm.functions.Function1 function1 = this.e;
        boolean flag = this.i;
        Boolean item = Boolean.valueOf(flag);
        function1.invoke((Object) item);
        o2.N0$a item2 = o2.N0$a.a;
        return item2;
    }

    public Object invoke() {
        o2.N0 item = this.a();
        return item;
    }
}
