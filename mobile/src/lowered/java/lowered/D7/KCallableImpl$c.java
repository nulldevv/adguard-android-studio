package lowered.D7;

/** KCallableImpl.kt (D7.j$c) */
public final class KCallableImpl$c {
    /** LD7/j; */
    public Object e;

    /** <init>(LD7/j;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.D7.KCallableImpl$c) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Ljava/util/ArrayList; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.KCallableImpl$c) self).e;
                    o0 = ((api.D7.KCallableImpl) o0).F();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.D7.KCallableImpl$c) self).e;
                    i2 = ((api.D7.KCallableImpl) o2).isBound();
                    i3 = 1;
                    i4 = 0;
                    o4 = null;
                    if (i2 != 0) { block = 6; continue; }
                case 1:
                    o2 = api.D7.N.k(o0);
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o5 = api.D7.KParameterImpl.$allocate();
                    o6 = ((api.D7.KCallableImpl$c) self).e;
                    o7 = api.A7.KParameter$a.INSTANCE;
                    o8 = api.D7.KCallableImpl$c$a.$allocate();
                    ((api.D7.KCallableImpl$c$a) o8).$init(o2);
                    ((api.D7.KParameterImpl) o5).$init(o6, i4, o7, o8);
                    ((api.java.util.ArrayList) o1).add(o5);
                    i2 = i3;
                    block = 4; continue;
                case 3:
                    i2 = i4;
                case 4:
                    o5 = ((api.J7.CallableDescriptor) o0).e0();
                    if (o5 == null) { block = 7; continue; }
                case 5:
                    o6 = api.D7.KParameterImpl.$allocate();
                    o7 = ((api.D7.KCallableImpl$c) self).e;
                    i8 = i2 + 1;
                    o9 = api.A7.KParameter$a.EXTENSION_RECEIVER;
                    o10 = api.D7.KCallableImpl$c$b.$allocate();
                    ((api.D7.KCallableImpl$c$b) o10).$init(o5);
                    ((api.D7.KParameterImpl) o6).$init(o7, i2, o9, o10);
                    ((api.java.util.ArrayList) o1).add(o6);
                    i2 = i8;
                    block = 7; continue;
                case 6:
                    i2 = i4;
                case 7:
                    o5 = ((api.J7.CallableDescriptor) o0).i();
                    i5 = ((api.java.util.List) o5).size();
                case 8:
                    if (i4 >= i5) { block = 10; continue; }
                case 9:
                    o6 = api.D7.KParameterImpl.$allocate();
                    o7 = ((api.D7.KCallableImpl$c) self).e;
                    i8 = i2 + 1;
                    o9 = api.A7.KParameter$a.VALUE;
                    o10 = api.D7.KCallableImpl$c$c.$allocate();
                    ((api.D7.KCallableImpl$c$c) o10).$init(o0, i4);
                    ((api.D7.KParameterImpl) o6).$init(o7, i2, o9, o10);
                    ((api.java.util.ArrayList) o1).add(o6);
                    i4 = i4 + 1;
                    i2 = i8;
                    block = 8; continue;
                case 10:
                    o2 = ((api.D7.KCallableImpl$c) self).e;
                    i2 = ((api.D7.KCallableImpl) o2).isAnnotationConstructor();
                    if (i2 == 0) { block = 14; continue; }
                case 11:
                    i0 = (o0 instanceof api.U7.JavaCallableMemberDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    i0 = ((api.java.util.List) o1).size();
                    if (i0 <= i3) { block = 14; continue; }
                case 13:
                    o0 = api.D7.Comparisons$c$d.$allocate();
                    ((api.D7.Comparisons$c$d) o0).$init();
                    api.f7.q.B(o1, o0);
                case 14:
                    ((api.java.util.ArrayList) o1).trimToSize();
                    return o1;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KCallableImpl$c) self).a();
        return o0;
    }
}
