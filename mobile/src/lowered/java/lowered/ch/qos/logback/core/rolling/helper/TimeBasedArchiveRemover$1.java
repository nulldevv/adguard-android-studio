package lowered.ch.qos.logback.core.rolling.helper;

/** ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover$1 */
public final class TimeBasedArchiveRemover$1 {
    /** Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover; */
    public Object this$0;
    /** Ljava/util/Date; */
    public Object val$baseDate;

    /** <init>(Lch/qos/logback/core/rolling/helper/TimeBasedArchiveRemover;Ljava/util/Date;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover$1) self).this$0 = arg1;
        ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover$1) self).val$baseDate = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** accept(Ljava/io/File;Ljava/lang/String;)Z */
    public static int accept(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover$1) self).this$0;
                    arg1 = api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover.access$000(arg1);
                    arg1 = ((api.ch.qos.logback.core.rolling.helper.DateParser) arg1).parseFilename(arg2);
                    arg2 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover$1) self).this$0;
                    arg2 = api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover.access$100(arg2);
                    arg1 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) arg2).normalizeDate(arg1);
                    arg2 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover$1) self).this$0;
                    arg2 = api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover.access$100(arg2);
                    o0 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover$1) self).val$baseDate;
                    o1 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover$1) self).this$0;
                    i1 = api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover.access$200(o1);
                    i1 = -i1;
                    arg2 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) arg2).getEndOfNextNthPeriod(o0, i1);
                    o0 = ((api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover$1) self).this$0;
                    o0 = api.ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover.access$100(o0);
                    arg2 = ((api.ch.qos.logback.core.rolling.helper.RollingCalendar) o0).normalizeDate(arg2);
                    iA1 = ((api.java.util.Date) arg1).compareTo(arg2);
                    if (iA1 >= 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }
}
