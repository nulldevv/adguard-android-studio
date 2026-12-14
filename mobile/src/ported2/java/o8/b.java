package o8;

/** constantValues.kt */
public class b extends o8.g {
    public final kotlin.jvm.functions.Function1 b;

    public b(java.util.List value, kotlin.jvm.functions.Function1 computeType) {
        super((Object) value);
        kotlin.jvm.internal.p.g((Object) value, "value");
        kotlin.jvm.internal.p.g((Object) computeType, "computeType");
        this.b = computeType;
    }

    public A8.G a(J7.H module) {
        kotlin.jvm.internal.p.g((Object) module, "module");
        kotlin.jvm.functions.Function1 function1 = this.b;
        Object object = function1.invoke((Object) module);
        A8.G item = (A8.G) object;
        boolean flag = G7.h.c0(item);
        if (flag) {
            return item;
        }
        boolean flag2 = G7.h.q0(item);
        if (flag2) {
            return item;
        }
        G7.h.D0(item);
        return item;
    }
}
