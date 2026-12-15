package lowered.androidx.work;

/** OverwritingInputMerger.kt (androidx.work.OverwritingInputMerger) */
public final class OverwritingInputMerger {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.work.InputMerger) self).$init();
        return;
    }

    /** merge(Ljava/util/List;)Landroidx/work/Data; */
    public static Object merge(Object self, Object inputs) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "inputs";
                    api.kotlin.jvm.internal.Intrinsics.g(inputs, o0);
                    o0 = api.androidx.work.Data$Builder.$allocate();
                    ((api.androidx.work.Data$Builder) o0).$init();
                    o1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o1).$init();
                    inputs = ((api.java.util.List) inputs).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) inputs).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) inputs).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.work.Data.class);
                    o2 = ((api.androidx.work.Data) o2).getKeyValueMap();
                    o3 = "input.keyValueMap";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    ((api.java.util.Map) o1).putAll(o2);
                    block = 1; continue;
                case 3:
                    ((api.androidx.work.Data$Builder) o0).putAll(o1);
                    inputs = ((api.androidx.work.Data$Builder) o0).build();
                    o0 = "output.build()";
                    api.kotlin.jvm.internal.Intrinsics.f(inputs, o0);
                    return inputs;
            }
        }
    }
}
