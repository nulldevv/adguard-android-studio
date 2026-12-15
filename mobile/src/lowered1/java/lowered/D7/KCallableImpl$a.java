package lowered.D7;

/** KCallableImpl.kt (D7.j$a) */
public final class KCallableImpl$a {
    /** LD7/j; */
    public Object e;

    /** <init>(LD7/j;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.D7.KCallableImpl$a) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.D7.KCallableImpl$a) self).invoke();
        return o0;
    }

    /** invoke()[Ljava/lang/Object; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.D7.KCallableImpl$a) self).e;
                    o0 = ((api.D7.KCallableImpl) o0).getParameters();
                    i1 = ((api.java.util.List) o0).size();
                    o2 = ((api.D7.KCallableImpl$a) self).e;
                    i2 = ((api.A7.KCallable) o2).isSuspend();
                    i1 = i1 + i2;
                    o2 = ((api.D7.KCallableImpl$a) self).e;
                    o2 = api.D7.KCallableImpl.w(o2);
                    o2 = ((api.e7.Lazy$g) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    i2 = ((api.java.lang.Boolean) o2).booleanValue();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 7; continue; }
                case 1:
                    o2 = ((api.D7.KCallableImpl$a) self).e;
                    o4 = ((api.java.lang.Iterable) o0).iterator();
                    i5 = i3;
                case 2:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 14; continue; }
                case 3:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.A7.KParameter.class);
                    o7 = ((api.A7.KParameter) o6).j();
                    o8 = api.A7.KParameter$a.VALUE;
                    if (o7 != o8) { block = 5; continue; }
                case 4:
                    i6 = api.D7.KCallableImpl.v(o2, o6);
                    block = 6; continue;
                case 5:
                    i6 = i3;
                case 6:
                    i5 = i5 + i6;
                    block = 2; continue;
                case 7:
                    i2 = ((api.java.util.Collection) o0).isEmpty();
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    i5 = i3;
                    block = 14; continue;
                case 9:
                    o2 = ((api.java.lang.Iterable) o0).iterator();
                    i5 = i3;
                case 10:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 14; continue; }
                case 11:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.A7.KParameter.class);
                    o4 = ((api.A7.KParameter) o4).j();
                    o6 = api.A7.KParameter$a.VALUE;
                    if (o4 != o6) { block = 10; continue; }
                case 12:
                    i5 = i5 + 1;
                    if (i5 >= 0) { block = 10; continue; }
                case 13:
                    api.f7.q.v();
                    block = 10; continue;
                case 14:
                    i5 = i5 + 31;
                    i5 = i5 / 32;
                    i2 = i1 + i5;
                    i2 = i2 + 1;
                    o2 = new api.java.lang.Object[i2];
                    o4 = ((api.D7.KCallableImpl$a) self).e;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 15:
                    i6 = ((api.java.util.Iterator) o0).hasNext();
                    if (i6 == 0) { block = 21; continue; }
                case 16:
                    o6 = ((api.java.util.Iterator) o0).next();
                    o6 = bridge.Runtime.cast(o6, api.A7.KParameter.class);
                    i7 = ((api.A7.KParameter) o6).t();
                    if (i7 == 0) { block = 19; continue; }
                case 17:
                    o7 = ((api.A7.KParameter) o6).getType();
                    i7 = api.D7.N.isInlineClassType(o7);
                    if (i7 != 0) { block = 19; continue; }
                case 18:
                    i7 = ((api.A7.KParameter) o6).f();
                    o6 = ((api.A7.KParameter) o6).getType();
                    o6 = api.C7.ReflectJvmMapping.getJavaType(o6);
                    o6 = api.D7.N.g(o6);
                    ((Object[]) o2)[i7] = o6;
                    block = 15; continue;
                case 19:
                    i7 = ((api.A7.KParameter) o6).h();
                    if (i7 == 0) { block = 15; continue; }
                case 20:
                    i7 = ((api.A7.KParameter) o6).f();
                    o6 = ((api.A7.KParameter) o6).getType();
                    o6 = api.D7.KCallableImpl.s(o4, o6);
                    ((Object[]) o2)[i7] = o6;
                    block = 15; continue;
                case 21:
                    i0 = i3;
                case 22:
                    if (i0 >= i5) { block = 24; continue; }
                case 23:
                    i4 = i1 + i0;
                    o6 = api.java.lang.Integer.valueOf(i3);
                    ((Object[]) o2)[i4] = o6;
                    i0 = i0 + 1;
                    block = 22; continue;
                case 24:
                    return o2;
            }
        }
    }
}
