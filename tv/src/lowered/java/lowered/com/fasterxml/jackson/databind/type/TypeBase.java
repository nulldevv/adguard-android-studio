package lowered.com.fasterxml.jackson.databind.type;

/** com.fasterxml.jackson.databind.type.TypeBase */
public abstract class TypeBase {
    /** Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object NO_BINDINGS;
    /** [Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object[] NO_TYPES;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public Object _bindings;
    public volatile transient String _canonicalName;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _superClass;
    /** [Lcom/fasterxml/jackson/databind/JavaType; */
    public Object[] _superInterfaces;

    /** getErasedSignature(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public abstract Object getErasedSignature(Object arg1);

    /** getGenericSignature(Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder; */
    public abstract Object getGenericSignature(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.databind.type.TypeBindings.emptyBindings();
        api.com.fasterxml.jackson.databind.type.TypeBase.NO_BINDINGS = o0;
        i0 = 0;
        o0 = null;
        o0 = new api.com.fasterxml.jackson.databind.JavaType[i0];
        api.com.fasterxml.jackson.databind.type.TypeBase.NO_TYPES = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/type/TypeBase;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.JavaType) self).$init(arg1);
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) arg1)._superClass;
        ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass = o0;
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) arg1)._superInterfaces;
        ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.type.TypeBase) arg1)._bindings;
        ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings = arg1;
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeBindings;Lcom/fasterxml/jackson/databind/JavaType;[Lcom/fasterxml/jackson/databind/JavaType;ILjava/lang/Object;Ljava/lang/Object;Z)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    i2 = arg5;
                    o3 = arg6;
                    o4 = arg7;
                    i5 = arg8;
                    ((api.com.fasterxml.jackson.databind.JavaType) o0).$init(o1, i2, o3, o4, i5);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.type.TypeBase.NO_BINDINGS;
                case 2:
                    ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings = arg2;
                    ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass = arg3;
                    ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces = arg4;
                    return;
            }
        }
    }

    /** _bogusSuperClass(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _bogusSuperClass(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Class) arg1).getSuperclass();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                    return arg1;
            }
        }
    }

    /** _classSignature(Ljava/lang/Class;Ljava/lang/StringBuilder;Z)Ljava/lang/StringBuilder; */
    public static Object _classSignature(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i0 == 0) { block = 20; continue; }
                case 1:
                    oA2 = api.java.lang.Boolean.TYPE;
                    if (arg1 != oA2) { block = 3; continue; }
                case 2:
                    iA0 = 90;
                    ((api.java.lang.StringBuilder) arg2).append$2(iA0);
                    block = 27; continue;
                case 3:
                    oA2 = api.java.lang.Byte.TYPE;
                    if (arg1 != oA2) { block = 5; continue; }
                case 4:
                    iA0 = 66;
                    ((api.java.lang.StringBuilder) arg2).append$2(iA0);
                    block = 27; continue;
                case 5:
                    oA2 = api.java.lang.Short.TYPE;
                    if (arg1 != oA2) { block = 7; continue; }
                case 6:
                    iA0 = 83;
                    ((api.java.lang.StringBuilder) arg2).append$2(iA0);
                    block = 27; continue;
                case 7:
                    oA2 = api.java.lang.Character.TYPE;
                    if (arg1 != oA2) { block = 9; continue; }
                case 8:
                    iA0 = 67;
                    ((api.java.lang.StringBuilder) arg2).append$2(iA0);
                    block = 27; continue;
                case 9:
                    oA2 = api.java.lang.Integer.TYPE;
                    if (arg1 != oA2) { block = 11; continue; }
                case 10:
                    iA0 = 73;
                    ((api.java.lang.StringBuilder) arg2).append$2(iA0);
                    block = 27; continue;
                case 11:
                    oA2 = api.java.lang.Long.TYPE;
                    if (arg1 != oA2) { block = 13; continue; }
                case 12:
                    iA0 = 74;
                    ((api.java.lang.StringBuilder) arg2).append$2(iA0);
                    block = 27; continue;
                case 13:
                    oA2 = api.java.lang.Float.TYPE;
                    if (arg1 != oA2) { block = 15; continue; }
                case 14:
                    iA0 = 70;
                    ((api.java.lang.StringBuilder) arg2).append$2(iA0);
                    block = 27; continue;
                case 15:
                    oA2 = api.java.lang.Double.TYPE;
                    if (arg1 != oA2) { block = 17; continue; }
                case 16:
                    iA0 = 68;
                    ((api.java.lang.StringBuilder) arg2).append$2(iA0);
                    block = 27; continue;
                case 17:
                    oA2 = api.java.lang.Void.TYPE;
                    if (arg1 != oA2) { block = 19; continue; }
                case 18:
                    iA0 = 86;
                    ((api.java.lang.StringBuilder) arg2).append$2(iA0);
                    block = 27; continue;
                case 19:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "Unrecognized primitive type: ";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) oA2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 20:
                    i0 = 76;
                    ((api.java.lang.StringBuilder) arg2).append$2(i0);
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    i0 = ((api.java.lang.String) arg1).length();
                    i1 = 0;
                    o1 = null;
                case 21:
                    if (i1 >= i0) { block = 25; continue; }
                case 22:
                    i2 = ((api.java.lang.String) arg1).charAt(i1);
                    i3 = 46;
                    if (i2 != i3) { block = 24; continue; }
                case 23:
                    i2 = 47;
                case 24:
                    ((api.java.lang.StringBuilder) arg2).append$2(i2);
                    i1 = i1 + 1;
                    block = 21; continue;
                case 25:
                    if (arg3 == 0) { block = 27; continue; }
                case 26:
                    iA0 = 59;
                    ((api.java.lang.StringBuilder) arg2).append$2(iA0);
                case 27:
                    return arg2;
            }
        }
    }

    /** buildCanonicalName()Ljava/lang/String; */
    public static Object buildCanonicalName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
        o0 = ((api.java.lang.Class) o0).getName();
        return o0;
    }

    /** containedType(I)Lcom/fasterxml/jackson/core/type/ResolvedType; */
    public static Object containedType(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self).containedType(arg1);
        return oA1;
    }

    /** containedType(I)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object containedType$2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        oA1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) o0).getBoundType(arg1);
        return oA1;
    }

    /** containedTypeCount()I */
    public static int containedTypeCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        i0 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) o0).size();
        return i0;
    }

    /** containedTypeName(I)Ljava/lang/String; */
    public static Object containedTypeName(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        oA1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) o0).getBoundName(arg1);
        return oA1;
    }

    /** findSuperType(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object findSuperType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) self)._class;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    i0 = ((api.java.lang.Class) arg1).isInterface();
                    if (i0 == 0) { block = 9; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    if (o0 == null) { block = 9; continue; }
                case 4:
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (i1 >= i0) { block = 9; continue; }
                case 6:
                    o2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    o2 = ((Object[]) o2)[i1];
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).findSuperType(arg1);
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    return o2;
                case 8:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
                    if (o0 == null) { block = 12; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).findSuperType(arg1);
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    return arg1;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findTypeParameters(Ljava/lang/Class;)[Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object findTypeParameters(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self).findSuperType(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.type.TypeBase.NO_TYPES;
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getBindings();
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeBindings) arg1).typeParameterArray();
                    return arg1;
            }
        }
    }

    /** getBindings()Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public static Object getBindings(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._bindings;
        return o0;
    }

    /** getInterfaces()Ljava/util/List; */
    public static Object getInterfaces(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superInterfaces;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.emptyList();
                    return o0;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    i2 = 1;
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    o0 = api.java.util.Arrays.asList(o0);
                    return o0;
                case 5:
                    i1 = 0;
                    o1 = null;
                    o0 = ((Object[]) o0)[i1];
                    o0 = api.java.util.Collections.singletonList(o0);
                    return o0;
                case 6:
                    o0 = api.java.util.Collections.emptyList();
                    return o0;
            }
        }
    }

    /** getSuperClass()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getSuperClass(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._superClass;
        return o0;
    }

    /** serialize(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        arg2 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self).toCanonical();
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg1).writeString(arg2);
        return;
    }

    /** serializeWithType(Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.core.type.WritableTypeId.$allocate();
        o1 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
        ((api.com.fasterxml.jackson.core.type.WritableTypeId) o0).$init(self, o1);
        ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg3).writeTypePrefix(arg1, o0);
        ((api.com.fasterxml.jackson.databind.type.TypeBase) self).serialize(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg3).writeTypeSuffix(arg1, o0);
        return;
    }

    /** toCanonical()Ljava/lang/String; */
    public static Object toCanonical(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self)._canonicalName;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) self).buildCanonicalName();
                case 2:
                    return o0;
            }
        }
    }
}
