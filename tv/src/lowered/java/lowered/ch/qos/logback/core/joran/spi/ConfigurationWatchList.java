package lowered.ch.qos.logback.core.joran.spi;

/** ch.qos.logback.core.joran.spi.ConfigurationWatchList */
public final class ConfigurationWatchList {
    /** Ljava/util/List; */
    public Object fileWatchList;
    /** Ljava/util/List; */
    public Object lastModifiedList;
    /** Ljava/net/URL; */
    public Object mainURL;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).fileWatchList = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).lastModifiedList = o0;
        return;
    }

    /** addAsFileToWatch(Ljava/net/URL;)V */
    public static void addAsFileToWatch(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).convertToFile(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).fileWatchList;
                    ((api.java.util.List) o0).add(arg1);
                    o0 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).lastModifiedList;
                    l1 = ((api.java.io.File) arg1).lastModified();
                    arg1 = api.java.lang.Long.valueOf(l1);
                    ((api.java.util.List) o0).add(arg1);
                case 2:
                    return;
            }
        }
    }

    /** addToWatchList(Ljava/net/URL;)V */
    public static void addToWatchList(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).addAsFileToWatch(arg1);
        return;
    }

    /** buildClone()Lch/qos/logback/core/joran/spi/ConfigurationWatchList; */
    public static Object buildClone(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.ch.qos.logback.core.joran.spi.ConfigurationWatchList.$allocate();
        ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) o0).$init();
        o1 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).mainURL;
        ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) o0).mainURL = o1;
        o1 = api.java.util.ArrayList.$allocate();
        o2 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).fileWatchList;
        ((api.java.util.ArrayList) o1).$init(o2);
        ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) o0).fileWatchList = o1;
        o1 = api.java.util.ArrayList.$allocate();
        o2 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).lastModifiedList;
        ((api.java.util.ArrayList) o1).$init(o2);
        ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) o0).lastModifiedList = o1;
        return o0;
    }

    /** changeDetected()Z */
    public static int changeDetected(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).fileWatchList;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).lastModifiedList;
                    o3 = ((api.java.util.List) o3).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Long.class);
                    l3 = ((api.java.lang.Long) o3).longValue();
                    o5 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).fileWatchList;
                    o5 = ((api.java.util.List) o5).get(i2);
                    o5 = bridge.Runtime.cast(o5, api.java.io.File.class);
                    l5 = ((api.java.io.File) o5).lastModified();
                    i3 = Long.compare(l3, l5);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    return i0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).mainURL = o0;
        o0 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).lastModifiedList;
        ((api.java.util.List) o0).clear();
        o0 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).fileWatchList;
        ((api.java.util.List) o0).clear();
        return;
    }

    /** convertToFile(Ljava/net/URL;)Ljava/io/File; */
    public static Object convertToFile(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.net.URL) arg1).getProtocol();
                    o1 = "file";
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.io.File.$allocate();
                    arg1 = ((api.java.net.URL) arg1).getFile();
                    arg1 = api.java.net.URLDecoder.decode(arg1);
                    ((api.java.io.File) o0).$init(arg1);
                    return o0;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "URL [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = "] is not of type file";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getCopyOfFileWatchList()Ljava/util/List; */
    public static Object getCopyOfFileWatchList(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).fileWatchList;
        ((api.java.util.ArrayList) o0).$init(o1);
        return o0;
    }

    /** getMainURL()Ljava/net/URL; */
    public static Object getMainURL(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).mainURL;
        return o0;
    }

    /** setMainURL(Ljava/net/URL;)V */
    public static void setMainURL(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).mainURL = arg1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.joran.spi.ConfigurationWatchList) self).addAsFileToWatch(arg1);
                case 2:
                    return;
            }
        }
    }
}
