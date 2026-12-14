package lowered.w9;

/** w9.c */
public final class c {

    /** a([BILjava/lang/String;Z)Ljava/lang/String; */
    public static Object a(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.w9.c.b(arg1);
                    o0 = api.java.lang.StringBuffer.$allocate();
                    ((api.java.lang.StringBuffer) o0).$init();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.lang.String) arg1).length();
                    if (i1 >= i2) { block = 7; continue; }
                case 2:
                    ((api.java.lang.StringBuffer) o0).append(arg3);
                    i2 = i1 + arg2;
                    i3 = ((api.java.lang.String) arg1).length();
                    if (i2 < i3) { block = 5; continue; }
                case 3:
                    o1 = ((api.java.lang.String) arg1).substring(i1);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    if (arg4 == 0) { block = 6; continue; }
                case 4:
                    o1 = " )";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    block = 6; continue;
                case 5:
                    o1 = ((api.java.lang.String) arg1).substring(i1, i2);
                    ((api.java.lang.StringBuffer) o0).append(o1);
                    o1 = "\n";
                    ((api.java.lang.StringBuffer) o0).append(o1);
                case 6:
                    i1 = i2;
                    block = 1; continue;
                case 7:
                    arg1 = ((api.java.lang.StringBuffer) o0).$toString();
                    return arg1;
            }
        }
    }

    /** b([B)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    i3 = java.lang.reflect.Array.getLength(arg1);
                    i4 = 2;
                    i3 = i3 + i4;
                    i5 = 3;
                    i3 = i3 / i5;
                    if (i2 >= i3) { block = 20; continue; }
                case 2:
                    o3 = new short[i5];
                    i6 = 4;
                    o7 = new short[i6];
                    i8 = i1;
                case 3:
                    i9 = -1;
                    if (i8 >= i5) { block = 8; continue; }
                case 4:
                    i10 = i2 * 3;
                    i10 = i10 + i8;
                    i11 = java.lang.reflect.Array.getLength(arg1);
                    if (i10 >= i11) { block = 6; continue; }
                case 5:
                    i9 = ((byte[]) arg1)[i10];
                    i9 = i9 & 255;
                    i9 = (short) i9;
                    ((short[]) o3)[i8] = (short) i9;
                    block = 7; continue;
                case 6:
                    ((short[]) o3)[i8] = (short) i9;
                case 7:
                    i8 = i8 + 1;
                    block = 3; continue;
                case 8:
                    i8 = ((short[]) o3)[i1];
                    i8 = i8 >> i4;
                    i8 = (short) i8;
                    ((short[]) o7)[i1] = (short) i8;
                    i8 = 1;
                    i10 = ((short[]) o3)[i8];
                    if (i10 != i9) { block = 10; continue; }
                case 9:
                    i10 = ((short[]) o3)[i1];
                    i10 = i10 & i5;
                    i10 = i10 << i6;
                    i10 = (short) i10;
                    ((short[]) o7)[i8] = (short) i10;
                    block = 11; continue;
                case 10:
                    i11 = ((short[]) o3)[i1];
                    i11 = i11 & i5;
                    i11 = i11 << i6;
                    i10 = i10 >> 4;
                    i11 = i11 + i10;
                    i10 = (short) i11;
                    ((short[]) o7)[i8] = (short) i10;
                case 11:
                    i8 = ((short[]) o3)[i8];
                    i10 = 64;
                    if (i8 != i9) { block = 13; continue; }
                case 12:
                    ((short[]) o7)[i5] = (short) i10;
                    ((short[]) o7)[i4] = (short) i10;
                    block = 16; continue;
                case 13:
                    i11 = ((short[]) o3)[i4];
                    if (i11 != i9) { block = 15; continue; }
                case 14:
                    i3 = i8 & 15;
                    i3 = i3 << i4;
                    i3 = (short) i3;
                    ((short[]) o7)[i4] = (short) i3;
                    ((short[]) o7)[i5] = (short) i10;
                    block = 16; continue;
                case 15:
                    i8 = i8 & 15;
                    i8 = i8 << i4;
                    i9 = i11 >> 6;
                    i8 = i8 + i9;
                    i8 = (short) i8;
                    ((short[]) o7)[i4] = (short) i8;
                    i3 = ((short[]) o3)[i4];
                    i3 = i3 & 63;
                    i3 = (short) i3;
                    ((short[]) o7)[i5] = (short) i3;
                case 16:
                    i3 = i1;
                case 17:
                    if (i3 >= i6) { block = 19; continue; }
                case 18:
                    o4 = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/=";
                    i5 = ((short[]) o7)[i3];
                    i4 = ((api.java.lang.String) o4).charAt(i5);
                    ((api.java.io.ByteArrayOutputStream) o0).write(i4);
                    i3 = i3 + 1;
                    block = 17; continue;
                case 19:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 20:
                    arg1 = api.java.lang.String.$allocate();
                    o0 = ((api.java.io.ByteArrayOutputStream) o0).toByteArray();
                    ((api.java.lang.String) arg1).$init$3(o0);
                    return arg1;
            }
        }
    }
}
