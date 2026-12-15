package lowered.N3;

/** StrategicDividerDecoration.kt (N3.b$a) */
public final class StrategicDividerDecoration$a {
    /** Ljava/util/List; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object i;
    /** Lkotlin/jvm/functions/Function2; */
    public Object j;
    /** Ljava/util/List; */
    public Object k;
    /** Ljava/util/List; */
    public Object l;

    /** <init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Ljava/util/List;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.N3.StrategicDividerDecoration$a) self).e = arg1;
        ((api.N3.StrategicDividerDecoration$a) self).i = arg2;
        ((api.N3.StrategicDividerDecoration$a) self).j = arg3;
        ((api.N3.StrategicDividerDecoration$a) self).k = arg4;
        ((api.N3.StrategicDividerDecoration$a) self).l = arg5;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LL3/p;I)Ljava/lang/Boolean; */
    public static Object a(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$hideIf";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = ((api.N3.StrategicDividerDecoration$a) self).e;
                    i2 = 1;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.List) o1).contains(o0);
                    if (i1 != i2) { block = 3; continue; }
                case 2:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 3:
                    o1 = ((api.N3.StrategicDividerDecoration$a) self).i;
                    i3 = arg2 + 1;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    o1 = ((api.kotlin.jvm.functions.Function1) o1).invoke(o3);
                    o1 = bridge.Runtime.cast(o1, api.L3.RecyclerEntities$p.class);
                    if (o1 == null) { block = 13; continue; }
                case 4:
                    o3 = ((api.N3.StrategicDividerDecoration$a) self).k;
                    o4 = ((api.N3.StrategicDividerDecoration$a) self).l;
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    if (o3 == null) { block = 7; continue; }
                case 5:
                    i3 = ((api.java.util.List) o3).contains(o1);
                    if (i3 != i2) { block = 7; continue; }
                case 6:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 7:
                    if (o4 == null) { block = 10; continue; }
                case 8:
                    o3 = api.m6.Tuples$n.$allocate();
                    ((api.m6.Tuples$n) o3).$init(o0, o1);
                    i3 = ((api.java.util.List) o4).contains(o3);
                    if (i3 != i2) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    if (o4 == null) { block = 13; continue; }
                case 11:
                    o3 = api.m6.Tuples$n.$allocate();
                    ((api.m6.Tuples$n) o3).$init(o1, o0);
                    i0 = ((api.java.util.List) o4).contains(o3);
                    if (i0 != i2) { block = 13; continue; }
                case 12:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 13:
                    o0 = ((api.N3.StrategicDividerDecoration$a) self).j;
                    if (o0 == null) { block = 16; continue; }
                case 14:
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    arg1 = ((api.kotlin.jvm.functions.Function2) o0).invoke(arg1, oA2);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (iA1 != i2) { block = 16; continue; }
                case 15:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 16:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.L3.RecyclerEntities$p.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Number.class);
        iA2 = ((api.java.lang.Number) arg2).intValue();
        arg1 = ((api.N3.StrategicDividerDecoration$a) self).a(arg1, iA2);
        return arg1;
    }
}
