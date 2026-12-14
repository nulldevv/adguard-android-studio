package lowered.N8;

/** N8.k */
public final class k {
    /** LN8/k$a; */
    public static Object i;
    /** Ljava/util/regex/Pattern; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.N8.k$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N8.k$a) o0).$init(o1);
        api.N8.k.i = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "pattern";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = api.java.util.regex.Pattern.compile(arg1);
        o0 = "compile(...)";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.N8.k) self).$init$2(arg1);
        return;
    }

    /** <init>(Ljava/lang/String;LN8/m;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "pattern";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "option";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.N8.k.i;
        iA2 = ((api.N8.m) arg2).getValue();
        iA2 = api.N8.k$a.a(o0, iA2);
        arg1 = api.java.util.regex.Pattern.compile(arg1, iA2);
        arg2 = "compile(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        ((api.N8.k) self).$init$2(arg1);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/Set;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "pattern";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "options";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = api.N8.k.i;
        iA2 = api.N8.l.e(arg2);
        iA2 = api.N8.k$a.a(o0, iA2);
        arg1 = api.java.util.regex.Pattern.compile(arg1, iA2);
        arg2 = "compile(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        ((api.N8.k) self).$init$2(arg1);
        return;
    }

    /** <init>(Ljava/util/regex/Pattern;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "nativePattern";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.N8.k) self).e = arg1;
        return;
    }

    /** c(LN8/k;Ljava/lang/CharSequence;IILjava/lang/Object;)LN8/i; */
    public static Object c(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    arg1 = ((api.N8.k) arg1).b(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/CharSequence;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "input";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.N8.k) self).e;
        arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
        iA1 = ((api.java.util.regex.Matcher) arg1).find();
        return iA1;
    }

    /** b(Ljava/lang/CharSequence;I)LN8/i; */
    public static Object b(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "input";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.N8.k) self).e;
        o0 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
        o1 = "matcher(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        arg1 = api.N8.l.a(o0, arg2, arg1);
        return arg1;
    }

    /** d(Ljava/lang/CharSequence;)LN8/i; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "input";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.N8.k) self).e;
        o0 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
        o1 = "matcher(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        arg1 = api.N8.l.b(o0, arg1);
        return arg1;
    }

    /** e(Ljava/lang/CharSequence;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "input";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = ((api.N8.k) self).e;
        arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
        iA1 = ((api.java.util.regex.Matcher) arg1).matches();
        return iA1;
    }

    /** f(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "input";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "replacement";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.N8.k) self).e;
        arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
        arg1 = ((api.java.util.regex.Matcher) arg1).replaceAll(arg2);
        arg2 = "replaceAll(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        return arg1;
    }

    /** g(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "transform";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o0 = api.N8.k.c(self, arg1, i2, i0, o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    return arg1;
                case 2:
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init(i1);
                case 3:
                    o4 = ((api.N8.i) o0).d();
                    o4 = ((api.z7.h) o4).k();
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    ((api.java.lang.StringBuilder) o3).append(arg1, i2, i4);
                    o2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.CharSequence.class);
                    ((api.java.lang.StringBuilder) o3).append$3(o2);
                    o2 = ((api.N8.i) o0).d();
                    o2 = ((api.z7.h) o2).j();
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    i2 = i2 + 1;
                    o0 = ((api.N8.i) o0).next();
                    if (i2 >= i1) { block = 5; continue; }
                case 4:
                    if (o0 != null) { block = 3; continue; }
                case 5:
                    if (i2 >= i1) { block = 7; continue; }
                case 6:
                    ((api.java.lang.StringBuilder) o3).append(arg1, i2, i1);
                case 7:
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    arg2 = "toString(...)";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** h(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "input";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "replacement";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = ((api.N8.k) self).e;
        arg1 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
        arg1 = ((api.java.util.regex.Matcher) arg1).replaceFirst(arg2);
        arg2 = "replaceFirst(...)";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        return arg1;
    }

    /** i(Ljava/lang/CharSequence;I)Ljava/util/List; */
    public static Object i(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    api.N8.y.y0(arg2);
                    o0 = ((api.N8.k) self).e;
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
                    i1 = 1;
                    if (arg2 == i1) { block = 10; continue; }
                case 1:
                    i2 = ((api.java.util.regex.Matcher) o0).find();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    if (arg2 <= 0) { block = 5; continue; }
                case 4:
                    i3 = api.z7.l.f(arg2, i3);
                case 5:
                    ((api.java.util.ArrayList) o2).$init(i3);
                    arg2 = arg2 - i1;
                    i1 = 0;
                    o1 = null;
                case 6:
                    i3 = ((api.java.util.regex.Matcher) o0).start();
                    o1 = ((api.java.lang.CharSequence) arg1).subSequence(i1, i3);
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.util.ArrayList) o2).add(o1);
                    i1 = ((api.java.util.regex.Matcher) o0).end();
                    if (arg2 < 0) { block = 8; continue; }
                case 7:
                    i3 = ((api.java.util.ArrayList) o2).size();
                    if (i3 == arg2) { block = 9; continue; }
                case 8:
                    i3 = ((api.java.util.regex.Matcher) o0).find();
                    if (i3 != 0) { block = 6; continue; }
                case 9:
                    arg2 = ((api.java.lang.CharSequence) arg1).length();
                    arg1 = ((api.java.lang.CharSequence) arg1).subSequence(i1, arg2);
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.util.ArrayList) o2).add(arg1);
                    return o2;
                case 10:
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    arg1 = api.f7.q.e(arg1);
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.N8.k) self).e;
        o0 = ((api.java.util.regex.Pattern) o0).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.p.f(o0, o1);
        return o0;
    }
}
