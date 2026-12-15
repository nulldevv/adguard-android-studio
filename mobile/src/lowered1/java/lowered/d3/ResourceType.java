package lowered.d3;

/** ResourceType.java (d3.a) */
public final class ResourceType {
    /** [Ld3/a; */
    public static Object[] $VALUES;
    /** Ld3/a; */
    public static Object ANY;
    /** Ld3/a; */
    public static Object DOCUMENT;
    /** Ld3/a; */
    public static Object FONT;
    /** Ld3/a; */
    public static Object IMAGE;
    /** Ld3/a; */
    public static Object MEDIA;
    /** Ld3/a; */
    public static Object OBJECT;
    /** Ld3/a; */
    public static Object OTHER;
    /** Ld3/a; */
    public static Object PING;
    /** Ld3/a; */
    public static Object SCRIPT;
    /** Ld3/a; */
    public static Object STYLESHEET;
    /** Ld3/a; */
    public static Object SUBDOCUMENT;
    /** Ld3/a; */
    public static Object WEBSOCKET;
    /** Ld3/a; */
    public static Object XML_HTTP_REQUEST;
    public int flagValue;

    /** $values()[Ld3/a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        o0 = api.d3.ResourceType.ANY;
        o1 = api.d3.ResourceType.OTHER;
        o2 = api.d3.ResourceType.IMAGE;
        o3 = api.d3.ResourceType.SCRIPT;
        o4 = api.d3.ResourceType.STYLESHEET;
        o5 = api.d3.ResourceType.OBJECT;
        o6 = api.d3.ResourceType.XML_HTTP_REQUEST;
        o7 = api.d3.ResourceType.MEDIA;
        o8 = api.d3.ResourceType.FONT;
        o9 = api.d3.ResourceType.DOCUMENT;
        o10 = api.d3.ResourceType.WEBSOCKET;
        o11 = api.d3.ResourceType.PING;
        o12 = api.d3.ResourceType.SUBDOCUMENT;
        o0 = new api.d3.ResourceType[] {(api.d3.ResourceType) o0, (api.d3.ResourceType) o1, (api.d3.ResourceType) o2, (api.d3.ResourceType) o3, (api.d3.ResourceType) o4, (api.d3.ResourceType) o5, (api.d3.ResourceType) o6, (api.d3.ResourceType) o7, (api.d3.ResourceType) o8, (api.d3.ResourceType) o9, (api.d3.ResourceType) o10, (api.d3.ResourceType) o11, (api.d3.ResourceType) o12};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.d3.ResourceType.$allocate();
        o1 = "ANY";
        i2 = 0;
        o2 = null;
        ((api.d3.ResourceType) o0).$init(o1, i2, i2);
        api.d3.ResourceType.ANY = o0;
        o0 = api.d3.ResourceType.$allocate();
        o1 = "OTHER";
        i2 = 1;
        ((api.d3.ResourceType) o0).$init(o1, i2, i2);
        api.d3.ResourceType.OTHER = o0;
        o0 = api.d3.ResourceType.$allocate();
        o1 = "IMAGE";
        i2 = 2;
        ((api.d3.ResourceType) o0).$init(o1, i2, i2);
        api.d3.ResourceType.IMAGE = o0;
        o0 = api.d3.ResourceType.$allocate();
        o1 = "SCRIPT";
        i2 = 3;
        i3 = 4;
        ((api.d3.ResourceType) o0).$init(o1, i2, i3);
        api.d3.ResourceType.SCRIPT = o0;
        o0 = api.d3.ResourceType.$allocate();
        o1 = "STYLESHEET";
        i2 = 8;
        ((api.d3.ResourceType) o0).$init(o1, i3, i2);
        api.d3.ResourceType.STYLESHEET = o0;
        o0 = api.d3.ResourceType.$allocate();
        i1 = 5;
        i3 = 16;
        o4 = "OBJECT";
        ((api.d3.ResourceType) o0).$init(o4, i1, i3);
        api.d3.ResourceType.OBJECT = o0;
        o0 = api.d3.ResourceType.$allocate();
        i1 = 6;
        i3 = 32;
        o4 = "XML_HTTP_REQUEST";
        ((api.d3.ResourceType) o0).$init(o4, i1, i3);
        api.d3.ResourceType.XML_HTTP_REQUEST = o0;
        o0 = api.d3.ResourceType.$allocate();
        i1 = 7;
        i3 = 64;
        o4 = "MEDIA";
        ((api.d3.ResourceType) o0).$init(o4, i1, i3);
        api.d3.ResourceType.MEDIA = o0;
        o0 = api.d3.ResourceType.$allocate();
        o1 = "FONT";
        i3 = 128;
        ((api.d3.ResourceType) o0).$init(o1, i2, i3);
        api.d3.ResourceType.FONT = o0;
        o0 = api.d3.ResourceType.$allocate();
        i1 = 9;
        i2 = 256;
        o3 = "DOCUMENT";
        ((api.d3.ResourceType) o0).$init(o3, i1, i2);
        api.d3.ResourceType.DOCUMENT = o0;
        o0 = api.d3.ResourceType.$allocate();
        i1 = 10;
        i2 = 512;
        o3 = "WEBSOCKET";
        ((api.d3.ResourceType) o0).$init(o3, i1, i2);
        api.d3.ResourceType.WEBSOCKET = o0;
        o0 = api.d3.ResourceType.$allocate();
        i1 = 11;
        i2 = 1024;
        o3 = "PING";
        ((api.d3.ResourceType) o0).$init(o3, i1, i2);
        api.d3.ResourceType.PING = o0;
        o0 = api.d3.ResourceType.$allocate();
        i1 = 12;
        i2 = 2048;
        o3 = "SUBDOCUMENT";
        ((api.d3.ResourceType) o0).$init(o3, i1, i2);
        api.d3.ResourceType.SUBDOCUMENT = o0;
        o0 = api.d3.ResourceType.$values();
        api.d3.ResourceType.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.d3.ResourceType) self).flagValue = arg3;
        return;
    }

    /** fromMask(I)Ld3/a; */
    public static Object fromMask(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA0 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA0 = api.d3.ResourceType.ANY;
                    return oA0;
                case 2:
                    o0 = api.d3.ResourceType.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 7; continue; }
                case 4:
                    o3 = ((Object[]) o0)[i2];
                    i4 = ((api.d3.ResourceType) o3).flagValue;
                    i4 = i4 & arg1;
                    if (i4 == 0) { block = 6; continue; }
                case 5:
                    return o3;
                case 6:
                    i2 = i2 + 1;
                    block = 3; continue;
                case 7:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "fromMask() was given unknown mask ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** getMask(Ljava/util/EnumSet;)I */
    public static int getMask(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.AbstractCollection) arg1).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.d3.ResourceType.class);
                    i1 = ((api.d3.ResourceType) o1).getFlagValue();
                    i0 = i0 | i1;
                    block = 1; continue;
                case 3:
                    return i0;
            }
        }
    }

    /** toEnumSet(I)Ljava/util/EnumSet; */
    public static Object toEnumSet(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.d3.ResourceType.class;
                    o0 = api.java.util.EnumSet.noneOf(o0);
                    o1 = api.d3.ResourceType.values();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 7; continue; }
                case 2:
                    o4 = ((Object[]) o1)[i3];
                    i5 = ((api.d3.ResourceType) o4).flagValue;
                    if (i5 != 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i5 = i5 & arg1;
                    if (i5 == 0) { block = 6; continue; }
                case 5:
                    ((api.java.util.AbstractCollection) o0).add(o4);
                case 6:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** valueOf(Ljava/lang/String;)Ld3/a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.d3.ResourceType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.d3.ResourceType.class);
        return arg1;
    }

    /** values()[Ld3/a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.d3.ResourceType.$VALUES;
        o0 = ((api.arrays.api_d3_a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.d3.ResourceType[].class);
        return o0;
    }

    /** getFlagValue()I */
    public static int getFlagValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.d3.ResourceType) self).flagValue;
        return i0;
    }
}
