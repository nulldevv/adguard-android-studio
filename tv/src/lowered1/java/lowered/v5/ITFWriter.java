package lowered.v5;

/** ITFWriter.java (v5.m) */
public final class ITFWriter {
    /** [I */
    public static int[] b;
    /** [I */
    public static int[] c;
    /** [[I */
    public static int[][] d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        o1 = new int[] {i0, i0, i0, i0};
        api.v5.ITFWriter.b = o1;
        i1 = 3;
        o2 = new int[] {i1, i0, i0};
        api.v5.ITFWriter.c = o2;
        o3 = new int[] {i0, i0, i1, i1, i0};
        o4 = new int[] {i1, i0, i0, i0, i1};
        o5 = new int[] {i0, i1, i0, i0, i1};
        o6 = new int[] {i1, i1, i0, i0, i0};
        o7 = new int[] {i0, i0, i1, i0, i1};
        o8 = new int[] {i1, i0, i1, i0, i0};
        o9 = new int[] {i0, i1, i1, i0, i0};
        o10 = new int[] {i0, i0, i0, i1, i1};
        o11 = new int[] {i1, i0, i0, i1, i0};
        o12 = new int[] {i0, i1, i0, i1, i0};
        o0 = new int[][] {(int[]) o3, (int[]) o4, (int[]) o5, (int[]) o6, (int[]) o7, (int[]) o8, (int[]) o9, (int[]) o10, (int[]) o11, (int[]) o12};
        api.v5.ITFWriter.d = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.v5.OneDimensionalCodeWriter) self).$init();
        return;
    }

    /** d(Ljava/lang/String;)[Z */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = i0 % 2;
                    if (i1 != 0) { block = 10; continue; }
                case 1:
                    i1 = 80;
                    if (i0 > i1) { block = 9; continue; }
                case 2:
                    api.v5.OneDimensionalCodeWriter.c(arg1);
                    i1 = i0 * 9;
                    i1 = i1 + 9;
                    o1 = new boolean[i1];
                    o2 = api.v5.ITFWriter.b;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    i2 = api.v5.OneDimensionalCodeWriter.b(o1, i3, o2, i4);
                    i5 = i3;
                case 3:
                    if (i5 >= i0) { block = 8; continue; }
                case 4:
                    i6 = ((api.java.lang.String) arg1).charAt(i5);
                    i7 = 10;
                    i6 = api.java.lang.Character.digit(i6, i7);
                    i8 = i5 + 1;
                    i8 = ((api.java.lang.String) arg1).charAt(i8);
                    i8 = api.java.lang.Character.digit(i8, i7);
                    o7 = new int[i7];
                    i9 = i3;
                case 5:
                    i10 = 5;
                    if (i9 >= i10) { block = 7; continue; }
                case 6:
                    i10 = i9 * 2;
                    o11 = api.v5.ITFWriter.d;
                    o12 = ((Object[]) o11)[i6];
                    i12 = ((int[]) o12)[i9];
                    ((int[]) o7)[i10] = i12;
                    i10 = i10 + i4;
                    o11 = ((Object[]) o11)[i8];
                    i11 = ((int[]) o11)[i9];
                    ((int[]) o7)[i10] = i11;
                    i9 = i9 + 1;
                    block = 5; continue;
                case 7:
                    i6 = api.v5.OneDimensionalCodeWriter.b(o1, i2, o7, i4);
                    i2 = i2 + i6;
                    i5 = i5 + 2;
                    block = 3; continue;
                case 8:
                    arg1 = api.v5.ITFWriter.c;
                    api.v5.OneDimensionalCodeWriter.b(o1, i2, arg1, i4);
                    return o1;
                case 9:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Requested contents should be less than 80 digits long, but got ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 10:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "The length of the input should be even";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o5.BarcodeFormat.ITF;
        o0 = api.java.util.Collections.singleton(o0);
        return o0;
    }
}
