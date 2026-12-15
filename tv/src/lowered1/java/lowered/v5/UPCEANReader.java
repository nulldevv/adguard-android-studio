package lowered.v5;

/** UPCEANReader.java (v5.t) */
public final class UPCEANReader {
    /** [I */
    public static int[] d;
    /** [I */
    public static int[] e;
    /** [I */
    public static int[] f;
    /** [[I */
    public static int[][] g;
    /** [[I */
    public static int[][] h;
    /** Ljava/lang/StringBuilder; */
    public Object a;
    /** Lv5/s; */
    public Object b;
    /** Lv5/l; */
    public Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    o1 = new int[] {i0, i0, i0};
                    api.v5.UPCEANReader.d = o1;
                    o1 = new int[] {i0, i0, i0, i0, i0};
                    api.v5.UPCEANReader.e = o1;
                    i1 = 6;
                    o1 = new int[i1];
                    ((int[]) o1)[0] = 1;
                    ((int[]) o1)[1] = 1;
                    ((int[]) o1)[2] = 1;
                    ((int[]) o1)[3] = 1;
                    ((int[]) o1)[4] = 1;
                    ((int[]) o1)[5] = 1;
                    api.v5.UPCEANReader.f = o1;
                    i1 = 3;
                    i2 = 2;
                    o3 = new int[] {i1, i2, i0, i0};
                    o4 = new int[] {i2, i2, i2, i0};
                    o5 = new int[] {i2, i0, i2, i2};
                    i6 = 4;
                    o7 = new int[] {i0, i6, i0, i0};
                    o8 = new int[] {i0, i0, i1, i2};
                    o9 = new int[] {i0, i2, i1, i0};
                    o10 = new int[] {i0, i0, i0, i6};
                    o11 = new int[] {i0, i1, i0, i2};
                    o12 = new int[] {i0, i2, i0, i1};
                    o1 = new int[] {i1, i0, i0, i2};
                    o6 = o7;
                    o7 = o8;
                    o8 = o9;
                    o9 = o10;
                    o10 = o11;
                    o11 = o12;
                    o12 = o1;
                    o1 = new int[][] {(int[]) o3, (int[]) o4, (int[]) o5, (int[]) o6, (int[]) o7, (int[]) o8, (int[]) o9, (int[]) o10, (int[]) o11, (int[]) o12};
                    api.v5.UPCEANReader.g = o1;
                    i2 = 20;
                    o3 = new int[i2][];
                    api.v5.UPCEANReader.h = o3;
                    i4 = 0;
                    o4 = null;
                    i5 = 10;
                    api.java.lang.System.arraycopy(o1, i4, o3, i4, i5);
                    i1 = i5;
                case 1:
                    if (i1 >= i2) { block = 6; continue; }
                case 2:
                    o3 = api.v5.UPCEANReader.g;
                    i6 = i1 + -10;
                    o3 = ((Object[]) o3)[i6];
                    i6 = java.lang.reflect.Array.getLength(o3);
                    o6 = new int[i6];
                    i7 = i4;
                case 3:
                    i8 = java.lang.reflect.Array.getLength(o3);
                    if (i7 >= i8) { block = 5; continue; }
                case 4:
                    i8 = java.lang.reflect.Array.getLength(o3);
                    i8 = i8 - i7;
                    i8 = i8 - i0;
                    i8 = ((int[]) o3)[i8];
                    ((int[]) o6)[i7] = i8;
                    i7 = i7 + i0;
                    block = 3; continue;
                case 5:
                    o3 = api.v5.UPCEANReader.h;
                    ((Object[]) o3)[i1] = o6;
                    i1 = i1 + i0;
                    block = 1; continue;
                case 6:
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        ((api.v5.OneDReader) self).$init();
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 20;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        ((api.v5.UPCEANReader) self).a = o0;
        o0 = api.v5.UPCEANExtensionSupport.$allocate();
        ((api.v5.UPCEANExtensionSupport) o0).$init();
        ((api.v5.UPCEANReader) self).b = o0;
        o0 = api.v5.EANManufacturerOrgSupport.$allocate();
        ((api.v5.EANManufacturerOrgSupport) o0).$init();
        ((api.v5.UPCEANReader) self).c = o0;
        return;
    }

    /** a(Ljava/lang/CharSequence;)Z */
    public static int a(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = 1;
                    i0 = i0 - i2;
                    i3 = ((api.java.lang.CharSequence) arg1).charAt(i0);
                    i4 = 10;
                    i3 = api.java.lang.Character.digit(i3, i4);
                    arg1 = ((api.java.lang.CharSequence) arg1).subSequence(i1, i0);
                    iA0 = api.v5.UPCEANReader.b(arg1);
                    if (iA0 != i3) { block = 4; continue; }
                case 3:
                    i1 = i2;
                case 4:
                    return i1;
            }
        }
    }

    /** b(Ljava/lang/CharSequence;)I */
    public static int b(Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = i0 + -1;
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = 9;
                    if (i1 < 0) { block = 6; continue; }
                case 2:
                    i4 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i4 = i4 + -48;
                    if (i4 < 0) { block = 5; continue; }
                case 3:
                    if (i4 > i3) { block = 5; continue; }
                case 4:
                    i2 = i2 + i4;
                    i1 = i1 + -2;
                    block = 1; continue;
                case 5:
                    arg1 = api.o5.FormatException.a();
                    throw (Throwable) arg1;
                case 6:
                    i2 = i2 * 3;
                    i0 = i0 + -2;
                case 7:
                    if (i0 < 0) { block = 12; continue; }
                case 8:
                    i1 = ((api.java.lang.CharSequence) arg1).charAt(i0);
                    i1 = i1 + -48;
                    if (i1 < 0) { block = 11; continue; }
                case 9:
                    if (i1 > i3) { block = 11; continue; }
                case 10:
                    i2 = i2 + i1;
                    i0 = i0 + -2;
                    block = 7; continue;
                case 11:
                    arg1 = api.o5.FormatException.a();
                    throw (Throwable) arg1;
                case 12:
                    iA0 = 1000 - i2;
                    iA0 = iA0 % 10;
                    return iA0;
            }
        }
    }
}
