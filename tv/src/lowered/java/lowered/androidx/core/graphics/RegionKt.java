package lowered.androidx.core.graphics;

/** Region.kt (androidx.core.graphics.RegionKt) */
public final class RegionKt {

    /** and(Landroid/graphics/Region;Landroid/graphics/Rect;)Landroid/graphics/Region; */
    public static Object and(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.Region.$allocate();
        ((api.android.graphics.Region) o0).$init(arg1);
        arg1 = api.android.graphics.Region$Op.INTERSECT;
        ((api.android.graphics.Region) o0).op(arg2, arg1);
        return o0;
    }

    /** and(Landroid/graphics/Region;Landroid/graphics/Region;)Landroid/graphics/Region; */
    public static Object and2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.Region.$allocate();
        ((api.android.graphics.Region) o0).$init(arg1);
        arg1 = api.android.graphics.Region$Op.INTERSECT;
        ((api.android.graphics.Region) o0).op$2(arg2, arg1);
        return o0;
    }

    /** contains(Landroid/graphics/Region;Landroid/graphics/Point;)Z */
    public static int contains(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0, iA1 = 0;
        i0 = ((api.android.graphics.Point) arg2).x;
        iA1 = ((api.android.graphics.Point) arg2).y;
        iA0 = ((api.android.graphics.Region) arg1).contains(i0, iA1);
        return iA0;
    }

    /** forEach(Landroid/graphics/Region;Lkotlin/jvm/functions/Function1;)V */
    public static void forEach(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.RegionIterator.$allocate();
                    ((api.android.graphics.RegionIterator) o0).$init(arg1);
                case 1:
                    arg1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) arg1).$init();
                    i1 = ((api.android.graphics.RegionIterator) o0).next(arg1);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    block = 1; continue;
            }
        }
    }

    /** iterator(Landroid/graphics/Region;)Ljava/util/Iterator; */
    public static Object iterator(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.graphics.RegionKt$iterator$1.$allocate();
        ((api.androidx.core.graphics.RegionKt$iterator$1) o0).$init(arg1);
        return o0;
    }

    /** minus(Landroid/graphics/Region;Landroid/graphics/Rect;)Landroid/graphics/Region; */
    public static Object minus(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.Region.$allocate();
        ((api.android.graphics.Region) o0).$init(arg1);
        arg1 = api.android.graphics.Region$Op.DIFFERENCE;
        ((api.android.graphics.Region) o0).op(arg2, arg1);
        return o0;
    }

    /** minus(Landroid/graphics/Region;Landroid/graphics/Region;)Landroid/graphics/Region; */
    public static Object minus2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.Region.$allocate();
        ((api.android.graphics.Region) o0).$init(arg1);
        arg1 = api.android.graphics.Region$Op.DIFFERENCE;
        ((api.android.graphics.Region) o0).op$2(arg2, arg1);
        return o0;
    }

    /** not(Landroid/graphics/Region;)Landroid/graphics/Region; */
    public static Object not(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.graphics.Region.$allocate();
        o1 = ((api.android.graphics.Region) arg1).getBounds();
        ((api.android.graphics.Region) o0).$init$2(o1);
        o1 = api.android.graphics.Region$Op.DIFFERENCE;
        ((api.android.graphics.Region) o0).op$2(arg1, o1);
        return o0;
    }

    /** or(Landroid/graphics/Region;Landroid/graphics/Rect;)Landroid/graphics/Region; */
    public static Object or(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.Region.$allocate();
        ((api.android.graphics.Region) o0).$init(arg1);
        ((api.android.graphics.Region) o0).union(arg2);
        return o0;
    }

    /** or(Landroid/graphics/Region;Landroid/graphics/Region;)Landroid/graphics/Region; */
    public static Object or$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.Region.$allocate();
        ((api.android.graphics.Region) o0).$init(arg1);
        arg1 = api.android.graphics.Region$Op.UNION;
        ((api.android.graphics.Region) o0).op$2(arg2, arg1);
        return o0;
    }

    /** plus(Landroid/graphics/Region;Landroid/graphics/Rect;)Landroid/graphics/Region; */
    public static Object plus(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.Region.$allocate();
        ((api.android.graphics.Region) o0).$init(arg1);
        ((api.android.graphics.Region) o0).union(arg2);
        return o0;
    }

    /** plus(Landroid/graphics/Region;Landroid/graphics/Region;)Landroid/graphics/Region; */
    public static Object plus2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.Region.$allocate();
        ((api.android.graphics.Region) o0).$init(arg1);
        arg1 = api.android.graphics.Region$Op.UNION;
        ((api.android.graphics.Region) o0).op$2(arg2, arg1);
        return o0;
    }

    /** unaryMinus(Landroid/graphics/Region;)Landroid/graphics/Region; */
    public static Object unaryMinus(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.android.graphics.Region.$allocate();
        o1 = ((api.android.graphics.Region) arg1).getBounds();
        ((api.android.graphics.Region) o0).$init$2(o1);
        o1 = api.android.graphics.Region$Op.DIFFERENCE;
        ((api.android.graphics.Region) o0).op$2(arg1, o1);
        return o0;
    }

    /** xor(Landroid/graphics/Region;Landroid/graphics/Rect;)Landroid/graphics/Region; */
    public static Object xor(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.Region.$allocate();
        ((api.android.graphics.Region) o0).$init(arg1);
        arg1 = api.android.graphics.Region$Op.XOR;
        ((api.android.graphics.Region) o0).op(arg2, arg1);
        return o0;
    }

    /** xor(Landroid/graphics/Region;Landroid/graphics/Region;)Landroid/graphics/Region; */
    public static Object xor2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.Region.$allocate();
        ((api.android.graphics.Region) o0).$init(arg1);
        arg1 = api.android.graphics.Region$Op.XOR;
        ((api.android.graphics.Region) o0).op$2(arg2, arg1);
        return o0;
    }
}
