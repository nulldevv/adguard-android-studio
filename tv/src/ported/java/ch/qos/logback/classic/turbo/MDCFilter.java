package ch.qos.logback.classic.turbo;

public class MDCFilter extends ch.qos.logback.classic.turbo.MatchingFilter {
    String MDCKey;
    String value;

    public MDCFilter() {
        super();
    }

    public ch.qos.logback.core.spi.FilterReply decide(r8.f item, ch.qos.logback.classic.Logger logger, ch.qos.logback.classic.Level level, String text, Object[] array, Throwable throwable) {
        boolean flag = this.isStarted();
        if (flag) {
            String text2 = this.MDCKey;
            String text3 = r8.e.b(text2);
            String text4 = this.value;
            boolean flag2 = text4.equals((Object) text3);
            if (!flag2) {
                return this.onMismatch;
            }
            return this.onMatch;
        }
        return ch.qos.logback.core.spi.FilterReply.NEUTRAL;
    }

    public void setMDCKey(String text) {
        this.MDCKey = text;
    }

    public void setValue(String text) {
        this.value = text;
    }

    public void start() {
        String text = this.value;
        if (text != null) {
            String text2 = this.MDCKey;
            if (text2 != null) {
                if (0 != 0) {
                    return;
                }
                this.start = true;
                return;
            }
            this.addError("\'MDCKey\' parameter is mandatory. Cannot start.");
            int value2 = (0 + 1);
            if (value2 != 0) {
                return;
            }
            this.start = true;
            return;
        }
        this.addError("\'value\' parameter is mandatory. Cannot start.");
        String text3 = this.MDCKey;
        if (text3 != null) {
            if (1 != 0) {
                return;
            }
            this.start = true;
            return;
        }
        this.addError("\'MDCKey\' parameter is mandatory. Cannot start.");
        int value3 = (1 + 1);
        if (value3 != 0) {
            return;
        }
        this.start = true;
    }
}
