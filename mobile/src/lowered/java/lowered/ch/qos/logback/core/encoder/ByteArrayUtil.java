package lowered.ch.qos.logback.core.encoder;

/** ch.qos.logback.core.encoder.ByteArrayUtil */
public final class ByteArrayUtil {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** hexStringToByteArray(Ljava/lang/String;)[B */
    public static Object hexStringToByteArray(Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i0 = i0 / 2;
                    o1 = new byte[i0];
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    i3 = i2 * 2;
                    i4 = i3 + 2;
                    o3 = ((api.java.lang.String) arg1).substring(i3, i4);
                    i4 = 16;
                    i3 = api.java.lang.Integer.parseInt(o3, i4);
                    i3 = i3 & 255;
                    i3 = (byte) i3;
                    ((byte[]) o1)[i2] = (byte) i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** readInt([BI)I */
    public static int readInt(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = 4;
                    if (i0 >= i2) { block = 3; continue; }
                case 2:
                    i2 = i0 * 8;
                    i2 = 24 - i2;
                    i3 = arg2 + i0;
                    i3 = ((byte[]) arg1)[i3];
                    i3 = i3 & 255;
                    i2 = i3 << i2;
                    i1 = i1 + i2;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return i1;
            }
        }
    }

    /** toHexString([B)Ljava/lang/String; */
    public static Object toHexString(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    i3 = ((byte[]) arg1)[i2];
                    i3 = i3 & 255;
                    o3 = api.java.lang.Integer.toHexString(i3);
                    i4 = ((api.java.lang.String) o3).length();
                    i5 = 1;
                    if (i4 != i5) { block = 4; continue; }
                case 3:
                    i4 = 48;
                    ((api.java.lang.StringBuilder) o0).append$3(i4);
                case 4:
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** writeInt(Ljava/io/ByteArrayOutputStream;I)V */
    public static void writeInt(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = 4;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    i1 = i0 * 8;
                    i1 = 24 - i1;
                    i1 = arg2 >>> i1;
                    i1 = (byte) i1;
                    ((api.java.io.ByteArrayOutputStream) arg1).write(i1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** writeInt([BII)V */
    public static void writeInt$2(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = 4;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    i1 = i0 * 8;
                    i1 = 24 - i1;
                    i2 = arg2 + i0;
                    i1 = arg3 >>> i1;
                    i1 = (byte) i1;
                    ((byte[]) arg1)[i2] = (byte) i1;
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
