package ch.qos.logback.classic.turbo;

public class DuplicateMessageFilter extends ch.qos.logback.classic.turbo.TurboFilter {
    public static final int DEFAULT_ALLOWED_REPETITIONS = 5;
    public static final int DEFAULT_CACHE_SIZE = 100;
    public int allowedRepetitions;
    public int cacheSize;
    private ch.qos.logback.classic.turbo.LRUMessageCache msgCache;

    public DuplicateMessageFilter() {
        super();
        this.allowedRepetitions = 5;
        this.cacheSize = 100;
    }

    public ch.qos.logback.core.spi.FilterReply decide(r8.f item, ch.qos.logback.classic.Logger logger, ch.qos.logback.classic.Level level, String text, Object[] array, Throwable throwable) {
        ch.qos.logback.classic.turbo.LRUMessageCache lRUMessageCache = this.msgCache;
        int value = lRUMessageCache.getMessageCountAndThenIncrement(text);
        int value2 = this.allowedRepetitions;
        if (value > value2) {
            return ch.qos.logback.core.spi.FilterReply.DENY;
        }
        return ch.qos.logback.core.spi.FilterReply.NEUTRAL;
    }

    public int getAllowedRepetitions() {
        return this.allowedRepetitions;
    }

    public int getCacheSize() {
        return this.cacheSize;
    }

    public void setAllowedRepetitions(int value) {
        this.allowedRepetitions = value;
    }

    public void setCacheSize(int value) {
        this.cacheSize = value;
    }

    public void start() {
        int value = this.cacheSize;
        ch.qos.logback.classic.turbo.LRUMessageCache lRUMessageCache = new ch.qos.logback.classic.turbo.LRUMessageCache(value);
        this.msgCache = lRUMessageCache;
        super.start();
    }

    public void stop() {
        ch.qos.logback.classic.turbo.LRUMessageCache lRUMessageCache = this.msgCache;
        lRUMessageCache.clear();
        this.msgCache = null;
        super.stop();
    }
}
