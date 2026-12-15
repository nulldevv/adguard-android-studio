package ch.qos.logback.classic.spi;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.turbo.TurboFilter;
import ch.qos.logback.core.spi.FilterReply;
import java.util.concurrent.CopyOnWriteArrayList;
import r8.f;

public final class TurboFilterList extends CopyOnWriteArrayList {
    private static final long serialVersionUID = 1L;

    public FilterReply getTurboFilterChainDecision(f value, Logger logger, Level level, String text, Object[] items, Throwable error) {
        int number = this.size();
        int number2 = 0;
        if (number == 1) {
            try {
                return ((TurboFilter)this.get(0)).decide(value, logger, level, text, items, error);
            } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                return FilterReply.NEUTRAL;
            }
        } else {
            Object[] items2 = this.toArray();

            for (int index = items2.length; number2 < index; number2++) {
                FilterReply filterReply = ((TurboFilter)items2[number2]).decide(value, logger, level, text, items, error);
                if (filterReply == FilterReply.DENY || filterReply == FilterReply.ACCEPT) {
                    return filterReply;
                }
            }

            return FilterReply.NEUTRAL;
        }
    }
}
