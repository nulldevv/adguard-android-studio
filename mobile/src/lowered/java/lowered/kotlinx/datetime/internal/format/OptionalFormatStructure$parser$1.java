package lowered.kotlinx.datetime.internal.format;

/** FormatStructure.kt (kotlinx.datetime.internal.format.OptionalFormatStructure$parser$1) */
public final class OptionalFormatStructure$parser$1 {
    /** Lkotlinx/datetime/internal/format/OptionalFormatStructure; */
    public Object this$0;

    /** <init>(Lkotlinx/datetime/internal/format/OptionalFormatStructure;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.kotlinx.datetime.internal.format.OptionalFormatStructure$parser$1) self).this$0 = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.kotlinx.datetime.internal.format.OptionalFormatStructure$parser$1) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.kotlinx.datetime.internal.format.OptionalFormatStructure$parser$1) self).this$0;
                    o0 = api.kotlinx.datetime.internal.format.OptionalFormatStructure.access$getFields$p(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault.class);
                    o2 = api.kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault.access$getAccessor$p(o1);
                    o1 = api.kotlinx.datetime.internal.format.OptionalFormatStructure$PropertyWithDefault.access$getDefaultValue$p(o1);
                    ((api.kotlinx.datetime.internal.format.parser.AssignableField) o2).trySetWithoutReassigning(arg1, o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
