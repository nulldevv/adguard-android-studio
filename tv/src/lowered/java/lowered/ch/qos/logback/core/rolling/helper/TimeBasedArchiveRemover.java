package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover */
public final class TimeBasedArchiveRemover {
    /** Lch/qos/logback/core/rolling/helper/DateParser; */
    public Object dateParser;
    /** Lch/qos/logback/core/rolling/helper/FileNamePattern; */
    public Object fileNamePattern;
    /** Lch/qos/logback/core/rolling/helper/FileProvider; */
    public Object fileProvider;
    /** Lch/qos/logback/core/rolling/helper/FileSorter; */
    public Object fileSorter;
    public int maxHistory;
    /** Lch/qos/logback/core/rolling/helper/RollingCalendar; */
    public Object rc;
    public long totalSizeCap;

    /** <init>(Lch/qos/logback/core/rolling/helper/FileNamePattern;Lch/qos/logback/core/rolling/helper/RollingCalendar;Lch/qos/logback/core/rolling/helper/FileProvider;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        long l1 = 0L;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).maxHistory = i0;
        l1 = 0L;
        ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).totalSizeCap = l1;
        ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).fileNamePattern = arg1;
        ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).rc = arg2;
        ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).fileProvider = arg3;
        arg2 = api.ch.qos.logback.core.rolling.helper.DateParser.$allocate();
        ((api.ch.qos.logback.core.rolling.helper.DateParser) arg2).$init(arg1);
        ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).dateParser = arg2;
        arg3 = api.ch.qos.logback.core.rolling.helper.FileSorter.$allocate();
        o1 = api.ch.qos.logback.core.rolling.helper.IntParser.$allocate();
        ((api.ch.qos.logback.core.rolling.helper.IntParser) o1).$init(arg1);
        iA1 = 2;
        arg1 = new api.ch.qos.logback.core.rolling.helper.FilenameParser[iA1];
        ((Object[]) arg1)[i0] = arg2;
        iA2 = 1;
        ((Object[]) arg1)[iA2] = o1;
        ((api.ch.qos.logback.core.rolling.helper.FileSorter) arg3).$init(arg1);
        ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).fileSorter = arg3;
        return;
    }

    /** access$000(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;)Lch/qos/logback/core/rolling/helper/DateParser; */
    public static Object access$000(Object arg1) throws Throwable {
        arg1 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) arg1).dateParser;
        return arg1;
    }

    /** access$100(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;)Lch/qos/logback/core/rolling/helper/RollingCalendar; */
    public static Object access$100(Object arg1) throws Throwable {
        arg1 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) arg1).rc;
        return arg1;
    }

    /** access$200(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;)I */
    public static int access$200(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) arg1).maxHistory;
        return iA0;
    }

    /** capTotalSize(Ljava/util/List;)V */
    public static void capTotalSize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o10 = null, o11 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        long l4 = 0L, l6 = 0L, l8 = 0L, l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = 0;
                    o1 = null;
                    o2 = new api.java.lang.String[i1];
                    o3 = arg1;
                    o2 = ((api.java.util.List) o3).toArray(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String[].class);
                    o3 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) o0).fileSorter;
                    ((api.ch.qos.logback.core.rolling.helper.FileSorter) o3).sort(o2);
                    i3 = java.lang.reflect.Array.getLength(o2);
                    l6 = 0L;
                    l8 = 0L;
                case 1:
                    if (i1 >= i3) { block = 7; continue; }
                case 2:
                    o10 = ((Object[]) o2)[i1];
                    o11 = api.java.io.File.$allocate();
                    ((api.java.io.File) o11).$init(o10);
                    o10 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) o0).fileProvider;
                    l12 = ((api.ch.qos.logback.core.rolling.helper.FileProvider) o10).length(o11);
                    l14 = l8 + l12;
                    l4 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) o0).totalSizeCap;
                    i4 = Long.compare(l14, l4);
                    if (i4 <= 0) { block = 6; continue; }
                case 3:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Deleting [";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append$2(o11);
                    o5 = "] of size ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = api.ch.qos.logback.core.util.FileSize.$allocate();
                    ((api.ch.qos.logback.core.util.FileSize) o5).$init(l12);
                    ((api.java.lang.StringBuilder) o4).append$2(o5);
                    o4 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).addInfo(o4);
                    i4 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) o0).delete(o11);
                    if (i4 != 0) { block = 5; continue; }
                case 4:
                    l12 = 0L;
                case 5:
                    l6 = l6 + l12;
                case 6:
                    l8 = l8 + l12;
                    i1 = i1 + 1;
                    block = 1; continue;
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Removed  ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = api.ch.qos.logback.core.util.FileSize.$allocate();
                    ((api.ch.qos.logback.core.util.FileSize) o2).$init(l6);
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o2 = " of files";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) o0).addInfo(o1);
                    return;
            }
        }
    }

    /** createExpiredFileFilter(Ljava/util/Date;)Ljava/io/FilenameFilter; */
    public static Object createExpiredFileFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover$1.$allocate();
        ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover$1) o0).$init(self, arg1);
        return o0;
    }

    /** delete(Ljava/io/File;)Z */
    public static int delete(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "deleting ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                    o0 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).fileProvider;
                    i0 = ((api.ch.qos.logback.core.rolling.helper.FileProvider) o0).deleteFile(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "cannot delete ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
                case 2:
                    return i0;
            }
        }
    }

    /** filterFiles(Ljava/util/List;Ljava/io/FilenameFilter;)Ljava/util/List; */
    public static Object filterFiles(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                    o2 = new api.java.lang.String[i1];
                    o2 = ((api.java.util.List) arg1).toArray(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String[].class);
                    i3 = java.lang.reflect.Array.getLength(o2);
                case 1:
                    if (i1 >= i3) { block = 5; continue; }
                case 2:
                    o4 = ((Object[]) o2)[i1];
                    i5 = 0;
                    o5 = null;
                    i5 = ((api.java.io.FilenameFilter) arg2).accept(o5, o4);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    ((api.java.util.List) o0).add(o4);
                    ((api.java.util.List) arg1).remove(o4);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** findEmptyDirs()Ljava/util/List; */
    public static Object findEmptyDirs(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.rolling.helper.FileFinder.$allocate();
                    o1 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).fileProvider;
                    ((api.ch.qos.logback.core.rolling.helper.FileFinder) o0).$init(o1);
                    o1 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).fileNamePattern;
                    o1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o1).toRegex();
                    o0 = ((api.ch.qos.logback.core.rolling.helper.FileFinder) o0).findDirs(o1);
                    api.java.util.Collections.reverse(o0);
                    o1 = api.java.util.ArrayDeque.$allocate();
                    ((api.java.util.ArrayDeque) o1).$init();
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).fileProvider;
                    o4 = api.java.io.File.$allocate();
                    ((api.java.io.File) o4).$init(o2);
                    i5 = 0;
                    o5 = null;
                    o3 = ((api.ch.qos.logback.core.rolling.helper.FileProvider) o3).list(o4, o5);
                    i3 = java.lang.reflect.Array.getLength(o3);
                    if (i3 == 0) { block = 6; continue; }
                case 3:
                    i4 = 1;
                    if (i3 != i4) { block = 1; continue; }
                case 4:
                    i3 = ((api.java.util.ArrayDeque) o1).size();
                    if (i3 <= 0) { block = 1; continue; }
                case 5:
                    o3 = ((api.java.util.ArrayDeque) o1).peekLast();
                    i3 = ((api.java.lang.String) o2).$equals(o3);
                    if (i3 == 0) { block = 1; continue; }
                case 6:
                    ((api.java.util.ArrayDeque) o1).add(o2);
                    block = 1; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                    o0 = new api.java.lang.String[i0];
                    o0 = ((api.java.util.ArrayDeque) o1).toArray(o0);
                    o0 = api.java.util.Arrays.asList(o0);
                    return o0;
            }
        }
    }

    /** findFiles()Ljava/util/List; */
    public static Object findFiles(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.ch.qos.logback.core.rolling.helper.FileFinder.$allocate();
        o1 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).fileProvider;
        ((api.ch.qos.logback.core.rolling.helper.FileFinder) o0).$init(o1);
        o1 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).fileNamePattern;
        o1 = ((api.ch.qos.logback.core.rolling.helper.FileNamePattern) o1).toRegex();
        o0 = ((api.ch.qos.logback.core.rolling.helper.FileFinder) o0).findFiles(o1);
        return o0;
    }

    /** clean(Ljava/util/Date;)V */
    public static void clean(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).findFiles();
                    arg1 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).createExpiredFileFilter(arg1);
                    arg1 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).filterFiles(o0, arg1);
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = api.java.io.File.$allocate();
                    ((api.java.io.File) o2).$init(o1);
                    ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).delete(o2);
                    block = 1; continue;
                case 3:
                    l1 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).totalSizeCap;
                    l3 = 0L;
                    iA1 = Long.compare(l1, l3);
                    if (iA1 == 0) { block = 6; continue; }
                case 4:
                    iA1 = Long.compare(l1, l3);
                    if (iA1 <= 0) { block = 6; continue; }
                case 5:
                    ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).capTotalSize(o0);
                case 6:
                    arg1 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).findEmptyDirs();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = api.java.io.File.$allocate();
                    ((api.java.io.File) o1).$init(o0);
                    ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).delete(o1);
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** cleanAsynchronously(Ljava/util/Date;)Ljava/util/concurrent/Future; */
    public static Object cleanAsynchronously(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover$ArchiveRemoverRunnable.$allocate();
        ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover$ArchiveRemoverRunnable) o0).$init(self, arg1);
        arg1 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
        arg1 = ((api.ch.qos.logback.core.Context) arg1).getScheduledExecutorService();
        arg1 = ((api.java.util.concurrent.ExecutorService) arg1).submit$2(o0);
        return arg1;
    }

    /** setMaxHistory(I)V */
    public static void setMaxHistory(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).maxHistory = arg1;
        return;
    }

    /** setTotalSizeCap(J)V */
    public static void setTotalSizeCap(Object self, long arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover) self).totalSizeCap = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = "c.q.l.core.rolling.helper.TimeBasedArchiveRemover";
        return o0;
    }
}
