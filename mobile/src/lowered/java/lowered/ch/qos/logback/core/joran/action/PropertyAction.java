package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.PropertyAction */
public final class PropertyAction {
    public static String INVALID_ATTRIBUTES;
    public static final String RESOURCE_ATTRIBUTE = "resource";

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        return;
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i2 = 0, iA2 = 0, iA3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "substitutionProperty";
                    iA2 = ((api.java.lang.String) o0).$equals(arg2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = "[substitutionProperty] element has been deprecated. Please use the [property] element instead.";
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg2);
                case 2:
                    arg2 = "name";
                    arg2 = ((api.org.xml.sax.Attributes) arg3).getValue(arg2);
                    o0 = "value";
                    o0 = ((api.org.xml.sax.Attributes) arg3).getValue(o0);
                    o1 = "scope";
                    o1 = ((api.org.xml.sax.Attributes) arg3).getValue(o1);
                    o1 = api.ch.qos.logback.core.joran.action.ActionUtil.stringToScope(o1);
                    i2 = ((api.ch.qos.logback.core.joran.action.PropertyAction) self).checkFileAttributeSanity(arg3);
                    o3 = "].";
                    if (i2 == 0) { block = 10; continue; }
                case 3:
                    arg2 = "file";
                    arg2 = ((api.org.xml.sax.Attributes) arg3).getValue(arg2);
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg2);
                case 4:
                    try {
                        arg3 = api.java.io.FileInputStream.$allocate();
                        ((api.java.io.FileInputStream) arg3).$init$2(arg2);
                        arg3 = api.io.sentry.instrumentation.file.SentryFileInputStream$b.c(arg3, arg2);
                        ((api.ch.qos.logback.core.joran.action.PropertyAction) self).loadAndSetProperties(arg1, arg3, o1);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 20; continue;
                case 6:
                    arg1 = caughtError;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Could not read properties file [";
                case 7:
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    ((api.java.lang.StringBuilder) arg3).append(o3);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg2, arg1);
                    block = 20; continue;
                case 8:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg3 = "Could not find properties file [";
                case 9:
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(o3);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    block = 19; continue;
                case 10:
                    i2 = ((api.ch.qos.logback.core.joran.action.PropertyAction) self).checkResourceAttributeSanity(arg3);
                    if (i2 == 0) { block = 16; continue; }
                case 11:
                    arg2 = "resource";
                    arg2 = ((api.org.xml.sax.Attributes) arg3).getValue(arg2);
                    arg2 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg2);
                    arg3 = api.ch.qos.logback.core.util.Loader.getResourceBySelfClassLoader(arg2);
                    if (arg3 != null) { block = 13; continue; }
                case 12:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg3 = "Could not find resource [";
                    block = 9; continue;
                case 13:
                    try {
                        arg3 = ((api.java.net.URL) arg3).openStream();
                        ((api.ch.qos.logback.core.joran.action.PropertyAction) self).loadAndSetProperties(arg1, arg3, o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 20; continue;
                case 15:
                    arg1 = caughtError;
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Could not read resource file [";
                    block = 7; continue;
                case 16:
                    iA3 = ((api.ch.qos.logback.core.joran.action.PropertyAction) self).checkValueNameAttributesSanity(arg3);
                    if (iA3 == 0) { block = 18; continue; }
                case 17:
                    arg3 = api.ch.qos.logback.core.pattern.util.RegularEscapeUtil.basicEscape(o0);
                    arg3 = ((api.java.lang.String) arg3).trim();
                    arg3 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg3);
                    api.ch.qos.logback.core.joran.action.ActionUtil.setProperty(arg1, arg2, arg3, o1);
                    block = 20; continue;
                case 18:
                    arg1 = api.ch.qos.logback.core.joran.action.PropertyAction.INVALID_ATTRIBUTES;
                case 19:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1);
                case 20:
                    return;
            }
        }
    }

    /** checkFileAttributeSanity(Lorg/xml/sax/Attributes;)Z */
    public static int checkFileAttributeSanity(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "file";
                    o0 = ((api.org.xml.sax.Attributes) arg1).getValue(o0);
                    o1 = "name";
                    o1 = ((api.org.xml.sax.Attributes) arg1).getValue(o1);
                    o2 = "value";
                    o2 = ((api.org.xml.sax.Attributes) arg1).getValue(o2);
                    o3 = "resource";
                    arg1 = ((api.org.xml.sax.Attributes) arg1).getValue(o3);
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o2);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** checkResourceAttributeSanity(Lorg/xml/sax/Attributes;)Z */
    public static int checkResourceAttributeSanity(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "file";
                    o0 = ((api.org.xml.sax.Attributes) arg1).getValue(o0);
                    o1 = "name";
                    o1 = ((api.org.xml.sax.Attributes) arg1).getValue(o1);
                    o2 = "value";
                    o2 = ((api.org.xml.sax.Attributes) arg1).getValue(o2);
                    o3 = "resource";
                    arg1 = ((api.org.xml.sax.Attributes) arg1).getValue(o3);
                    iA1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg1);
                    if (iA1 != 0) { block = 5; continue; }
                case 1:
                    iA1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o1);
                    if (iA1 == 0) { block = 5; continue; }
                case 2:
                    iA1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o2);
                    if (iA1 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** checkValueNameAttributesSanity(Lorg/xml/sax/Attributes;)Z */
    public static int checkValueNameAttributesSanity(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "file";
                    o0 = ((api.org.xml.sax.Attributes) arg1).getValue(o0);
                    o1 = "name";
                    o1 = ((api.org.xml.sax.Attributes) arg1).getValue(o1);
                    o2 = "value";
                    o2 = ((api.org.xml.sax.Attributes) arg1).getValue(o2);
                    o3 = "resource";
                    arg1 = ((api.org.xml.sax.Attributes) arg1).getValue(o3);
                    i1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o1);
                    if (i1 != 0) { block = 5; continue; }
                case 1:
                    i1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o2);
                    if (i1 != 0) { block = 5; continue; }
                case 2:
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg1);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }

    /** end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V */
    public static void end(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** finish(Lch/qos/logback/core/joran/spi/InterpretationContext;)V */
    public static void finish(Object self, Object arg1) throws Throwable {
        return;
    }

    /** loadAndSetProperties(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/io/InputStream;Lch/qos/logback/core/joran/action/ActionUtil$Scope;)V */
    public static void loadAndSetProperties(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Properties.$allocate();
        ((api.java.util.Properties) o0).$init();
        ((api.java.util.Properties) o0).load(arg2);
        ((api.java.io.InputStream) arg2).close();
        api.ch.qos.logback.core.joran.action.ActionUtil.setProperties(arg1, o0, arg3);
        return;
    }
}
