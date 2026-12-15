package lowered.com.fasterxml.jackson.databind.cfg;

/** CoercionConfigs.java (com.fasterxml.jackson.databind.cfg.CoercionConfigs) */
public final class CoercionConfigs {
    public static final int TARGET_TYPE_COUNT = 0;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public Object _defaultAction;
    /** Lcom/fasterxml/jackson/databind/cfg/MutableCoercionConfig; */
    public Object _defaultCoercions;
    /** Ljava/util/Map; */
    public Object _perClassCoercions;
    /** [Lcom/fasterxml/jackson/databind/cfg/MutableCoercionConfig; */
    public Object[] _perTypeCoercions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.values();
        i0 = java.lang.reflect.Array.getLength(o0);
        api.com.fasterxml.jackson.databind.cfg.CoercionConfigs.TARGET_TYPE_COUNT = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.TryConvert;
        o1 = api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig.$allocate();
        ((api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig) o1).$init();
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self).$init(o0, o1, o2, o2);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/CoercionAction;Lcom/fasterxml/jackson/databind/cfg/MutableCoercionConfig;[Lcom/fasterxml/jackson/databind/cfg/MutableCoercionConfig;Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._defaultCoercions = arg2;
        ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._defaultAction = arg1;
        ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perTypeCoercions = arg3;
        ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perClassCoercions = arg4;
        return;
    }

    /** _copy(Lcom/fasterxml/jackson/databind/cfg/MutableCoercionConfig;)Lcom/fasterxml/jackson/databind/cfg/MutableCoercionConfig; */
    public static Object _copy(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig) arg1).copy();
                    return arg1;
            }
        }
    }

    /** copy()Lcom/fasterxml/jackson/databind/cfg/CoercionConfigs; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perTypeCoercions;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o2 = o1;
                    block = 5; continue;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o2 = new api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig[i0];
                    i3 = 0;
                    o3 = null;
                case 3:
                    if (i3 >= i0) { block = 5; continue; }
                case 4:
                    o4 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perTypeCoercions;
                    o4 = ((Object[]) o4)[i3];
                    o4 = api.com.fasterxml.jackson.databind.cfg.CoercionConfigs._copy(o4);
                    ((Object[]) o2)[i3] = o4;
                    i3 = i3 + 1;
                    block = 3; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perClassCoercions;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perClassCoercions;
                    o0 = ((api.java.util.Map) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getKey();
                    o3 = ((api.java.util.Map$Entry) o3).getValue();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig.class);
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig) o3).copy();
                    ((api.java.util.Map) o1).put(o4, o3);
                    block = 8; continue;
                case 10:
                    o0 = api.com.fasterxml.jackson.databind.cfg.CoercionConfigs.$allocate();
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._defaultAction;
                    o4 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._defaultCoercions;
                    o4 = ((api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig) o4).copy();
                    ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) o0).$init(o3, o4, o2, o1);
                    return o0;
            }
        }
    }

    /** defaultCoercions()Lcom/fasterxml/jackson/databind/cfg/MutableCoercionConfig; */
    public static Object defaultCoercions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._defaultCoercions;
        return o0;
    }

    /** findCoercion(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/type/LogicalType;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/cfg/CoercionInputShape;)Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object findCoercion(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perClassCoercions;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    if (arg3 == null) { block = 5; continue; }
                case 2:
                    arg3 = ((api.java.util.Map) o0).get(arg3);
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig.class);
                    if (arg3 == null) { block = 5; continue; }
                case 3:
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfig) arg3).findAction(arg4);
                    if (arg3 == null) { block = 5; continue; }
                case 4:
                    return arg3;
                case 5:
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perTypeCoercions;
                    if (arg3 == null) { block = 10; continue; }
                case 6:
                    if (arg2 == null) { block = 10; continue; }
                case 7:
                    i0 = ((api.java.lang.Enum) arg2).ordinal();
                    arg3 = ((Object[]) arg3)[i0];
                    if (arg3 == null) { block = 10; continue; }
                case 8:
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfig) arg3).findAction(arg4);
                    if (arg3 == null) { block = 10; continue; }
                case 9:
                    return arg3;
                case 10:
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._defaultCoercions;
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfig) arg3).findAction(arg4);
                    if (arg3 == null) { block = 12; continue; }
                case 11:
                    return arg3;
                case 12:
                    arg3 = api.com.fasterxml.jackson.databind.cfg.CoercionConfigs$1.$SwitchMap$com$fasterxml$jackson$databind$cfg$CoercionInputShape;
                    i0 = ((api.java.lang.Enum) arg4).ordinal();
                    iA3 = ((int[]) arg3)[i0];
                    i0 = 1;
                    if (iA3 == i0) { block = 42; continue; }
                case 13:
                    i1 = 2;
                    if (iA3 == i1) { block = 19; continue; }
                case 14:
                    i1 = 3;
                    if (iA3 == i1) { block = 16; continue; }
                case 15:
                    block = 24; continue;
                case 16:
                    arg3 = api.com.fasterxml.jackson.databind.type.LogicalType.Enum;
                    if (arg2 != arg3) { block = 24; continue; }
                case 17:
                    arg3 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS;
                    iA3 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1).isEnabled(arg3);
                    if (iA3 == 0) { block = 24; continue; }
                case 18:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                    return arg1;
                case 19:
                    arg3 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
                    if (arg2 != arg3) { block = 24; continue; }
                case 20:
                    arg2 = api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_FLOAT_AS_INT;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1).isEnabled(arg2);
                    if (iA1 == 0) { block = 22; continue; }
                case 21:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.TryConvert;
                    block = 23; continue;
                case 22:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                case 23:
                    return arg1;
                case 24:
                    arg3 = api.com.fasterxml.jackson.databind.type.LogicalType.Float;
                    if (arg2 == arg3) { block = 30; continue; }
                case 25:
                    arg3 = api.com.fasterxml.jackson.databind.type.LogicalType.Integer;
                    if (arg2 == arg3) { block = 30; continue; }
                case 26:
                    arg3 = api.com.fasterxml.jackson.databind.type.LogicalType.Boolean;
                    if (arg2 == arg3) { block = 30; continue; }
                case 27:
                    arg3 = api.com.fasterxml.jackson.databind.type.LogicalType.DateTime;
                    if (arg2 != arg3) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    i0 = 0;
                    o0 = null;
                case 30:
                    if (i0 == 0) { block = 33; continue; }
                case 31:
                    arg3 = api.com.fasterxml.jackson.databind.MapperFeature.ALLOW_COERCION_OF_SCALARS;
                    iA3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(arg3);
                    if (iA3 != 0) { block = 33; continue; }
                case 32:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                    return arg1;
                case 33:
                    arg3 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.EmptyString;
                    if (arg4 != arg3) { block = 41; continue; }
                case 34:
                    if (i0 != 0) { block = 40; continue; }
                case 35:
                    arg3 = api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1).isEnabled(arg3);
                    if (iA1 == 0) { block = 37; continue; }
                case 36:
                    block = 40; continue;
                case 37:
                    arg1 = api.com.fasterxml.jackson.databind.type.LogicalType.OtherScalar;
                    if (arg2 != arg1) { block = 39; continue; }
                case 38:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.TryConvert;
                    return arg1;
                case 39:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                    return arg1;
                case 40:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    return arg1;
                case 41:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._defaultAction;
                    return arg1;
                case 42:
                    arg2 = api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1).isEnabled(arg2);
                    if (iA1 == 0) { block = 44; continue; }
                case 43:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    block = 45; continue;
                case 44:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                case 45:
                    return arg1;
            }
        }
    }

    /** findCoercionFromBlankString(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/type/LogicalType;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/cfg/CoercionAction;)Lcom/fasterxml/jackson/databind/cfg/CoercionAction; */
    public static Object findCoercionFromBlankString(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perClassCoercions;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (arg3 == null) { block = 4; continue; }
                case 2:
                    arg3 = ((api.java.util.Map) o0).get(arg3);
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig.class);
                    if (arg3 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfig) arg3).getAcceptBlankAsEmpty();
                    o1 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.EmptyString;
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfig) arg3).findAction(o1);
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    arg3 = o0;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perTypeCoercions;
                    if (o1 == null) { block = 12; continue; }
                case 6:
                    if (arg2 == null) { block = 12; continue; }
                case 7:
                    iA2 = ((api.java.lang.Enum) arg2).ordinal();
                    arg2 = ((Object[]) o1)[iA2];
                    if (arg2 == null) { block = 12; continue; }
                case 8:
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfig) arg2).getAcceptBlankAsEmpty();
                case 10:
                    if (arg3 != null) { block = 12; continue; }
                case 11:
                    arg3 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.EmptyString;
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfig) arg2).findAction(arg3);
                case 12:
                    if (o0 != null) { block = 14; continue; }
                case 13:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._defaultCoercions;
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfig) arg2).getAcceptBlankAsEmpty();
                case 14:
                    if (arg3 != null) { block = 16; continue; }
                case 15:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._defaultCoercions;
                    arg3 = api.com.fasterxml.jackson.databind.cfg.CoercionInputShape.EmptyString;
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfig) arg2).findAction(arg3);
                case 16:
                    arg2 = api.java.lang.Boolean.TRUE;
                    iA2 = ((api.java.lang.Boolean) arg2).$equals(o0);
                    if (iA2 != 0) { block = 18; continue; }
                case 17:
                    return arg4;
                case 18:
                    if (arg3 == null) { block = 20; continue; }
                case 19:
                    return arg3;
                case 20:
                    arg2 = api.com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT;
                    iA1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) arg1).isEnabled(arg2);
                    if (iA1 == 0) { block = 22; continue; }
                case 21:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.AsNull;
                    block = 23; continue;
                case 22:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.CoercionAction.Fail;
                case 23:
                    return arg1;
            }
        }
    }

    /** findOrCreateCoercion(Lcom/fasterxml/jackson/databind/type/LogicalType;)Lcom/fasterxml/jackson/databind/cfg/MutableCoercionConfig; */
    public static Object findOrCreateCoercion(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perTypeCoercions;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = api.com.fasterxml.jackson.databind.cfg.CoercionConfigs.TARGET_TYPE_COUNT;
                    o0 = new api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig[i0];
                    ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perTypeCoercions = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perTypeCoercions;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    o0 = ((Object[]) o0)[i1];
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perTypeCoercions;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    o1 = api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig) o1).$init();
                    ((Object[]) o0)[iA1] = o1;
                    o0 = o1;
                case 4:
                    return o0;
            }
        }
    }

    /** findOrCreateCoercion(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/cfg/MutableCoercionConfig; */
    public static Object findOrCreateCoercion$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perClassCoercions;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perClassCoercions = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perClassCoercions;
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.cfg.MutableCoercionConfig) o0).$init();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.CoercionConfigs) self)._perClassCoercions;
                    ((api.java.util.Map) o1).put(arg1, o0);
                case 4:
                    return o0;
            }
        }
    }
}
