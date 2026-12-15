package lowered.s5;

/** ReedSolomonEncoder.java (s5.c) */
public final class ReedSolomonEncoder {
    /** Ls5/a; */
    public Object a;
    /** Ljava/util/List; */
    public Object b;

    /** <init>(Ls5/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.s5.ReedSolomonEncoder) self).a = arg1;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.s5.ReedSolomonEncoder) self).b = o0;
        o1 = api.s5.GenericGFPoly.$allocate();
        i2 = 1;
        o2 = new int[] {i2};
        ((api.s5.GenericGFPoly) o1).$init(arg1, o2);
        ((api.java.util.List) o0).add(o1);
        return;
    }

    /** a(I)Ls5/b; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.ReedSolomonEncoder) self).b;
                    i0 = ((api.java.util.List) o0).size();
                    if (arg1 < i0) { block = 4; continue; }
                case 1:
                    o0 = ((api.s5.ReedSolomonEncoder) self).b;
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 1;
                    i1 = i1 - i2;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.s5.GenericGFPoly.class);
                    o1 = ((api.s5.ReedSolomonEncoder) self).b;
                    i1 = ((api.java.util.List) o1).size();
                case 2:
                    if (i1 > arg1) { block = 4; continue; }
                case 3:
                    o3 = api.s5.GenericGFPoly.$allocate();
                    o4 = ((api.s5.ReedSolomonEncoder) self).a;
                    i5 = i1 + -1;
                    i6 = ((api.s5.GenericGF) o4).d();
                    i5 = i5 + i6;
                    i5 = ((api.s5.GenericGF) o4).c(i5);
                    o5 = new int[] {i2, i5};
                    ((api.s5.GenericGFPoly) o3).$init(o4, o5);
                    o0 = ((api.s5.GenericGFPoly) o0).g(o3);
                    o3 = ((api.s5.ReedSolomonEncoder) self).b;
                    ((api.java.util.List) o3).add(o0);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 4:
                    o0 = ((api.s5.ReedSolomonEncoder) self).b;
                    oA1 = ((api.java.util.List) o0).get(arg1);
                    oA1 = bridge.Runtime.cast(oA1, api.s5.GenericGFPoly.class);
                    return oA1;
            }
        }
    }

    /** b([II)V */
    public static void b(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 7; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 - arg2;
                    if (i0 <= 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.s5.ReedSolomonEncoder) self).a(arg2);
                    o2 = new int[i0];
                    i3 = 0;
                    o3 = null;
                    api.java.lang.System.arraycopy(arg1, i3, o2, i3, i0);
                    o4 = api.s5.GenericGFPoly.$allocate();
                    o5 = ((api.s5.ReedSolomonEncoder) self).a;
                    ((api.s5.GenericGFPoly) o4).$init(o5, o2);
                    i2 = 1;
                    o4 = ((api.s5.GenericGFPoly) o4).h(arg2, i2);
                    o1 = ((api.s5.GenericGFPoly) o4).b(o1);
                    o1 = ((Object[]) o1)[i2];
                    o1 = ((api.s5.GenericGFPoly) o1).d();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    arg2 = arg2 - i2;
                    i2 = i3;
                case 3:
                    if (i2 >= arg2) { block = 5; continue; }
                case 4:
                    i4 = i0 + i2;
                    ((int[]) arg1)[i4] = i3;
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    i0 = i0 + arg2;
                    arg2 = java.lang.reflect.Array.getLength(o1);
                    api.java.lang.System.arraycopy(o1, i3, arg1, i0, arg2);
                    return;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "No data bytes provided";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "No error correction bytes";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(oA2);
                    throw (Throwable) arg1;
            }
        }
    }
}
