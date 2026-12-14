package ch.qos.logback.core.filter;

public abstract class AbstractMatcherFilter extends ch.qos.logback.core.filter.Filter {
    protected ch.qos.logback.core.spi.FilterReply onMatch;
    protected ch.qos.logback.core.spi.FilterReply onMismatch;

    public AbstractMatcherFilter() {
        super();
        ch.qos.logback.core.spi.FilterReply filterReply = ch.qos.logback.core.spi.FilterReply.NEUTRAL;
        this.onMatch = filterReply;
        this.onMismatch = filterReply;
    }

    public final ch.qos.logback.core.spi.FilterReply getOnMatch() {
        return this.onMatch;
    }

    public final ch.qos.logback.core.spi.FilterReply getOnMismatch() {
        return this.onMismatch;
    }

    public final void setOnMatch(ch.qos.logback.core.spi.FilterReply filterReply) {
        this.onMatch = filterReply;
    }

    public final void setOnMismatch(ch.qos.logback.core.spi.FilterReply filterReply) {
        this.onMismatch = filterReply;
    }
}
