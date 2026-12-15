package lowered.v5;

/** CodaBarWriter.java (v5.b) */
public final class CodaBarWriter {
    /** [C */
    public static char[] b;
    /** [C */
    public static char[] c;
    /** [C */
    public static char[] d;
    public static char e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        i0 = 4;
        o1 = new char[i0];
        ((char[]) o1)[0] = (char) 65;
        ((char[]) o1)[1] = (char) 66;
        ((char[]) o1)[2] = (char) 67;
        ((char[]) o1)[3] = (char) 68;
        api.v5.CodaBarWriter.b = o1;
        o2 = new char[i0];
        ((char[]) o2)[0] = (char) 84;
        ((char[]) o2)[1] = (char) 78;
        ((char[]) o2)[2] = (char) 42;
        ((char[]) o2)[3] = (char) 69;
        api.v5.CodaBarWriter.c = o2;
        o0 = new char[i0];
        ((char[]) o0)[0] = (char) 47;
        ((char[]) o0)[1] = (char) 58;
        ((char[]) o0)[2] = (char) 43;
        ((char[]) o0)[3] = (char) 46;
        api.v5.CodaBarWriter.d = o0;
        i0 = 0;
        o0 = null;
        i0 = ((char[]) o1)[i0];
        api.v5.CodaBarWriter.e = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.v5.OneDimensionalCodeWriter) self).$init();
        return;
    }

    /** d(Ljava/lang/String;)[Z */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = api.v5.CodaBarWriter.e;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 13; continue;
                case 2:
                    i0 = ((api.java.lang.String) arg1).charAt(i2);
                    i0 = api.java.lang.Character.toUpperCase(i0);
                    i1 = ((api.java.lang.String) arg1).length();
                    i1 = i1 - i3;
                    i1 = ((api.java.lang.String) arg1).charAt(i1);
                    i1 = api.java.lang.Character.toUpperCase(i1);
                    o4 = api.v5.CodaBarWriter.b;
                    i5 = api.v5.CodaBarReader.a(o4, i0);
                    i4 = api.v5.CodaBarReader.a(o4, i1);
                    o6 = api.v5.CodaBarWriter.c;
                    i0 = api.v5.CodaBarReader.a(o6, i0);
                    i1 = api.v5.CodaBarReader.a(o6, i1);
                    o6 = "Invalid start/end guards: ";
                    if (i5 == 0) { block = 6; continue; }
                case 3:
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    block = 13; continue;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o6);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    block = 13; continue;
                case 9:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o6);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 10:
                    if (i4 != 0) { block = 54; continue; }
                case 11:
                    if (i1 != 0) { block = 54; continue; }
                case 12:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = api.v5.CodaBarWriter.e;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 13:
                    i0 = 20;
                    i1 = i3;
                case 14:
                    i4 = ((api.java.lang.String) arg1).length();
                    i4 = i4 - i3;
                    if (i1 >= i4) { block = 24; continue; }
                case 15:
                    i4 = ((api.java.lang.String) arg1).charAt(i1);
                    i4 = api.java.lang.Character.isDigit(i4);
                    if (i4 != 0) { block = 22; continue; }
                case 16:
                    i4 = ((api.java.lang.String) arg1).charAt(i1);
                    i5 = 45;
                    if (i4 == i5) { block = 22; continue; }
                case 17:
                    i4 = ((api.java.lang.String) arg1).charAt(i1);
                    i5 = 36;
                    if (i4 != i5) { block = 19; continue; }
                case 18:
                    block = 22; continue;
                case 19:
                    o4 = api.v5.CodaBarWriter.d;
                    i5 = ((api.java.lang.String) arg1).charAt(i1);
                    i4 = api.v5.CodaBarReader.a(o4, i5);
                    if (i4 == 0) { block = 21; continue; }
                case 20:
                    i0 = i0 + 10;
                    block = 23; continue;
                case 21:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot encode : \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    iA1 = ((api.java.lang.String) arg1).charAt(i1);
                    ((api.java.lang.StringBuilder) o2).append$2(iA1);
                    iA1 = 39;
                    ((api.java.lang.StringBuilder) o2).append$2(iA1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 22:
                    i0 = i0 + 9;
                case 23:
                    i1 = i1 + 1;
                    block = 14; continue;
                case 24:
                    i1 = ((api.java.lang.String) arg1).length();
                    i1 = i1 - i3;
                    i0 = i0 + i1;
                    o0 = new boolean[i0];
                    i1 = i2;
                    i4 = i1;
                case 25:
                    i5 = ((api.java.lang.String) arg1).length();
                    if (i1 >= i5) { block = 53; continue; }
                case 26:
                    i5 = ((api.java.lang.String) arg1).charAt(i1);
                    i5 = api.java.lang.Character.toUpperCase(i5);
                    if (i1 == 0) { block = 28; continue; }
                case 27:
                    i6 = ((api.java.lang.String) arg1).length();
                    i6 = i6 - i3;
                    if (i1 != i6) { block = 37; continue; }
                case 28:
                    i6 = 42;
                    if (i5 == i6) { block = 36; continue; }
                case 29:
                    i6 = 69;
                    if (i5 == i6) { block = 35; continue; }
                case 30:
                    i6 = 78;
                    if (i5 == i6) { block = 34; continue; }
                case 31:
                    i6 = 84;
                    if (i5 == i6) { block = 33; continue; }
                case 32:
                    block = 37; continue;
                case 33:
                    i5 = 65;
                    block = 37; continue;
                case 34:
                    i5 = 66;
                    block = 37; continue;
                case 35:
                    i5 = 68;
                    block = 37; continue;
                case 36:
                    i5 = 67;
                case 37:
                    i6 = i2;
                case 38:
                    o7 = api.v5.CodaBarReader.d;
                    i8 = java.lang.reflect.Array.getLength(o7);
                    if (i6 >= i8) { block = 42; continue; }
                case 39:
                    i7 = ((char[]) o7)[i6];
                    if (i5 != i7) { block = 41; continue; }
                case 40:
                    o5 = api.v5.CodaBarReader.e;
                    i5 = ((int[]) o5)[i6];
                    block = 43; continue;
                case 41:
                    i6 = i6 + 1;
                    block = 38; continue;
                case 42:
                    i5 = i2;
                case 43:
                    i6 = i2;
                    i8 = i6;
                    i7 = i3;
                case 44:
                    i9 = 7;
                    if (i6 >= i9) { block = 50; continue; }
                case 45:
                    ((byte[]) o0)[i4] = (byte) i7;
                    i4 = i4 + 1;
                    i9 = 6 - i6;
                    i9 = i5 >> i9;
                    i9 = i9 & i3;
                    if (i9 == 0) { block = 49; continue; }
                case 46:
                    if (i8 != i3) { block = 48; continue; }
                case 47:
                    block = 49; continue;
                case 48:
                    i8 = i8 + 1;
                    block = 44; continue;
                case 49:
                    i7 = i7 ^ 1;
                    i6 = i6 + 1;
                    i8 = i2;
                    block = 44; continue;
                case 50:
                    i5 = ((api.java.lang.String) arg1).length();
                    i5 = i5 - i3;
                    if (i1 >= i5) { block = 52; continue; }
                case 51:
                    ((byte[]) o0)[i4] = (byte) i2;
                    i4 = i4 + 1;
                case 52:
                    i1 = i1 + 1;
                    block = 25; continue;
                case 53:
                    return o0;
                case 54:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o6);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o5.BarcodeFormat.CODABAR;
        o0 = api.java.util.Collections.singleton(o0);
        return o0;
    }
}
