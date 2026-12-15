package ch.qos.logback.classic.turbo;

import ch.qos.logback.core.spi.FilterReply;

public abstract class MatchingFilter extends TurboFilter {
    protected FilterReply onMatch;
    protected FilterReply onMismatch;

    public MatchingFilter() {
        FilterReply filterReply = FilterReply.NEUTRAL;
        this.onMatch = filterReply;
        this.onMismatch = filterReply;
    }

    public final void setOnMatch(String text) {
        FilterReply filterReply;
        if ("NEUTRAL".equals(text)) {
            filterReply = FilterReply.NEUTRAL;
        } else if ("ACCEPT".equals(text)) {
            filterReply = FilterReply.ACCEPT;
        } else {
            if (!"DENY".equals(text)) {
                return;
            }

            filterReply = FilterReply.DENY;
        }

        this.onMatch = filterReply;
    }

    public final void setOnMismatch(String text) {
        FilterReply filterReply;
        if ("NEUTRAL".equals(text)) {
            filterReply = FilterReply.NEUTRAL;
        } else if ("ACCEPT".equals(text)) {
            filterReply = FilterReply.ACCEPT;
        } else {
            if (!"DENY".equals(text)) {
                return;
            }

            filterReply = FilterReply.DENY;
        }

        this.onMismatch = filterReply;
    }
}
