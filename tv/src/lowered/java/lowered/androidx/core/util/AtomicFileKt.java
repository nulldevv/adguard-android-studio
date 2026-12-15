package lowered.androidx.core.util;

/** AtomicFile.kt (androidx.core.util.AtomicFileKt) */
public final class AtomicFileKt {

    /** readBytes(Landroid/util/AtomicFile;)[B */
    public static Object readBytes(Object arg1) throws Throwable {
        arg1 = ((api.android.util.AtomicFile) arg1).readFully();
        return arg1;
    }

    /** readText(Landroid/util/AtomicFile;Ljava/nio/charset/Charset;)Ljava/lang/String; */
    public static Object readText(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.String.$allocate();
        arg1 = ((api.android.util.AtomicFile) arg1).readFully();
        ((api.java.lang.String) o0).$init(arg1, arg2);
        return o0;
    }

    /** readText$default(Landroid/util/AtomicFile;Ljava/nio/charset/Charset;ILjava/lang/Object;)Ljava/lang/String; */
    public static Object readText$default(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.V7.Charsets.b;
                case 2:
                    arg1 = api.androidx.core.util.AtomicFileKt.readText(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** tryWrite(Landroid/util/AtomicFile;Lkotlin/jvm/functions/Function1;)V */
    public static void tryWrite(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.util.AtomicFile) arg1).startWrite();
                    i1 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(i1);
                    ((api.android.util.AtomicFile) arg1).finishWrite(o0);
                    api.kotlin.jvm.internal.o.a(i1);
                    return;
                case 3:
                    arg2 = caughtError;
                    api.kotlin.jvm.internal.o.b(i1);
                    ((api.android.util.AtomicFile) arg1).failWrite(o0);
                    api.kotlin.jvm.internal.o.a(i1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** writeBytes(Landroid/util/AtomicFile;[B)V */
    public static void writeBytes(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.util.AtomicFile) arg1).startWrite();
                case 1:
                    try {
                        ((api.java.io.FileOutputStream) o0).write(arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.android.util.AtomicFile) arg1).finishWrite(o0);
                    return;
                case 3:
                    arg2 = caughtError;
                    ((api.android.util.AtomicFile) arg1).failWrite(o0);
                    throw (Throwable) arg2;
            }
        }
    }

    /** writeText(Landroid/util/AtomicFile;Ljava/lang/String;Ljava/nio/charset/Charset;)V */
    public static void writeText(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg2 = ((api.java.lang.String) arg2).getBytes(arg3);
        arg3 = "this as java.lang.String).getBytes(charset)";
        api.kotlin.jvm.internal.Intrinsics.e(arg2, arg3);
        api.androidx.core.util.AtomicFileKt.writeBytes(arg1, arg2);
        return;
    }

    /** writeText$default(Landroid/util/AtomicFile;Ljava/lang/String;Ljava/nio/charset/Charset;ILjava/lang/Object;)V */
    public static void writeText$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.V7.Charsets.b;
                case 2:
                    api.androidx.core.util.AtomicFileKt.writeText(arg1, arg2, arg3);
                    return;
            }
        }
    }
}
