package lowered.com.google.crypto.tink.shaded.protobuf;

/** ByteString.java (com.google.crypto.tink.shaded.protobuf.h$b) */
public final class ByteString$b {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lcom/google/crypto/tink/shaded/protobuf/h;Lcom/google/crypto/tink/shaded/protobuf/h;)I */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).m();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg2).m();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 3:
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$g) o0).nextByte();
                    i2 = api.com.google.crypto.tink.shaded.protobuf.ByteString.a(i2);
                    o2 = api.java.lang.Integer.valueOf(i2);
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$g) o1).nextByte();
                    i3 = api.com.google.crypto.tink.shaded.protobuf.ByteString.a(i3);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    i2 = ((api.java.lang.Integer) o2).compareTo(o3);
                    if (i2 == 0) { block = 1; continue; }
                case 4:
                    return i2;
                case 5:
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).size();
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    iA2 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg2).size();
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    iA1 = ((api.java.lang.Integer) arg1).compareTo(arg2);
                    return iA1;
            }
        }
    }

    /** compare(Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int compare(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString$b) self).a(arg1, arg2);
        return iA1;
    }
}
