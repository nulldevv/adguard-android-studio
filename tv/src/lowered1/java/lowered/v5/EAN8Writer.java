package lowered.v5;

/** EAN8Writer.java (v5.k) */
public final class EAN8Writer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.v5.UPCEANWriter) self).$init();
        return;
    }

    /** d(Ljava/lang/String;)[Z */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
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
                    o2 = "Requested contents should be 7 or 8 digits long, but got ";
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
                        block = 16; continue;
                    }
                case 8:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append(i0);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                case 9:
                    api.v5.OneDimensionalCodeWriter.c(arg1);
                    i0 = 67;
                    o0 = new boolean[i0];
                    o2 = api.v5.UPCEANReader.d;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    i2 = api.v5.OneDimensionalCodeWriter.b(o0, i3, o2, i4);
                    i5 = i3;
                case 10:
                    i6 = 3;
                    i7 = 10;
                    if (i5 > i6) { block = 12; continue; }
                case 11:
                    i6 = ((api.java.lang.String) arg1).charAt(i5);
                    i6 = api.java.lang.Character.digit(i6, i7);
                    o7 = api.v5.UPCEANReader.g;
                    o6 = ((Object[]) o7)[i6];
                    i6 = api.v5.OneDimensionalCodeWriter.b(o0, i2, o6, i3);
                    i2 = i2 + i6;
                    i5 = i5 + 1;
                    block = 10; continue;
                case 12:
                    o5 = api.v5.UPCEANReader.e;
                    i3 = api.v5.OneDimensionalCodeWriter.b(o0, i2, o5, i3);
                    i2 = i2 + i3;
                    i3 = 4;
                case 13:
                    if (i3 > i1) { block = 15; continue; }
                case 14:
                    i5 = ((api.java.lang.String) arg1).charAt(i3);
                    i5 = api.java.lang.Character.digit(i5, i7);
                    o6 = api.v5.UPCEANReader.g;
                    o5 = ((Object[]) o6)[i5];
                    i5 = api.v5.OneDimensionalCodeWriter.b(o0, i2, o5, i4);
                    i2 = i2 + i5;
                    i3 = i3 + 1;
                    block = 13; continue;
                case 15:
                    arg1 = api.v5.UPCEANReader.d;
                    api.v5.OneDimensionalCodeWriter.b(o0, i2, arg1, i4);
                    return o0;
                case 16:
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
        o0 = api.o5.BarcodeFormat.EAN_8;
        o0 = api.java.util.Collections.singleton(o0);
        return o0;
    }
}
