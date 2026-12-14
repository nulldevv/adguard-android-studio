package o2;

/** LowLevelSettingActions.kt */
public final class O$n extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public O$n(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final o2.O$e a(java.util.List list) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        if (list != null) {
            Object object = function1.invoke((Object) list);
            return (o2.O$e) object;
        }
        java.util.List list2 = f7.q.m();
        Object object2 = function1.invoke((Object) list2);
        return (o2.O$e) object2;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        o2.O$e item = this.a(list);
        return item;
    }
}
