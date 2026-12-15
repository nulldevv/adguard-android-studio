package lowered.k8;

/** EmphasisDelimiterProcessor.java (k8.b) */
public final class EmphasisDelimiterProcessor {
    public char a;

    /** <init>(C)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.k8.EmphasisDelimiterProcessor) self).a = arg1;
        return;
    }

    /** a(Lm8/w;Lm8/w;I)V */
    public static void a(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.k8.EmphasisDelimiterProcessor) self).e();
                    o0 = api.java.lang.String.valueOf(i0);
                    i1 = 1;
                    if (arg3 != i1) { block = 2; continue; }
                case 1:
                    oA3 = api.m8.Emphasis.$allocate();
                    ((api.m8.Emphasis) oA3).$init(o0);
                    block = 3; continue;
                case 2:
                    oA3 = api.m8.StrongEmphasis.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.m8.StrongEmphasis) oA3).$init(o0);
                case 3:
                    o0 = ((api.m8.Node) arg1).e();
                case 4:
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    if (o0 == arg2) { block = 7; continue; }
                case 6:
                    o1 = ((api.m8.Node) o0).e();
                    ((api.m8.Node) oA3).b(o0);
                    o0 = o1;
                    block = 4; continue;
                case 7:
                    ((api.m8.Node) arg1).h(oA3);
                    return;
            }
        }
    }

    /** b()C */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.k8.EmphasisDelimiterProcessor) self).a;
        return i0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** d(Lp8/b;Lp8/b;)I */
    public static int d(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.p8.DelimiterRun) arg1).c();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.p8.DelimiterRun) arg2).b();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    i0 = ((api.p8.DelimiterRun) arg2).a();
                    i0 = i0 % 3;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.p8.DelimiterRun) arg1).a();
                    i1 = ((api.p8.DelimiterRun) arg2).a();
                    i0 = i0 + i1;
                    i0 = i0 % 3;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 5:
                    iA1 = ((api.p8.DelimiterRun) arg1).length();
                    i0 = 2;
                    if (iA1 < i0) { block = 8; continue; }
                case 6:
                    iA1 = ((api.p8.DelimiterRun) arg2).length();
                    if (iA1 < i0) { block = 8; continue; }
                case 7:
                    return i0;
                case 8:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** e()C */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.k8.EmphasisDelimiterProcessor) self).a;
        return i0;
    }
}
