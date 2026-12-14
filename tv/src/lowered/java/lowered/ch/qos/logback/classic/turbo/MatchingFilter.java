package lowered.ch.qos.logback.classic.turbo;

/** ch.qos.logback.classic.turbo.MatchingFilter */
public final class MatchingFilter {
    /** Lch/qos/logback/core/spi/FilterReply; */
    public Object onMatch;
    /** Lch/qos/logback/core/spi/FilterReply; */
    public Object onMismatch;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.ch.qos.logback.classic.turbo.TurboFilter) self).$init();
        o0 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
        ((api.ch.qos.logback.classic.turbo.MatchingFilter) self).onMatch = o0;
        ((api.ch.qos.logback.classic.turbo.MatchingFilter) self).onMismatch = o0;
        return;
    }

    /** setOnMatch(Ljava/lang/String;)V */
    public static void setOnMatch(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "NEUTRAL";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                case 2:
                    ((api.ch.qos.logback.classic.turbo.MatchingFilter) self).onMatch = arg1;
                    block = 7; continue;
                case 3:
                    o0 = "ACCEPT";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.ACCEPT;
                    block = 2; continue;
                case 5:
                    o0 = "DENY";
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                    block = 2; continue;
                case 7:
                    return;
            }
        }
    }

    /** setOnMismatch(Ljava/lang/String;)V */
    public static void setOnMismatch(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "NEUTRAL";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                case 2:
                    ((api.ch.qos.logback.classic.turbo.MatchingFilter) self).onMismatch = arg1;
                    block = 7; continue;
                case 3:
                    o0 = "ACCEPT";
                    i0 = ((api.java.lang.String) o0).$equals(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.ACCEPT;
                    block = 2; continue;
                case 5:
                    o0 = "DENY";
                    iA1 = ((api.java.lang.String) o0).$equals(arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                    block = 2; continue;
                case 7:
                    return;
            }
        }
    }
}
