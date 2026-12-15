package lowered.kotlinx.datetime.format;

/** DateTimeFormatBuilder.kt (kotlinx.datetime.format.AbstractDateTimeFormatBuilder$DefaultImpls) */
public final class AbstractDateTimeFormatBuilder$DefaultImpls {

    /** appendAlternativeParsingImpl(Lkotlinx/datetime/format/AbstractDateTimeFormatBuilder;[Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V */
    public static void appendAlternativeParsingImpl(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "otherFormats";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "mainFormat";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg2)[i2];
                    o4 = ((api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder) arg1).createEmpty();
                    ((api.kotlin.jvm.functions.Function1) o3).invoke(o4);
                    o3 = ((api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder) o4).getActualBuilder();
                    o3 = ((api.kotlinx.datetime.internal.format.AppendableFormatStructure) o3).build();
                    ((api.java.util.Collection) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    arg2 = ((api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder) arg1).createEmpty();
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg2);
                    arg2 = ((api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder) arg2).getActualBuilder();
                    arg2 = ((api.kotlinx.datetime.internal.format.AppendableFormatStructure) arg2).build();
                    arg1 = ((api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder) arg1).getActualBuilder();
                    arg3 = api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure.$allocate();
                    ((api.kotlinx.datetime.internal.format.AlternativesParsingFormatStructure) arg3).$init(arg2, o0);
                    ((api.kotlinx.datetime.internal.format.AppendableFormatStructure) arg1).add(arg3);
                    return;
            }
        }
    }

    /** appendOptionalImpl(Lkotlinx/datetime/format/AbstractDateTimeFormatBuilder;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V */
    public static void appendOptionalImpl(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "onZero";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "format";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = ((api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder) arg1).getActualBuilder();
        arg1 = ((api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder) arg1).createEmpty();
        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
        arg3 = api.e7.Unit.a;
        arg1 = ((api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder) arg1).getActualBuilder();
        arg1 = ((api.kotlinx.datetime.internal.format.AppendableFormatStructure) arg1).build();
        arg3 = api.kotlinx.datetime.internal.format.OptionalFormatStructure.$allocate();
        ((api.kotlinx.datetime.internal.format.OptionalFormatStructure) arg3).$init(arg2, arg1);
        ((api.kotlinx.datetime.internal.format.AppendableFormatStructure) o0).add(arg3);
        return;
    }

    /** build(Lkotlinx/datetime/format/AbstractDateTimeFormatBuilder;)Lkotlinx/datetime/internal/format/CachedFormatStructure; */
    public static Object build(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.kotlinx.datetime.internal.format.CachedFormatStructure.$allocate();
        arg1 = ((api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder) arg1).getActualBuilder();
        arg1 = ((api.kotlinx.datetime.internal.format.AppendableFormatStructure) arg1).build();
        arg1 = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) arg1).getFormats();
        ((api.kotlinx.datetime.internal.format.CachedFormatStructure) o0).$init(arg1);
        return o0;
    }

    /** chars(Lkotlinx/datetime/format/AbstractDateTimeFormatBuilder;Ljava/lang/String;)V */
    public static void chars(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        arg1 = ((api.kotlinx.datetime.format.AbstractDateTimeFormatBuilder) arg1).getActualBuilder();
        o0 = api.kotlinx.datetime.internal.format.ConstantFormatStructure.$allocate();
        ((api.kotlinx.datetime.internal.format.ConstantFormatStructure) o0).$init(arg2);
        ((api.kotlinx.datetime.internal.format.AppendableFormatStructure) arg1).add(o0);
        return;
    }
}
