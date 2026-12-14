package ch.qos.logback.classic.sift;

public class AppenderFactoryUsingJoran extends ch.qos.logback.core.sift.AbstractAppenderFactoryUsingJoran {
    public AppenderFactoryUsingJoran(java.util.List list, String text, java.util.Map map) {
        super(list, text, map);
    }

    public ch.qos.logback.core.sift.SiftingJoranConfiguratorBase getSiftingJoranConfigurator(String text) {
        String text2 = this.key;
        java.util.Map map = this.parentPropertyMap;
        ch.qos.logback.classic.sift.SiftingJoranConfigurator siftingJoranConfigurator = new ch.qos.logback.classic.sift.SiftingJoranConfigurator(text2, text, map);
        return siftingJoranConfigurator;
    }
}
