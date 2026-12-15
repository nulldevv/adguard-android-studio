package lowered.N5;

/** SpannableBuilder.java (N5.t) */
public final class SpannableBuilder {
    /** Ljava/lang/StringBuilder; */
    public Object e;
    /** Ljava/util/Deque; */
    public Object i;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = "";
        ((api.N5.SpannableBuilder) self).$init(o0);
        return;
    }

    /** <init>(Ljava/lang/CharSequence;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayDeque.$allocate();
        i1 = 8;
        ((api.java.util.ArrayDeque) o0).$init(i1);
        ((api.N5.SpannableBuilder) self).i = o0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init(arg1);
        ((api.N5.SpannableBuilder) self).e = o0;
        i0 = 0;
        o0 = null;
        ((api.N5.SpannableBuilder) self).e(i0, arg1);
        return;
    }

    /** g(III)Z */
    public static int g(int arg1, int arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 <= arg2) { block = 4; continue; }
                case 1:
                    if (arg2 < 0) { block = 4; continue; }
                case 2:
                    if (arg3 > arg1) { block = 4; continue; }
                case 3:
                    arg1 = 1;
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA0 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** j(LN5/t;Ljava/lang/Object;II)V */
    public static void j(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.N5.SpannableBuilder) arg1).length();
                    i0 = api.N5.SpannableBuilder.g(i0, arg3, arg4);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    api.N5.SpannableBuilder.k(arg1, arg2, arg3, arg4);
                case 4:
                    return;
            }
        }
    }

    /** k(LN5/t;Ljava/lang/Object;II)V */
    public static void k(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    o0 = ((api.java.lang.Object) arg2).$getClass();
                    i0 = ((api.java.lang.Class) o0).isArray();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Object[].class);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= i0) { block = 6; continue; }
                case 4:
                    o2 = ((Object[]) arg2)[i1];
                    api.N5.SpannableBuilder.k(arg1, o2, arg3, arg4);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    i0 = 33;
                    ((api.N5.SpannableBuilder) arg1).i(arg2, arg3, arg4, i0);
                case 6:
                    return;
            }
        }
    }

    /** a(C)LN5/t; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.N5.SpannableBuilder) self).e;
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        return self;
    }

    /** append(C)Ljava/lang/Appendable; */
    public static Object append(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.N5.SpannableBuilder) self).a(arg1);
        return oA1;
    }

    /** append(Ljava/lang/CharSequence;)Ljava/lang/Appendable; */
    public static Object append$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.N5.SpannableBuilder) self).b(arg1);
        return arg1;
    }

    /** append(Ljava/lang/CharSequence;II)Ljava/lang/Appendable; */
    public static Object append$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = ((api.N5.SpannableBuilder) self).c(arg1, arg2, arg3);
        return arg1;
    }

    /** b(Ljava/lang/CharSequence;)LN5/t; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = ((api.N5.SpannableBuilder) self).length();
        ((api.N5.SpannableBuilder) self).e(i0, arg1);
        o0 = ((api.N5.SpannableBuilder) self).e;
        ((api.java.lang.StringBuilder) o0).append$3(arg1);
        return self;
    }

    /** c(Ljava/lang/CharSequence;II)LN5/t; */
    public static Object c(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        arg1 = ((api.java.lang.CharSequence) arg1).subSequence(arg2, arg3);
        arg2 = ((api.N5.SpannableBuilder) self).length();
        ((api.N5.SpannableBuilder) self).e(arg2, arg1);
        oA2 = ((api.N5.SpannableBuilder) self).e;
        ((api.java.lang.StringBuilder) oA2).append$3(arg1);
        return self;
    }

    /** charAt(I)C */
    public static int charAt(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.N5.SpannableBuilder) self).e;
        arg1 = ((api.java.lang.StringBuilder) o0).charAt(arg1);
        return arg1;
    }

    /** d(Ljava/lang/String;)LN5/t; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.N5.SpannableBuilder) self).e;
        ((api.java.lang.StringBuilder) o0).append(arg1);
        return self;
    }

    /** e(ILjava/lang/CharSequence;)V */
    public static void e(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.android.text.Spanned ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.android.text.Spanned.class);
                    i0 = (arg2 instanceof api.N5.SpannableBuilder$b ? 1 : 0);
                    i1 = ((api.java.lang.CharSequence) arg2).length();
                    o2 = api.java.lang.Object.class;
                    i3 = 0;
                    o3 = null;
                    o1 = ((api.android.text.Spanned) arg2).getSpans(i3, i1, o2);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    block = 4; continue;
                case 3:
                    i2 = i3;
                case 4:
                    if (i2 <= 0) { block = 11; continue; }
                case 5:
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    i2 = i2 + -1;
                case 7:
                    if (i2 < 0) { block = 11; continue; }
                case 8:
                    o0 = ((Object[]) o1)[i2];
                    i3 = ((api.android.text.Spanned) arg2).getSpanStart(o0);
                    i3 = i3 + arg1;
                    i4 = ((api.android.text.Spanned) arg2).getSpanEnd(o0);
                    i4 = i4 + arg1;
                    i5 = ((api.android.text.Spanned) arg2).getSpanFlags(o0);
                    ((api.N5.SpannableBuilder) self).i(o0, i3, i4, i5);
                    i2 = i2 + -1;
                    block = 7; continue;
                case 9:
                    if (i3 >= i2) { block = 11; continue; }
                case 10:
                    o0 = ((Object[]) o1)[i3];
                    i4 = ((api.android.text.Spanned) arg2).getSpanStart(o0);
                    i4 = i4 + arg1;
                    i5 = ((api.android.text.Spanned) arg2).getSpanEnd(o0);
                    i5 = i5 + arg1;
                    i6 = ((api.android.text.Spanned) arg2).getSpanFlags(o0);
                    ((api.N5.SpannableBuilder) self).i(o0, i4, i5, i6);
                    i3 = i3 + 1;
                    block = 9; continue;
                case 11:
                    return;
            }
        }
    }

    /** f(II)Ljava/util/List; */
    public static Object f(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.N5.SpannableBuilder) self).length();
                    i1 = api.N5.SpannableBuilder.g(i0, arg1, arg2);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = api.java.util.Collections.emptyList();
                    return oA1;
                case 2:
                    if (arg1 != 0) { block = 5; continue; }
                case 3:
                    if (i0 != arg2) { block = 5; continue; }
                case 4:
                    oA1 = api.java.util.ArrayList.$allocate();
                    oA2 = ((api.N5.SpannableBuilder) self).i;
                    ((api.java.util.ArrayList) oA1).$init(oA2);
                    api.java.util.Collections.reverse(oA1);
                    oA1 = api.java.util.Collections.unmodifiableList(oA1);
                    return oA1;
                case 5:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.N5.SpannableBuilder) self).i;
                    o1 = ((api.java.util.Deque) o1).descendingIterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 14; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.N5.SpannableBuilder$a.class);
                    i3 = ((api.N5.SpannableBuilder$a) o2).b;
                    if (i3 < arg1) { block = 9; continue; }
                case 8:
                    if (i3 < arg2) { block = 13; continue; }
                case 9:
                    i4 = ((api.N5.SpannableBuilder$a) o2).c;
                    if (i4 > arg2) { block = 11; continue; }
                case 10:
                    if (i4 > arg1) { block = 13; continue; }
                case 11:
                    if (i3 >= arg1) { block = 6; continue; }
                case 12:
                    if (i4 <= arg2) { block = 6; continue; }
                case 13:
                    ((api.java.util.List) o0).add(o2);
                    block = 6; continue;
                case 14:
                    oA1 = api.java.util.Collections.unmodifiableList(o0);
                    return oA1;
            }
        }
    }

    /** h()C */
    public static int h(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.N5.SpannableBuilder) self).e;
        i1 = ((api.N5.SpannableBuilder) self).length();
        i1 = i1 + -1;
        i0 = ((api.java.lang.StringBuilder) o0).charAt(i1);
        return i0;
    }

    /** i(Ljava/lang/Object;III)LN5/t; */
    public static Object i(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.N5.SpannableBuilder) self).i;
        o1 = api.N5.SpannableBuilder$a.$allocate();
        ((api.N5.SpannableBuilder$a) o1).$init(arg1, arg2, arg3, arg4);
        ((api.java.util.Deque) o0).push(o1);
        return self;
    }

    /** l()Landroid/text/SpannableStringBuilder; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N5.SpannableBuilder$b.$allocate();
                    o1 = ((api.N5.SpannableBuilder) self).e;
                    ((api.N5.SpannableBuilder$b) o0).$init(o1);
                    o1 = ((api.N5.SpannableBuilder) self).i;
                    o1 = ((api.java.util.Deque) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.N5.SpannableBuilder$a.class);
                    o3 = ((api.N5.SpannableBuilder$a) o2).a;
                    i4 = ((api.N5.SpannableBuilder$a) o2).b;
                    i5 = ((api.N5.SpannableBuilder$a) o2).c;
                    i2 = ((api.N5.SpannableBuilder$a) o2).d;
                    ((api.android.text.SpannableStringBuilder) o0).setSpan(o3, i4, i5, i2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** length()I */
    public static int length(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.N5.SpannableBuilder) self).e;
        i0 = ((api.java.lang.StringBuilder) o0).length();
        return i0;
    }

    /** subSequence(II)Ljava/lang/CharSequence; */
    public static Object subSequence(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, oA1 = null, oA2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.N5.SpannableBuilder) self).f(arg1, arg2);
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.N5.SpannableBuilder) self).e;
                    oA1 = ((api.java.lang.StringBuilder) o0).subSequence(arg1, arg2);
                    block = 6; continue;
                case 2:
                    o1 = api.android.text.SpannableStringBuilder.$allocate();
                    o2 = ((api.N5.SpannableBuilder) self).e;
                    oA2 = ((api.java.lang.StringBuilder) o2).subSequence(arg1, arg2);
                    ((api.android.text.SpannableStringBuilder) o1).$init(oA2);
                    arg2 = ((api.android.text.SpannableStringBuilder) o1).length();
                    o0 = ((api.java.util.List) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.N5.SpannableBuilder$a.class);
                    i3 = ((api.N5.SpannableBuilder$a) o2).b;
                    i3 = i3 - arg1;
                    i4 = 0;
                    o4 = null;
                    i3 = api.java.lang.Math.max(i4, i3);
                    i4 = ((api.N5.SpannableBuilder$a) o2).c;
                    i5 = ((api.N5.SpannableBuilder$a) o2).b;
                    i4 = i4 - i5;
                    i4 = i4 + i3;
                    i4 = api.java.lang.Math.min(arg2, i4);
                    o5 = ((api.N5.SpannableBuilder$a) o2).a;
                    i2 = ((api.N5.SpannableBuilder$a) o2).d;
                    ((api.android.text.SpannableStringBuilder) o1).setSpan(o5, i3, i4, i2);
                    block = 3; continue;
                case 5:
                    oA1 = o1;
                case 6:
                    return oA1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N5.SpannableBuilder) self).e;
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
