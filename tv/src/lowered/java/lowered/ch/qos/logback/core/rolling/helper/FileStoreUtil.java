package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.FileStoreUtil */
public final class FileStoreUtil {
    public static final String FILES_CLASS_STR = "java.nio.file.Files";
    public static final String PATH_CLASS_STR = "java.nio.file.Path";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** areOnSameFileStore(Ljava/io/File;Ljava/io/File;)Z */
    public static int areOnSameFileStore(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i4 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.io.File) arg1).exists();
                    o1 = "] does not exist.";
                    o2 = "File [";
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.io.File) arg2).exists();
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    try {
                        o0 = api.java.nio.file.Path.class;
                        o1 = "java.nio.file.Files";
                        o1 = api.java.lang.Class.forName(o1);
                        o2 = api.java.io.File.class;
                        o3 = "toPath";
                        i4 = 0;
                        o4 = null;
                        o2 = ((api.java.lang.Class) o2).getMethod(o3, o4);
                        o3 = "getFileStore";
                        o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
                        o0 = ((api.java.lang.Class) o1).getMethod(o3, o0);
                        o1 = ((api.java.lang.reflect.Method) o2).invoke(arg1, o4);
                        o2 = ((api.java.lang.reflect.Method) o2).invoke(arg2, o4);
                        o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1};
                        o1 = ((api.java.lang.reflect.Method) o0).invoke(o4, o1);
                        o2 = new api.java.lang.Object[] {(api.java.lang.Object) o2};
                        o0 = ((api.java.lang.reflect.Method) o0).invoke(o4, o2);
                        iA0 = ((api.java.lang.Object) o1).$equals(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return iA0;
                case 4:
                    o0 = caughtError;
                    o1 = api.ch.qos.logback.core.rolling.RolloverFailure.$allocate();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to check file store equality for [";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg1);
                    arg1 = "] and [";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append$2(arg2);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.rolling.RolloverFailure) o1).$init(arg1, o0);
                    throw (Throwable) o1;
                case 5:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 6:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }
}
