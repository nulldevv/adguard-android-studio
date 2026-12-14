package lowered.com.fasterxml.jackson.databind.ser.std;

/** com.fasterxml.jackson.databind.ser.std.InetSocketAddressSerializer */
public final class InetSocketAddressSerializer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.net.InetSocketAddress.class;
        ((api.com.fasterxml.jackson.databind.ser.std.StdScalarSerializer) self).$init(o0);
        return;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.net.InetSocketAddress.class);
        ((api.com.fasterxml.jackson.databind.ser.std.InetSocketAddressSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }

    /** serialize(Ljava/net/InetSocketAddress;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.java.net.InetSocketAddress) arg1).getAddress();
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.net.InetSocketAddress) arg1).getHostName();
                    block = 3; continue;
                case 2:
                    o0 = ((api.java.net.InetAddress) arg3).$toString();
                    o0 = ((api.java.lang.String) o0).trim();
                case 3:
                    i1 = 47;
                    i1 = ((api.java.lang.String) o0).indexOf(i1);
                    if (i1 < 0) { block = 10; continue; }
                case 4:
                    if (i1 != 0) { block = 9; continue; }
                case 5:
                    iA3 = (arg3 instanceof api.java.net.Inet6Address ? 1 : 0);
                    i1 = 1;
                    if (iA3 == 0) { block = 8; continue; }
                case 6:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o2 = "[";
                    ((api.java.lang.StringBuilder) arg3).append(o2);
                    o0 = ((api.java.lang.String) o0).substring(i1);
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    o0 = "]";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    arg3 = ((api.java.lang.StringBuilder) arg3).$toString();
                case 7:
                    o0 = arg3;
                    block = 10; continue;
                case 8:
                    arg3 = ((api.java.lang.String) o0).substring(i1);
                    block = 7; continue;
                case 9:
                    iA3 = 0;
                    arg3 = null;
                    o0 = ((api.java.lang.String) o0).substring(iA3, i1);
                case 10:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    o0 = ":";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    iA1 = ((api.java.net.InetSocketAddress) arg1).getPort();
                    ((api.java.lang.StringBuilder) arg3).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString(arg1);
                    return;
            }
        }
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.net.InetSocketAddress.class);
        ((api.com.fasterxml.jackson.databind.ser.std.InetSocketAddressSerializer) self).serializeWithType(arg1, arg2, arg3, arg4);
        return;
    }

    /** serializeWithType(Ljava/net/InetSocketAddress;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.net.InetSocketAddress.class;
        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).typeId$2(arg1, o0, o1);
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, o0);
        ((api.com.fasterxml.jackson.databind.ser.std.InetSocketAddressSerializer) self).serialize(arg1, arg2, arg3);
        ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypeSuffix(arg2, o0);
        return;
    }
}
