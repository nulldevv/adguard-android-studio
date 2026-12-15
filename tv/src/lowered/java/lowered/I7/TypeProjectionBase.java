package lowered.I7;

/** TypeProjectionBase.java (I7.m0) */
public final class TypeProjectionBase {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.I7.TypeProjection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.I7.TypeProjection.class);
                    i1 = ((api.I7.TypeProjection) self).b();
                    i3 = ((api.I7.TypeProjection) arg1).b();
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.I7.TypeProjection) self).a();
                    o3 = ((api.I7.TypeProjection) arg1).a();
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I7.TypeProjection) self).getType();
                    arg1 = ((api.I7.TypeProjection) arg1).getType();
                    iA1 = ((api.I7.KotlinType$G) o1).$equals(arg1);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.TypeProjection) self).a();
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    o1 = ((api.I7.TypeProjection) self).getType();
                    i1 = api.I7.TypeUtils.w(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = i0 * 31;
                    i0 = i0 + 19;
                    block = 6; continue;
                case 2:
                    i0 = i0 * 31;
                    i1 = ((api.I7.TypeProjection) self).b();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i1 = 17;
                    block = 5; continue;
                case 4:
                    o1 = ((api.I7.TypeProjection) self).getType();
                    i1 = ((api.I7.KotlinType$G) o1).$hashCode();
                case 5:
                    i0 = i0 + i1;
                case 6:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I7.TypeProjection) self).b();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "*";
                    return o0;
                case 2:
                    o0 = ((api.I7.TypeProjection) self).a();
                    o1 = api.I7.Variance.INVARIANT;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = ((api.I7.TypeProjection) self).getType();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    return o0;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.I7.TypeProjection) self).a();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = " ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.I7.TypeProjection) self).getType();
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
