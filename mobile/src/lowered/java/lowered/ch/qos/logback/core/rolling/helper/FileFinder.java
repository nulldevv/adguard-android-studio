package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.FileFinder */
public final class FileFinder {
    public static final String REGEX_MARKER_END = "(?:\uffff)?";
    public static final String REGEX_MARKER_START = "(?:\ufffe)?";
    /** Lch/qos/logback/core/rolling/helper/FileProvider; */
    public Object fileProvider;

    /** <init>(Lch/qos/logback/core/rolling/helper/FileProvider;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).fileProvider = arg1;
        return;
    }

    /** findDirs(Ljava/util/List;Ljava/util/List;ILjava/util/List;)V */
    public static void findDirs(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    i0 = i0 + -1;
                    if (arg3 < i0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.java.util.List) arg2).get(arg3);
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.rolling.helper.PathPart.class);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 3:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.io.File.class);
                    o2 = ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).fileProvider;
                    i2 = ((api.ch.qos.logback.core.rolling.helper.FileProvider) o2).isDirectory(o1);
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    i2 = ((api.ch.qos.logback.core.rolling.helper.PathPart) o0).matches(o1);
                    if (i2 == 0) { block = 3; continue; }
                case 6:
                    ((api.java.util.List) arg4).add(o1);
                    o2 = ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).fileProvider;
                    i3 = 0;
                    o3 = null;
                    o1 = ((api.ch.qos.logback.core.rolling.helper.FileProvider) o2).listFiles(o1, o3);
                    o1 = api.java.util.Arrays.asList(o1);
                    i2 = arg3 + 1;
                    ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).findDirs(o1, arg2, i2, arg4);
                    block = 3; continue;
                case 7:
                    return;
            }
        }
    }

    /** findFiles(Ljava/util/List;Ljava/util/List;I)Ljava/util/List; */
    public static Object findFiles(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.util.List) arg2).get(arg3);
                    o1 = bridge.Runtime.cast(o1, api.ch.qos.logback.core.rolling.helper.PathPart.class);
                    i2 = ((api.java.util.List) arg2).size();
                    i2 = i2 + -1;
                    arg1 = ((api.java.util.List) arg1).iterator();
                    if (arg3 < i2) { block = 5; continue; }
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 4; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.io.File.class);
                    arg3 = ((api.ch.qos.logback.core.rolling.helper.PathPart) o1).matches(arg2);
                    if (arg3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.List) o0).add(arg2);
                    block = 1; continue;
                case 4:
                    return o0;
                case 5:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.io.File.class);
                    o3 = ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).fileProvider;
                    i3 = ((api.ch.qos.logback.core.rolling.helper.FileProvider) o3).isDirectory(o2);
                    if (i3 == 0) { block = 5; continue; }
                case 7:
                    i3 = ((api.ch.qos.logback.core.rolling.helper.PathPart) o1).matches(o2);
                    if (i3 == 0) { block = 5; continue; }
                case 8:
                    o3 = ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).fileProvider;
                    i4 = 0;
                    o4 = null;
                    o2 = ((api.ch.qos.logback.core.rolling.helper.FileProvider) o3).listFiles(o2, o4);
                    o2 = api.java.util.Arrays.asList(o2);
                    i3 = arg3 + 1;
                    o2 = ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).findFiles(o2, arg2, i3);
                    ((api.java.util.List) o0).addAll(o2);
                    block = 5; continue;
                case 9:
                    return o0;
            }
        }
    }

    /** regexEscapePath(Ljava/lang/String;)Ljava/lang/String; */
    public static Object regexEscapePath(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.separator;
                    i1 = ((api.java.lang.String) arg1).contains(o0);
                    o2 = "(?:\uffff)?";
                    o3 = "(?:\ufffe)?";
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    arg1 = ((api.java.lang.String) arg1).split(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 >= i1) { block = 6; continue; }
                case 3:
                    o1 = ((Object[]) arg1)[i0];
                    i1 = ((api.java.lang.String) o1).length();
                    if (i1 <= 0) { block = 5; continue; }
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o4 = ((Object[]) arg1)[i0];
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((Object[]) arg1)[i0] = o1;
                case 5:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 6:
                    o0 = api.java.io.File.separator;
                    arg1 = api.android.text.TextUtils.join$2(o0, arg1);
                    return arg1;
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** toAbsolutePaths(Ljava/util/List;)Ljava/util/List; */
    public static Object toAbsolutePaths(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.io.File.class);
                    o1 = ((api.java.io.File) o1).getAbsolutePath();
                    ((api.java.util.List) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** unescapePath(Ljava/lang/String;)Ljava/lang/String; */
    public static Object unescapePath(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "(?:\ufffe)?";
        o1 = "";
        arg1 = ((api.java.lang.String) arg1).replace(o0, o1);
        o0 = "(?:\uffff)?";
        arg1 = ((api.java.lang.String) arg1).replace(o0, o1);
        return arg1;
    }

    /** findDirs(Ljava/lang/String;)Ljava/util/List; */
    public static Object findDirs$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        arg1 = ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).splitPath(arg1);
        i0 = 0;
        o0 = null;
        o0 = ((api.java.util.List) arg1).get(i0);
        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.rolling.helper.PathPart.class);
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        o2 = ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).fileProvider;
        o0 = ((api.ch.qos.logback.core.rolling.helper.PathPart) o0).listFiles(o2);
        i2 = 1;
        ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).findDirs(o0, arg1, i2, o1);
        arg1 = ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).toAbsolutePaths(o1);
        return arg1;
    }

    /** findFiles(Ljava/lang/String;)Ljava/util/List; */
    public static Object findFiles$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        arg1 = ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).splitPath(arg1);
        i0 = 0;
        o0 = null;
        o0 = ((api.java.util.List) arg1).get(i0);
        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.rolling.helper.PathPart.class);
        o1 = ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).fileProvider;
        o0 = ((api.ch.qos.logback.core.rolling.helper.PathPart) o0).listFiles(o1);
        i1 = 1;
        arg1 = ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).findFiles(o0, arg1, i1);
        arg1 = ((api.ch.qos.logback.core.rolling.helper.FileFinder) self).toAbsolutePaths(arg1);
        return arg1;
    }

    /** splitPath(Ljava/lang/String;)Ljava/util/List; */
    public static Object splitPath(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = api.java.io.File.separator;
                    arg1 = ((api.java.lang.String) arg1).split(o2);
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i4 >= i2) { block = 12; continue; }
                case 2:
                    o5 = ((Object[]) arg1)[i4];
                    o6 = "(?:\ufffe)?";
                    i7 = ((api.java.lang.String) o5).contains(o6);
                    o8 = "(?:\uffff)?";
                    if (i7 == 0) { block = 5; continue; }
                case 3:
                    i7 = ((api.java.lang.String) o5).contains(o8);
                    if (i7 == 0) { block = 5; continue; }
                case 4:
                    i7 = 1;
                    block = 6; continue;
                case 5:
                    i7 = i3;
                case 6:
                    o9 = "";
                    o5 = ((api.java.lang.String) o5).replace(o6, o9);
                    o5 = ((api.java.lang.String) o5).replace(o8, o9);
                    if (i7 == 0) { block = 10; continue; }
                case 7:
                    i6 = ((api.java.util.List) o1).isEmpty();
                    if (i6 != 0) { block = 9; continue; }
                case 8:
                    o6 = api.ch.qos.logback.core.rolling.helper.LiteralPathPart.$allocate();
                    o7 = api.java.io.File.separator;
                    o7 = api.android.text.TextUtils.join(o7, o1);
                    ((api.ch.qos.logback.core.rolling.helper.LiteralPathPart) o6).$init(o7);
                    ((api.java.util.List) o0).add(o6);
                    ((api.java.util.List) o1).clear();
                case 9:
                    o6 = api.ch.qos.logback.core.rolling.helper.RegexPathPart.$allocate();
                    ((api.ch.qos.logback.core.rolling.helper.RegexPathPart) o6).$init(o5);
                    ((api.java.util.List) o0).add(o6);
                    block = 11; continue;
                case 10:
                    ((api.java.util.List) o1).add(o5);
                case 11:
                    i4 = i4 + 1;
                    block = 1; continue;
                case 12:
                    iA1 = ((api.java.util.List) o1).isEmpty();
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    arg1 = api.ch.qos.logback.core.rolling.helper.LiteralPathPart.$allocate();
                    o2 = api.java.io.File.separator;
                    o1 = api.android.text.TextUtils.join(o2, o1);
                    ((api.ch.qos.logback.core.rolling.helper.LiteralPathPart) arg1).$init(o1);
                    ((api.java.util.List) o0).add(arg1);
                case 14:
                    return o0;
            }
        }
    }
}
