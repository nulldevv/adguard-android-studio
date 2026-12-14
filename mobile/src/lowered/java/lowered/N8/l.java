package lowered.N8;

/** N8.l */
public final class l {

    /** a(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)LN8/i; */
    public static Object a(Object arg1, int arg2, Object arg3) throws Throwable {
        arg1 = api.N8.l.f(arg1, arg2, arg3);
        return arg1;
    }

    /** b(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)LN8/i; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = api.N8.l.g(arg1, arg2);
        return arg1;
    }

    /** c(Ljava/util/regex/MatchResult;)Lz7/h; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = api.N8.l.h(arg1);
        return arg1;
    }

    /** d(Ljava/util/regex/MatchResult;I)Lz7/h; */
    public static Object d(Object arg1, int arg2) throws Throwable {
        arg1 = api.N8.l.i(arg1, arg2);
        return arg1;
    }

    /** e(Ljava/lang/Iterable;)I */
    public static int e(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = api.N8.l.j(arg1);
        return iA0;
    }

    /** f(Ljava/util/regex/Matcher;ILjava/lang/CharSequence;)LN8/i; */
    public static Object f(Object arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.util.regex.Matcher) arg1).find(arg2);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    oA1 = api.N8.j.$allocate();
                    ((api.N8.j) oA1).$init(arg1, arg3);
                    arg1 = oA1;
                case 3:
                    return arg1;
            }
        }
    }

    /** g(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)LN8/i; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.regex.Matcher) arg1).matches();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    o0 = api.N8.j.$allocate();
                    ((api.N8.j) o0).$init(arg1, arg2);
                    arg1 = o0;
                case 3:
                    return arg1;
            }
        }
    }

    /** h(Ljava/util/regex/MatchResult;)Lz7/h; */
    public static Object h(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        i0 = ((api.java.util.regex.MatchResult) arg1).start();
        iA0 = ((api.java.util.regex.MatchResult) arg1).end();
        arg1 = api.z7.l.q(i0, iA0);
        return arg1;
    }

    /** i(Ljava/util/regex/MatchResult;I)Lz7/h; */
    public static Object i(Object arg1, int arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        i0 = ((api.java.util.regex.MatchResult) arg1).start(arg2);
        iA0 = ((api.java.util.regex.MatchResult) arg1).end(arg2);
        arg1 = api.z7.l.q(i0, iA0);
        return arg1;
    }

    /** j(Ljava/lang/Iterable;)I */
    public static int j(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.N8.f.class);
                    i1 = ((api.N8.f) o1).getValue();
                    i0 = i0 | i1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }
}
