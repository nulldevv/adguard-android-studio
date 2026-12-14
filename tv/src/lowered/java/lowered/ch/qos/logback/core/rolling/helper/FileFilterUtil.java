package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.FileFilterUtil */
public final class FileFilterUtil {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** afterLastSlash(Ljava/lang/String;)Ljava/lang/String; */
    public static Object afterLastSlash(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 47;
                    i0 = ((api.java.lang.String) arg1).lastIndexOf(i0);
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = i0 + 1;
                    arg1 = ((api.java.lang.String) arg1).substring(i0);
                    return arg1;
            }
        }
    }

    /** extractCounter(Ljava/io/File;Ljava/lang/String;)I */
    public static int extractCounter(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.regex.Pattern.compile(arg2);
                    arg1 = ((api.java.io.File) arg1).getName();
                    o0 = ((api.java.util.regex.Pattern) o0).matcher(arg1);
                    i1 = ((api.java.util.regex.Matcher) o0).matches();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    arg1 = ((api.java.util.regex.Matcher) o0).group(iA0);
                    arg1 = api.java.lang.Integer.valueOf(arg1);
                    iA0 = ((api.java.lang.Integer) arg1).intValue();
                    return iA0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The regex [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = "] should match [";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** filesInFolderMatchingStemRegex(Ljava/io/File;Ljava/lang/String;)[Ljava/io/File; */
    public static Object filesInFolderMatchingStemRegex(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = new api.java.io.File[i0];
                    return arg1;
                case 2:
                    i1 = ((api.java.io.File) arg1).exists();
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    i1 = ((api.java.io.File) arg1).isDirectory();
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o0 = api.ch.qos.logback.core.rolling.helper.FileFilterUtil$1.$allocate();
                    ((api.ch.qos.logback.core.rolling.helper.FileFilterUtil$1) o0).$init(arg2);
                    arg1 = ((api.java.io.File) arg1).listFiles(o0);
                    return arg1;
                case 6:
                    arg1 = new api.java.io.File[i0];
                    return arg1;
            }
        }
    }

    /** findHighestCounter([Ljava/io/File;Ljava/lang/String;)I */
    public static int findHighestCounter(Object arg1, Object arg2) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = -2147483648;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    i3 = api.ch.qos.logback.core.rolling.helper.FileFilterUtil.extractCounter(o3, arg2);
                    if (i1 >= i3) { block = 4; continue; }
                case 3:
                    i1 = i3;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** slashify(Ljava/lang/String;)Ljava/lang/String; */
    public static Object slashify(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = 92;
        i1 = 47;
        arg1 = ((api.java.lang.String) arg1).replace(i0, i1);
        return arg1;
    }
}
