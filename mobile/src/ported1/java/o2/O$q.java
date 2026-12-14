package o2;
import o2.O$e;
import e.l;

/** LowLevelSettingActions.kt */
public final class O$q extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public O$q(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final O$e a(Long item) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        Object object = function1.invoke((Object) item);
        Boolean item2 = (Boolean) object;
        boolean flag = item2.booleanValue();
        if (!flag) {
            int value = l.Kp;
            O$e item3 = new O$e(value, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
            return item3;
        }
        return null;
    }

    public Object invoke(Object object) {
        Long item = (Long) object;
        O$e item2 = this.a(item);
        return item2;
    }
}
