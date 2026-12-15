package lowered.j0;

/** CollectRequisiteImportResult.kt (j0.b$e) */
public final class CollectRequisiteImportResult$e {

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "The import version \'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        oA1 = "\' is too old or unknown";
        ((api.java.lang.StringBuilder) o0).append(oA1);
        oA1 = ((api.java.lang.StringBuilder) o0).$toString();
        i0 = 0;
        o0 = null;
        ((api.j0.CollectRequisiteImportResult) self).$init(oA1, o0);
        return;
    }
}
