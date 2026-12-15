package lowered.com.fasterxml.jackson.annotation;

/** JsonIncludeProperties.java (com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) */
public final class JsonIncludeProperties$Value {
    /** Lcom/fasterxml/jackson/annotation/JsonIncludeProperties$Value; */
    public static Object ALL;
    public static final long serialVersionUID = 1L;
    /** Ljava/util/Set; */
    public Object _included;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) o0).$init(o1);
        api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value.ALL = o0;
        return;
    }

    /** <init>(Ljava/util/Set;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) self)._included = arg1;
        return;
    }

    /** _asSet([Ljava/lang/String;)Ljava/util/Set; */
    public static Object _asSet(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = api.java.util.HashSet.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.HashSet) o0).$init(i1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 4:
                    if (i2 >= i1) { block = 6; continue; }
                case 5:
                    o3 = ((Object[]) arg1)[i2];
                    ((api.java.util.Set) o0).add(o3);
                    i2 = i2 + 1;
                    block = 4; continue;
                case 6:
                    return o0;
                case 7:
                    arg1 = api.java.util.Collections.emptySet();
                    return arg1;
            }
        }
    }

    /** _equals(Ljava/util/Set;Ljava/util/Set;)Z */
    public static int _equals(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 5; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = ((api.java.util.Set) arg1).$equals(arg2);
                case 5:
                    return iA0;
            }
        }
    }

    /** all()Lcom/fasterxml/jackson/annotation/JsonIncludeProperties$Value; */
    public static Object all() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value.ALL;
        return o0;
    }

    /** from(Lcom/fasterxml/jackson/annotation/JsonIncludeProperties;)Lcom/fasterxml/jackson/annotation/JsonIncludeProperties$Value; */
    public static Object from(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value.ALL;
                    return arg1;
                case 2:
                    o0 = api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value.$allocate();
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties) arg1).value();
                    arg1 = api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value._asSet(arg1);
                    ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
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
                    if (o2 != o3) { block = 7; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) self)._included;
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value.class);
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) arg1)._included;
                    iA1 = api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value._equals(o2, arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = i1;
                case 8:
                    return i0;
            }
        }
    }

    /** getIncluded()Ljava/util/Set; */
    public static Object getIncluded(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) self)._included;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) self)._included;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.util.Set) o0).size();
                case 3:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) self)._included;
        o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
        o1 = "JsonIncludeProperties.Value(included=%s)";
        o0 = api.java.lang.String.format(o1, o0);
        return o0;
    }

    /** valueFor()Ljava/lang/Class; */
    public static Object valueFor(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonIncludeProperties.class;
        return o0;
    }

    /** withOverrides(Lcom/fasterxml/jackson/annotation/JsonIncludeProperties$Value;)Lcom/fasterxml/jackson/annotation/JsonIncludeProperties$Value; */
    public static Object withOverrides(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 10; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) arg1).getIncluded();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) self)._included;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    return arg1;
                case 5:
                    arg1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) arg1).$init();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) self)._included;
                    i2 = ((api.java.util.Set) o2).contains(o1);
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    ((api.java.util.HashSet) arg1).add(o1);
                    block = 6; continue;
                case 9:
                    o0 = api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value.$allocate();
                    ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) o0).$init(arg1);
                    return o0;
                case 10:
                    return self;
            }
        }
    }
}
