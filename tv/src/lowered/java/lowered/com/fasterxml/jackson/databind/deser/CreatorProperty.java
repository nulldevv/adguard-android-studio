package lowered.com.fasterxml.jackson.databind.deser;

/** CreatorProperty.java (com.fasterxml.jackson.databind.deser.CreatorProperty) */
public final class CreatorProperty {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter; */
    public Object _annotated;
    public int _creatorIndex;
    /** Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public Object _fallbackSetter;
    public boolean _ignorable;
    /** Lcom/fasterxml/jackson/annotation/JacksonInject$Value; */
    public Object _injectableValue;

    /** <init>(Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/util/Annotations;Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;ILcom/fasterxml/jackson/annotation/JacksonInject$Value;Lcom/fasterxml/jackson/databind/PropertyMetadata;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0;
        o7 = self;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg9;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).$init(o1, o2, o3, o4, o5, o6);
        o0 = arg6;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) o7)._annotated = o0;
        i0 = arg7;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) o7)._creatorIndex = i0;
        o0 = arg8;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) o7)._injectableValue = o0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) o7)._fallbackSetter = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/util/Annotations;Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;ILjava/lang/Object;Lcom/fasterxml/jackson/databind/PropertyMetadata;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null;
        int i1 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg8;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o10 = o1;
                    block = 3; continue;
                case 2:
                    o1 = api.com.fasterxml.jackson.annotation.JacksonInject$Value.construct(o0, o1);
                    block = 1; continue;
                case 3:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    o8 = arg6;
                    i9 = arg7;
                    o11 = arg9;
                    ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) o2).$init(o3, o4, o5, o6, o7, o8, i9, o10, o11);
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/CreatorProperty;Lcom/fasterxml/jackson/databind/JsonDeserializer;Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init(arg1, arg2, arg3);
        arg2 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) arg1)._annotated;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._annotated = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) arg1)._injectableValue;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._injectableValue = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) arg1)._fallbackSetter;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._fallbackSetter = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) arg1)._creatorIndex;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._creatorIndex = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) arg1)._ignorable;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._ignorable = iA1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/deser/CreatorProperty;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0, iA2 = 0;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).$init(arg1, arg2);
        arg2 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) arg1)._annotated;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._annotated = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) arg1)._injectableValue;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._injectableValue = arg2;
        arg2 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) arg1)._fallbackSetter;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._fallbackSetter = arg2;
        iA2 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) arg1)._creatorIndex;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._creatorIndex = iA2;
        iA1 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) arg1)._ignorable;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._ignorable = iA1;
        return;
    }

    /** _reportMissingSetter(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)V */
    public static void _reportMissingSetter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "No fallback setter/field defined for creator property ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getName();
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.name$2(o1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getType();
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).reportBadDefinition(arg1, o0);
                    return;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getType();
                    arg1 = api.com.fasterxml.jackson.databind.exc.InvalidDefinitionException.from(arg1, o0, arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _verifySetter()V */
    public static void _verifySetter(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._fallbackSetter;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._reportMissingSetter(o0, o0);
                case 2:
                    return;
            }
        }
    }

    /** construct(Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/PropertyName;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/util/Annotations;Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;ILcom/fasterxml/jackson/annotation/JacksonInject$Value;Lcom/fasterxml/jackson/databind/PropertyMetadata;)Lcom/fasterxml/jackson/databind/deser/CreatorProperty; */
    public static Object construct(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null;
        int i7 = 0;
        o10 = api.com.fasterxml.jackson.databind.deser.CreatorProperty.$allocate();
        o0 = o10;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        i7 = arg7;
        o8 = arg8;
        o9 = arg9;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) o0).$init(o1, o2, o3, o4, o5, o6, i7, o8, o9);
        return o10;
    }

    /** deserializeAndSet(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)V */
    public static void deserializeAndSet(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._verifySetter();
        o0 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._fallbackSetter;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).deserialize(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).set(arg3, arg1);
        return;
    }

    /** deserializeSetAndReturn(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserializeSetAndReturn(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._verifySetter();
        o0 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._fallbackSetter;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).deserialize(arg1, arg2);
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).setAndReturn(arg3, arg1);
        return arg1;
    }

    /** findInjectableValue(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object findInjectableValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._injectableValue;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.classOf(arg2);
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getName();
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.name$2(o1);
                    o2 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(self);
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o2};
                    o2 = "Property %s (type %s) has no injectable value id configured";
                    o1 = api.java.lang.String.format(o2, o1);
                    ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).reportBadDefinition$2(o0, o1);
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._injectableValue;
                    o0 = ((api.com.fasterxml.jackson.annotation.JacksonInject$Value) o0).getId();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findInjectableValue(o0, self, arg2);
                    return arg1;
            }
        }
    }

    /** fixAccess(Lcom/fasterxml/jackson/databind/DeserializationConfig;)V */
    public static void fixAccess(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._fallbackSetter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).fixAccess(arg1);
                case 2:
                    return;
            }
        }
    }

    /** getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public static Object getAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._annotated;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getAnnotation(arg1);
                    return arg1;
            }
        }
    }

    /** getCreatorIndex()I */
    public static int getCreatorIndex(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._creatorIndex;
        return i0;
    }

    /** getInjectableValueId()Ljava/lang/Object; */
    public static Object getInjectableValueId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._injectableValue;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.annotation.JacksonInject$Value) o0).getId();
                case 3:
                    return o0;
            }
        }
    }

    /** getMember()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._annotated;
        return o0;
    }

    /** getMetadata()Lcom/fasterxml/jackson/databind/PropertyMetadata; */
    public static Object getMetadata(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self).$parent$getMetadata();
                    o1 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._fallbackSetter;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) o1).getMetadata();
                    o1 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) o1).getMergeInfo();
                    o0 = ((api.com.fasterxml.jackson.databind.PropertyMetadata) o0).withMergeInfo(o1);
                case 2:
                    return o0;
            }
        }
    }

    /** inject(Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)V */
    public static void inject(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self).findInjectableValue(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self).set(arg2, arg1);
        return;
    }

    /** isIgnorable()Z */
    public static int isIgnorable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._ignorable;
        return i0;
    }

    /** isInjectionOnly()Z */
    public static int isInjectionOnly(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._injectableValue;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = 1;
                    i0 = ((api.com.fasterxml.jackson.annotation.JacksonInject$Value) o0).willUseInput(i1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** markAsIgnorable()V */
    public static void markAsIgnorable(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._ignorable = i0;
        return;
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._verifySetter();
        o0 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._fallbackSetter;
        ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).set(arg1, arg2);
        return;
    }

    /** setAndReturn(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object setAndReturn(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._verifySetter();
        o0 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._fallbackSetter;
        arg1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) o0).setAndReturn(arg1, arg2);
        return arg1;
    }

    /** setFallbackSetter(Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty;)V */
    public static void setFallbackSetter(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self)._fallbackSetter = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "[creator property, name ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self).getName();
        o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.name$2(o1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "; inject id \'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) self).getInjectableValueId();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "\']";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** withName(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.CreatorProperty.$allocate();
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) o0).$init(self, arg1);
        return o0;
    }

    /** withNullProvider(Lcom/fasterxml/jackson/databind/deser/NullValueProvider;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withNullProvider(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.deser.CreatorProperty.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
        ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) o0).$init(self, o1, arg1);
        return o0;
    }

    /** withValueDeserializer(Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/deser/SettableBeanProperty; */
    public static Object withValueDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._valueDeserializer;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.SettableBeanProperty) self)._nullProvider;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o1 = arg1;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.deser.CreatorProperty.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.CreatorProperty) o0).$init(self, arg1, o1);
                    return o0;
            }
        }
    }
}
