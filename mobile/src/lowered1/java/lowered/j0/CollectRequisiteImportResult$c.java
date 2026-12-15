package lowered.j0;

/** CollectRequisiteImportResult.kt (j0.b$c) */
public final class CollectRequisiteImportResult$c {

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object explanation) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = "explanation";
        api.kotlin.jvm.internal.Intrinsics.g(explanation, o0);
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
        ((api.j0.CollectRequisiteImportResult) self).$init(explanation, o0);
        return;
    }
}
