package lowered.ch.qos.logback.core.joran.action;

/** ch.qos.logback.core.joran.action.AbstractIncludeAction */
public abstract class AbstractIncludeAction {
    public static final String FILE_ATTR = "file";
    public static final String OPTIONAL_ATTR = "optional";
    public static final String RESOURCE_ATTR = "resource";
    public static final String URL_ATTR = "url";
    public String attributeInUse;
    public boolean optional;

    /** processInclude(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/net/URL;)V */
    public abstract void processInclude(Object arg1, Object arg2);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.ch.qos.logback.core.joran.action.Action) self).$init();
        return;
    }

    /** attributeToURL(Ljava/lang/String;)Ljava/net/URL; */
    public static Object attributeToURL(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "URL [";
                case 1:
                    try {
                        o1 = api.java.net.URL.$allocate();
                        ((api.java.net.URL) o1).$init(arg1);
                        o2 = ((api.java.net.URL) o1).openStream();
                        ((api.java.io.InputStream) o2).close();
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return o1;
                case 3:
                    o1 = caughtError;
                    block = 5; continue;
                case 4:
                    o1 = caughtError;
                    block = 7; continue;
                case 5:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "] cannot be opened.";
                case 6:
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).optionalWarning(arg1, o1);
                    block = 8; continue;
                case 7:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "] is not well formed.";
                    block = 6; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** checkAttributes(Lorg/xml/sax/Attributes;)Z */
    public static int checkAttributes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "file";
                    o1 = ((api.org.xml.sax.Attributes) arg1).getValue(o0);
                    o2 = "url";
                    o3 = ((api.org.xml.sax.Attributes) arg1).getValue(o2);
                    o4 = "resource";
                    arg1 = ((api.org.xml.sax.Attributes) arg1).getValue(o4);
                    i1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o1);
                    i5 = 1;
                    i1 = i1 ^ i5;
                    i3 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o3);
                    if (i3 != 0) { block = 2; continue; }
                case 1:
                    i1 = i1 + 1;
                case 2:
                    iA1 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg1);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    i1 = i1 + 1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    i3 = 0;
                    o3 = null;
                    if (i1 != 0) { block = 7; continue; }
                case 5:
                    o1 = "One of \"%1$s\", \"%2$s\" or \"%3$s\" attributes must be set.";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o4, (api.java.lang.Object) o2};
                    o0 = api.java.lang.String.format(o1, o0);
                case 6:
                    ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).optionalWarning(o0, o3);
                    return iA1;
                case 7:
                    if (i1 <= i5) { block = 9; continue; }
                case 8:
                    o1 = "Only one of \"%1$s\", \"%2$s\" or \"%3$s\" attributes should be set.";
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o4, (api.java.lang.Object) o2};
                    o0 = api.java.lang.String.format(o1, o0);
                    block = 6; continue;
                case 9:
                    if (i1 != i5) { block = 11; continue; }
                case 10:
                    return i5;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "Count value [";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = "] is not expected";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** filePathAsURL(Ljava/lang/String;)Ljava/net/URL; */
    public static Object filePathAsURL(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.io.File.$allocate();
                    ((api.java.io.File) o0).$init(arg1);
                    i1 = ((api.java.io.File) o0).exists();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    i1 = ((api.java.io.File) o0).isFile();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg1 = ((api.java.io.File) o0).toURI();
                case 4:
                    try {
                        arg1 = ((api.java.net.URI) arg1).toURL();
                    } catch (caught.api.java.net.MalformedURLException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return arg1;
                case 6:
                    arg1 = caughtError;
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    return o2;
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "File does not exist [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.io.FileNotFoundException.$allocate();
                    ((api.java.io.FileNotFoundException) o1).$init(arg1);
                    ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).optionalWarning(o0, o1);
                    return o2;
            }
        }
    }

    /** getInputURL(Lch/qos/logback/core/joran/spi/InterpretationContext;Lorg/xml/sax/Attributes;)Ljava/net/URL; */
    public static Object getInputURL(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "file";
                    o0 = ((api.org.xml.sax.Attributes) arg2).getValue(o0);
                    o1 = "url";
                    o1 = ((api.org.xml.sax.Attributes) arg2).getValue(o1);
                    o2 = "resource";
                    arg2 = ((api.org.xml.sax.Attributes) arg2).getValue(o2);
                    i2 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o0);
                    if (i2 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(o0);
                    ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).attributeInUse = arg1;
                    arg1 = ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).filePathAsURL(arg1);
                    return arg1;
                case 2:
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(o1);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(o1);
                    ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).attributeInUse = arg1;
                    arg1 = ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).attributeToURL(arg1);
                    return arg1;
                case 4:
                    i0 = api.ch.qos.logback.core.util.OptionHelper.isEmpty(arg2);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.ch.qos.logback.core.joran.spi.InterpretationContext) arg1).subst(arg2);
                    ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).attributeInUse = arg1;
                    arg1 = ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).resourceAsURL(arg1);
                    return arg1;
                case 6:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "A URL stream should have been returned";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** resourceAsURL(Ljava/lang/String;)Ljava/net/URL; */
    public static Object resourceAsURL(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.util.Loader.getResourceBySelfClassLoader(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Could not find resource corresponding to [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    i0 = 0;
                    o0 = null;
                    ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).optionalWarning(arg1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** begin(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void begin(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = 0;
                    arg2 = null;
                    ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).attributeInUse = arg2;
                    arg2 = "optional";
                    arg2 = ((api.org.xml.sax.Attributes) arg3).getValue(arg2);
                    i0 = 0;
                    o0 = null;
                    iA2 = api.ch.qos.logback.core.util.OptionHelper.toBoolean(arg2, i0);
                    ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).optional = iA2;
                    iA2 = ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).checkAttributes(arg3);
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        arg2 = ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).getInputURL(arg1, arg3);
                        if (arg2 == null) { block = 6; continue; }
                    } catch (caught.api.ch.qos.logback.core.joran.spi.JoranException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).processInclude(arg1, arg2);
                    } catch (caught.api.ch.qos.logback.core.joran.spi.JoranException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Error while parsing ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).attributeInUse;
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).optionalWarning(arg2, arg1);
                case 6:
                    return;
            }
        }
    }

    /** close(Ljava/io/InputStream;)V */
    public static void close(Object self, Object arg1) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return;
            }
        }
    }

    /** end(Lch/qos/logback/core/joran/spi/InterpretationContext;Ljava/lang/String;)V */
    public static void end(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** getAttributeInUse()Ljava/lang/String; */
    public static Object getAttributeInUse(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).attributeInUse;
        return o0;
    }

    /** handleError(Ljava/lang/String;Ljava/lang/Exception;)V */
    public static void handleError(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    i0 = (arg2 instanceof api.java.io.FileNotFoundException ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    i0 = (arg2 instanceof api.java.net.UnknownHostException ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addWarn(arg1, arg2);
                    block = 5; continue;
                case 4:
                    ((api.ch.qos.logback.core.spi.ContextAwareBase) self).addError(arg1, arg2);
                case 5:
                    return;
            }
        }
    }

    /** isOptional()Z */
    public static int isOptional(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).optional;
        return i0;
    }

    /** optionalWarning(Ljava/lang/String;Ljava/lang/Exception;)V */
    public static void optionalWarning(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).isOptional();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.joran.action.AbstractIncludeAction) self).handleError(arg1, arg2);
                case 2:
                    return;
            }
        }
    }
}
