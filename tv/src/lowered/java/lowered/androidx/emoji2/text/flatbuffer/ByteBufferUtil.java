package lowered.androidx.emoji2.text.flatbuffer;

/** ByteBufferUtil.java (androidx.emoji2.text.flatbuffer.ByteBufferUtil) */
public final class ByteBufferUtil {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getSizePrefix(Ljava/nio/ByteBuffer;)I */
    public static int getSizePrefix(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        i0 = ((api.java.nio.Buffer) arg1).position();
        iA0 = ((api.java.nio.ByteBuffer) arg1).getInt(i0);
        return iA0;
    }

    /** removeSizePrefix(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer; */
    public static Object removeSizePrefix(Object arg1) throws Throwable {
        int i0 = 0;
        arg1 = ((api.java.nio.ByteBuffer) arg1).duplicate();
        i0 = ((api.java.nio.Buffer) arg1).position();
        i0 = i0 + 4;
        ((api.java.nio.ByteBuffer) arg1).position(i0);
        return arg1;
    }
}
