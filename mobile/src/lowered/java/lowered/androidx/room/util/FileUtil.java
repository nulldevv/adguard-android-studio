package lowered.androidx.room.util;

/** androidx.room.util.FileUtil */
public final class FileUtil {

    /** copy(Ljava/nio/channels/ReadableByteChannel;Ljava/nio/channels/FileChannel;)V */
    public static void copy(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        long l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "input";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "output";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    l3 = 0L;
                    l5 = 9223372036854775807L;
                    o1 = arg2;
                    o2 = arg1;
                case 1:
                    try {
                        ((api.java.nio.channels.FileChannel) o1).transferFrom(o2, l3, l5);
                        i0 = 0;
                        o0 = null;
                        ((api.java.nio.channels.FileChannel) arg2).force(i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.java.nio.channels.Channel) arg1).close();
                    ((api.java.nio.channels.spi.AbstractInterruptibleChannel) arg2).close();
                    return;
                case 3:
                    o0 = caughtError;
                    ((api.java.nio.channels.Channel) arg1).close();
                    ((api.java.nio.channels.spi.AbstractInterruptibleChannel) arg2).close();
                    throw (Throwable) o0;
            }
        }
    }
}
