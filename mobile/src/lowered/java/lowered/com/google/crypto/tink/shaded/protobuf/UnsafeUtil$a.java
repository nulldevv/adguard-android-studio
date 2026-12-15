package lowered.com.google.crypto.tink.shaded.protobuf;

/** UnsafeUtil.java (com.google.crypto.tink.shaded.protobuf.s0$a) */
public final class UnsafeUtil$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lsun/misc/Unsafe; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.sun.misc.Unsafe.class;
                    o1 = ((api.java.lang.Class) o0).getDeclaredFields();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    i4 = 0;
                    o4 = null;
                    if (i3 >= i2) { block = 5; continue; }
                case 2:
                    o5 = ((Object[]) o1)[i3];
                    i6 = 1;
                    ((api.java.lang.reflect.AccessibleObject) o5).setAccessible(i6);
                    o4 = ((api.java.lang.reflect.Field) o5).get(o4);
                    i5 = ((api.java.lang.Class) o0).isInstance(o4);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.lang.Class) o0).cast(o4);
                    o0 = bridge.Runtime.cast(o0, api.sun.misc.Unsafe.class);
                    return o0;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    return o4;
            }
        }
    }

    /** run()Ljava/lang/Object; */
    public static Object run(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil$a) self).a();
        return o0;
    }
}
