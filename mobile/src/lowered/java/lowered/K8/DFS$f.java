package lowered.K8;

/** DFS.java (K8.b$f) */
public final class DFS$f {
    /** Ljava/util/Set; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.HashSet.$allocate();
        ((api.java.util.HashSet) o0).$init();
        ((api.K8.DFS$f) self).$init(o0);
        return;
    }

    /** <init>(Ljava/util/Set;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.K8.DFS$f.b(i0);
                case 2:
                    ((api.java.lang.Object) self).$init();
                    ((api.K8.DFS$f) self).a = arg1;
                    return;
            }
        }
    }

    /** b(I)V */
    public static void b(int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        oA0 = "kotlin/reflect/jvm/internal/impl/utils/DFS$VisitedWithSet";
        o0 = "<init>";
        o1 = "visited";
        oA0 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) oA0, (api.java.lang.Object) o0};
        o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
        oA0 = api.java.lang.String.format(o0, oA0);
        o0 = api.java.lang.IllegalArgumentException.$allocate();
        ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
        throw (Throwable) o0;
    }

    /** a(Ljava/lang/Object;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.K8.DFS$f) self).a;
        iA1 = ((api.java.util.Set) o0).add(arg1);
        return iA1;
    }
}
