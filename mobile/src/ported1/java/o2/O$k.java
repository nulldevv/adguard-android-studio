package o2;
import o2.O$e;
import e.l;

/** LowLevelSettingActions.kt */
public final class O$k extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public O$k(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final O$e a(Integer integer) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        Object object = function1.invoke((Object) integer);
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        if (!flag) {
            int value = l.Kp;
            O$e item2 = new O$e(value, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
            return item2;
        }
        return null;
    }

    public Object invoke(Object object) {
        Integer integer = (Integer) object;
        O$e item = this.a(integer);
        return item;
    }
}
