package lowered.I2;

/** AddFilterRuleViewModel.kt (I2.f$h$a) */
public final class AddFilterRuleViewModel$h$a {
    /** LT2/c; */
    public Object e;
    /** LT2/j; */
    public Object i;
    /** LI2/f; */
    public Object j;

    /** <init>(LT2/c;LT2/j;LI2/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.I2.AddFilterRuleViewModel$h$a) self).e = arg1;
        ((api.I2.AddFilterRuleViewModel$h$a) self).i = arg2;
        ((api.I2.AddFilterRuleViewModel$h$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI2/f$a;)LI2/f$a; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "config";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.I2.AddFilterRuleViewModel$a) arg1).getAllowedModifiers();
                    o1 = ((api.I2.AddFilterRuleViewModel$h$a) self).e;
                    o1 = ((api.T2.FilterRuleAction) o1).U();
                    o0 = api.f7.V.l(o0, o1);
                    o1 = ((api.I2.AddFilterRuleViewModel$h$a) self).i;
                    o0 = ((api.T2.RuleTemplate) o1).b(o0);
                    o1 = ((api.I2.AddFilterRuleViewModel$h$a) self).j;
                    o9 = api.I2.AddFilterRuleViewModel.n(o1, o0);
                    o1 = ((api.I2.AddFilterRuleViewModel$h$a) self).j;
                    api.I2.AddFilterRuleViewModel.u(o1, o0);
                    o0 = ((api.I2.AddFilterRuleViewModel$a) arg1).getTemplates();
                    o1 = ((api.I2.AddFilterRuleViewModel$h$a) self).i;
                    o7 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o7).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I2.AddFilterRuleViewModel$d.class);
                    o3 = ((api.I2.AddFilterRuleViewModel$d) o2).d();
                    o3 = ((api.T2.RuleTemplate) o3).a();
                    o4 = ((api.T2.RuleTemplate) o1).a();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    o2 = api.I2.AddFilterRuleViewModel$d.b(o2, o5, i3, i4, o5);
                    ((api.java.util.Collection) o7).add(o2);
                    block = 1; continue;
                case 3:
                    o5 = ((api.I2.AddFilterRuleViewModel$h$a) self).i;
                    i10 = 43;
                    i11 = 0;
                    o11 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i6 = 0;
                    o6 = null;
                    i8 = 0;
                    o8 = null;
                    o2 = arg1;
                    arg1 = api.I2.AddFilterRuleViewModel$a.b(o2, o3, o4, o5, o6, o7, o8, o9, i10, o11);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.AddFilterRuleViewModel$a.class);
        arg1 = ((api.I2.AddFilterRuleViewModel$h$a) self).a(arg1);
        return arg1;
    }
}
