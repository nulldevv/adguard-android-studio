package lowered.s7;

/** RopeByteString.java (s7.u$b) */
public final class RopeByteString$b {
    /** Ljava/util/Stack; */
    public Object a;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.Stack.$allocate();
        ((api.java.util.Stack) o0).$init();
        ((api.s7.RopeByteString$b) self).a = o0;
        return;
    }

    /** <init>(Ls7/u$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.s7.RopeByteString$b) self).$init();
        return;
    }

    /** a(Ls7/u$b;Ls7/d;Ls7/d;)Ls7/d; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.s7.RopeByteString$b) arg1).b(arg2, arg3);
        return arg1;
    }

    /** b(Ls7/d;Ls7/d;)Ls7/d; */
    public static Object b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.s7.RopeByteString$b) self).c(arg1);
                    ((api.s7.RopeByteString$b) self).c(arg2);
                    arg1 = ((api.s7.RopeByteString$b) self).a;
                    arg1 = ((api.java.util.Stack) arg1).pop();
                    arg1 = bridge.Runtime.cast(arg1, api.s7.ByteString.class);
                case 1:
                    arg2 = ((api.s7.RopeByteString$b) self).a;
                    iA2 = ((api.java.util.AbstractCollection) arg2).isEmpty();
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.s7.RopeByteString$b) self).a;
                    arg2 = ((api.java.util.Stack) arg2).pop();
                    arg2 = bridge.Runtime.cast(arg2, api.s7.ByteString.class);
                    o0 = api.s7.RopeByteString.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.s7.RopeByteString) o0).$init(arg2, arg1, o1);
                    arg1 = o0;
                    block = 1; continue;
                case 3:
                    return arg1;
            }
        }
    }

    /** c(Ls7/d;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.ByteString) arg1).l();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.s7.RopeByteString$b) self).e(arg1);
                    block = 4; continue;
                case 2:
                    i0 = (arg1 instanceof api.s7.RopeByteString ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.s7.RopeByteString.class);
                    o0 = api.s7.RopeByteString.C(arg1);
                    ((api.s7.RopeByteString$b) self).c(o0);
                    arg1 = api.s7.RopeByteString.D(arg1);
                    ((api.s7.RopeByteString$b) self).c(arg1);
                case 4:
                    return;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.java.lang.String.valueOf(arg1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = ((api.java.lang.String) arg1).length();
                    i2 = i2 + 49;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    o2 = "Has a new type of ByteString been created? Found ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** d(I)I */
    public static int d(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.s7.RopeByteString.E();
                    arg1 = api.java.util.Arrays.binarySearch(o0, arg1);
                    if (arg1 >= 0) { block = 2; continue; }
                case 1:
                    arg1 = arg1 + 1;
                    arg1 = -arg1;
                    arg1 = arg1 + -1;
                case 2:
                    return arg1;
            }
        }
    }

    /** e(Ls7/d;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s7.ByteString) arg1).size();
                    i0 = ((api.s7.RopeByteString$b) self).d(i0);
                    o1 = api.s7.RopeByteString.E();
                    i2 = i0 + 1;
                    i1 = ((int[]) o1)[i2];
                    o2 = ((api.s7.RopeByteString$b) self).a;
                    i2 = ((api.java.util.AbstractCollection) o2).isEmpty();
                    if (i2 != 0) { block = 12; continue; }
                case 1:
                    o2 = ((api.s7.RopeByteString$b) self).a;
                    o2 = ((api.java.util.Stack) o2).peek();
                    o2 = bridge.Runtime.cast(o2, api.s7.ByteString.class);
                    i2 = ((api.s7.ByteString) o2).size();
                    if (i2 < i1) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    o1 = api.s7.RopeByteString.E();
                    i0 = ((int[]) o1)[i0];
                    o1 = ((api.s7.RopeByteString$b) self).a;
                    o1 = ((api.java.util.Stack) o1).pop();
                    o1 = bridge.Runtime.cast(o1, api.s7.ByteString.class);
                case 4:
                    o2 = ((api.s7.RopeByteString$b) self).a;
                    i2 = ((api.java.util.AbstractCollection) o2).isEmpty();
                    i3 = 0;
                    o3 = null;
                    if (i2 != 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.s7.RopeByteString$b) self).a;
                    o2 = ((api.java.util.Stack) o2).peek();
                    o2 = bridge.Runtime.cast(o2, api.s7.ByteString.class);
                    i2 = ((api.s7.ByteString) o2).size();
                    if (i2 >= i0) { block = 7; continue; }
                case 6:
                    o2 = ((api.s7.RopeByteString$b) self).a;
                    o2 = ((api.java.util.Stack) o2).pop();
                    o2 = bridge.Runtime.cast(o2, api.s7.ByteString.class);
                    o4 = api.s7.RopeByteString.$allocate();
                    ((api.s7.RopeByteString) o4).$init(o2, o1, o3);
                    o1 = o4;
                    block = 4; continue;
                case 7:
                    o0 = api.s7.RopeByteString.$allocate();
                    ((api.s7.RopeByteString) o0).$init(o1, arg1, o3);
                case 8:
                    arg1 = ((api.s7.RopeByteString$b) self).a;
                    iA1 = ((api.java.util.AbstractCollection) arg1).isEmpty();
                    if (iA1 != 0) { block = 11; continue; }
                case 9:
                    iA1 = ((api.s7.ByteString) o0).size();
                    iA1 = ((api.s7.RopeByteString$b) self).d(iA1);
                    o1 = api.s7.RopeByteString.E();
                    iA1 = iA1 + 1;
                    iA1 = ((int[]) o1)[iA1];
                    o1 = ((api.s7.RopeByteString$b) self).a;
                    o1 = ((api.java.util.Stack) o1).peek();
                    o1 = bridge.Runtime.cast(o1, api.s7.ByteString.class);
                    i1 = ((api.s7.ByteString) o1).size();
                    if (i1 >= iA1) { block = 11; continue; }
                case 10:
                    arg1 = ((api.s7.RopeByteString$b) self).a;
                    arg1 = ((api.java.util.Stack) arg1).pop();
                    arg1 = bridge.Runtime.cast(arg1, api.s7.ByteString.class);
                    o1 = api.s7.RopeByteString.$allocate();
                    ((api.s7.RopeByteString) o1).$init(arg1, o0, o3);
                    o0 = o1;
                    block = 8; continue;
                case 11:
                    arg1 = ((api.s7.RopeByteString$b) self).a;
                    ((api.java.util.Stack) arg1).push(o0);
                    block = 13; continue;
                case 12:
                    o0 = ((api.s7.RopeByteString$b) self).a;
                    ((api.java.util.Stack) o0).push(arg1);
                case 13:
                    return;
            }
        }
    }
}
