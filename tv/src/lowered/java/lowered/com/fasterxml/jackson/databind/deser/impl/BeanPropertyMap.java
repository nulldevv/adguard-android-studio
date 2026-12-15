package lowered.com.fasterxml.jackson.databind.deser.impl;

/** BeanPropertyMap.java (com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) */
public final class BeanPropertyMap {
    public static final long serialVersionUID = 2L;
    /** Ljava/util/Map; */
    public Object _aliasDefs;
    /** Ljava/util/Map; */
    public Object _aliasMapping;
    public boolean _caseInsensitive;
    /** [Ljava/lang/Object; */
    public Object[] _hashArea;
    public int _hashMask;
    /** Ljava/util/Locale; */
    public Object _locale;
    /** [Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public Object[] _propsInOrder;
    public int _size;
    public int _spillCount;

    /** <init>(Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._caseInsensitive;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._caseInsensitive = i0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._locale;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._locale = o0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._hashMask;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashMask = i0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._size;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._size = i0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._spillCount;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._spillCount = i0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._aliasDefs;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasDefs = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._aliasMapping;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasMapping = o0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._hashArea;
        i1 = java.lang.reflect.Array.getLength(o0);
        o0 = api.java.util.Arrays.copyOf$2(o0, i1);
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._propsInOrder;
        i0 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.util.Arrays.copyOf$2(arg1, i0);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[].class);
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._propsInOrder = arg1;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
        ((Object[]) o0)[arg3] = arg2;
        ((Object[]) arg1)[arg4] = arg2;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Ljava/lang/String;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA4 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._caseInsensitive;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._caseInsensitive = i0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._locale;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._locale = o0;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._hashMask;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashMask = i0;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._size;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._size = i0;
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._spillCount;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._spillCount = i0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._aliasDefs;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasDefs = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._aliasMapping;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasMapping = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._hashArea;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf$2(o0, i1);
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea = o0;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._propsInOrder;
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = i0 + 1;
                    arg1 = api.java.util.Arrays.copyOf$2(arg1, i1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[].class);
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._propsInOrder = arg1;
                    ((Object[]) arg1)[i0] = arg2;
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashMask;
                    iA1 = iA1 + 1;
                    i0 = arg4 << 1;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    o2 = ((Object[]) o1)[i0];
                    if (o2 == null) { block = 4; continue; }
                case 1:
                    arg4 = arg4 >> 1;
                    arg4 = arg4 + iA1;
                    i0 = arg4 << 1;
                    oA4 = ((Object[]) o1)[i0];
                    if (oA4 == null) { block = 4; continue; }
                case 2:
                    arg4 = iA1 >> 1;
                    iA1 = iA1 + arg4;
                    iA1 = iA1 << 1;
                    arg4 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._spillCount;
                    i0 = iA1 + arg4;
                    arg4 = arg4 + 2;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._spillCount = arg4;
                    iA1 = java.lang.reflect.Array.getLength(o1);
                    if (i0 < iA1) { block = 4; continue; }
                case 3:
                    iA1 = java.lang.reflect.Array.getLength(o1);
                    iA1 = iA1 + 4;
                    arg1 = api.java.util.Arrays.copyOf$2(o1, iA1);
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea = arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    ((Object[]) arg1)[i0] = arg3;
                    i0 = i0 + 1;
                    ((Object[]) arg1)[i0] = arg2;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap;Z)V */
    public static void initialize$3(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._caseInsensitive = arg2;
        oA2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._locale;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._locale = oA2;
        oA2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._aliasDefs;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasDefs = oA2;
        oA2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._aliasMapping;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasMapping = oA2;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1)._propsInOrder;
        arg2 = java.lang.reflect.Array.getLength(arg1);
        arg1 = api.java.util.Arrays.copyOf$2(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[].class);
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._propsInOrder = arg1;
        arg1 = api.java.util.Arrays.asList(arg1);
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self).init(arg1);
        return;
    }

    /** <init>(ZLjava/util/Collection;Ljava/util/Map;)V */
    public static void initialize$4(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Locale.getDefault();
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self).$init(arg1, arg2, arg3, o0);
        return;
    }

    /** <init>(ZLjava/util/Collection;Ljava/util/Map;Ljava/util/Locale;)V */
    public static void initialize$5(Object self, int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._caseInsensitive = arg1;
        i0 = ((api.java.util.Collection) arg2).size();
        o0 = new api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[i0];
        o0 = ((api.java.util.Collection) arg2).toArray(o0);
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty[].class);
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._propsInOrder = o0;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasDefs = arg3;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._locale = arg4;
        oA1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._buildAliasMapping(arg3, arg1, arg4);
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasMapping = oA1;
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self).init(arg2);
        return;
    }

    /** _buildAliasMapping(Ljava/util/Map;ZLjava/util/Locale;)Ljava/util/Map; */
    public static Object _buildAliasMapping(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 13; continue; }
                case 1:
                    i0 = ((api.java.util.Map) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 13; continue;
                case 3:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 12; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    o2 = ((api.java.lang.String) o2).toLowerCase(arg3);
                case 7:
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.util.List.class);
                    o1 = ((api.java.util.List) o1).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.PropertyName.class);
                    o3 = ((api.com.fasterxml.jackson.databind.PropertyName) o3).getSimpleName();
                    if (arg2 == 0) { block = 11; continue; }
                case 10:
                    o3 = ((api.java.lang.String) o3).toLowerCase(arg3);
                case 11:
                    ((api.java.util.Map) o0).put(o3, o2);
                    block = 8; continue;
                case 12:
                    return o0;
                case 13:
                    arg1 = api.java.util.Collections.emptyMap();
                    return arg1;
            }
        }
    }

    /** _find2(Ljava/lang/String;ILjava/lang/Object;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object _find2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    oA2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasMapping;
                    arg1 = ((api.java.util.Map) oA2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._findWithAlias(arg1);
                    return arg1;
                case 2:
                    iA3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashMask;
                    iA3 = iA3 + 1;
                    arg2 = arg2 >> 1;
                    arg2 = arg2 + iA3;
                    arg2 = arg2 << 1;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    o0 = ((Object[]) o0)[arg2];
                    i1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    arg2 = arg2 + 1;
                    arg1 = ((Object[]) arg1)[arg2];
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    return arg1;
                case 4:
                    if (o0 == null) { block = 12; continue; }
                case 5:
                    arg2 = iA3 >> 1;
                    iA3 = iA3 + arg2;
                    arg2 = iA3 << 1;
                    iA3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._spillCount;
                    iA3 = iA3 + arg2;
                case 6:
                    if (arg2 >= iA3) { block = 12; continue; }
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    o0 = ((Object[]) o0)[arg2];
                    if (o0 == arg1) { block = 11; continue; }
                case 8:
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    arg2 = arg2 + 2;
                    block = 6; continue;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    arg2 = arg2 + 1;
                    arg1 = ((Object[]) arg1)[arg2];
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    return arg1;
                case 12:
                    oA2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasMapping;
                    arg1 = ((api.java.util.Map) oA2).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._findWithAlias(arg1);
                    return arg1;
            }
        }
    }

    /** _find2ViaAlias(Ljava/lang/String;ILjava/lang/Object;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object _find2ViaAlias(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashMask;
                    iA3 = iA3 + 1;
                    arg2 = arg2 >> 1;
                    arg2 = arg2 + iA3;
                    arg2 = arg2 << 1;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    o0 = ((Object[]) o0)[arg2];
                    i1 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    arg2 = arg2 + 1;
                    arg1 = ((Object[]) arg1)[arg2];
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    return arg1;
                case 2:
                    if (o0 == null) { block = 10; continue; }
                case 3:
                    arg2 = iA3 >> 1;
                    iA3 = iA3 + arg2;
                    arg2 = iA3 << 1;
                    iA3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._spillCount;
                    iA3 = iA3 + arg2;
                case 4:
                    if (arg2 >= iA3) { block = 10; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    o0 = ((Object[]) o0)[arg2];
                    if (o0 == arg1) { block = 9; continue; }
                case 6:
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    arg2 = arg2 + 2;
                    block = 4; continue;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    arg2 = arg2 + 1;
                    arg1 = ((Object[]) arg1)[arg2];
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    return arg1;
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findFromOrdered(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)I */
    public static int _findFromOrdered(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._propsInOrder;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._propsInOrder;
                    o2 = ((Object[]) o2)[i1];
                    if (o2 != arg1) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Illegal state: property \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "\' missing from _propsInOrder";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** _findWithAlias(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object _findWithAlias(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashCode(arg1);
                    i2 = i1 << 1;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    o3 = ((Object[]) o3)[i2];
                    i4 = ((api.java.lang.String) arg1).$equals(o3);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    i2 = i2 + 1;
                    arg1 = ((Object[]) arg1)[i2];
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    return arg1;
                case 4:
                    if (o3 != null) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._find2ViaAlias(arg1, i1, o3);
                    return arg1;
            }
        }
    }

    /** _hashCode(Ljava/lang/String;)I */
    public static int _hashCode(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        iA1 = ((api.java.lang.String) arg1).$hashCode();
        i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashMask;
        iA1 = iA1 & i0;
        return iA1;
    }

    /** _properties()Ljava/util/List; */
    public static Object _properties(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._size;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i2 = 1;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    o3 = ((Object[]) o3)[i2];
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) o0).add(o3);
                case 4:
                    i2 = i2 + 2;
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** construct(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/util/Collection;Ljava/util/Map;)Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap; */
    public static Object construct(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap.$allocate();
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES;
        i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o1);
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getLocale();
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).$init(i1, arg2, arg3, arg1);
        return o0;
    }

    /** construct(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/util/Collection;Ljava/util/Map;Z)Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap; */
    public static Object construct$2(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap.$allocate();
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getLocale();
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).$init(arg4, arg2, arg3, arg1);
        return o0;
    }

    /** construct(Ljava/util/Collection;ZLjava/util/Map;)Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap; */
    public static Object construct$3(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).$init(arg2, arg1, arg3);
        return o0;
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

    /** _rename(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object _rename(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
                    o0 = ((api.com.fasterxml.jackson.databind.util.NameTransformer) arg2).transform(o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).withSimpleName(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getValueDeserializer();
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).unwrappingDeserializer(arg2);
                    if (arg2 == o0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).withValueDeserializer(arg2);
                case 5:
                    return arg1;
            }
        }
    }

    /** assignIndexes()Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap; */
    public static Object assignIndexes(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    o3 = ((Object[]) o3)[i2];
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    i4 = i1 + 1;
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o3).assignIndex(i1);
                    i1 = i4;
                case 4:
                    i2 = i2 + 2;
                    block = 1; continue;
                case 5:
                    return self;
            }
        }
    }

    /** find(I)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object find(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 1;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    o2 = ((Object[]) o2)[i1];
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    i3 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o2).getPropertyIndex();
                    if (arg1 != i3) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    i1 = i1 + 2;
                    block = 1; continue;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** find(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object find$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._caseInsensitive;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._locale;
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
                case 3:
                    i0 = ((api.java.lang.String) arg1).$hashCode();
                    i1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashMask;
                    i0 = i0 & i1;
                    i1 = i0 << 1;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    o2 = ((Object[]) o2)[i1];
                    if (o2 == arg1) { block = 7; continue; }
                case 4:
                    i3 = ((api.java.lang.String) arg1).$equals(o2);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._find2(arg1, i0, o2);
                    return arg1;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    i1 = i1 + 1;
                    arg1 = ((Object[]) arg1)[i1];
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    return arg1;
                case 8:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Cannot pass null property name";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** findDeserializeAndSet(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;Ljava/lang/String;)Z */
    public static int findDeserializeAndSet(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self).find(arg4);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    try {
                        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).deserializeAndSet(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self).wrapAndThrow(arg1, arg3, arg4, arg2);
                case 5:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** getPropertiesInInsertionOrder()[Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object getPropertiesInInsertionOrder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._propsInOrder;
        return o0;
    }

    /** getPropertyName(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Ljava/lang/String; */
    public static Object getPropertyName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._caseInsensitive;
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._locale;
                    arg1 = ((api.java.lang.String) arg1).toLowerCase(o0);
                case 2:
                    return arg1;
            }
        }
    }

    /** hasAliases()Z */
    public static int hasAliases(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasDefs;
        i0 = ((api.java.util.Map) o0).isEmpty();
        i0 = i0 ^ 1;
        return i0;
    }

    /** init(Ljava/util/Collection;)V */
    public static void init(Object self, Object arg1) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Collection) arg1).size();
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._size = i0;
                    i0 = api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap.findSize(i0);
                    i1 = i0 + -1;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashMask = i1;
                    i1 = i0 >> 1;
                    i1 = i1 + i0;
                    i2 = i1 * 2;
                    o2 = new api.java.lang.Object[i2];
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                    i3 = 0;
                    o3 = null;
                case 1:
                    i4 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) arg1).next();
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self).getPropertyName(o4);
                    i6 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashCode(o5);
                    i7 = i6 << 1;
                    o8 = ((Object[]) o2)[i7];
                    if (o8 == null) { block = 8; continue; }
                case 5:
                    i6 = i6 >> 1;
                    i6 = i6 + i0;
                    i7 = i6 << 1;
                    o6 = ((Object[]) o2)[i7];
                    if (o6 == null) { block = 8; continue; }
                case 6:
                    i6 = i1 << 1;
                    i7 = i6 + i3;
                    i3 = i3 + 2;
                    i6 = java.lang.reflect.Array.getLength(o2);
                    if (i7 < i6) { block = 8; continue; }
                case 7:
                    i6 = java.lang.reflect.Array.getLength(o2);
                    i6 = i6 + 4;
                    o2 = api.java.util.Arrays.copyOf$2(o2, i6);
                case 8:
                    ((Object[]) o2)[i7] = o5;
                    i7 = i7 + 1;
                    ((Object[]) o2)[i7] = o4;
                    block = 1; continue;
                case 9:
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea = o2;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._spillCount = i3;
                    return;
            }
        }
    }

    /** isCaseInsensitive()Z */
    public static int isCaseInsensitive(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._caseInsensitive;
        return i0;
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._properties();
        o0 = ((api.java.util.List) o0).iterator();
        return o0;
    }

    /** remove(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)V */
    public static void remove(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._size;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self).getPropertyName(arg1);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    i2 = java.lang.reflect.Array.getLength(o2);
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                case 1:
                    if (i4 >= i2) { block = 9; continue; }
                case 2:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    o6 = ((Object[]) o5)[i4];
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    if (o6 != null) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    if (i3 != 0) { block = 7; continue; }
                case 5:
                    i3 = i4 + -1;
                    o3 = ((Object[]) o5)[i3];
                    i3 = ((api.java.lang.String) o1).$equals(o3);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o5 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._propsInOrder;
                    i6 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._findFromOrdered(o6);
                    i7 = 0;
                    o7 = null;
                    ((Object[]) o5)[i6] = o7;
                    block = 8; continue;
                case 7:
                    ((api.java.util.ArrayList) o0).add(o6);
                case 8:
                    i4 = i4 + 2;
                    block = 1; continue;
                case 9:
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self).init(o0);
                    return;
                case 11:
                    o0 = api.java.util.NoSuchElementException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No entry \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "\' found, can\'t remove";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.util.NoSuchElementException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** renameAll(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap; */
    public static Object renameAll(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.NameTransformer.NOP;
                    if (arg1 != o0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._propsInOrder;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(i0);
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= i0) { block = 9; continue; }
                case 5:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._propsInOrder;
                    o3 = ((Object[]) o3)[i2];
                    if (o3 != null) { block = 7; continue; }
                case 6:
                    ((api.java.util.ArrayList) o1).add(o3);
                    block = 8; continue;
                case 7:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._rename(o3, arg1);
                    ((api.java.util.ArrayList) o1).add(o3);
                case 8:
                    i2 = i2 + 1;
                    block = 4; continue;
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap.$allocate();
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._caseInsensitive;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasDefs;
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._locale;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1).$init(i0, o1, o2, o3);
                    return arg1;
                case 10:
                    return self;
            }
        }
    }

    /** replace(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)V */
    public static void replace(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 1;
                case 1:
                    if (i1 > i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    o3 = ((Object[]) o2)[i1];
                    if (o3 != arg1) { block = 4; continue; }
                case 3:
                    ((Object[]) o2)[i1] = arg2;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._propsInOrder;
                    iA1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._findFromOrdered(arg1);
                    ((Object[]) o0)[iA1] = arg2;
                    return;
                case 4:
                    i1 = i1 + 2;
                    block = 1; continue;
                case 5:
                    arg2 = api.java.util.NoSuchElementException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No entry \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) arg1).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "\' found, can\'t replace";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.util.NoSuchElementException) arg2).$init(arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._size;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Properties=[";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self).iterator();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    i4 = i2 + 1;
                    if (i2 <= 0) { block = 4; continue; }
                case 3:
                    o2 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o3).getName();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    i2 = 40;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    o2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o3).getType();
                    ((api.java.lang.StringBuilder) o0).append$2(o2);
                    i2 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    i2 = i4;
                    block = 1; continue;
                case 5:
                    i1 = 93;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasDefs;
                    i1 = ((api.java.util.Map) o1).isEmpty();
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    o1 = "(aliases: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasDefs;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 7:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** withCaseInsensitivity(Z)Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap; */
    public static Object withCaseInsensitivity(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._caseInsensitive;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).$init(self, arg1);
                    return o0;
            }
        }
    }

    /** withProperty(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap; */
    public static Object withProperty(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self).getPropertyName(arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    i1 = java.lang.reflect.Array.getLength(o1);
                    i2 = 1;
                case 1:
                    if (i2 >= i1) { block = 6; continue; }
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashArea;
                    o3 = ((Object[]) o3)[i2];
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.deser.SettableBeanProperty.class);
                    if (o3 == null) { block = 5; continue; }
                case 3:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o3).getName();
                    i4 = ((api.java.lang.String) o4).$equals(o0);
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap.$allocate();
                    i1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._findFromOrdered(o3);
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o0).$init(self, arg1, i2, i1);
                    return o0;
                case 5:
                    i2 = i2 + 2;
                    block = 1; continue;
                case 6:
                    i1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._hashCode(o0);
                    o2 = api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) o2).$init(self, arg1, o0, i1);
                    return o2;
            }
        }
    }

    /** withoutProperties(Ljava/util/Collection;)Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap; */
    public static Object withoutProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self).withoutProperties(arg1, o0);
        return arg1;
    }

    /** withoutProperties(Ljava/util/Collection;Ljava/util/Collection;)Lcom/fasterxml/jackson/databind/deser/impl/BeanPropertyMap; */
    public static Object withoutProperties$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._propsInOrder;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init(i0);
                    i2 = 0;
                    o2 = null;
                case 5:
                    if (i2 >= i0) { block = 10; continue; }
                case 6:
                    o3 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._propsInOrder;
                    o3 = ((Object[]) o3)[i2];
                    if (o3 == null) { block = 9; continue; }
                case 7:
                    o4 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o3).getName();
                    i4 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(o4, arg1, arg2);
                    if (i4 != 0) { block = 9; continue; }
                case 8:
                    ((api.java.util.ArrayList) o1).add(o3);
                case 9:
                    i2 = i2 + 1;
                    block = 5; continue;
                case 10:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap.$allocate();
                    iA2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._caseInsensitive;
                    o0 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._aliasDefs;
                    o2 = ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) self)._locale;
                    ((api.com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap) arg1).$init(iA2, o1, o0, o2);
                    return arg1;
            }
        }
    }

    /** wrapAndThrow(Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void wrapAndThrow(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.reflect.InvocationTargetException ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.Throwable) arg1).getCause();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    block = 0; continue;
                case 3:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfError(arg1);
                    if (arg4 == null) { block = 7; continue; }
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.WRAP_EXCEPTIONS;
                    iA4 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg4).isEnabled$2(o0);
                    if (iA4 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA4 = 0;
                    arg4 = null;
                    block = 8; continue;
                case 7:
                    iA4 = 1;
                case 8:
                    i0 = (arg1 instanceof api.java.io.IOException ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 9:
                    if (iA4 == 0) { block = 11; continue; }
                case 10:
                    iA4 = (arg1 instanceof api.com.fasterxml.jackson.core.JsonProcessingException ? 1 : 0);
                    if (iA4 != 0) { block = 14; continue; }
                case 11:
                    arg1 = bridge.Runtime.cast(arg1, api.java.io.IOException.class);
                    throw (Throwable) arg1;
                case 12:
                    if (iA4 != 0) { block = 14; continue; }
                case 13:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg1);
                case 14:
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, arg2, arg3);
                    throw (Throwable) arg1;
            }
        }
    }
}
