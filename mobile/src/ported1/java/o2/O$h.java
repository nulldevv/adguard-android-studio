package o2;
import o2.O$e;
import e.l;

/** LowLevelSettingActions.kt */
public final class O$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public O$h(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final O$e a(String text) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        if (text != null) {
            Object object = function1.invoke((Object) text);
            Boolean item = (Boolean) object;
            boolean flag = item.booleanValue();
            if (!flag) {
                int value = l.Ho;
                O$e item2 = new O$e(value, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
                return item2;
            }
            return null;
        }
        Object object2 = function1.invoke((Object) "");
        Boolean item3 = (Boolean) object2;
        boolean flag2 = item3.booleanValue();
        if (!flag2) {
            int value2 = l.Ho;
            O$e item4 = new O$e(value2, (java.util.List) null, 2, (kotlin.jvm.internal.h) null);
            return item4;
        }
        return null;
    }

    public Object invoke(Object object) {
        String text = (String) object;
        O$e item = this.a(text);
        return item;
    }
}
