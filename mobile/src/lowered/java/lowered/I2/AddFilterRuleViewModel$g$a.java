package lowered.I2;

/** AddFilterRuleViewModel.kt (I2.f$g$a) */
public final class AddFilterRuleViewModel$g$a {
    /** LT2/c; */
    public Object e;
    /** LI2/f; */
    public Object i;
    /** LT2/i; */
    public Object j;
    public boolean k;

    /** <init>(LT2/c;LI2/f;LT2/i;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int iA1 = 0;
        ((api.I2.AddFilterRuleViewModel$g$a) self).e = arg1;
        ((api.I2.AddFilterRuleViewModel$g$a) self).i = arg2;
        ((api.I2.AddFilterRuleViewModel$g$a) self).j = arg3;
        ((api.I2.AddFilterRuleViewModel$g$a) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI2/f$a;)LI2/f$a; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = "config";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o1);
                    o1 = ((api.I2.AddFilterRuleViewModel$a) arg1).getAllowedModifiers();
                    o2 = ((api.I2.AddFilterRuleViewModel$g$a) self).j;
                    i3 = ((api.I2.AddFilterRuleViewModel$g$a) self).k;
                    o4 = api.java.util.ArrayList.$allocate();
                    i5 = 10;
                    i6 = api.f7.q.x(o1, i5);
                    ((api.java.util.ArrayList) o4).$init(i6);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o1).hasNext();
                    if (i6 == 0) { block = 5; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o1).next();
                    o6 = bridge.Runtime.cast(o6, api.T2.RuleModifier.class);
                    o7 = ((api.java.lang.Object) o6).$getClass();
                    o8 = ((api.java.lang.Object) o2).$getClass();
                    i7 = api.kotlin.jvm.internal.Intrinsics.b(o7, o8);
                    if (i7 == 0) { block = 4; continue; }
                case 3:
                    ((api.T2.RuleModifier) o6).b(i3);
                case 4:
                    ((api.java.util.Collection) o4).add(o6);
                    block = 1; continue;
                case 5:
                    o4 = api.f7.q.d1(o4);
                    o1 = ((api.I2.AddFilterRuleViewModel$a) arg1).getSelectedTemplate();
                    if (o1 != null) { block = 8; continue; }
                case 6:
                    o1 = ((api.I2.AddFilterRuleViewModel$g$a) self).e;
                    o1 = ((api.T2.FilterRuleAction) o1).getTemplates();
                    o1 = api.f7.q.n0(o1);
                    o1 = bridge.Runtime.cast(o1, api.T2.RuleTemplate.class);
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    return arg1;
                case 8:
                    o2 = ((api.I2.AddFilterRuleViewModel$g$a) self).e;
                    o2 = ((api.T2.FilterRuleAction) o2).U();
                    o2 = api.f7.V.l(o4, o2);
                    o1 = ((api.T2.RuleTemplate) o1).b(o2);
                    o2 = ((api.I2.AddFilterRuleViewModel$g$a) self).i;
                    o7 = api.I2.AddFilterRuleViewModel.n(o2, o1);
                    o2 = ((api.I2.AddFilterRuleViewModel$g$a) self).i;
                    api.I2.AddFilterRuleViewModel.u(o2, o1);
                    o1 = ((api.I2.AddFilterRuleViewModel$a) arg1).getModifiers();
                    o2 = ((api.I2.AddFilterRuleViewModel$g$a) self).j;
                    i3 = ((api.I2.AddFilterRuleViewModel$g$a) self).k;
                    o6 = api.java.util.ArrayList.$allocate();
                    i5 = api.f7.q.x(o1, i5);
                    ((api.java.util.ArrayList) o6).$init(i5);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i5 = ((api.java.util.Iterator) o1).hasNext();
                    if (i5 == 0) { block = 13; continue; }
                case 10:
                    o5 = ((api.java.util.Iterator) o1).next();
                    o5 = bridge.Runtime.cast(o5, api.I2.AddFilterRuleViewModel$c.class);
                    o8 = ((api.I2.AddFilterRuleViewModel$c) o5).d();
                    o8 = ((api.java.lang.Object) o8).$getClass();
                    o9 = ((api.java.lang.Object) o2).$getClass();
                    i8 = api.kotlin.jvm.internal.Intrinsics.b(o8, o9);
                    if (i8 == 0) { block = 12; continue; }
                case 11:
                    i8 = 1;
                    i9 = 0;
                    o9 = null;
                    o5 = api.I2.AddFilterRuleViewModel$c.b(o5, o9, i3, i8, o9);
                case 12:
                    ((api.java.util.Collection) o6).add(o5);
                    block = 9; continue;
                case 13:
                    i8 = 23;
                    i9 = 0;
                    o9 = null;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = arg1;
                    o0 = api.I2.AddFilterRuleViewModel$a.b(o0, o1, o2, o3, o4, o5, o6, o7, i8, o9);
                    return o0;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.AddFilterRuleViewModel$a.class);
        arg1 = ((api.I2.AddFilterRuleViewModel$g$a) self).a(arg1);
        return arg1;
    }
}
