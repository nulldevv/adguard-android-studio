package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.J$b */
public final class J$b {
    /** [Lcom/google/crypto/tink/shaded/protobuf/Q; */
    public Object[] a;

    /** <init>([Lcom/google/crypto/tink/shaded/protobuf/Q;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.google.crypto.tink.shaded.protobuf.J$b) self).a = arg1;
        return;
    }

    /** a(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/P; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.J$b) self).a;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.Q) o3).b(arg1);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.Q) o3).a(arg1);
                    return arg1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No factory is available for message type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.UnsupportedOperationException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** b(Ljava/lang/Class;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.J$b) self).a;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    i4 = ((api.com.google.crypto.tink.shaded.protobuf.Q) o4).b(arg1);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 5:
                    return i2;
            }
        }
    }
}
