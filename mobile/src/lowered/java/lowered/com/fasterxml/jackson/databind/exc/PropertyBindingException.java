package lowered.com.fasterxml.jackson.databind.exc;

/** com.fasterxml.jackson.databind.exc.PropertyBindingException */
public final class PropertyBindingException {
    public static final int MAX_DESC_LENGTH = 1000;
    public transient String _propertiesAsString;
    /** Ljava/util/Collection; */
    public Object _propertyIds;
    public String _propertyName;
    /** Ljava/lang/Class; */
    public Object _referringClass;

    /** <init>(Lcom/fasterxml/jackson/core/JsonParser;Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;Ljava/lang/Class;Ljava/lang/String;Ljava/util/Collection;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.com.fasterxml.jackson.databind.exc.MismatchedInputException) self).$init(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) self)._referringClass = arg4;
        ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) self)._propertyName = arg5;
        ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) self)._propertyIds = arg6;
        return;
    }

    /** <init>(Ljava/lang/String;Lcom/fasterxml/jackson/core/JsonLocation;Ljava/lang/Class;Ljava/lang/String;Ljava/util/Collection;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0;
        i1 = 0;
        o1 = null;
        o0 = self;
        o2 = arg1;
        o3 = arg2;
        o4 = arg3;
        o5 = arg4;
        o6 = arg5;
        ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) o0).$init(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** getKnownPropertyIds()Ljava/util/Collection; */
    public static Object getKnownPropertyIds(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) self)._propertyIds;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = api.java.util.Collections.unmodifiableCollection(o0);
                    return o0;
            }
        }
    }

    /** getMessageSuffix()Ljava/lang/String; */
    public static Object getMessageSuffix(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) self)._propertiesAsString;
                    if (o0 != null) { block = 11; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) self)._propertyIds;
                    if (o1 == null) { block = 11; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 100;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    o1 = ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) self)._propertyIds;
                    i1 = ((api.java.util.Collection) o1).size();
                    i2 = 1;
                    i3 = 34;
                    if (i1 != i2) { block = 4; continue; }
                case 3:
                    o1 = " (one known property: \"";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) self)._propertyIds;
                    o1 = ((api.java.util.Collection) o1).iterator();
                    o1 = ((api.java.util.Iterator) o1).next();
                    o1 = api.java.lang.String.valueOf(o1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                    block = 10; continue;
                case 4:
                    o2 = " (";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = " known properties: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) self)._propertyIds;
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 6:
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = api.java.lang.String.valueOf(o2);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append$3(i3);
                    i2 = ((api.java.lang.StringBuilder) o0).length();
                    i4 = 1000;
                    if (i2 <= i4) { block = 8; continue; }
                case 7:
                    o1 = " [truncated]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 10; continue;
                case 8:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 9:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 5; continue;
                case 10:
                    o1 = "])";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) self)._propertiesAsString = o0;
                case 11:
                    return o0;
            }
        }
    }

    /** getPropertyName()Ljava/lang/String; */
    public static Object getPropertyName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) self)._propertyName;
        return o0;
    }

    /** getReferringClass()Ljava/lang/Class; */
    public static Object getReferringClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.exc.PropertyBindingException) self)._referringClass;
        return o0;
    }
}
