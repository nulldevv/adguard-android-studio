package lowered.com.fasterxml.jackson.databind.util;

/** CompactStringObjectMap.java (com.fasterxml.jackson.databind.util.CompactStringObjectMap) */
public final class CompactStringObjectMap {
    /** Lcom/fasterxml/jackson/databind/util/CompactStringObjectMap; */
    public static Object EMPTY;
    public static final long serialVersionUID = 1L;
    /** [Ljava/lang/Object; */
    public Object[] _hashArea;
    public int _hashMask;
    public int _spillCount;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        o0 = api.com.fasterxml.jackson.databind.util.CompactStringObjectMap.$allocate();
        i1 = 4;
        o1 = new api.java.lang.Object[i1];
        i2 = 1;
        i3 = 0;
        o3 = null;
        ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) o0).$init(i2, i3, o1);
        api.com.fasterxml.jackson.databind.util.CompactStringObjectMap.EMPTY = o0;
        return;
    }

    /** <init>(II[Ljava/lang/Object;)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashMask = arg1;
        ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._spillCount = arg2;
        ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashArea = arg3;
        return;
    }

    /** _find2(Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object _find2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    iA3 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashMask;
                    iA3 = iA3 + 1;
                    arg2 = arg2 >> 1;
                    arg2 = arg2 + iA3;
                    arg2 = arg2 << 1;
                    o1 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashArea;
                    o1 = ((Object[]) o1)[arg2];
                    i2 = ((api.java.lang.String) arg1).$equals(o1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashArea;
                    arg2 = arg2 + 1;
                    arg1 = ((Object[]) arg1)[arg2];
                    return arg1;
                case 4:
                    if (o1 == null) { block = 12; continue; }
                case 5:
                    arg2 = iA3 >> 1;
                    iA3 = iA3 + arg2;
                    arg2 = iA3 << 1;
                    iA3 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._spillCount;
                    iA3 = iA3 + arg2;
                case 6:
                    if (arg2 >= iA3) { block = 12; continue; }
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashArea;
                    o1 = ((Object[]) o1)[arg2];
                    if (o1 == arg1) { block = 11; continue; }
                case 8:
                    i1 = ((api.java.lang.String) arg1).$equals(o1);
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    arg2 = arg2 + 2;
                    block = 6; continue;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashArea;
                    arg2 = arg2 + 1;
                    arg1 = ((Object[]) arg1)[arg2];
                    return arg1;
                case 12:
                    return o0;
            }
        }
    }

    /** construct(Ljava/util/Map;)Lcom/fasterxml/jackson/databind/util/CompactStringObjectMap; */
    public static Object construct(Object arg1) throws Throwable {
        Object o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Map) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.util.CompactStringObjectMap.EMPTY;
                    return arg1;
                case 2:
                    i0 = ((api.java.util.Map) arg1).size();
                    i0 = api.com.fasterxml.jackson.databind.util.CompactStringObjectMap.findSize(i0);
                    i1 = i0 + -1;
                    i2 = i0 >> 1;
                    i2 = i2 + i0;
                    i3 = i2 * 2;
                    o3 = new api.java.lang.Object[i3];
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                    i4 = 0;
                    o4 = null;
                case 3:
                    i5 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i5 == 0) { block = 11; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) arg1).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o5).getKey();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    if (o6 != null) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    i7 = ((api.java.lang.String) o6).$hashCode();
                    i7 = i7 & i1;
                    i8 = i7 + i7;
                    o9 = ((Object[]) o3)[i8];
                    if (o9 == null) { block = 10; continue; }
                case 7:
                    i7 = i7 >> 1;
                    i7 = i7 + i0;
                    i8 = i7 << 1;
                    o7 = ((Object[]) o3)[i8];
                    if (o7 == null) { block = 10; continue; }
                case 8:
                    i7 = i2 << 1;
                    i8 = i7 + i4;
                    i4 = i4 + 2;
                    i7 = java.lang.reflect.Array.getLength(o3);
                    if (i8 < i7) { block = 10; continue; }
                case 9:
                    i7 = java.lang.reflect.Array.getLength(o3);
                    i7 = i7 + 4;
                    o3 = api.java.util.Arrays.copyOf$2(o3, i7);
                case 10:
                    ((Object[]) o3)[i8] = o6;
                    i8 = i8 + 1;
                    o5 = ((api.java.util.Map$Entry) o5).getValue();
                    ((Object[]) o3)[i8] = o5;
                    block = 3; continue;
                case 11:
                    arg1 = api.com.fasterxml.jackson.databind.util.CompactStringObjectMap.$allocate();
                    ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) arg1).$init(i1, i4, o3);
                    return arg1;
            }
        }
    }

    /** findSize(I)I */
    public static int findSize(int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 5;
                    if (arg1 > i0) { block = 2; continue; }
                case 1:
                    arg1 = 8;
                    return arg1;
                case 2:
                    i0 = 12;
                    if (arg1 > i0) { block = 4; continue; }
                case 3:
                    arg1 = 16;
                    return arg1;
                case 4:
                    i0 = arg1 >> 2;
                    arg1 = arg1 + i0;
                    i0 = 32;
                case 5:
                    if (i0 >= arg1) { block = 7; continue; }
                case 6:
                    i0 = i0 + i0;
                    block = 5; continue;
                case 7:
                    return i0;
            }
        }
    }

    /** find(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object find(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashMask;
                    i0 = i0 & i1;
                    i1 = i0 << 1;
                    o2 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashArea;
                    o2 = ((Object[]) o2)[i1];
                    if (o2 == arg1) { block = 4; continue; }
                case 1:
                    i3 = ((api.java.lang.String) arg1).$equals(o2);
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._find2(arg1, i0, o2);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashArea;
                    i1 = i1 + 1;
                    arg1 = ((Object[]) arg1)[i1];
                    return arg1;
            }
        }
    }

    /** findCaseInsensitive(Ljava/lang/String;)Ljava/lang/Object; */
    public static Object findCaseInsensitive(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashArea;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashArea;
                    o2 = ((Object[]) o2)[i1];
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i2 = ((api.java.lang.String) o2).equalsIgnoreCase(arg1);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashArea;
                    i1 = i1 + 1;
                    arg1 = ((Object[]) arg1)[i1];
                    return arg1;
                case 5:
                    i1 = i1 + 2;
                    block = 1; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** keys()Ljava/util/List; */
    public static Object keys(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashArea;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = i0 >> 2;
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.util.CompactStringObjectMap) self)._hashArea;
                    o3 = ((Object[]) o3)[i2];
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    ((api.java.util.List) o1).add(o3);
                case 4:
                    i2 = i2 + 2;
                    block = 1; continue;
                case 5:
                    return o1;
            }
        }
    }
}
