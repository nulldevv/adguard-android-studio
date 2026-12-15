package lowered.v5;

/** EAN13Writer.java (v5.j) */
public final class EAN13Writer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.v5.UPCEANWriter) self).$init();
        return;
    }

    /** d(Ljava/lang/String;)[Z */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 12;
                    if (i0 == i1) { block = 7; continue; }
                case 1:
                    i2 = 13;
                    if (i0 != i2) { block = 6; continue; }
                case 2:
                    try {
                        i0 = api.v5.UPCEANReader.a(arg1);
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
                    o2 = "Requested contents should be 12 or 13 digits long, but got ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    try {
                        i0 = api.v5.UPCEANReader.b(arg1);
                    } catch (caught.o5.FormatException error) {
                        caughtError = error;
                        block = 18; continue;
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
                    o4 = api.v5.EAN13Reader.j;
                    i2 = ((int[]) o4)[i2];
                    i4 = 95;
                    o4 = new boolean[i4];
                    o5 = api.v5.UPCEANReader.d;
                    i6 = 1;
                    i5 = api.v5.OneDimensionalCodeWriter.b(o4, i0, o5, i6);
                    i7 = i6;
                case 10:
                    i8 = 6;
                    if (i7 > i8) { block = 14; continue; }
                case 11:
                    i8 = ((api.java.lang.String) arg1).charAt(i7);
                    i8 = api.java.lang.Character.digit(i8, i3);
                    i9 = 6 - i7;
                    i9 = i2 >> i9;
                    i9 = i9 & i6;
                    if (i9 != i6) { block = 13; continue; }
                case 12:
                    i8 = i8 + 10;
                case 13:
                    o9 = api.v5.UPCEANReader.h;
                    o8 = ((Object[]) o9)[i8];
                    i8 = api.v5.OneDimensionalCodeWriter.b(o4, i5, o8, i0);
                    i5 = i5 + i8;
                    i7 = i7 + 1;
                    block = 10; continue;
                case 14:
                    o2 = api.v5.UPCEANReader.e;
                    i0 = api.v5.OneDimensionalCodeWriter.b(o4, i5, o2, i0);
                    i5 = i5 + i0;
                    i0 = 7;
                case 15:
                    if (i0 > i1) { block = 17; continue; }
                case 16:
                    i2 = ((api.java.lang.String) arg1).charAt(i0);
                    i2 = api.java.lang.Character.digit(i2, i3);
                    o7 = api.v5.UPCEANReader.g;
                    o2 = ((Object[]) o7)[i2];
                    i2 = api.v5.OneDimensionalCodeWriter.b(o4, i5, o2, i6);
                    i5 = i5 + i2;
                    i0 = i0 + 1;
                    block = 15; continue;
                case 17:
                    arg1 = api.v5.UPCEANReader.d;
                    api.v5.OneDimensionalCodeWriter.b(o4, i5, arg1, i6);
                    return o4;
                case 18:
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
        o0 = api.o5.BarcodeFormat.EAN_13;
        o0 = api.java.util.Collections.singleton(o0);
        return o0;
    }
}
