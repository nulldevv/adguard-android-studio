package lowered.ch.qos.logback.core.joran.event;

/** ch.qos.logback.core.joran.event.StartEvent */
public final class StartEvent {
    /** Lorg/xml/sax/Attributes; */
    public Object attributes;
    /** Lch/qos/logback/core/joran/spi/ElementPath; */
    public Object elementPath;

    /** <init>(Lch/qos/logback/core/joran/spi/ElementPath;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lorg/xml/sax/Attributes;Lorg/xml/sax/Locator;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.ch.qos.logback.core.joran.event.SaxEvent) self).$init(arg2, arg3, arg4, arg6);
        arg2 = api.org.xml.sax.helpers.AttributesImpl.$allocate();
        ((api.org.xml.sax.helpers.AttributesImpl) arg2).$init(arg5);
        ((api.ch.qos.logback.core.joran.event.StartEvent) self).attributes = arg2;
        ((api.ch.qos.logback.core.joran.event.StartEvent) self).elementPath = arg1;
        return;
    }

    /** getAttributes()Lorg/xml/sax/Attributes; */
    public static Object getAttributes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.event.StartEvent) self).attributes;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    o1 = "StartEvent(";
                    ((api.java.lang.StringBuilder) o0).$init$2(o1);
                    o1 = ((api.ch.qos.logback.core.joran.event.SaxEvent) self).getQName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.joran.event.StartEvent) self).attributes;
                    if (o1 == null) { block = 6; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                case 2:
                    o2 = ((api.ch.qos.logback.core.joran.event.StartEvent) self).attributes;
                    i2 = ((api.org.xml.sax.Attributes) o2).getLength();
                    if (i1 >= i2) { block = 6; continue; }
                case 3:
                    if (i1 <= 0) { block = 5; continue; }
                case 4:
                    i2 = 32;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                case 5:
                    o2 = ((api.ch.qos.logback.core.joran.event.StartEvent) self).attributes;
                    o2 = ((api.org.xml.sax.Attributes) o2).getLocalName(i1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = "=\"";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = ((api.ch.qos.logback.core.joran.event.StartEvent) self).attributes;
                    o2 = ((api.org.xml.sax.Attributes) o2).getValue(i1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = "\"";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i1 = i1 + 1;
                    block = 2; continue;
                case 6:
                    o1 = ")  [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.joran.event.SaxEvent) self).locator;
                    i1 = ((api.org.xml.sax.Locator) o1).getLineNumber();
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = ",";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.ch.qos.logback.core.joran.event.SaxEvent) self).locator;
                    i1 = ((api.org.xml.sax.Locator) o1).getColumnNumber();
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
