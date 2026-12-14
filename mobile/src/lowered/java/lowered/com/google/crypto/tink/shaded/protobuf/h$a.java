package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.h$a */
public final class h$a {
    public int e;
    public int i;
    /** Lcom/google/crypto/tink/shaded/protobuf/h; */
    public Object j;

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/h;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        ((api.com.google.crypto.tink.shaded.protobuf.h$a) self).j = arg1;
        ((api.com.google.crypto.tink.shaded.protobuf.h$c) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.h$a) self).e = i0;
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.h) arg1).size();
        ((api.com.google.crypto.tink.shaded.protobuf.h$a) self).i = iA1;
        return;
    }

    /** hasNext()Z */
    public static int hasNext(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.h$a) self).e;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.h$a) self).i;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** nextByte()B */
    public static int nextByte(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.h$a) self).e;
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.h$a) self).i;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    i1 = i0 + 1;
                    ((api.com.google.crypto.tink.shaded.protobuf.h$a) self).e = i1;
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.h$a) self).j;
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.h) o1).k(i0);
                    return i0;
                case 2:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    ((api.java.util.NoSuchElementException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }
}
