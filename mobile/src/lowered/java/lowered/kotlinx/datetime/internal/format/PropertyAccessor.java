package lowered.kotlinx.datetime.internal.format;

/** kotlinx.datetime.internal.format.PropertyAccessor */
public final class PropertyAccessor {
    /** LA7/i; */
    public Object property;

    /** <init>(LA7/i;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "property";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.kotlinx.datetime.internal.format.PropertyAccessor) self).property = arg1;
        return;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.PropertyAccessor) self).property;
        o0 = ((api.A7.c) o0).getName();
        return o0;
    }

    /** getter(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.kotlinx.datetime.internal.format.PropertyAccessor) self).property;
        arg1 = ((api.A7.m) o0).get(arg1);
        return arg1;
    }

    /** getterNotNull(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getterNotNull(Object self, Object arg1) throws Throwable {
        arg1 = api.kotlinx.datetime.internal.format.Accessor$DefaultImpls.getterNotNull(self, arg1);
        return arg1;
    }

    /** trySetWithoutReassigning(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object trySetWithoutReassigning(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.internal.format.PropertyAccessor) self).property;
                    o0 = ((api.A7.m) o0).get(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.internal.format.PropertyAccessor) self).property;
                    ((api.A7.i) o0).set(arg1, arg2);
                case 2:
                    o0 = o1;
                    block = 5; continue;
                case 3:
                    iA1 = api.kotlin.jvm.internal.p.b(o0, arg2);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 2; continue;
                case 5:
                    return o0;
            }
        }
    }
}
