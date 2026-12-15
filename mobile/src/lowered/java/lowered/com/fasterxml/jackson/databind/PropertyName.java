package lowered.com.fasterxml.jackson.databind;

/** PropertyName.java (com.fasterxml.jackson.databind.PropertyName) */
public final class PropertyName {
    /** Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object NO_NAME;
    /** Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object USE_DEFAULT;
    public static final String _NO_NAME = "";
    public static final String _USE_DEFAULT = "";
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/core/SerializableString; */
    public Object _encodedSimple;
    public String _namespace;
    public String _simpleName;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
        o1 = "";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.databind.PropertyName) o0).$init(o1, o2);
        api.com.fasterxml.jackson.databind.PropertyName.USE_DEFAULT = o0;
        o0 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
        o3 = api.java.lang.String.$allocate();
        ((api.java.lang.String) o3).$init$2(o1);
        ((api.com.fasterxml.jackson.databind.PropertyName) o0).$init(o3, o2);
        api.com.fasterxml.jackson.databind.PropertyName.NO_NAME = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.PropertyName) self).$init(arg1, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.nonNullString(arg1);
        ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName = arg1;
        ((api.com.fasterxml.jackson.databind.PropertyName) self)._namespace = arg2;
        return;
    }

    /** construct(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object construct(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
                    o1 = api.com.fasterxml.jackson.core.util.InternCache.instance;
                    arg1 = ((api.com.fasterxml.jackson.core.util.InternCache) o1).intern(arg1);
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.PropertyName) o0).$init(arg1, o1);
                    return o0;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.USE_DEFAULT;
                    return arg1;
            }
        }
    }

    /** construct(Ljava/lang/String;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object construct$2(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                case 2:
                    if (arg2 != null) { block = 5; continue; }
                case 3:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.USE_DEFAULT;
                    return arg1;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
                    o1 = api.com.fasterxml.jackson.core.util.InternCache.instance;
                    arg1 = ((api.com.fasterxml.jackson.core.util.InternCache) o1).intern(arg1);
                    ((api.com.fasterxml.jackson.databind.PropertyName) o0).$init(arg1, arg2);
                    return o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o2 = ((api.java.lang.Object) arg1).$getClass();
                    o3 = ((api.java.lang.Object) self).$getClass();
                    if (o2 == o3) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.PropertyName.class);
                    o2 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
                    if (o2 != null) { block = 9; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1)._simpleName;
                    if (o2 == null) { block = 11; continue; }
                case 8:
                    return i1;
                case 9:
                    o3 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1)._simpleName;
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._namespace;
                    if (o2 != null) { block = 16; continue; }
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1)._namespace;
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i0 = i1;
                case 15:
                    return i0;
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1)._namespace;
                    iA1 = ((api.java.lang.String) o2).$equals(arg1);
                    return iA1;
            }
        }
    }

    /** getNamespace()Ljava/lang/String; */
    public static Object getNamespace(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._namespace;
        return o0;
    }

    /** getSimpleName()Ljava/lang/String; */
    public static Object getSimpleName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
        return o0;
    }

    /** hasNamespace()Z */
    public static int hasNamespace(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._namespace;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** hasSimpleName()Z */
    public static int hasSimpleName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
        i0 = ((api.java.lang.String) o0).isEmpty();
        i0 = i0 ^ 1;
        return i0;
    }

    /** hasSimpleName(Ljava/lang/String;)Z */
    public static int hasSimpleName$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
        iA1 = ((api.java.lang.String) o0).$equals(arg1);
        return iA1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._namespace;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    return i0;
                case 2:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    o1 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 ^ i1;
                    return i0;
            }
        }
    }

    /** internSimpleName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object internSimpleName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
                    i0 = ((api.java.lang.String) o0).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = api.com.fasterxml.jackson.core.util.InternCache.instance;
                    o1 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
                    o0 = ((api.com.fasterxml.jackson.core.util.InternCache) o0).intern(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    o1 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
                    o2 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._namespace;
                    ((api.com.fasterxml.jackson.databind.PropertyName) o1).$init(o0, o2);
                    return o1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._namespace;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
                    i0 = ((api.java.lang.String) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._namespace;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = "";
                    i0 = ((api.java.lang.String) o1).$equals(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.PropertyName.USE_DEFAULT;
                    return o0;
                case 4:
                    return self;
            }
        }
    }

    /** simpleAsEncoded(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;)Lcom/fasterxml/jackson/core/SerializableString; */
    public static Object simpleAsEncoded(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._encodedSimple;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    if (arg1 != null) { block = 4; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.core.io.SerializedString.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
                    ((api.com.fasterxml.jackson.core.io.SerializedString) arg1).$init(o0);
                case 3:
                    o0 = arg1;
                    block = 5; continue;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).compileString(o0);
                    block = 3; continue;
                case 5:
                    ((api.com.fasterxml.jackson.databind.PropertyName) self)._encodedSimple = o0;
                case 6:
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._namespace;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
                    return o0;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "{";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._namespace;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "}";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** withNamespace(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object withNamespace(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._namespace;
                    if (o0 != null) { block = 5; continue; }
                case 2:
                    return self;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._namespace;
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return self;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
                    ((api.com.fasterxml.jackson.databind.PropertyName) o0).$init(o1, arg1);
                    return o0;
            }
        }
    }

    /** withSimpleName(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object withSimpleName(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "";
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._simpleName;
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.PropertyName) self)._namespace;
                    ((api.com.fasterxml.jackson.databind.PropertyName) o0).$init(arg1, o1);
                    return o0;
            }
        }
    }
}
