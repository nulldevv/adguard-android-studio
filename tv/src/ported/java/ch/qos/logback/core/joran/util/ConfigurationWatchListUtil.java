package ch.qos.logback.core.joran.util;

public class ConfigurationWatchListUtil {
    static final ch.qos.logback.core.joran.util.ConfigurationWatchListUtil origin;

    static {
        ch.qos.logback.core.joran.util.ConfigurationWatchListUtil configurationWatchListUtil = new ch.qos.logback.core.joran.util.ConfigurationWatchListUtil();
        origin = configurationWatchListUtil;
    }

    private ConfigurationWatchListUtil() {}

    public static void addInfo(ch.qos.logback.core.Context context, String text) {
        ch.qos.logback.core.joran.util.ConfigurationWatchListUtil configurationWatchListUtil = ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.origin;
        ch.qos.logback.core.status.InfoStatus infoStatus = new ch.qos.logback.core.status.InfoStatus(text, (Object) configurationWatchListUtil);
        ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.addStatus(context, (ch.qos.logback.core.status.Status) infoStatus);
    }

    public static void addStatus(ch.qos.logback.core.Context context, ch.qos.logback.core.status.Status status) {
        if (context != null) {
            ch.qos.logback.core.status.StatusManager statusManager = context.getStatusManager();
            if (statusManager != null) {
                statusManager.add(status);
                return;
            }
            return;
        }
        java.io.PrintStream printStream = System.out;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Null context in ");
        Class type = ch.qos.logback.core.joran.spi.ConfigurationWatchList.class;
        String text = type.getName();
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        printStream.println(text2);
    }

    public static void addToWatchList(ch.qos.logback.core.Context context, java.net.URL uRL) {
        ch.qos.logback.core.joran.spi.ConfigurationWatchList configurationWatchList = ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.getConfigurationWatchList(context);
        if (configurationWatchList != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Adding [");
            stringBuilder.append((Object) uRL);
            stringBuilder.append("] to configuration watch list.");
            String text = stringBuilder.toString();
            ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.addInfo(context, text);
            configurationWatchList.addToWatchList(uRL);
            return;
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Null ConfigurationWatchList. Cannot add ");
        stringBuilder2.append((Object) uRL);
        String text2 = stringBuilder2.toString();
        ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.addWarn(context, text2);
    }

    public static void addWarn(ch.qos.logback.core.Context context, String text) {
        ch.qos.logback.core.joran.util.ConfigurationWatchListUtil configurationWatchListUtil = ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.origin;
        ch.qos.logback.core.status.WarnStatus warnStatus = new ch.qos.logback.core.status.WarnStatus(text, (Object) configurationWatchListUtil);
        ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.addStatus(context, (ch.qos.logback.core.status.Status) warnStatus);
    }

    public static ch.qos.logback.core.joran.spi.ConfigurationWatchList getConfigurationWatchList(ch.qos.logback.core.Context context) {
        if (context != null) {
            Object object = context.getObject("CONFIGURATION_WATCH_LIST");
            return (ch.qos.logback.core.joran.spi.ConfigurationWatchList) object;
        }
        return null;
    }

    public static java.net.URL getMainWatchURL(ch.qos.logback.core.Context context) {
        ch.qos.logback.core.joran.spi.ConfigurationWatchList configurationWatchList = ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.getConfigurationWatchList(context);
        if (configurationWatchList != null) {
            return configurationWatchList.getMainURL();
        }
        return null;
    }

    public static void registerConfigurationWatchList(ch.qos.logback.core.Context context, ch.qos.logback.core.joran.spi.ConfigurationWatchList configurationWatchList) {
        context.putObject("CONFIGURATION_WATCH_LIST", (Object) configurationWatchList);
    }

    public static void setMainWatchURL(ch.qos.logback.core.Context context, java.net.URL uRL) {
        if (context != null) {
            ch.qos.logback.core.joran.spi.ConfigurationWatchList configurationWatchList = ch.qos.logback.core.joran.util.ConfigurationWatchListUtil.getConfigurationWatchList(context);
            if (configurationWatchList != null) {
                configurationWatchList.clear();
                configurationWatchList.setMainURL(uRL);
                return;
            }
            ch.qos.logback.core.joran.spi.ConfigurationWatchList configurationWatchList2 = new ch.qos.logback.core.joran.spi.ConfigurationWatchList();
            ((ch.qos.logback.core.spi.ContextAwareBase) configurationWatchList2).setContext(context);
            context.putObject("CONFIGURATION_WATCH_LIST", (Object) configurationWatchList2);
            configurationWatchList2.setMainURL(uRL);
            return;
        }
    }
}
