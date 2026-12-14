package o2;

/** ToggleBehaviors.kt */
public final class M0$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final kotlin.jvm.functions.Function1 e;

    public M0$a(kotlin.jvm.functions.Function1 function1) {
        super(2);
        this.e = function1;
    }

    public final o2.N0 a(boolean flag, o2.z0 item) {
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 1>");
        kotlin.jvm.functions.Function1 function1 = this.e;
        o2.M0$a$a item2 = new o2.M0$a$a(function1, flag);
        return o2.c0.d((t7.a) item2);
    }

    public Object invoke(Object object, Object object2) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        o2.z0 item2 = (o2.z0) object2;
        o2.N0 item3 = this.a(flag, item2);
        return item3;
    }
}
