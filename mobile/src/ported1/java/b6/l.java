package b6;

/** KeyTemplate.java */
public final class l {
    public final o6.G a;

    public l(o6.G item) {
        this.a = item;
    }

    public static b6.l a(String text, byte[] array, b6.l$b item) {
        o6.G$b item2 = o6.G.d0();
        o6.G$b item3 = item2.z(text);
        com.google.crypto.tink.shaded.protobuf.h item4 = com.google.crypto.tink.shaded.protobuf.h.e(array);
        o6.G$b item5 = item3.A(item4);
        o6.O item6 = b6.l.c(item);
        o6.G$b item7 = item5.y(item6);
        com.google.crypto.tink.shaded.protobuf.y item8 = ((com.google.crypto.tink.shaded.protobuf.y$a) item7).n();
        o6.G item9 = (o6.G) item8;
        return new b6.l(item9);
    }

    public static o6.O c(b6.l$b item) {
        int[] array = b6.l$a.b;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            return o6.O.TINK;
        }
        if (value2 == 2) {
            return o6.O.LEGACY;
        }
        if (value2 == 3) {
            return o6.O.RAW;
        }
        if (value2 != 4) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Unknown output prefix type");
            throw illegalArgumentException;
        }
        return o6.O.CRUNCHY;
    }

    public o6.G b() {
        return this.a;
    }
}
