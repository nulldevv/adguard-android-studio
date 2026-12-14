package lowered.ch.qos.logback.core.net;

/** ch.qos.logback.core.net.SyslogAppenderBase */
public abstract class SyslogAppenderBase {
    public static final int MAX_MESSAGE_SIZE_LIMIT = 65000;
    public static final String SYSLOG_LAYOUT_URL = "http://logback.qos.ch/codes.html#syslog_layout";
    /** Ljava/nio/charset/Charset; */
    public Object charset;
    public String facilityStr;
    public boolean initialized;
    /** Lch/qos/logback/core/Layout; */
    public Object layout;
    public boolean lazyInit;
    public int maxMessageSize;
    public int port;
    /** Lch/qos/logback/core/net/SyslogOutputStream; */
    public Object sos;
    public String suffixPattern;
    public String syslogHost;

    /** buildLayout()Lch/qos/logback/core/Layout; */
    public abstract Object buildLayout();

    /** createOutputStream()Lch/qos/logback/core/net/SyslogOutputStream; */
    public abstract Object createOutputStream();

    /** getSeverityForEvent(Ljava/lang/Object;)I */
    public abstract int getSeverityForEvent(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.core.AppenderBase) self).$init();
        i0 = 514;
        ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).port = i0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).initialized = i0;
        ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).lazyInit = i0;
        return;
    }

    /** connect()Z */
    public static int connect(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).createOutputStream();
                        ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).sos = o0;
                        i0 = ((api.ch.qos.logback.core.net.SyslogOutputStream) o0).getSendBufferSize();
                        i1 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).maxMessageSize;
                        if (i1 != 0) { block = 4; continue; }
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        i1 = 65000;
                        i0 = api.java.lang.Math.min(i0, i1);
                        ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).maxMessageSize = i0;
                        o0 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o0).$init();
                        o1 = "Defaulting maxMessageSize to [";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        i1 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).maxMessageSize;
                        ((api.java.lang.StringBuilder) o0).append(i1);
                        o1 = "]";
                        ((api.java.lang.StringBuilder) o0).append(o1);
                        o0 = ((api.java.lang.StringBuilder) o0).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(o0);
                        block = 9; continue;
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        o0 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o0 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        if (i1 <= i0) { block = 9; continue; }
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "maxMessageSize of [";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        i2 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).maxMessageSize;
                        ((api.java.lang.StringBuilder) o1).append(i2);
                        o2 = "] is larger than the system defined datagram size of [";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        ((api.java.lang.StringBuilder) o1).append(i0);
                        o0 = "].";
                        ((api.java.lang.StringBuilder) o1).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                        o0 = "This may result in dropped logs.";
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o0);
                    } catch (caught.api.java.net.UnknownHostException error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    block = 9; continue;
                case 7:
                    o1 = "Failed to bind to a random datagram socket. Will try to reconnect later.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(o1, o0);
                    block = 9; continue;
                case 8:
                    o1 = "Could not create SyslogWriter";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o1, o0);
                case 9:
                    o0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).sos;
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    i0 = 1;
                    block = 12; continue;
                case 11:
                    i0 = 0;
                    o0 = null;
                case 12:
                    return i0;
            }
        }
    }

    /** facilityStringToint(Ljava/lang/String;)I */
    public static int facilityStringToint(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "KERN";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
                case 2:
                    o0 = "USER";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    iA0 = 8;
                    return iA0;
                case 4:
                    o0 = "MAIL";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    iA0 = 16;
                    return iA0;
                case 6:
                    o0 = "DAEMON";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    iA0 = 24;
                    return iA0;
                case 8:
                    o0 = "AUTH";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA0 = 32;
                    return iA0;
                case 10:
                    o0 = "SYSLOG";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    iA0 = 40;
                    return iA0;
                case 12:
                    o0 = "LPR";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    iA0 = 48;
                    return iA0;
                case 14:
                    o0 = "NEWS";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    iA0 = 56;
                    return iA0;
                case 16:
                    o0 = "UUCP";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    iA0 = 64;
                    return iA0;
                case 18:
                    o0 = "CRON";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    iA0 = 72;
                    return iA0;
                case 20:
                    o0 = "AUTHPRIV";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    iA0 = 80;
                    return iA0;
                case 22:
                    o0 = "FTP";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    iA0 = 88;
                    return iA0;
                case 24:
                    o0 = "NTP";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 26; continue; }
                case 25:
                    iA0 = 96;
                    return iA0;
                case 26:
                    o0 = "AUDIT";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 28; continue; }
                case 27:
                    iA0 = 104;
                    return iA0;
                case 28:
                    o0 = "ALERT";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    iA0 = 112;
                    return iA0;
                case 30:
                    o0 = "CLOCK";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    iA0 = 120;
                    return iA0;
                case 32:
                    o0 = "LOCAL0";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 34; continue; }
                case 33:
                    iA0 = 128;
                    return iA0;
                case 34:
                    o0 = "LOCAL1";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 36; continue; }
                case 35:
                    iA0 = 136;
                    return iA0;
                case 36:
                    o0 = "LOCAL2";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    iA0 = 144;
                    return iA0;
                case 38:
                    o0 = "LOCAL3";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    iA0 = 152;
                    return iA0;
                case 40:
                    o0 = "LOCAL4";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 42; continue; }
                case 41:
                    iA0 = 160;
                    return iA0;
                case 42:
                    o0 = "LOCAL5";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 44; continue; }
                case 43:
                    iA0 = 168;
                    return iA0;
                case 44:
                    o0 = "LOCAL6";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 46; continue; }
                case 45:
                    iA0 = 176;
                    return iA0;
                case 46:
                    o0 = "LOCAL7";
                    i0 = ((api.java.lang.String) o0).equalsIgnoreCase(arg1);
                    if (i0 == 0) { block = 48; continue; }
                case 47:
                    iA0 = 184;
                    return iA0;
                case 48:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " is not a valid syslog facility string";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** append(Ljava/lang/Object;)V */
    public static void append(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.AppenderBase) self).isStarted();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).initialized;
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).lazyInit;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).initialized = i0;
                    ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).connect();
                case 5:
                    o0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).sos;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    try {
                        o0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).layout;
                        o0 = ((api.ch.qos.logback.core.Layout) o0).doLayout(arg1);
                        if (o0 != null) { block = 9; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 8:
                    try {
                        return;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 9:
                    try {
                        i1 = ((api.java.lang.String) o0).length();
                        i2 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).maxMessageSize;
                        if (i1 <= i2) { block = 12; continue; }
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    try {
                        i1 = 0;
                        o1 = null;
                        o0 = ((api.java.lang.String) o0).substring(i1, i2);
                        block = 12; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 11:
                    try {
                        arg1 = caughtError;
                        block = 14; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 12:
                    try {
                        o1 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).sos;
                        o2 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).charset;
                        o0 = ((api.java.lang.String) o0).getBytes(o2);
                        ((api.java.io.OutputStream) o1).write(o0);
                        o0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).sos;
                        ((api.ch.qos.logback.core.net.SyslogOutputStream) o0).flush();
                        o0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).sos;
                        ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).postProcess(arg1, o0);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 13:
                    block = 15; continue;
                case 14:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to send diagram to ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).syslogHost;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0, arg1);
                case 15:
                    return;
            }
        }
    }

    /** getCharset()Ljava/nio/charset/Charset; */
    public static Object getCharset(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).charset;
        return o0;
    }

    /** getFacility()Ljava/lang/String; */
    public static Object getFacility(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).facilityStr;
        return o0;
    }

    /** getLayout()Lch/qos/logback/core/Layout; */
    public static Object getLayout(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).layout;
        return o0;
    }

    /** getLazy()Z */
    public static int getLazy(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).lazyInit;
        return i0;
    }

    /** getMaxMessageSize()I */
    public static int getMaxMessageSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).maxMessageSize;
        return i0;
    }

    /** getPort()I */
    public static int getPort(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).port;
        return i0;
    }

    /** getSuffixPattern()Ljava/lang/String; */
    public static Object getSuffixPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).suffixPattern;
        return o0;
    }

    /** getSyslogHost()Ljava/lang/String; */
    public static Object getSyslogHost(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).syslogHost;
        return o0;
    }

    /** postProcess(Ljava/lang/Object;Ljava/io/OutputStream;)V */
    public static void postProcess(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** setCharset(Ljava/nio/charset/Charset;)V */
    public static void setCharset(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).charset = arg1;
        return;
    }

    /** setFacility(Ljava/lang/String;)V */
    public static void setFacility(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.String) arg1).trim();
                case 2:
                    ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).facilityStr = arg1;
                    return;
            }
        }
    }

    /** setLayout(Lch/qos/logback/core/Layout;)V */
    public static void setLayout(Object self, Object arg1) throws Throwable {
        arg1 = "The layout of a SyslogAppender cannot be set directly. See also http://logback.qos.ch/codes.html#syslog_layout";
        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1);
        return;
    }

    /** setLazy(Z)V */
    public static void setLazy(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).lazyInit = arg1;
        return;
    }

    /** setMaxMessageSize(I)V */
    public static void setMaxMessageSize(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).maxMessageSize = arg1;
        return;
    }

    /** setPort(I)V */
    public static void setPort(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).port = arg1;
        return;
    }

    /** setSuffixPattern(Ljava/lang/String;)V */
    public static void setSuffixPattern(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).suffixPattern = arg1;
        return;
    }

    /** setSyslogHost(Ljava/lang/String;)V */
    public static void setSyslogHost(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).syslogHost = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).facilityStr;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "The Facility option is mandatory";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).charset;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o1 = api.java.nio.charset.Charset.defaultCharset();
                    ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).charset = o1;
                case 5:
                    i1 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).lazyInit;
                    if (i1 != 0) { block = 8; continue; }
                case 6:
                    i1 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).connect();
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    i0 = i0 + 1;
                case 8:
                    o1 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).layout;
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o1 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).buildLayout();
                    ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).layout = o1;
                case 10:
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    ((api.ch.qos.logback.core.AppenderBase) self).$parent$start();
                case 12:
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.SyslogAppenderBase) self).sos;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.net.SyslogOutputStream) o0).close();
                case 2:
                    ((api.ch.qos.logback.core.AppenderBase) self).$parent$stop();
                    return;
            }
        }
    }
}
