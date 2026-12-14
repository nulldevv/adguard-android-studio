package lowered.com.fasterxml.jackson.databind.cfg;

/** com.fasterxml.jackson.databind.cfg.ConfigOverrides */
public final class ConfigOverrides {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public Object _defaultInclusion;
    /** Ljava/lang/Boolean; */
    public Object _defaultLeniency;
    /** Ljava/lang/Boolean; */
    public Object _defaultMergeable;
    /** Lcom/fasterxml/jackson/annotation/JsonSetter$Value; */
    public Object _defaultSetterInfo;
    /** Ljava/util/Map; */
    public Object _overrides;
    /** Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public Object _visibilityChecker;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i5 = 0, i6 = 0;
        o2 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.empty();
        o3 = api.com.fasterxml.jackson.annotation.JsonSetter$Value.empty();
        o4 = api.com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std.defaultInstance();
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i1 = 0;
        o1 = null;
        o0 = self;
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).$init(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Ljava/util/Map;Lcom/fasterxml/jackson/annotation/JsonInclude$Value;Lcom/fasterxml/jackson/annotation/JsonSetter$Value;Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i6 = 0;
        i6 = 0;
        o6 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o0).$init(o1, o2, o3, o4, o5, o6);
        return;
    }

    /** <init>(Ljava/util/Map;Lcom/fasterxml/jackson/annotation/JsonInclude$Value;Lcom/fasterxml/jackson/annotation/JsonSetter$Value;Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker;Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._overrides = arg1;
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultInclusion = arg2;
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultSetterInfo = arg3;
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._visibilityChecker = arg4;
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultMergeable = arg5;
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultLeniency = arg6;
        return;
    }

    /** _newMap()Ljava/util/Map; */
    public static Object _newMap(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        return o0;
    }

    /** copy()Lcom/fasterxml/jackson/databind/cfg/ConfigOverrides; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._overrides;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    o5 = o0;
                    block = 6; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._newMap();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._overrides;
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 2; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.cfg.MutableConfigOverride.class);
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.MutableConfigOverride) o2).copy();
                    ((api.java.util.Map) o0).put(o3, o2);
                    block = 4; continue;
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.cfg.ConfigOverrides.$allocate();
                    o6 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultInclusion;
                    o7 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultSetterInfo;
                    o8 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._visibilityChecker;
                    o9 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultMergeable;
                    o10 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultLeniency;
                    o4 = o0;
                    ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) o4).$init(o5, o6, o7, o8, o9, o10);
                    return o0;
            }
        }
    }

    /** findFormatDefaults(Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object findFormatDefaults(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._overrides;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.cfg.ConfigOverride.class);
                    if (arg1 == null) { block = 6; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverride) arg1).getFormat();
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).hasLenient();
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultLeniency;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).withLenient(o0);
                case 5:
                    return arg1;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultLeniency;
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.empty();
                    return arg1;
                case 8:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    arg1 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.forLeniency(iA1);
                    return arg1;
            }
        }
    }

    /** findOrCreateOverride(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/MutableConfigOverride; */
    public static Object findOrCreateOverride(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._overrides;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._newMap();
                    ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._overrides = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._overrides;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.cfg.MutableConfigOverride.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.cfg.MutableConfigOverride.$allocate();
                    ((api.com.fasterxml.jackson.databind.cfg.MutableConfigOverride) o0).$init();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._overrides;
                    ((api.java.util.Map) o1).put(arg1, o0);
                case 4:
                    return o0;
            }
        }
    }

    /** findOverride(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/ConfigOverride; */
    public static Object findOverride(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._overrides;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.cfg.ConfigOverride.class);
                    return arg1;
            }
        }
    }

    /** getDefaultInclusion()Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object getDefaultInclusion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultInclusion;
        return o0;
    }

    /** getDefaultLeniency()Ljava/lang/Boolean; */
    public static Object getDefaultLeniency(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultLeniency;
        return o0;
    }

    /** getDefaultMergeable()Ljava/lang/Boolean; */
    public static Object getDefaultMergeable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultMergeable;
        return o0;
    }

    /** getDefaultSetterInfo()Lcom/fasterxml/jackson/annotation/JsonSetter$Value; */
    public static Object getDefaultSetterInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultSetterInfo;
        return o0;
    }

    /** getDefaultVisibility()Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker; */
    public static Object getDefaultVisibility(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._visibilityChecker;
        return o0;
    }

    /** setDefaultInclusion(Lcom/fasterxml/jackson/annotation/JsonInclude$Value;)V */
    public static void setDefaultInclusion(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultInclusion = arg1;
        return;
    }

    /** setDefaultLeniency(Ljava/lang/Boolean;)V */
    public static void setDefaultLeniency(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultLeniency = arg1;
        return;
    }

    /** setDefaultMergeable(Ljava/lang/Boolean;)V */
    public static void setDefaultMergeable(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultMergeable = arg1;
        return;
    }

    /** setDefaultSetterInfo(Lcom/fasterxml/jackson/annotation/JsonSetter$Value;)V */
    public static void setDefaultSetterInfo(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._defaultSetterInfo = arg1;
        return;
    }

    /** setDefaultVisibility(Lcom/fasterxml/jackson/databind/introspect/VisibilityChecker;)V */
    public static void setDefaultVisibility(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.cfg.ConfigOverrides) self)._visibilityChecker = arg1;
        return;
    }
}
