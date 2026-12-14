package p2;

/** BusImpl.kt */
public final class f$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final int e;
    public final kotlin.jvm.functions.Function1 i;

    public f$b(int value, kotlin.jvm.functions.Function1 function1) {
        super(2);
        this.e = value;
        this.i = function1;
    }

    public final void a(Object type, Object value) {
        kotlin.jvm.internal.p.f(type, "type");
        kotlin.jvm.internal.p.f(value, "value");
        int value2 = t4.w.a(type);
        int value3 = this.e;
        if (value2 == value3) {
            if (value != null) {
                kotlin.jvm.functions.Function1 function1 = this.i;
                function1.invoke(value);
                return;
            }
            return;
        }
    }

    public Object invoke(Object object, Object object2) {
        this.a(object, object2);
        m6.E item = m6.E.a;
        return item;
    }
}
