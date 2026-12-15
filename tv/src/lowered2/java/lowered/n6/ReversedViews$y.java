package lowered.n6;

/** ReversedViews.kt (n6.y) */
public final class ReversedViews$y {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.n6.MutableCollections) self).$init();
        return;
    }

    /** P(Ljava/util/List;I)I */
    public static int P(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.n6.ReversedViews$y.U(arg1, arg2);
        return iA0;
    }

    /** Q(Ljava/util/List;I)I */
    public static int Q(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.n6.ReversedViews$y.V(arg1, arg2);
        return iA0;
    }

    /** R(Ljava/util/List;I)I */
    public static int R(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.n6.ReversedViews$y.W(arg1, arg2);
        return iA0;
    }

    /** S(Ljava/util/List;)Ljava/util/List; */
    public static Object S(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.n6.ReversedViews$T.$allocate();
        ((api.n6.ReversedViews$T) o0).$init(arg1);
        return o0;
    }

    /** T(Ljava/util/List;)Ljava/util/List; */
    public static Object T(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.n6.ReversedViews$S.$allocate();
        ((api.n6.ReversedViews$S) o0).$init(arg1);
        return o0;
    }

    /** U(Ljava/util/List;I)I */
    public static int U(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H6.PrimitiveRanges$h.$allocate();
                    i1 = api.n6.q.o(arg1);
                    i2 = 0;
                    o2 = null;
                    ((api.H6.PrimitiveRanges$h) o0).$init(i2, i1);
                    i0 = ((api.H6.PrimitiveRanges$h) o0).h(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = api.n6.q.o(arg1);
                    iA0 = iA0 - arg2;
                    return iA0;
                case 2:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Element index ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = " must be in range [";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = api.H6.PrimitiveRanges$h.$allocate();
                    iA0 = api.n6.q.o(arg1);
                    ((api.H6.PrimitiveRanges$h) oA1).$init(i2, iA0);
                    ((api.java.lang.StringBuilder) o1).append$2(oA1);
                    arg1 = "].";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** V(Ljava/util/List;I)I */
    public static int V(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.n6.q.o(arg1);
        iA0 = iA0 - arg2;
        return iA0;
    }

    /** W(Ljava/util/List;I)I */
    public static int W(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H6.PrimitiveRanges$h.$allocate();
                    i1 = ((api.java.util.List) arg1).size();
                    i2 = 0;
                    o2 = null;
                    ((api.H6.PrimitiveRanges$h) o0).$init(i2, i1);
                    i0 = ((api.H6.PrimitiveRanges$h) o0).h(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.util.List) arg1).size();
                    iA0 = iA0 - arg2;
                    return iA0;
                case 2:
                    o0 = api.java.lang.IndexOutOfBoundsException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Position index ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = " must be in range [";
                    ((api.java.lang.StringBuilder) o1).append(oA1);
                    oA1 = api.H6.PrimitiveRanges$h.$allocate();
                    iA0 = ((api.java.util.List) arg1).size();
                    ((api.H6.PrimitiveRanges$h) oA1).$init(i2, iA0);
                    ((api.java.lang.StringBuilder) o1).append$2(oA1);
                    arg1 = "].";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IndexOutOfBoundsException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }
}
