package lowered.i2;

/** ResourceType.java (i2.a) */
public final class ResourceType {
    /** [Li2/a; */
    public static Object[] $VALUES;
    /** Li2/a; */
    public static Object ANY;
    /** Li2/a; */
    public static Object DOCUMENT;
    /** Li2/a; */
    public static Object FONT;
    /** Li2/a; */
    public static Object IMAGE;
    /** Li2/a; */
    public static Object MEDIA;
    /** Li2/a; */
    public static Object OBJECT;
    /** Li2/a; */
    public static Object OTHER;
    /** Li2/a; */
    public static Object PING;
    /** Li2/a; */
    public static Object SCRIPT;
    /** Li2/a; */
    public static Object STYLESHEET;
    /** Li2/a; */
    public static Object SUBDOCUMENT;
    /** Li2/a; */
    public static Object WEBSOCKET;
    /** Li2/a; */
    public static Object XML_HTTP_REQUEST;
    public int flagValue;

    /** $values()[Li2/a; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        o0 = api.i2.ResourceType.ANY;
        o1 = api.i2.ResourceType.OTHER;
        o2 = api.i2.ResourceType.IMAGE;
        o3 = api.i2.ResourceType.SCRIPT;
        o4 = api.i2.ResourceType.STYLESHEET;
        o5 = api.i2.ResourceType.OBJECT;
        o6 = api.i2.ResourceType.XML_HTTP_REQUEST;
        o7 = api.i2.ResourceType.MEDIA;
        o8 = api.i2.ResourceType.FONT;
        o9 = api.i2.ResourceType.DOCUMENT;
        o10 = api.i2.ResourceType.WEBSOCKET;
        o11 = api.i2.ResourceType.PING;
        o12 = api.i2.ResourceType.SUBDOCUMENT;
        o0 = new api.i2.ResourceType[] {(api.i2.ResourceType) o0, (api.i2.ResourceType) o1, (api.i2.ResourceType) o2, (api.i2.ResourceType) o3, (api.i2.ResourceType) o4, (api.i2.ResourceType) o5, (api.i2.ResourceType) o6, (api.i2.ResourceType) o7, (api.i2.ResourceType) o8, (api.i2.ResourceType) o9, (api.i2.ResourceType) o10, (api.i2.ResourceType) o11, (api.i2.ResourceType) o12};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.i2.ResourceType.$allocate();
        o1 = "ANY";
        i2 = 0;
        o2 = null;
        ((api.i2.ResourceType) o0).$init(o1, i2, i2);
        api.i2.ResourceType.ANY = o0;
        o0 = api.i2.ResourceType.$allocate();
        o1 = "OTHER";
        i2 = 1;
        ((api.i2.ResourceType) o0).$init(o1, i2, i2);
        api.i2.ResourceType.OTHER = o0;
        o0 = api.i2.ResourceType.$allocate();
        o1 = "IMAGE";
        i2 = 2;
        ((api.i2.ResourceType) o0).$init(o1, i2, i2);
        api.i2.ResourceType.IMAGE = o0;
        o0 = api.i2.ResourceType.$allocate();
        o1 = "SCRIPT";
        i2 = 3;
        i3 = 4;
        ((api.i2.ResourceType) o0).$init(o1, i2, i3);
        api.i2.ResourceType.SCRIPT = o0;
        o0 = api.i2.ResourceType.$allocate();
        o1 = "STYLESHEET";
        i2 = 8;
        ((api.i2.ResourceType) o0).$init(o1, i3, i2);
        api.i2.ResourceType.STYLESHEET = o0;
        o0 = api.i2.ResourceType.$allocate();
        i1 = 5;
        i3 = 16;
        o4 = "OBJECT";
        ((api.i2.ResourceType) o0).$init(o4, i1, i3);
        api.i2.ResourceType.OBJECT = o0;
        o0 = api.i2.ResourceType.$allocate();
        i1 = 6;
        i3 = 32;
        o4 = "XML_HTTP_REQUEST";
        ((api.i2.ResourceType) o0).$init(o4, i1, i3);
        api.i2.ResourceType.XML_HTTP_REQUEST = o0;
        o0 = api.i2.ResourceType.$allocate();
        i1 = 7;
        i3 = 64;
        o4 = "MEDIA";
        ((api.i2.ResourceType) o0).$init(o4, i1, i3);
        api.i2.ResourceType.MEDIA = o0;
        o0 = api.i2.ResourceType.$allocate();
        o1 = "FONT";
        i3 = 128;
        ((api.i2.ResourceType) o0).$init(o1, i2, i3);
        api.i2.ResourceType.FONT = o0;
        o0 = api.i2.ResourceType.$allocate();
        i1 = 9;
        i2 = 256;
        o3 = "DOCUMENT";
        ((api.i2.ResourceType) o0).$init(o3, i1, i2);
        api.i2.ResourceType.DOCUMENT = o0;
        o0 = api.i2.ResourceType.$allocate();
        i1 = 10;
        i2 = 512;
        o3 = "WEBSOCKET";
        ((api.i2.ResourceType) o0).$init(o3, i1, i2);
        api.i2.ResourceType.WEBSOCKET = o0;
        o0 = api.i2.ResourceType.$allocate();
        i1 = 11;
        i2 = 1024;
        o3 = "PING";
        ((api.i2.ResourceType) o0).$init(o3, i1, i2);
        api.i2.ResourceType.PING = o0;
        o0 = api.i2.ResourceType.$allocate();
        i1 = 12;
        i2 = 2048;
        o3 = "SUBDOCUMENT";
        ((api.i2.ResourceType) o0).$init(o3, i1, i2);
        api.i2.ResourceType.SUBDOCUMENT = o0;
        o0 = api.i2.ResourceType.$values();
        api.i2.ResourceType.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;II)V */
    public static void initialize(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.i2.ResourceType) self).flagValue = arg3;
        return;
    }

    /** fromMask(I)Li2/a; */
    public static Object fromMask(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA0 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA0 = api.i2.ResourceType.ANY;
                    return oA0;
                case 2:
                    o0 = api.i2.ResourceType.values();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 3:
                    if (i2 >= i1) { block = 7; continue; }
                case 4:
                    o3 = ((Object[]) o0)[i2];
                    i4 = ((api.i2.ResourceType) o3).flagValue;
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
                    o1 = bridge.Runtime.cast(o1, api.i2.ResourceType.class);
                    i1 = ((api.i2.ResourceType) o1).getFlagValue();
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
                    o0 = api.i2.ResourceType.class;
                    o0 = api.java.util.EnumSet.noneOf(o0);
                    o1 = api.i2.ResourceType.values();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 7; continue; }
                case 2:
                    o4 = ((Object[]) o1)[i3];
                    i5 = ((api.i2.ResourceType) o4).flagValue;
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

    /** valueOf(Ljava/lang/String;)Li2/a; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.i2.ResourceType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.i2.ResourceType.class);
        return arg1;
    }

    /** values()[Li2/a; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.i2.ResourceType.$VALUES;
        o0 = ((api.arrays.api_i2_a$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.i2.ResourceType[].class);
        return o0;
    }

    /** getFlagValue()I */
    public static int getFlagValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.i2.ResourceType) self).flagValue;
        return i0;
    }
}
