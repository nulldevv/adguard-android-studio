package ch.qos.logback.classic.turbo;

public class DynamicThresholdFilter extends ch.qos.logback.classic.turbo.TurboFilter {
    private ch.qos.logback.classic.Level defaultThreshold;
    private String key;
    private ch.qos.logback.core.spi.FilterReply onHigherOrEqual;
    private ch.qos.logback.core.spi.FilterReply onLower;
    private java.util.Map valueLevelMap;

    public DynamicThresholdFilter() {
        super();
        java.util.HashMap hashMap = new java.util.HashMap();
        this.valueLevelMap = hashMap;
        ch.qos.logback.classic.Level level = ch.qos.logback.classic.Level.ERROR;
        this.defaultThreshold = level;
        ch.qos.logback.core.spi.FilterReply filterReply = ch.qos.logback.core.spi.FilterReply.NEUTRAL;
        this.onHigherOrEqual = filterReply;
        ch.qos.logback.core.spi.FilterReply filterReply2 = ch.qos.logback.core.spi.FilterReply.DENY;
        this.onLower = filterReply2;
    }

    public void addMDCValueLevelPair(ch.qos.logback.classic.turbo.MDCValueLevelPair mDCValueLevelPair) {
        java.util.Map map = this.valueLevelMap;
        String text = mDCValueLevelPair.getValue();
        boolean flag = map.containsKey((Object) text);
        if (!flag) {
            java.util.Map map2 = this.valueLevelMap;
            String text2 = mDCValueLevelPair.getValue();
            ch.qos.logback.classic.Level level = mDCValueLevelPair.getLevel();
            map2.put((Object) text2, (Object) level);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String text3 = mDCValueLevelPair.getValue();
        stringBuilder.append(text3);
        stringBuilder.append(" has been already set");
        String text4 = stringBuilder.toString();
        this.addError(text4);
    }

    public ch.qos.logback.core.spi.FilterReply decide(r8.f item, ch.qos.logback.classic.Logger logger, ch.qos.logback.classic.Level level, String text, Object[] array, Throwable throwable) {
        String text2 = this.key;
        String text3 = r8.e.b(text2);
        boolean flag = this.isStarted();
        if (flag) {
            if (text3 == null) {
                if (0 != 0) {
                    boolean flag2 = level.isGreaterOrEqual((ch.qos.logback.classic.Level) null);
                    if (!flag2) {
                        return this.onLower;
                    }
                    return this.onHigherOrEqual;
                }
                ch.qos.logback.classic.Level level2 = this.defaultThreshold;
                boolean flag3 = level.isGreaterOrEqual(level2);
                if (!flag3) {
                    return this.onLower;
                }
                return this.onHigherOrEqual;
            }
            java.util.Map map = this.valueLevelMap;
            Object object = map.get((Object) text3);
            ch.qos.logback.classic.Level level3 = (ch.qos.logback.classic.Level) object;
            if (level3 != null) {
                boolean flag4 = level.isGreaterOrEqual(level3);
                if (!flag4) {
                    return this.onLower;
                }
                return this.onHigherOrEqual;
            }
            ch.qos.logback.classic.Level level4 = this.defaultThreshold;
            boolean flag5 = level.isGreaterOrEqual(level4);
            if (!flag5) {
                return this.onLower;
            }
            return this.onHigherOrEqual;
        }
        return ch.qos.logback.core.spi.FilterReply.NEUTRAL;
    }

    public ch.qos.logback.classic.Level getDefaultThreshold() {
        return this.defaultThreshold;
    }

    public String getKey() {
        return this.key;
    }

    public ch.qos.logback.core.spi.FilterReply getOnHigherOrEqual() {
        return this.onHigherOrEqual;
    }

    public ch.qos.logback.core.spi.FilterReply getOnLower() {
        return this.onLower;
    }

    public void setDefaultThreshold(ch.qos.logback.classic.Level level) {
        this.defaultThreshold = level;
    }

    public void setKey(String text) {
        this.key = text;
    }

    public void setOnHigherOrEqual(ch.qos.logback.core.spi.FilterReply filterReply) {
        this.onHigherOrEqual = filterReply;
    }

    public void setOnLower(ch.qos.logback.core.spi.FilterReply filterReply) {
        this.onLower = filterReply;
    }

    public void start() {
        String text = this.key;
        if (text != null) {
            super.start();
            return;
        }
        this.addError("No key name was specified");
        super.start();
    }
}
