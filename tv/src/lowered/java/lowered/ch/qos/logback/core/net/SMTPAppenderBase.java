package lowered.ch.qos.logback.core.net;

/** ch.qos.logback.core.net.SMTPAppenderBase */
public abstract class SMTPAppenderBase {
    /** [Ljavax/mail/internet/InternetAddress; */
    public static Object[] EMPTY_IA_ARRAY;
    public static final long MAX_DELAY_BETWEEN_STATUS_MESSAGES = 1228800000L;
    public boolean asynchronousSending;
    /** Lch/qos/logback/core/spi/CyclicBufferTracker; */
    public Object cbTracker;
    public String charsetEncoding;
    public long delayBetweenStatusMessages;
    /** Lch/qos/logback/core/sift/Discriminator; */
    public Object discriminator;
    public int errorCount;
    /** Lch/qos/logback/core/boolex/EventEvaluator; */
    public Object eventEvaluator;
    public String from;
    public long lastTrackerStatusPrint;
    /** Lch/qos/logback/core/Layout; */
    public Object layout;
    public String localhost;
    public String password;
    /** Ljavax/mail/Session; */
    public Object session;
    public String smtpHost;
    public int smtpPort;
    public boolean ssl;
    public boolean starttls;
    /** Lch/qos/logback/core/Layout; */
    public Object subjectLayout;
    public String subjectStr;
    /** Ljava/util/List; */
    public Object toPatternLayoutList;
    public String username;

    /** eventMarksEndOfLife(Ljava/lang/Object;)Z */
    public abstract boolean eventMarksEndOfLife(Object arg1);

    /** fillBuffer(Lch/qos/logback/core/helpers/CyclicBuffer;Ljava/lang/StringBuffer;)V */
    public abstract void fillBuffer(Object arg1, Object arg2);

    /** makeNewToPatternLayout(Ljava/lang/String;)Lch/qos/logback/core/pattern/PatternLayoutBase; */
    public abstract Object makeNewToPatternLayout(String arg1);

    /** makeSubjectLayout(Ljava/lang/String;)Lch/qos/logback/core/Layout; */
    public abstract Object makeSubjectLayout(String arg1);

    /** subAppend(Lch/qos/logback/core/helpers/CyclicBuffer;Ljava/lang/Object;)V */
    public abstract void subAppend(Object arg1, Object arg2);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = new api.javax.mail.internet.InternetAddress[i0];
        api.ch.qos.logback.core.net.SMTPAppenderBase.EMPTY_IA_ARRAY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        ((api.ch.qos.logback.core.AppenderBase) self).$init();
        l0 = 0L;
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).lastTrackerStatusPrint = l0;
        l0 = 300000L;
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).delayBetweenStatusMessages = l0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).toPatternLayoutList = o0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).subjectStr = o0;
        i0 = 25;
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).smtpPort = i0;
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).starttls = i0;
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).ssl = i0;
        i1 = 1;
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).asynchronousSending = i1;
        o1 = "UTF-8";
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).charsetEncoding = o1;
        o1 = api.ch.qos.logback.core.sift.DefaultDiscriminator.$allocate();
        ((api.ch.qos.logback.core.sift.DefaultDiscriminator) o1).$init();
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).discriminator = o1;
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).errorCount = i0;
        return;
    }

    /** buildSessionFromProperties()Ljavax/mail/Session; */
    public static Object buildSessionFromProperties(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Properties.$allocate();
                    o1 = api.ch.qos.logback.core.util.OptionHelper.getSystemProperties();
                    ((api.java.util.Properties) o0).$init(o1);
                    o1 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).smtpHost;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o2 = "mail.smtp.host";
                    ((api.java.util.Properties) o0).put(o2, o1);
                case 2:
                    i1 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).smtpPort;
                    o1 = api.java.lang.Integer.$toString(i1);
                    o2 = "mail.smtp.port";
                    ((api.java.util.Properties) o0).put(o2, o1);
                    o1 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).localhost;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = "mail.smtp.localhost";
                    ((api.java.util.Properties) o0).put(o2, o1);
                case 4:
                    o1 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).username;
                    o2 = "true";
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    o1 = api.ch.qos.logback.core.net.LoginAuthenticator.$allocate();
                    o3 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).username;
                    o4 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).password;
                    ((api.ch.qos.logback.core.net.LoginAuthenticator) o1).$init(o3, o4);
                    o3 = "mail.smtp.auth";
                    ((api.java.util.Properties) o0).put(o3, o2);
                    block = 7; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    i3 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).isSTARTTLS();
                    if (i3 == 0) { block = 10; continue; }
                case 8:
                    i3 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).isSSL();
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o2 = "Both SSL and StartTLS cannot be enabled simultaneously";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o2);
                    block = 14; continue;
                case 10:
                    i3 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).isSTARTTLS();
                    if (i3 == 0) { block = 12; continue; }
                case 11:
                    o3 = "mail.smtp.starttls.enable";
                    ((api.java.util.Properties) o0).put(o3, o2);
                    o3 = "mail.transport.protocol";
                    ((api.java.util.Properties) o0).put(o3, o2);
                case 12:
                    i3 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).isSSL();
                    if (i3 == 0) { block = 14; continue; }
                case 13:
                    o3 = "mail.smtp.ssl.enable";
                    ((api.java.util.Properties) o0).put(o3, o2);
                case 14:
                    o0 = api.javax.mail.Session.getInstance(o0, o1);
                    return o0;
            }
        }
    }

    /** parseAddress(Ljava/lang/Object;)Ljava/util/List; */
    public static Object parseAddress(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).toPatternLayoutList;
                    i0 = ((api.java.util.List) o0).size();
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 10; continue; }
                case 2:
                    try {
                        o3 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).toPatternLayoutList;
                        o3 = ((api.java.util.List) o3).get(i2);
                        o3 = bridge.Runtime.cast(o3, api.ch.qos.logback.core.pattern.PatternLayoutBase.class);
                        o3 = ((api.ch.qos.logback.core.Layout) o3).doLayout(arg1);
                        if (o3 == null) { block = 8; continue; }
                    } catch (caught.api.javax.mail.internet.AddressException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        i4 = ((api.java.lang.String) o3).length();
                        if (i4 != 0) { block = 5; continue; }
                    } catch (caught.api.javax.mail.internet.AddressException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        block = 8; continue;
                    } catch (caught.api.javax.mail.internet.AddressException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i4 = 1;
                        o3 = api.javax.mail.internet.InternetAddress.parse(o3, i4);
                        o3 = api.java.util.Arrays.asList(o3);
                        ((api.java.util.List) o1).addAll(o3);
                    } catch (caught.api.javax.mail.internet.AddressException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = caughtError;
                    block = 9; continue;
                case 8:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 9:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Could not parse email address for [";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o4 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).toPatternLayoutList;
                    o2 = ((api.java.util.List) o4).get(i2);
                    ((api.java.lang.StringBuilder) o3).append$2(o2);
                    o2 = "] for event [";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    ((api.java.lang.StringBuilder) o3).append$2(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1, o0);
                case 10:
                    return o1;
            }
        }
    }

    /** addTo(Ljava/lang/String;)V */
    public static void addTo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    arg1 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).makeNewToPatternLayout(arg1);
                    o0 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                    ((api.ch.qos.logback.core.LayoutBase) arg1).setContext(o0);
                    ((api.ch.qos.logback.core.pattern.PatternLayoutBase) arg1).start();
                    o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).toPatternLayoutList;
                    ((api.java.util.List) o0).add(arg1);
                    return;
                case 3:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Null or empty <to> property";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** append(Ljava/lang/Object;)V */
    public static void append(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L, l5 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).checkEntryConditions();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).discriminator;
                    o0 = ((api.ch.qos.logback.core.sift.Discriminator) o0).getDiscriminatingValue(arg1);
                    l1 = api.java.lang.System.currentTimeMillis();
                    o3 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).cbTracker;
                    o3 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) o3).getOrCreate(o0, l1);
                    o3 = bridge.Runtime.cast(o3, api.ch.qos.logback.core.helpers.CyclicBuffer.class);
                    ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).subAppend(o3, arg1);
                case 3:
                    try {
                        o4 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).eventEvaluator;
                        i4 = ((api.ch.qos.logback.core.boolex.EventEvaluator) o4).evaluate(arg1);
                        if (i4 == 0) { block = 11; continue; }
                    } catch (caught.api.ch.qos.logback.core.boolex.EvaluationException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o4 = api.ch.qos.logback.core.helpers.CyclicBuffer.$allocate();
                        ((api.ch.qos.logback.core.helpers.CyclicBuffer) o4).$init(o3);
                        ((api.ch.qos.logback.core.helpers.CyclicBuffer) o3).clear();
                        i3 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).asynchronousSending;
                        if (i3 == 0) { block = 7; continue; }
                    } catch (caught.api.ch.qos.logback.core.boolex.EvaluationException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o3 = api.ch.qos.logback.core.net.SMTPAppenderBase$SenderRunnable.$allocate();
                        ((api.ch.qos.logback.core.net.SMTPAppenderBase$SenderRunnable) o3).$init(self, o4, arg1);
                        o4 = ((api.ch.qos.logback.core.spi.ContextAwareBase) self).context;
                        o4 = ((api.ch.qos.logback.core.Context) o4).getScheduledExecutorService();
                        ((api.java.util.concurrent.Executor) o4).execute(o3);
                        block = 11; continue;
                    } catch (caught.api.ch.qos.logback.core.boolex.EvaluationException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o3 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.ch.qos.logback.core.boolex.EvaluationException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).sendBuffer(o4, arg1);
                    } catch (caught.api.ch.qos.logback.core.boolex.EvaluationException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    i4 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).errorCount;
                    i4 = i4 + 1;
                    ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).errorCount = i4;
                    i5 = 4;
                    if (i4 >= i5) { block = 11; continue; }
                case 10:
                    o4 = "SMTPAppender\'s EventEvaluator threw an Exception-";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o4, o3);
                case 11:
                    iA1 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).eventMarksEndOfLife(arg1);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    arg1 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).cbTracker;
                    ((api.ch.qos.logback.core.spi.AbstractComponentTracker) arg1).endOfLife(o0);
                case 13:
                    arg1 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).cbTracker;
                    ((api.ch.qos.logback.core.spi.AbstractComponentTracker) arg1).removeStaleComponents(l1);
                    l3 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).lastTrackerStatusPrint;
                    l5 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).delayBetweenStatusMessages;
                    l3 = l3 + l5;
                    iA1 = Long.compare(l3, l1);
                    if (iA1 >= 0) { block = 16; continue; }
                case 14:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = "SMTPAppender [";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.ch.qos.logback.core.AppenderBase) self).name;
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = "] is tracking [";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).cbTracker;
                    i0 = ((api.ch.qos.logback.core.spi.AbstractComponentTracker) o0).getComponentCount();
                    ((api.java.lang.StringBuilder) arg1).append(i0);
                    o0 = "] buffers";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                    ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).lastTrackerStatusPrint = l1;
                    l0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).delayBetweenStatusMessages;
                    l2 = 1228800000L;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 >= 0) { block = 16; continue; }
                case 15:
                    l2 = 4L;
                    l0 = l0 * l2;
                    ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).delayBetweenStatusMessages = l0;
                case 16:
                    return;
            }
        }
    }

    /** checkEntryConditions()Z */
    public static int checkEntryConditions(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.AppenderBase) self).started;
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Attempting to append to a non-started appender: ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.ch.qos.logback.core.AppenderBase) self).getName();
                case 2:
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    return i1;
                case 3:
                    o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).eventEvaluator;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "No EventEvaluator is set for appender [";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.ch.qos.logback.core.AppenderBase) self).name;
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = "].";
                    block = 2; continue;
                case 5:
                    o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).layout;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "No layout set for appender named [";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.ch.qos.logback.core.AppenderBase) self).name;
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = "]. For more information, please visit http://logback.qos.ch/codes.html#smtp_no_layout";
                    block = 2; continue;
                case 7:
                    i0 = 1;
                    return i0;
            }
        }
    }

    /** getAddress(Ljava/lang/String;)Ljavax/mail/internet/InternetAddress; */
    public static Object getAddress(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.javax.mail.internet.InternetAddress.$allocate();
                        ((api.javax.mail.internet.InternetAddress) o0).$init(arg1);
                    } catch (caught.api.javax.mail.internet.AddressException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Could not parse address [";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "].";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1, o0);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getCharsetEncoding()Ljava/lang/String; */
    public static Object getCharsetEncoding(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).charsetEncoding;
        return o0;
    }

    /** getCyclicBufferTracker()Lch/qos/logback/core/spi/CyclicBufferTracker; */
    public static Object getCyclicBufferTracker(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).cbTracker;
        return o0;
    }

    /** getDiscriminator()Lch/qos/logback/core/sift/Discriminator; */
    public static Object getDiscriminator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).discriminator;
        return o0;
    }

    /** getFrom()Ljava/lang/String; */
    public static Object getFrom(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).from;
        return o0;
    }

    /** getLayout()Lch/qos/logback/core/Layout; */
    public static Object getLayout(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).layout;
        return o0;
    }

    /** getLocalhost()Ljava/lang/String; */
    public static Object getLocalhost(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).localhost;
        return o0;
    }

    /** getPassword()Ljava/lang/String; */
    public static Object getPassword(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).password;
        return o0;
    }

    /** getSMTPHost()Ljava/lang/String; */
    public static Object getSMTPHost(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).getSmtpHost();
        return o0;
    }

    /** getSMTPPort()I */
    public static int getSMTPPort(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).getSmtpPort();
        return i0;
    }

    /** getSmtpHost()Ljava/lang/String; */
    public static Object getSmtpHost(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).smtpHost;
        return o0;
    }

    /** getSmtpPort()I */
    public static int getSmtpPort(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).smtpPort;
        return i0;
    }

    /** getSubject()Ljava/lang/String; */
    public static Object getSubject(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).subjectStr;
        return o0;
    }

    /** getToAsListOfString()Ljava/util/List; */
    public static Object getToAsListOfString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).toPatternLayoutList;
                    o1 = ((api.java.util.List) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.ch.qos.logback.core.pattern.PatternLayoutBase.class);
                    o2 = ((api.ch.qos.logback.core.pattern.PatternLayoutBase) o2).getPattern();
                    ((api.java.util.List) o0).add(o2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** getToList()Ljava/util/List; */
    public static Object getToList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).toPatternLayoutList;
        return o0;
    }

    /** getUsername()Ljava/lang/String; */
    public static Object getUsername(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).username;
        return o0;
    }

    /** isAsynchronousSending()Z */
    public static int isAsynchronousSending(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).asynchronousSending;
        return i0;
    }

    /** isSSL()Z */
    public static int isSSL(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).ssl;
        return i0;
    }

    /** isSTARTTLS()Z */
    public static int isSTARTTLS(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).starttls;
        return i0;
    }

    /** sendBuffer(Lch/qos/logback/core/helpers/CyclicBuffer;Ljava/lang/Object;)V */
    public static void sendBuffer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.javax.mail.internet.MimeBodyPart.$allocate();
                        ((api.javax.mail.internet.MimeBodyPart) o0).$init();
                        o1 = api.java.lang.StringBuffer.$allocate();
                        ((api.java.lang.StringBuffer) o1).$init();
                        o2 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).layout;
                        o2 = ((api.ch.qos.logback.core.Layout) o2).getFileHeader();
                        if (o2 == null) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    try {
                        ((api.java.lang.StringBuffer) o1).append(o2);
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    try {
                        arg1 = caughtError;
                        block = 25; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 3:
                    try {
                        o2 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).layout;
                        o2 = ((api.ch.qos.logback.core.Layout) o2).getPresentationHeader();
                        if (o2 == null) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 4:
                    try {
                        ((api.java.lang.StringBuffer) o1).append(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 5:
                    try {
                        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).fillBuffer(arg1, o1);
                        o2 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).layout;
                        o2 = ((api.ch.qos.logback.core.Layout) o2).getPresentationFooter();
                        if (o2 == null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 6:
                    try {
                        ((api.java.lang.StringBuffer) o1).append(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 7:
                    try {
                        o2 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).layout;
                        o2 = ((api.ch.qos.logback.core.Layout) o2).getFileFooter();
                        if (o2 == null) { block = 9; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 8:
                    try {
                        ((api.java.lang.StringBuffer) o1).append(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 9:
                    try {
                        o2 = "Undefined subject";
                        o3 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).subjectLayout;
                        if (o3 == null) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 10:
                    try {
                        o2 = ((api.ch.qos.logback.core.Layout) o3).doLayout(arg2);
                        i3 = -1;
                        if (o2 == null) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 11:
                    try {
                        i4 = 10;
                        i4 = ((api.java.lang.String) o2).indexOf(i4);
                        block = 13; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 12:
                    try {
                        i4 = i3;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 13:
                    try {
                        if (i4 <= i3) { block = 15; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 14:
                    try {
                        i3 = 0;
                        o3 = null;
                        o2 = ((api.java.lang.String) o2).substring(i3, i4);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 15:
                    try {
                        o3 = api.javax.mail.internet.MimeMessage.$allocate();
                        o4 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).session;
                        ((api.javax.mail.internet.MimeMessage) o3).$init(o4);
                        o4 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).from;
                        if (o4 == null) { block = 17; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 16:
                    try {
                        o4 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).getAddress(o4);
                        ((api.javax.mail.internet.MimeMessage) o3).setFrom(o4);
                        block = 18; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 17:
                    try {
                        ((api.javax.mail.internet.MimeMessage) o3).setFrom();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 18:
                    try {
                        o4 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).charsetEncoding;
                        ((api.javax.mail.internet.MimeMessage) o3).setSubject(o2, o4);
                        o4 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).parseAddress(arg2);
                        i5 = ((api.java.util.List) o4).isEmpty();
                        if (i5 == 0) { block = 20; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 19:
                    try {
                        arg1 = "Empty destination address. Aborting email transmission";
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                        return;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 20:
                    try {
                        o5 = api.ch.qos.logback.core.net.SMTPAppenderBase.EMPTY_IA_ARRAY;
                        o4 = ((api.java.util.List) o4).toArray(o5);
                        o4 = bridge.Runtime.cast(o4, api.javax.mail.internet.InternetAddress[].class);
                        o5 = api.javax.mail.Message$RecipientType.TO;
                        ((api.javax.mail.internet.MimeMessage) o3).setRecipients(o5, o4);
                        o5 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).layout;
                        o5 = ((api.ch.qos.logback.core.Layout) o5).getContentType();
                        i6 = api.ch.qos.logback.core.util.ContentTypeUtil.isTextual(o5);
                        if (i6 == 0) { block = 22; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 21:
                    try {
                        o1 = ((api.java.lang.StringBuffer) o1).$toString();
                        o6 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).charsetEncoding;
                        o5 = api.ch.qos.logback.core.util.ContentTypeUtil.getSubType(o5);
                        ((api.javax.mail.internet.MimeBodyPart) o0).setText(o1, o6, o5);
                        block = 23; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 22:
                    try {
                        o1 = ((api.java.lang.StringBuffer) o1).$toString();
                        o5 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).layout;
                        o5 = ((api.ch.qos.logback.core.Layout) o5).getContentType();
                        ((api.javax.mail.internet.MimeBodyPart) o0).setContent(o1, o5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 23:
                    try {
                        o1 = api.javax.mail.internet.MimeMultipart.$allocate();
                        ((api.javax.mail.internet.MimeMultipart) o1).$init();
                        ((api.javax.mail.Multipart) o1).addBodyPart(o0);
                        ((api.javax.mail.internet.MimeMessage) o3).setContent(o1);
                        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).updateMimeMsg(o3, arg1, arg2);
                        arg1 = api.java.util.Date.$allocate();
                        ((api.java.util.Date) arg1).$init();
                        ((api.javax.mail.internet.MimeMessage) o3).setSentDate(arg1);
                        arg1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) arg1).$init();
                        arg2 = "About to send out SMTP message \"";
                        ((api.java.lang.StringBuilder) arg1).append(arg2);
                        ((api.java.lang.StringBuilder) arg1).append(o2);
                        arg2 = "\" to ";
                        ((api.java.lang.StringBuilder) arg1).append(arg2);
                        arg2 = api.java.util.Arrays.$toString$2(o4);
                        ((api.java.lang.StringBuilder) arg1).append(arg2);
                        arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                        ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addInfo(arg1);
                        api.javax.mail.Transport.send(o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 24:
                    block = 26; continue;
                case 25:
                    arg2 = "Error occurred while sending e-mail notification.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg2, arg1);
                case 26:
                    return;
            }
        }
    }

    /** setAsynchronousSending(Z)V */
    public static void setAsynchronousSending(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).asynchronousSending = arg1;
        return;
    }

    /** setCharsetEncoding(Ljava/lang/String;)V */
    public static void setCharsetEncoding(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).charsetEncoding = arg1;
        return;
    }

    /** setCyclicBufferTracker(Lch/qos/logback/core/spi/CyclicBufferTracker;)V */
    public static void setCyclicBufferTracker(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).cbTracker = arg1;
        return;
    }

    /** setDiscriminator(Lch/qos/logback/core/sift/Discriminator;)V */
    public static void setDiscriminator(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).discriminator = arg1;
        return;
    }

    /** setEvaluator(Lch/qos/logback/core/boolex/EventEvaluator;)V */
    public static void setEvaluator(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).eventEvaluator = arg1;
        return;
    }

    /** setFrom(Ljava/lang/String;)V */
    public static void setFrom(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).from = arg1;
        return;
    }

    /** setLayout(Lch/qos/logback/core/Layout;)V */
    public static void setLayout(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).layout = arg1;
        return;
    }

    /** setLocalhost(Ljava/lang/String;)V */
    public static void setLocalhost(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).localhost = arg1;
        return;
    }

    /** setPassword(Ljava/lang/String;)V */
    public static void setPassword(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).password = arg1;
        return;
    }

    /** setSMTPHost(Ljava/lang/String;)V */
    public static void setSMTPHost(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).setSmtpHost(arg1);
        return;
    }

    /** setSMTPPort(I)V */
    public static void setSMTPPort(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).setSmtpPort(arg1);
        return;
    }

    /** setSSL(Z)V */
    public static void setSSL(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).ssl = arg1;
        return;
    }

    /** setSTARTTLS(Z)V */
    public static void setSTARTTLS(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).starttls = arg1;
        return;
    }

    /** setSmtpHost(Ljava/lang/String;)V */
    public static void setSmtpHost(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).smtpHost = arg1;
        return;
    }

    /** setSmtpPort(I)V */
    public static void setSmtpPort(Object self, int arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).smtpPort = arg1;
        return;
    }

    /** setSubject(Ljava/lang/String;)V */
    public static void setSubject(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).subjectStr = arg1;
        return;
    }

    /** setUsername(Ljava/lang/String;)V */
    public static void setUsername(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).username = arg1;
        return;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).cbTracker;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.ch.qos.logback.core.spi.CyclicBufferTracker.$allocate();
                    ((api.ch.qos.logback.core.spi.CyclicBufferTracker) o0).$init();
                    ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).cbTracker = o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).buildSessionFromProperties();
                    ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).session = o0;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = "Failed to obtain javax.mail.Session. Cannot start.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(o0);
                    return;
                case 4:
                    o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).subjectStr;
                    o0 = ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).makeSubjectLayout(o0);
                    ((api.ch.qos.logback.core.net.SMTPAppenderBase) self).subjectLayout = o0;
                    i0 = 1;
                    ((api.ch.qos.logback.core.AppenderBase) self).started = i0;
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        ((api.ch.qos.logback.core.AppenderBase) self).started = i0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    bridge.Runtime.unlock(self);
                    return;
                case 3:
                    o0 = caughtError;
                    bridge.Runtime.unlock(self);
                    throw (Throwable) o0;
            }
        }
    }

    /** updateMimeMsg(Ljavax/mail/internet/MimeMessage;Lch/qos/logback/core/helpers/CyclicBuffer;Ljava/lang/Object;)V */
    public static void updateMimeMsg(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        return;
    }
}
