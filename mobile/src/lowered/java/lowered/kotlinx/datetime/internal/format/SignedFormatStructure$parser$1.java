package lowered.kotlinx.datetime.internal.format;

/** kotlinx.datetime.internal.format.SignedFormatStructure$parser$1 */
public final class SignedFormatStructure$parser$1 {
    /** Lkotlinx/datetime/internal/format/SignedFormatStructure; */
    public Object this$0;

    /** <init>(Lkotlinx/datetime/internal/format/SignedFormatStructure;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.kotlinx.datetime.internal.format.SignedFormatStructure$parser$1) self).this$0 = arg1;
        iA1 = 2;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Boolean.class);
        iA2 = ((api.java.lang.Boolean) arg2).booleanValue();
        ((api.kotlinx.datetime.internal.format.SignedFormatStructure$parser$1) self).invoke(arg1, iA2);
        arg1 = api.e7.E.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;Z)V */
    public static void invoke$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.internal.format.SignedFormatStructure$parser$1) self).this$0;
                    o0 = api.kotlinx.datetime.internal.format.SignedFormatStructure.access$getFieldSigns$p(o0);
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.FieldSign.class);
                    o2 = ((api.kotlinx.datetime.internal.format.FieldSign) o1).isNegative();
                    o2 = ((api.kotlinx.datetime.internal.format.Accessor) o2).getter(arg1);
                    o3 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.p.b(o2, o3);
                    o1 = ((api.kotlinx.datetime.internal.format.FieldSign) o1).isNegative();
                    if (arg2 == i2) { block = 4; continue; }
                case 3:
                    i2 = 1;
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    o2 = api.java.lang.Boolean.valueOf(i2);
                    ((api.kotlinx.datetime.internal.format.parser.AssignableField) o1).trySetWithoutReassigning(arg1, o2);
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }
}
