package lowered.androidx.core.content;

/** androidx.core.content.ContentResolverCompat */
public final class ContentResolverCompat {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** query(Landroid/content/ContentResolver;Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor; */
    public static Object query(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.android.content.ContentResolver) arg1).query(arg2, arg3, arg4, arg5, arg6, arg7);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    iA1 = (arg1 instanceof api.android.os.OperationCanceledException ? 1 : 0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.androidx.core.os.OperationCanceledException.$allocate();
                    ((api.androidx.core.os.OperationCanceledException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    throw (Throwable) arg1;
            }
        }
    }

    /** query(Landroid/content/ContentResolver;Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroidx/core/os/CancellationSignal;)Landroid/database/Cursor; */
    public static Object query$2(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg7 == null) { block = 3; continue; }
                case 1:
                    arg7 = ((api.androidx.core.os.CancellationSignal) arg7).getCancellationSignalObject();
                    arg7 = bridge.Runtime.cast(arg7, api.android.os.CancellationSignal.class);
                case 2:
                    o6 = arg7;
                    block = 4; continue;
                case 3:
                    iA6 = 0;
                    arg7 = null;
                    block = 2; continue;
                case 4:
                    o0 = arg1;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = arg4;
                    o4 = arg5;
                    o5 = arg6;
                    arg1 = api.androidx.core.content.ContentResolverCompat.query(o0, o1, o2, o3, o4, o5, o6);
                    return arg1;
            }
        }
    }
}
