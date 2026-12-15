package lowered.com.fasterxml.jackson.databind.ser.impl;

/** SimpleFilterProvider.java (com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) */
public final class SimpleFilterProvider {
    public static final long serialVersionUID = 1L;
    public boolean _cfgFailOnUnknownId;
    /** Lcom/fasterxml/jackson/databind/ser/PropertyFilter; */
    public Object _defaultFilter;
    /** Ljava/util/Map; */
    public Object _filtersById;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self).$init(o0);
        return;
    }

    /** <init>(Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.ser.FilterProvider) self).$init();
                    i0 = 1;
                    ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._cfgFailOnUnknownId = i0;
                    o0 = ((api.java.util.Map) arg1).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    i1 = (o1 instanceof api.com.fasterxml.jackson.databind.ser.PropertyFilter ? 1 : 0);
                    if (i1 != 0) { block = 1; continue; }
                case 3:
                    arg1 = api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider._convert(arg1);
                    ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._filtersById = arg1;
                    return;
                case 4:
                    ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._filtersById = arg1;
                    return;
            }
        }
    }

    /** _convert(Lcom/fasterxml/jackson/databind/ser/BeanPropertyFilter;)Lcom/fasterxml/jackson/databind/ser/PropertyFilter; */
    public static Object _convert(Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter.from(arg1);
        return arg1;
    }

    /** _convert(Ljava/util/Map;)Ljava/util/Map; */
    public static Object _convert$2(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    arg1 = ((api.java.util.Map) arg1).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getValue();
                    i3 = (o2 instanceof api.com.fasterxml.jackson.databind.ser.PropertyFilter ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.ser.PropertyFilter.class);
                    ((api.java.util.HashMap) o0).put(o1, o2);
                    block = 1; continue;
                case 4:
                    i3 = (o2 instanceof api.com.fasterxml.jackson.databind.ser.BeanPropertyFilter ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.ser.BeanPropertyFilter.class);
                    o2 = api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider._convert$2(o2);
                    ((api.java.util.HashMap) o0).put(o1, o2);
                    block = 1; continue;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Unrecognized filter type (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.lang.Object) o2).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    return o0;
            }
        }
    }

    /** addFilter(Ljava/lang/String;Lcom/fasterxml/jackson/databind/ser/BeanPropertyFilter;)Lcom/fasterxml/jackson/databind/ser/impl/SimpleFilterProvider; */
    public static Object addFilter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._filtersById;
        arg2 = api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider._convert$2(arg2);
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }

    /** addFilter(Ljava/lang/String;Lcom/fasterxml/jackson/databind/ser/PropertyFilter;)Lcom/fasterxml/jackson/databind/ser/impl/SimpleFilterProvider; */
    public static Object addFilter$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._filtersById;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }

    /** addFilter(Ljava/lang/String;Lcom/fasterxml/jackson/databind/ser/impl/SimpleBeanPropertyFilter;)Lcom/fasterxml/jackson/databind/ser/impl/SimpleFilterProvider; */
    public static Object addFilter$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._filtersById;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }

    /** findFilter(Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ser/BeanPropertyFilter; */
    public static Object findFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        arg1 = api.java.lang.UnsupportedOperationException.$allocate();
        o0 = "Access to deprecated filters not supported";
        ((api.java.lang.UnsupportedOperationException) arg1).$init(o0);
        throw (Throwable) arg1;
    }

    /** findPropertyFilter(Ljava/lang/Object;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ser/PropertyFilter; */
    public static Object findPropertyFilter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._filtersById;
                    arg2 = ((api.java.util.Map) arg2).get(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.ser.PropertyFilter.class);
                    if (arg2 != null) { block = 5; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._defaultFilter;
                    if (arg2 != null) { block = 5; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._cfgFailOnUnknownId;
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No filter configured with id \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    o1 = "\' (type ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ")";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 5:
                    return arg2;
            }
        }
    }

    /** getDefaultFilter()Lcom/fasterxml/jackson/databind/ser/PropertyFilter; */
    public static Object getDefaultFilter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._defaultFilter;
        return o0;
    }

    /** removeFilter(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/ser/PropertyFilter; */
    public static Object removeFilter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._filtersById;
        arg1 = ((api.java.util.Map) o0).remove(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.ser.PropertyFilter.class);
        return arg1;
    }

    /** setDefaultFilter(Lcom/fasterxml/jackson/databind/ser/BeanPropertyFilter;)Lcom/fasterxml/jackson/databind/ser/impl/SimpleFilterProvider; */
    public static Object setDefaultFilter(Object self, Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter.from(arg1);
        ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._defaultFilter = arg1;
        return self;
    }

    /** setDefaultFilter(Lcom/fasterxml/jackson/databind/ser/PropertyFilter;)Lcom/fasterxml/jackson/databind/ser/impl/SimpleFilterProvider; */
    public static Object setDefaultFilter$2(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._defaultFilter = arg1;
        return self;
    }

    /** setDefaultFilter(Lcom/fasterxml/jackson/databind/ser/impl/SimpleBeanPropertyFilter;)Lcom/fasterxml/jackson/databind/ser/impl/SimpleFilterProvider; */
    public static Object setDefaultFilter$3(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._defaultFilter = arg1;
        return self;
    }

    /** setFailOnUnknownId(Z)Lcom/fasterxml/jackson/databind/ser/impl/SimpleFilterProvider; */
    public static Object setFailOnUnknownId(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._cfgFailOnUnknownId = arg1;
        return self;
    }

    /** willFailOnUnknownId()Z */
    public static int willFailOnUnknownId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider) self)._cfgFailOnUnknownId;
        return i0;
    }
}
