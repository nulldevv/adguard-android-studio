package ch.qos.logback.core.spi;

public interface FilterAttachable {
    void addFilter(ch.qos.logback.core.filter.Filter filter);

    void clearAllFilters();

    java.util.List getCopyOfAttachedFiltersList();

    ch.qos.logback.core.spi.FilterReply getFilterChainDecision(Object object);
}
