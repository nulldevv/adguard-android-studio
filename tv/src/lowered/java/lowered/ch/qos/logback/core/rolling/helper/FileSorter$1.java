package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.FileSorter$1 */
public final class FileSorter$1 {
    /** Lch/qos/logback/core/rolling/helper/FileSorter; */
    public Object this$0;

    /** <init>(Lch/qos/logback/core/rolling/helper/FileSorter;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.rolling.helper.FileSorter$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** compare(Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int compare(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        iA1 = ((api.ch.qos.logback.core.rolling.helper.FileSorter$1) self).compare(arg1, arg2);
        return iA1;
    }

    /** compare(Ljava/lang/String;Ljava/lang/String;)I */
    public static int compare$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.rolling.helper.FileSorter$1) self).this$0;
                    o0 = api.ch.qos.logback.core.rolling.helper.FileSorter.access$000(o0);
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.rolling.helper.FilenameParser.class);
                    o3 = ((api.ch.qos.logback.core.rolling.helper.FilenameParser) o2).parseFilename(arg2);
                    o2 = ((api.ch.qos.logback.core.rolling.helper.FilenameParser) o2).parseFilename(arg1);
                    if (o3 == null) { block = 1; continue; }
                case 3:
                    if (o2 == null) { block = 1; continue; }
                case 4:
                    i2 = ((api.java.lang.Comparable) o3).compareTo(o2);
                    i1 = i1 + i2;
                    block = 1; continue;
                case 5:
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    i1 = ((api.java.lang.String) arg2).compareTo(arg1);
                case 7:
                    return i1;
            }
        }
    }
}
