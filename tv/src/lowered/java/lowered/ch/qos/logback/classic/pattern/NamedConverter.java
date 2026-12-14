package lowered.ch.qos.logback.classic.pattern;

/** ch.qos.logback.classic.pattern.NamedConverter */
public abstract class NamedConverter {
    /** Lch/qos/logback/classic/pattern/Abbreviator; */
    public Object abbreviator;

    /** getFullyQualifiedName(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/lang/String; */
    public abstract String getFullyQualifiedName(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.ch.qos.logback.classic.pattern.ClassicConverter) self).$init();
        i0 = 0;
        o0 = null;
        ((api.ch.qos.logback.classic.pattern.NamedConverter) self).abbreviator = o0;
        return;
    }

    /** convert(Lch/qos/logback/classic/spi/ILoggingEvent;)Ljava/lang/String; */
    public static Object convert(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.ch.qos.logback.classic.pattern.NamedConverter) self).getFullyQualifiedName(arg1);
                    o0 = ((api.ch.qos.logback.classic.pattern.NamedConverter) self).abbreviator;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = ((api.ch.qos.logback.classic.pattern.Abbreviator) o0).abbreviate(arg1);
                    return arg1;
            }
        }
    }

    /** convert(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object convert$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.spi.ILoggingEvent.class);
        arg1 = ((api.ch.qos.logback.classic.pattern.NamedConverter) self).convert(arg1);
        return arg1;
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.pattern.DynamicConverter) self).getFirstOption();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    try {
                        i0 = api.java.lang.Integer.parseInt(o0);
                        if (i0 != 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o0 = api.ch.qos.logback.classic.pattern.ClassNameOnlyAbbreviator.$allocate();
                        ((api.ch.qos.logback.classic.pattern.ClassNameOnlyAbbreviator) o0).$init();
                        ((api.ch.qos.logback.classic.pattern.NamedConverter) self).abbreviator = o0;
                        block = 5; continue;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        if (i0 <= 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o1 = api.ch.qos.logback.classic.pattern.TargetLengthBasedClassNameAbbreviator.$allocate();
                        ((api.ch.qos.logback.classic.pattern.TargetLengthBasedClassNameAbbreviator) o1).$init(i0);
                        ((api.ch.qos.logback.classic.pattern.NamedConverter) self).abbreviator = o1;
                    } catch (caught.api.java.lang.NumberFormatException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    return;
            }
        }
    }
}
