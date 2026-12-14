package ch.qos.logback.core.sift;

public abstract class AbstractAppenderFactoryUsingJoran implements ch.qos.logback.core.sift.AppenderFactory {
    final java.util.List eventList;
    protected String key;
    protected java.util.Map parentPropertyMap;

    public AbstractAppenderFactoryUsingJoran(java.util.List list, String text, java.util.Map map) {
        java.util.List list2 = this.removeSiftElement(list);
        this.eventList = list2;
        this.key = text;
        this.parentPropertyMap = map;
    }

    public ch.qos.logback.core.Appender buildAppender(ch.qos.logback.core.Context context, String text) {
        ch.qos.logback.core.sift.SiftingJoranConfiguratorBase siftingJoranConfiguratorBase = this.getSiftingJoranConfigurator(text);
        ((ch.qos.logback.core.spi.ContextAwareBase) siftingJoranConfiguratorBase).setContext(context);
        java.util.List list = this.eventList;
        siftingJoranConfiguratorBase.doConfigure(list);
        return siftingJoranConfiguratorBase.getAppender();
    }

    public java.util.List getEventList() {
        return this.eventList;
    }

    public abstract ch.qos.logback.core.sift.SiftingJoranConfiguratorBase getSiftingJoranConfigurator(String text);

    public java.util.List removeSiftElement(java.util.List list) {
        int value = list.size();
        int value2 = (value - 1);
        return list.subList(1, value2);
    }
}
