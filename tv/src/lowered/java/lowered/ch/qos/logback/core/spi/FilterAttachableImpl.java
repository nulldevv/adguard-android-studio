package lowered.ch.qos.logback.core.spi;

/** ch.qos.logback.core.spi.FilterAttachableImpl */
public final class FilterAttachableImpl {
    /** Lch/qos/logback/core/util/COWArrayList; */
    public Object filterList;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.ch.qos.logback.core.util.COWArrayList.$allocate();
        i1 = 0;
        o1 = null;
        o1 = new api.ch.qos.logback.core.filter.Filter[i1];
        ((api.ch.qos.logback.core.util.COWArrayList) o0).$init(o1);
        ((api.ch.qos.logback.core.spi.FilterAttachableImpl) self).filterList = o0;
        return;
    }

    /** addFilter(Lch/qos/logback/core/filter/Filter;)V */
    public static void addFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.spi.FilterAttachableImpl) self).filterList;
        ((api.ch.qos.logback.core.util.COWArrayList) o0).add(arg1);
        return;
    }

    /** clearAllFilters()V */
    public static void clearAllFilters(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.spi.FilterAttachableImpl) self).filterList;
        ((api.ch.qos.logback.core.util.COWArrayList) o0).clear();
        return;
    }

    /** getCopyOfAttachedFiltersList()Ljava/util/List; */
    public static Object getCopyOfAttachedFiltersList(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.ch.qos.logback.core.spi.FilterAttachableImpl) self).filterList;
        ((api.java.util.ArrayList) o0).$init(o1);
        return o0;
    }

    /** getFilterChainDecision(Ljava/lang/Object;)Lch/qos/logback/core/spi/FilterReply; */
    public static Object getFilterChainDecision(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.spi.FilterAttachableImpl) self).filterList;
                    o0 = ((api.ch.qos.logback.core.util.COWArrayList) o0).asTypedArray();
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.filter.Filter[].class);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 7; continue; }
                case 2:
                    o3 = ((Object[]) o0)[i2];
                    o3 = ((api.ch.qos.logback.core.filter.Filter) o3).decide(arg1);
                    o4 = api.ch.qos.logback.core.spi.FilterReply.DENY;
                    if (o3 == o4) { block = 6; continue; }
                case 3:
                    o4 = api.ch.qos.logback.core.spi.FilterReply.ACCEPT;
                    if (o3 != o4) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    return o3;
                case 7:
                    arg1 = api.ch.qos.logback.core.spi.FilterReply.NEUTRAL;
                    return arg1;
            }
        }
    }
}
