package lowered.kotlinx.datetime.internal.format;

/** Builder.kt (kotlinx.datetime.internal.format.AppendableFormatStructure) */
public final class AppendableFormatStructure {
    /** Ljava/util/List; */
    public Object list;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.kotlinx.datetime.internal.format.AppendableFormatStructure) self).list = o0;
        return;
    }

    /** add(Lkotlinx/datetime/internal/format/FormatStructure;)V */
    public static void add(Object self, Object format) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "format";
                    api.kotlin.jvm.internal.Intrinsics.g(format, o0);
                    i0 = (format instanceof api.kotlinx.datetime.internal.format.NonConcatenatedFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.kotlinx.datetime.internal.format.AppendableFormatStructure) self).list;
                    ((api.java.util.List) o0).add(format);
                    block = 6; continue;
                case 2:
                    i0 = (format instanceof api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    format = bridge.Runtime.cast(format, api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure.class);
                    format = ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) format).getFormats();
                    format = ((api.java.lang.Iterable) format).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) format).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) format).next();
                    o0 = bridge.Runtime.cast(o0, api.kotlinx.datetime.internal.format.NonConcatenatedFormatStructure.class);
                    o1 = ((api.kotlinx.datetime.internal.format.AppendableFormatStructure) self).list;
                    ((api.java.util.List) o1).add(o0);
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** build()Lkotlinx/datetime/internal/format/ConcatenatedFormatStructure; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure.$allocate();
        o1 = ((api.kotlinx.datetime.internal.format.AppendableFormatStructure) self).list;
        ((api.kotlinx.datetime.internal.format.ConcatenatedFormatStructure) o0).$init(o1);
        return o0;
    }
}
