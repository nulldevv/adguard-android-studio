package lowered.x8;

/** APLRecord.java (x8.e$a) */
public final class APLRecord$a {
    public int a;
    public boolean b;
    public int c;
    /** Ljava/lang/Object; */
    public Object d;

    /** <init>(IZLjava/lang/Object;I)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.x8.APLRecord$a) self).a = arg1;
                    ((api.x8.APLRecord$a) self).b = arg2;
                    ((api.x8.APLRecord$a) self).d = arg3;
                    ((api.x8.APLRecord$a) self).c = arg4;
                    arg1 = api.x8.APLRecord$e.I(arg1, arg4);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = "invalid prefix length";
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
            }
        }
    }

    /** <init>(IZLjava/lang/Object;ILx8/d;)V */
    public static void initialize$2(Object self, int arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        ((api.x8.APLRecord$a) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** <init>(ZLjava/net/InetAddress;I)V */
    public static void initialize$3(Object self, int arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = api.x8.Address.b(arg2);
        ((api.x8.APLRecord$a) self).$init(i0, arg1, arg2, arg3);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    i1 = (arg1 instanceof api.x8.APLRecord$a ? 1 : 0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 8; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.x8.APLRecord$a.class);
                    i1 = ((api.x8.APLRecord$a) self).a;
                    i2 = ((api.x8.APLRecord$a) arg1).a;
                    if (i1 != i2) { block = 8; continue; }
                case 4:
                    i1 = ((api.x8.APLRecord$a) self).b;
                    i2 = ((api.x8.APLRecord$a) arg1).b;
                    if (i1 != i2) { block = 8; continue; }
                case 5:
                    i1 = ((api.x8.APLRecord$a) self).c;
                    i2 = ((api.x8.APLRecord$a) arg1).c;
                    if (i1 != i2) { block = 8; continue; }
                case 6:
                    o1 = ((api.x8.APLRecord$a) self).d;
                    arg1 = ((api.x8.APLRecord$a) arg1).d;
                    iA1 = ((api.java.lang.Object) o1).$equals(arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    i0 = 1;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.x8.APLRecord$a) self).d;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i1 = ((api.x8.APLRecord$a) self).c;
        i0 = i0 + i1;
        i1 = ((api.x8.APLRecord$a) self).b;
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    i1 = ((api.x8.APLRecord$a) self).b;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = "!";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                case 2:
                    i1 = ((api.x8.APLRecord$a) self).a;
                    ((api.java.lang.StringBuffer) o0).append$2(i1);
                    o1 = ":";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i1 = ((api.x8.APLRecord$a) self).a;
                    i2 = 1;
                    if (i1 == i2) { block = 6; continue; }
                case 3:
                    i2 = 2;
                    if (i1 != i2) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = ((api.x8.APLRecord$a) self).d;
                    o1 = bridge.Runtime.cast(o1, byte[].class);
                    o1 = api.z8.a.a(o1);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    block = 7; continue;
                case 6:
                    o1 = ((api.x8.APLRecord$a) self).d;
                    o1 = bridge.Runtime.cast(o1, api.java.net.InetAddress.class);
                    o1 = ((api.java.net.InetAddress) o1).getHostAddress();
                    ((api.java.lang.StringBuffer) o0).append(o1);
                case 7:
                    o1 = "/";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    i1 = ((api.x8.APLRecord$a) self).c;
                    ((api.java.lang.StringBuffer) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuffer) o0).$toString();
                    return o0;
            }
        }
    }
}
