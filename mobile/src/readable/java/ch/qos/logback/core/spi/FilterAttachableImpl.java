package ch.qos.logback.core.spi;

import ch.qos.logback.core.filter.Filter;
import ch.qos.logback.core.util.COWArrayList;
import java.util.ArrayList;
import java.util.List;

public final class FilterAttachableImpl implements FilterAttachable {
    COWArrayList filterList = new COWArrayList(new Filter[0]);

    public void addFilter(Filter filter) {
        this.filterList.add(filter);
    }

    public void clearAllFilters() {
        this.filterList.clear();
    }

    public List getCopyOfAttachedFiltersList() {
        return new ArrayList(this.filterList);
    }

    public FilterReply getFilterChainDecision(Object value) {
        Filter[] values = (Filter[])this.filterList.asTypedArray();
        int number = values.length;

        for (int index = 0; index < number; index++) {
            FilterReply filterReply = values[index].decide(value);
            if (filterReply == FilterReply.DENY || filterReply == FilterReply.ACCEPT) {
                return filterReply;
            }
        }

        return FilterReply.NEUTRAL;
    }
}
