package lowered.ch.qos.logback.core.util;

/** ch.qos.logback.core.util.CloseUtil */
public final class CloseUtil {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** closeQuietly(Ljava/io/Closeable;)V */
    public static void closeQuietly(Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        ((api.java.io.Closeable) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return;
            }
        }
    }

    /** closeQuietly(Ljava/net/ServerSocket;)V */
    public static void closeQuietly$2(Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        ((api.java.net.ServerSocket) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return;
            }
        }
    }

    /** closeQuietly(Ljava/net/Socket;)V */
    public static void closeQuietly$3(Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        ((api.java.net.Socket) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return;
            }
        }
    }
}
