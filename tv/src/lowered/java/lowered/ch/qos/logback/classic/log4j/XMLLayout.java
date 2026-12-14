package lowered.ch.qos.logback.classic.log4j;

/** ch.qos.logback.classic.log4j.XMLLayout */
public final class XMLLayout {
    public static final int DEFAULT_SIZE = 256;
    public static final int UPPER_LIMIT = 2048;
    /** Ljava/lang/StringBuilder; */
    public Object buf;
    public boolean locationInfo;
    public boolean properties;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.ch.qos.logback.core.LayoutBase) self).$init();
        o0 = api.java.lang.StringBuilder.$allocate();
        i1 = 256;
        ((api.java.lang.StringBuilder) o0).$init(i1);
        ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf = o0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.log4j.XMLLayout) self).locationInfo = i0;
        ((api.ch.qos.logback.classic.log4j.XMLLayout) self).properties = i0;
        return;
    }

    /** doLayout(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/lang/String; */
    public static Object doLayout(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    i0 = ((api.java.lang.StringBuilder) o0).capacity();
                    i1 = 2048;
                    i2 = 0;
                    o2 = null;
                    if (i0 <= i1) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 256;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf = o0;
                    block = 3; continue;
                case 2:
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    ((api.java.lang.StringBuilder) o0).setLength(i2);
                case 3:
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o1 = "<log4j:event logger=\"";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getLoggerName();
                    o1 = api.ch.qos.logback.core.helpers.Transform.escapeTags(o1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o1 = "\"\r\n";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o3 = "             timestamp=\"";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    l3 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getTimeStamp();
                    ((api.java.lang.StringBuilder) o0).append(l3);
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o3 = "\" level=\"";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o3 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getLevel();
                    ((api.java.lang.StringBuilder) o0).append$2(o3);
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o3 = "\" thread=\"";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o3 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getThreadName();
                    o3 = api.ch.qos.logback.core.helpers.Transform.escapeTags(o3);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o3 = "\">\r\n";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o3 = "  <log4j:message>";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o3 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getFormattedMessage();
                    o3 = api.ch.qos.logback.core.helpers.Transform.escapeTags(o3);
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o3 = "</log4j:message>\r\n";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o0 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getThrowableProxy();
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o0 = ((api.ch.qos.logback.classic.spi.IThrowableProxy) o0).getStackTraceElementProxyArray();
                    o3 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o4 = "  <log4j:throwable><![CDATA[";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i4 = i2;
                case 5:
                    if (i4 >= i3) { block = 7; continue; }
                case 6:
                    o5 = ((Object[]) o0)[i4];
                    o6 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    i7 = 9;
                    ((api.java.lang.StringBuilder) o6).append$2(i7);
                    o6 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o5 = ((api.ch.qos.logback.classic.spi.StackTraceElementProxy) o5).$toString();
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o5 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o6 = "\r\n";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    i4 = i4 + 1;
                    block = 5; continue;
                case 7:
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o3 = "]]></log4j:throwable>\r\n";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                case 8:
                    i0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).locationInfo;
                    if (i0 == 0) { block = 12; continue; }
                case 9:
                    o0 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getCallerData();
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    i3 = java.lang.reflect.Array.getLength(o0);
                    if (i3 <= 0) { block = 12; continue; }
                case 11:
                    o0 = ((Object[]) o0)[i2];
                    o2 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o3 = "  <log4j:locationInfo class=\"";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o3 = ((api.java.lang.StackTraceElement) o0).getClassName();
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o2 = "                      method=\"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o2 = ((api.java.lang.StackTraceElement) o0).getMethodName();
                    o2 = api.ch.qos.logback.core.helpers.Transform.escapeTags(o2);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o2 = "\" file=\"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o2 = ((api.java.lang.StackTraceElement) o0).getFileName();
                    o2 = api.ch.qos.logback.core.helpers.Transform.escapeTags(o2);
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o2 = "\" line=\"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    i0 = ((api.java.lang.StackTraceElement) o0).getLineNumber();
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o1 = "\"/>\r\n";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 12:
                    i0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).getProperties();
                    if (i0 == 0) { block = 19; continue; }
                case 13:
                    arg1 = ((api.ch.qos.logback.classic.spi.ILoggingEvent) arg1).getMDCPropertyMap();
                    if (arg1 == null) { block = 19; continue; }
                case 14:
                    i0 = ((api.java.util.Map) arg1).size();
                    if (i0 == 0) { block = 19; continue; }
                case 15:
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o1 = "  <log4j:properties>";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 16:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o2 = "\r\n    <log4j:data";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = " name=\"";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = ((api.java.util.Map$Entry) o0).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o3 = api.ch.qos.logback.core.helpers.Transform.escapeTags(o3);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o3 = "\"";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o4 = " value=\"";
                    ((api.java.lang.StringBuilder) o2).append(o4);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o0 = api.ch.qos.logback.core.helpers.Transform.escapeTags(o0);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o1 = " />";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 16; continue;
                case 18:
                    arg1 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o0 = "\r\n  </log4j:properties>";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                case 19:
                    arg1 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    o0 = "\r\n</log4j:event>\r\n\r\n";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).buf;
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
            }
        }
    }

    /** doLayout(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object doLayout$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        arg1 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).doLayout(arg1);
        return arg1;
    }

    /** getContentType()Ljava/lang/String; */
    public static Object getContentType(Object self) throws Throwable {
        Object o0 = null;
        o0 = "text/xml";
        return o0;
    }

    /** getLocationInfo()Z */
    public static int getLocationInfo(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).locationInfo;
        return i0;
    }

    /** getProperties()Z */
    public static int getProperties(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.classic.log4j.XMLLayout) self).properties;
        return i0;
    }

    /** setLocationInfo(Z)V */
    public static void setLocationInfo(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.classic.log4j.XMLLayout) self).locationInfo = arg1;
        return;
    }

    /** setProperties(Z)V */
    public static void setProperties(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.classic.log4j.XMLLayout) self).properties = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        ((api.ch.qos.logback.core.LayoutBase) self).$parent$start();
        return;
    }
}
