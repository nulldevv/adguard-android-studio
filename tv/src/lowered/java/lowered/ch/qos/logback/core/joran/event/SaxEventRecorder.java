package lowered.ch.qos.logback.core.joran.event;

/** ch.qos.logback.core.joran.event.SaxEventRecorder */
public final class SaxEventRecorder {
    /** Lch/qos/logback/core/spi/ContextAwareImpl; */
    public Object cai;
    /** Lch/qos/logback/core/joran/spi/ElementPath; */
    public Object globalElementPath;
    /** Lorg/xml/sax/Locator; */
    public Object locator;
    /** Ljava/util/List; */
    public Object saxEventList;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.org.xml.sax.helpers.DefaultHandler) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).saxEventList = o0;
        o0 = api.ch.qos.logback.core.joran.spi.ElementPath.$allocate();
        ((api.ch.qos.logback.core.joran.spi.ElementPath) o0).$init();
        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).globalElementPath = o0;
        o0 = api.ch.qos.logback.core.spi.ContextAwareImpl.$allocate();
        i1 = 0;
        o1 = null;
        ((api.ch.qos.logback.core.spi.ContextAwareImpl) o0).$init(o1, self);
        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).cai = o0;
        return;
    }

    /** <init>(Lch/qos/logback/core/Context;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.org.xml.sax.helpers.DefaultHandler) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).saxEventList = o0;
        o0 = api.ch.qos.logback.core.joran.spi.ElementPath.$allocate();
        ((api.ch.qos.logback.core.joran.spi.ElementPath) o0).$init();
        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).globalElementPath = o0;
        o0 = api.ch.qos.logback.core.spi.ContextAwareImpl.$allocate();
        ((api.ch.qos.logback.core.spi.ContextAwareImpl) o0).$init(arg1, self);
        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).cai = o0;
        return;
    }

    /** buildPullParser()Lorg/xmlpull/v1/sax2/Driver; */
    public static Object buildPullParser(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.org.xmlpull.v1.sax2.Driver.$allocate();
                        ((api.org.xmlpull.v1.sax2.Driver) o0).$init();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 1:
                    try {
                        o1 = "http://xml.org/sax/features/validation";
                        i2 = 0;
                        o2 = null;
                        ((api.org.xmlpull.v1.sax2.Driver) o0).setFeature(o1, i2);
                    } catch (caught.api.org.xml.sax.SAXNotSupportedException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = caughtError;
                    block = 6; continue;
                case 4:
                    try {
                        o1 = "http://xml.org/sax/features/namespaces";
                        i2 = 1;
                        ((api.org.xmlpull.v1.sax2.Driver) o0).setFeature(o1, i2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    return o0;
                case 6:
                    o1 = "Parser configuration error occurred";
                    ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).addError(o1, o0);
                    o2 = api.ch.qos.logback.core.joran.spi.JoranException.$allocate();
                    ((api.ch.qos.logback.core.joran.spi.JoranException) o2).$init(o1, o0);
                    throw (Throwable) o2;
            }
        }
    }

    /** handleError(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void handleError(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).addError(arg1, arg2);
        o0 = api.ch.qos.logback.core.joran.spi.JoranException.$allocate();
        ((api.ch.qos.logback.core.joran.spi.JoranException) o0).$init(arg1, arg2);
        throw (Throwable) o0;
    }

    /** addError(Ljava/lang/String;)V */
    public static void addError(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).cai;
        ((api.ch.qos.logback.core.spi.ContextAwareImpl) o0).addError(arg1);
        return;
    }

    /** addError(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void addError$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).cai;
        ((api.ch.qos.logback.core.spi.ContextAwareImpl) o0).addError(arg1, arg2);
        return;
    }

    /** addInfo(Ljava/lang/String;)V */
    public static void addInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).cai;
        ((api.ch.qos.logback.core.spi.ContextAwareImpl) o0).addInfo(arg1);
        return;
    }

    /** addInfo(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void addInfo$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).cai;
        ((api.ch.qos.logback.core.spi.ContextAwareImpl) o0).addInfo(arg1, arg2);
        return;
    }

    /** addStatus(Lch/qos/logback/core/status/Status;)V */
    public static void addStatus(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).cai;
        ((api.ch.qos.logback.core.spi.ContextAwareImpl) o0).addStatus(arg1);
        return;
    }

    /** addWarn(Ljava/lang/String;)V */
    public static void addWarn(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).cai;
        ((api.ch.qos.logback.core.spi.ContextAwareImpl) o0).addWarn(arg1);
        return;
    }

    /** addWarn(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void addWarn$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).cai;
        ((api.ch.qos.logback.core.spi.ContextAwareImpl) o0).addWarn(arg1, arg2);
        return;
    }

    /** characters([CII)V */
    public static void characters(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null, oA3 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.String.$allocate();
                    ((api.java.lang.String) o0).$init(arg1, arg2, arg3);
                    arg1 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).getLastEvent();
                    arg2 = (arg1 instanceof api.ch.qos.logback.core.joran.event.BodyEvent ? 1 : 0);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.joran.event.BodyEvent.class);
                    ((api.ch.qos.logback.core.joran.event.BodyEvent) arg1).append(o0);
                    block = 4; continue;
                case 2:
                    iA1 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).isSpaceOnly(o0);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).saxEventList;
                    oA2 = api.ch.qos.logback.core.joran.event.BodyEvent.$allocate();
                    oA3 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).getLocator();
                    ((api.ch.qos.logback.core.joran.event.BodyEvent) oA2).$init(o0, oA3);
                    ((api.java.util.List) arg1).add(oA2);
                case 4:
                    return;
            }
        }
    }

    /** endElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V */
    public static void endElement(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg3).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg3 = arg2;
                case 3:
                    o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).saxEventList;
                    o1 = api.ch.qos.logback.core.joran.event.EndEvent.$allocate();
                    o2 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).getLocator();
                    ((api.ch.qos.logback.core.joran.event.EndEvent) o1).$init(arg1, arg2, arg3, o2);
                    ((api.java.util.List) o0).add(o1);
                    arg1 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).globalElementPath;
                    ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).pop();
                    return;
            }
        }
    }

    /** error(Lorg/xml/sax/SAXParseException;)V */
    public static void error(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "XML_PARSING - Parsing error on line ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.org.xml.sax.SAXParseException) arg1).getLineNumber();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = " and column ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.org.xml.sax.SAXParseException) arg1).getColumnNumber();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).addError(o0, arg1);
        return;
    }

    /** fatalError(Lorg/xml/sax/SAXParseException;)V */
    public static void fatalError(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "XML_PARSING - Parsing fatal error on line ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.org.xml.sax.SAXParseException) arg1).getLineNumber();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = " and column ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.org.xml.sax.SAXParseException) arg1).getColumnNumber();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).addError(o0, arg1);
        return;
    }

    /** getContext()Lch/qos/logback/core/Context; */
    public static Object getContext(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).cai;
        o0 = ((api.ch.qos.logback.core.spi.ContextAwareImpl) o0).getContext();
        return o0;
    }

    /** getLastEvent()Lch/qos/logback/core/joran/event/SaxEvent; */
    public static Object getLastEvent(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).saxEventList;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).saxEventList;
                    i0 = ((api.java.util.List) o0).size();
                    o1 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).saxEventList;
                    i0 = i0 + -1;
                    o0 = ((api.java.util.List) o1).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.core.joran.event.SaxEvent.class);
                    return o0;
            }
        }
    }

    /** getLocator()Lorg/xml/sax/Locator; */
    public static Object getLocator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).locator;
        return o0;
    }

    /** getSaxEventList()Ljava/util/List; */
    public static Object getSaxEventList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).saxEventList;
        return o0;
    }

    /** getTagName(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object getTagName(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 1;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    arg1 = arg2;
                case 3:
                    return arg1;
            }
        }
    }

    /** isSpaceOnly(Ljava/lang/String;)Z */
    public static int isSpaceOnly(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.String) arg1).trim();
                    iA1 = ((api.java.lang.String) arg1).length();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** recordEvents(Lorg/xml/sax/InputSource;)Ljava/util/List; */
    public static Object recordEvents(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).buildPullParser();
                case 1:
                    try {
                        ((api.org.xmlpull.v1.sax2.Driver) o0).setContentHandler(self);
                        ((api.org.xmlpull.v1.sax2.Driver) o0).setErrorHandler(self);
                        ((api.org.xmlpull.v1.sax2.Driver) o0).parse(arg1);
                        arg1 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).saxEventList;
                    } catch (caught.api.java.io.EOFException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.org.xml.sax.SAXException error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return arg1;
                case 3:
                    arg1 = caughtError;
                    block = 7; continue;
                case 4:
                    arg1 = caughtError;
                    block = 9; continue;
                case 5:
                    arg1 = caughtError;
                    block = 10; continue;
                case 6:
                    arg1 = caughtError;
                    block = 11; continue;
                case 7:
                    o0 = "Unexpected exception while parsing XML document.";
                case 8:
                    ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).handleError(o0, arg1);
                    block = 12; continue;
                case 9:
                    o0 = api.ch.qos.logback.core.joran.spi.JoranException.$allocate();
                    o1 = "Problem parsing XML document. See previously reported errors.";
                    ((api.ch.qos.logback.core.joran.spi.JoranException) o0).$init(o1, arg1);
                    throw (Throwable) o0;
                case 10:
                    o0 = "I/O error occurred while parsing xml file";
                    block = 8; continue;
                case 11:
                    o0 = ((api.java.lang.Throwable) arg1).getLocalizedMessage();
                    o1 = api.org.xml.sax.SAXParseException.$allocate();
                    o2 = ((api.java.lang.Throwable) arg1).getLocalizedMessage();
                    o3 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).locator;
                    ((api.org.xml.sax.SAXParseException) o1).$init(o2, o3, arg1);
                    ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).handleError(o0, o1);
                case 12:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "This point can never be reached";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** recordEvents(Ljava/io/InputStream;)V */
    public static void recordEvents$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.org.xml.sax.InputSource.$allocate();
        ((api.org.xml.sax.InputSource) o0).$init(arg1);
        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).recordEvents(o0);
        return;
    }

    /** setContext(Lch/qos/logback/core/Context;)V */
    public static void setContext(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).cai;
        ((api.ch.qos.logback.core.spi.ContextAwareImpl) o0).setContext(arg1);
        return;
    }

    /** setDocumentLocator(Lorg/xml/sax/Locator;)V */
    public static void setDocumentLocator(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).locator = arg1;
        return;
    }

    /** startDocument()V */
    public static void startDocument(Object self) throws Throwable {
        return;
    }

    /** startElement(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/xml/sax/Attributes;)V */
    public static void startElement(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg3).length();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o5 = arg3;
                    block = 5; continue;
                case 4:
                    o5 = arg2;
                case 5:
                    arg3 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).getTagName(arg2, o5);
                    o0 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).globalElementPath;
                    ((api.ch.qos.logback.core.joran.spi.ElementPath) o0).push(arg3);
                    arg3 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).globalElementPath;
                    o2 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg3).duplicate();
                    arg3 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).saxEventList;
                    o0 = api.ch.qos.logback.core.joran.event.StartEvent.$allocate();
                    o7 = ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).getLocator();
                    o1 = o0;
                    o3 = arg1;
                    o4 = arg2;
                    o6 = arg4;
                    ((api.ch.qos.logback.core.joran.event.StartEvent) o1).$init(o2, o3, o4, o5, o6, o7);
                    ((api.java.util.List) arg3).add(o0);
                    return;
            }
        }
    }

    /** warning(Lorg/xml/sax/SAXParseException;)V */
    public static void warning(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "XML_PARSING - Parsing warning on line ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.org.xml.sax.SAXParseException) arg1).getLineNumber();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = " and column ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.org.xml.sax.SAXParseException) arg1).getColumnNumber();
        ((api.java.lang.StringBuilder) o0).append(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.ch.qos.logback.core.joran.event.SaxEventRecorder) self).addWarn(o0, arg1);
        return;
    }
}
