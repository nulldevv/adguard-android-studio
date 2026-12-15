package lowered.N8;

/** Regex.kt (N8.k) */
public final class Regex$k {
    /** LN8/k$a; */
    public static Object i;
    /** Ljava/util/regex/Pattern; */
    public Object nativePattern;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.N8.Regex$a$k$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.N8.Regex$a$k$a) o0).$init(o1);
        api.N8.Regex$k.i = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object pattern) throws Throwable {
        Object o0 = null;
        o0 = "pattern";
        api.kotlin.jvm.internal.Intrinsics.g(pattern, o0);
        pattern = api.java.util.regex.Pattern.compile(pattern);
        o0 = "compile(...)";
        api.kotlin.jvm.internal.Intrinsics.f(pattern, o0);
        ((api.N8.Regex$k) self).$init$2(pattern);
        return;
    }

    /** <init>(Ljava/lang/String;LN8/m;)V */
    public static void initialize$2(Object self, Object pattern, Object option) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "pattern";
        api.kotlin.jvm.internal.Intrinsics.g(pattern, o0);
        o0 = "option";
        api.kotlin.jvm.internal.Intrinsics.g(option, o0);
        o0 = api.N8.Regex$k.i;
        iA2 = ((api.N8.Regex$m) option).getValue();
        iA2 = api.N8.Regex$a$k$a.a(o0, iA2);
        pattern = api.java.util.regex.Pattern.compile(pattern, iA2);
        option = "compile(...)";
        api.kotlin.jvm.internal.Intrinsics.f(pattern, option);
        ((api.N8.Regex$k) self).$init$2(pattern);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/util/Set;)V */
    public static void initialize$3(Object self, Object pattern, Object options) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        o0 = "pattern";
        api.kotlin.jvm.internal.Intrinsics.g(pattern, o0);
        o0 = "options";
        api.kotlin.jvm.internal.Intrinsics.g(options, o0);
        o0 = api.N8.Regex$k.i;
        iA2 = api.N8.Regex$l.e(options);
        iA2 = api.N8.Regex$a$k$a.a(o0, iA2);
        pattern = api.java.util.regex.Pattern.compile(pattern, iA2);
        options = "compile(...)";
        api.kotlin.jvm.internal.Intrinsics.f(pattern, options);
        ((api.N8.Regex$k) self).$init$2(pattern);
        return;
    }

    /** <init>(Ljava/util/regex/Pattern;)V */
    public static void initialize$4(Object self, Object nativePattern) throws Throwable {
        Object o0 = null;
        o0 = "nativePattern";
        api.kotlin.jvm.internal.Intrinsics.g(nativePattern, o0);
        ((api.java.lang.Object) self).$init();
        ((api.N8.Regex$k) self).nativePattern = nativePattern;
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
                    arg1 = ((api.N8.Regex$k) arg1).b(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/CharSequence;)Z */
    public static int a(Object self, Object input) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "input";
        api.kotlin.jvm.internal.Intrinsics.g(input, o0);
        o0 = ((api.N8.Regex$k) self).nativePattern;
        input = ((api.java.util.regex.Pattern) o0).matcher(input);
        iA1 = ((api.java.util.regex.Matcher) input).find();
        return iA1;
    }

    /** b(Ljava/lang/CharSequence;I)LN8/i; */
    public static Object b(Object self, Object input, int startIndex) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "input";
        api.kotlin.jvm.internal.Intrinsics.g(input, o0);
        o0 = ((api.N8.Regex$k) self).nativePattern;
        o0 = ((api.java.util.regex.Pattern) o0).matcher(input);
        o1 = "matcher(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        input = api.N8.Regex$l.a(o0, startIndex, input);
        return input;
    }

    /** d(Ljava/lang/CharSequence;)LN8/i; */
    public static Object d(Object self, Object input) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "input";
        api.kotlin.jvm.internal.Intrinsics.g(input, o0);
        o0 = ((api.N8.Regex$k) self).nativePattern;
        o0 = ((api.java.util.regex.Pattern) o0).matcher(input);
        o1 = "matcher(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        input = api.N8.Regex$l.b(o0, input);
        return input;
    }

    /** e(Ljava/lang/CharSequence;)Z */
    public static int e(Object self, Object input) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "input";
        api.kotlin.jvm.internal.Intrinsics.g(input, o0);
        o0 = ((api.N8.Regex$k) self).nativePattern;
        input = ((api.java.util.regex.Pattern) o0).matcher(input);
        iA1 = ((api.java.util.regex.Matcher) input).matches();
        return iA1;
    }

    /** f(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object self, Object input, Object replacement) throws Throwable {
        Object o0 = null;
        o0 = "input";
        api.kotlin.jvm.internal.Intrinsics.g(input, o0);
        o0 = "replacement";
        api.kotlin.jvm.internal.Intrinsics.g(replacement, o0);
        o0 = ((api.N8.Regex$k) self).nativePattern;
        input = ((api.java.util.regex.Pattern) o0).matcher(input);
        input = ((api.java.util.regex.Matcher) input).replaceAll(replacement);
        replacement = "replaceAll(...)";
        api.kotlin.jvm.internal.Intrinsics.f(input, replacement);
        return input;
    }

    /** g(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object g(Object self, Object input, Object transform) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.g(input, o0);
                    o0 = "transform";
                    api.kotlin.jvm.internal.Intrinsics.g(transform, o0);
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o0 = api.N8.Regex$k.c(self, input, i2, i0, o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    input = ((api.java.lang.Object) input).$toString();
                    return input;
                case 2:
                    i1 = ((api.java.lang.CharSequence) input).length();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init(i1);
                case 3:
                    o4 = ((api.N8.MatchResult$i) o0).d();
                    o4 = ((api.z7.PrimitiveRanges$h) o4).getStart();
                    i4 = ((api.java.lang.Integer) o4).intValue();
                    ((api.java.lang.StringBuilder) o3).append(input, i2, i4);
                    o2 = ((api.kotlin.jvm.functions.Function1) transform).invoke(o0);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.CharSequence.class);
                    ((api.java.lang.StringBuilder) o3).append$3(o2);
                    o2 = ((api.N8.MatchResult$i) o0).d();
                    o2 = ((api.z7.PrimitiveRanges$h) o2).getEndInclusive();
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    i2 = i2 + 1;
                    o0 = ((api.N8.MatchResult$i) o0).next();
                    if (i2 >= i1) { block = 5; continue; }
                case 4:
                    if (o0 != null) { block = 3; continue; }
                case 5:
                    if (i2 >= i1) { block = 7; continue; }
                case 6:
                    ((api.java.lang.StringBuilder) o3).append(input, i2, i1);
                case 7:
                    input = ((api.java.lang.StringBuilder) o3).$toString();
                    transform = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(input, transform);
                    return input;
            }
        }
    }

    /** h(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object input, Object replacement) throws Throwable {
        Object o0 = null;
        o0 = "input";
        api.kotlin.jvm.internal.Intrinsics.g(input, o0);
        o0 = "replacement";
        api.kotlin.jvm.internal.Intrinsics.g(replacement, o0);
        o0 = ((api.N8.Regex$k) self).nativePattern;
        input = ((api.java.util.regex.Pattern) o0).matcher(input);
        input = ((api.java.util.regex.Matcher) input).replaceFirst(replacement);
        replacement = "replaceFirst(...)";
        api.kotlin.jvm.internal.Intrinsics.f(input, replacement);
        return input;
    }

    /** i(Ljava/lang/CharSequence;I)Ljava/util/List; */
    public static Object i(Object self, Object input, int limit) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.Intrinsics.g(input, o0);
                    api.N8.Strings$y.y0(limit);
                    o0 = ((api.N8.Regex$k) self).nativePattern;
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(input);
                    i1 = 1;
                    if (limit == i1) { block = 10; continue; }
                case 1:
                    i2 = ((api.java.util.regex.Matcher) o0).find();
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    if (limit <= 0) { block = 5; continue; }
                case 4:
                    i3 = api.z7.l.f(limit, i3);
                case 5:
                    ((api.java.util.ArrayList) o2).$init(i3);
                    limit = limit - i1;
                    i1 = 0;
                    o1 = null;
                case 6:
                    i3 = ((api.java.util.regex.Matcher) o0).start();
                    o1 = ((api.java.lang.CharSequence) input).subSequence(i1, i3);
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.util.ArrayList) o2).add(o1);
                    i1 = ((api.java.util.regex.Matcher) o0).end();
                    if (limit < 0) { block = 8; continue; }
                case 7:
                    i3 = ((api.java.util.ArrayList) o2).size();
                    if (i3 == limit) { block = 9; continue; }
                case 8:
                    i3 = ((api.java.util.regex.Matcher) o0).find();
                    if (i3 != 0) { block = 6; continue; }
                case 9:
                    limit = ((api.java.lang.CharSequence) input).length();
                    input = ((api.java.lang.CharSequence) input).subSequence(i1, limit);
                    input = ((api.java.lang.Object) input).$toString();
                    ((api.java.util.ArrayList) o2).add(input);
                    return o2;
                case 10:
                    input = ((api.java.lang.Object) input).$toString();
                    input = api.f7.q.e(input);
                    return input;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.N8.Regex$k) self).nativePattern;
        o0 = ((api.java.util.regex.Pattern) o0).$toString();
        o1 = "toString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        return o0;
    }
}
