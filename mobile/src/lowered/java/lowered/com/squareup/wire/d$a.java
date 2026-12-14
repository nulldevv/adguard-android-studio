package lowered.com.squareup.wire;

/** com.squareup.wire.d$a */
public final class d$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.squareup.wire.d$a) self).$init();
        return;
    }

    /** a(I)Lcom/squareup/wire/d; */
    public static Object a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 8; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 7; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 == i0) { block = 6; continue; }
                case 3:
                    i0 = 5;
                    if (arg1 != i0) { block = 5; continue; }
                case 4:
                    oA1 = api.com.squareup.wire.d.FIXED32;
                    block = 9; continue;
                case 5:
                    o0 = api.java.net.ProtocolException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unexpected FieldEncoding: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.net.ProtocolException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 6:
                    oA1 = api.com.squareup.wire.d.LENGTH_DELIMITED;
                    block = 9; continue;
                case 7:
                    oA1 = api.com.squareup.wire.d.FIXED64;
                    block = 9; continue;
                case 8:
                    oA1 = api.com.squareup.wire.d.VARINT;
                case 9:
                    return oA1;
            }
        }
    }
}
