package w7;

/** constantValues.kt */
public class b extends w7.g {
    public final kotlin.jvm.functions.Function1 b;

    public b(java.util.List value, kotlin.jvm.functions.Function1 computeType) {
        super((Object) value);
        kotlin.jvm.internal.p.f((Object) value, "value");
        kotlin.jvm.internal.p.f((Object) computeType, "computeType");
        this.b = computeType;
    }

    public I7.G a(R6.H module) {
        kotlin.jvm.internal.p.f((Object) module, "module");
        kotlin.jvm.functions.Function1 function1 = this.b;
        Object object = function1.invoke((Object) module);
        I7.G item = (I7.G) object;
        boolean flag = O6.h.c0(item);
        if (flag) {
            return item;
        }
        boolean flag2 = O6.h.q0(item);
        if (flag2) {
            return item;
        }
        O6.h.D0(item);
        return item;
    }
}
