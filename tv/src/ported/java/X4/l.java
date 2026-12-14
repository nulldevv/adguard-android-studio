package X4;

/** KeyTemplate.java */
public final class l {
    public final k5.G a;

    public l(k5.G item) {
        this.a = item;
    }

    public static X4.l a(String text, byte[] array, X4.l$b item) {
        k5.G$b item2 = k5.G.d0();
        k5.G$b item3 = item2.z(text);
        com.google.crypto.tink.shaded.protobuf.h item4 = com.google.crypto.tink.shaded.protobuf.h.e(array);
        k5.G$b item5 = item3.A(item4);
        k5.O item6 = X4.l.c(item);
        k5.G$b item7 = item5.y(item6);
        com.google.crypto.tink.shaded.protobuf.y item8 = ((com.google.crypto.tink.shaded.protobuf.y$a) item7).n();
        k5.G item9 = (k5.G) item8;
        return new X4.l(item9);
    }

    public static k5.O c(X4.l$b item) {
        int[] array = X4.l$a.b;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return k5.O.TINK;
        }
        if (value2 == 2) {
            return k5.O.LEGACY;
        }
        if (value2 == 3) {
            return k5.O.RAW;
        }
        if (value2 != 4) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Unknown output prefix type");
            throw illegalArgumentException;
        }
        return k5.O.CRUNCHY;
    }

    public k5.G b() {
        return this.a;
    }
}
