package lowered.v5;

/** UPCEWriter.java (v5.w) */
public final class UPCEWriter {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.v5.UPCEANWriter) self).$init();
        return;
    }

    /** d(Ljava/lang/String;)[Z */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 7;
                    if (i0 == i1) { block = 7; continue; }
                case 1:
                    i2 = 8;
                    if (i0 != i2) { block = 6; continue; }
                case 2:
                    try {
                        o0 = api.v5.UPCEReader.c(arg1);
                        i0 = api.v5.UPCEANReader.a(o0);
                        if (i0 == 0) { block = 4; continue; }
                    } catch (caught.o5.FormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        block = 9; continue;
                    } catch (caught.o5.FormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        arg1 = api.java.lang.IllegalArgumentException.$allocate();
                        o0 = "Contents do not pass checksum";
                        ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                        throw (Throwable) arg1;
                    } catch (caught.o5.FormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Illegal contents";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Requested contents should be 7 or 8 digits long, but got ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    try {
                        o0 = api.v5.UPCEReader.c(arg1);
                        i0 = api.v5.UPCEANReader.b(o0);
                    } catch (caught.o5.FormatException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 8:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                case 9:
                    api.v5.OneDimensionalCodeWriter.c(arg1);
                    i0 = 0;
                    o0 = null;
                    i2 = ((api.java.lang.String) arg1).charAt(i0);
                    i3 = 10;
                    i2 = api.java.lang.Character.digit(i2, i3);
                    i4 = 1;
                    if (i2 == 0) { block = 13; continue; }
                case 10:
                    if (i2 != i4) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Number system must be 0 or 1";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 13:
                    i1 = ((api.java.lang.String) arg1).charAt(i1);
                    i1 = api.java.lang.Character.digit(i1, i3);
                    o5 = api.v5.UPCEReader.k;
                    o2 = ((Object[]) o5)[i2];
                    i1 = ((int[]) o2)[i1];
                    i2 = 51;
                    o2 = new boolean[i2];
                    o5 = api.v5.UPCEANReader.d;
                    i5 = api.v5.OneDimensionalCodeWriter.b(o2, i0, o5, i4);
                    i6 = i4;
                case 14:
                    i7 = 6;
                    if (i6 > i7) { block = 18; continue; }
                case 15:
                    i7 = ((api.java.lang.String) arg1).charAt(i6);
                    i7 = api.java.lang.Character.digit(i7, i3);
                    i8 = 6 - i6;
                    i8 = i1 >> i8;
                    i8 = i8 & i4;
                    if (i8 != i4) { block = 17; continue; }
                case 16:
                    i7 = i7 + 10;
                case 17:
                    o8 = api.v5.UPCEANReader.h;
                    o7 = ((Object[]) o8)[i7];
                    i7 = api.v5.OneDimensionalCodeWriter.b(o2, i5, o7, i0);
                    i5 = i5 + i7;
                    i6 = i6 + 1;
                    block = 14; continue;
                case 18:
                    arg1 = api.v5.UPCEANReader.f;
                    api.v5.OneDimensionalCodeWriter.b(o2, i5, arg1, i0);
                    return o2;
                case 19:
                    arg1 = caughtError;
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init$2(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.o5.BarcodeFormat.UPC_E;
        o0 = api.java.util.Collections.singleton(o0);
        return o0;
    }
}
