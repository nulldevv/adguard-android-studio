package lowered.f0;

/** CollectRequisiteExportResult.kt (f0.a$b) */
public final class CollectRequisiteExportResult$b {

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object explanation) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "explanation";
        api.kotlin.jvm.internal.Intrinsics.f(explanation, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Unknown error occurred, details: \'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(explanation);
        explanation = "\'";
        ((api.java.lang.StringBuilder) o0).append(explanation);
        explanation = ((api.java.lang.StringBuilder) o0).$toString();
        i0 = 0;
        o0 = null;
        ((api.f0.CollectRequisiteExportResult) self).$init(explanation, o0);
        return;
    }
}
