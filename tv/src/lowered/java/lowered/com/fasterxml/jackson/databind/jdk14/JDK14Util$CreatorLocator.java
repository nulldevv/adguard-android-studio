package lowered.com.fasterxml.jackson.databind.jdk14;

/** JDK14Util.java (com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) */
public final class JDK14Util$CreatorLocator {
    /** Lcom/fasterxml/jackson/databind/BeanDescription; */
    public Object _beanDesc;
    /** Lcom/fasterxml/jackson/databind/DeserializationConfig; */
    public Object _config;
    /** Ljava/util/List; */
    public Object _constructors;
    /** Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public Object _intr;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor; */
    public Object _primaryConstructor;
    /** [Lcom/fasterxml/jackson/databind/jdk14/JDK14Util$RawTypeName; */
    public Object[] _recordFields;

    /** <init>(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanDescription;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._beanDesc = arg2;
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._intr = o0;
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._config = arg1;
                    arg1 = api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor.instance();
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getBeanClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RecordAccessor) arg1).getRecordFields(o0);
                    ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._recordFields = arg1;
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).findDefaultConstructor();
                    arg2 = api.java.util.Collections.singletonList(arg1);
                    ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._constructors = arg2;
                    block = 13; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getConstructors();
                    ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._constructors = arg2;
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 12; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.class);
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o0).getParameterCount();
                    if (i1 == iA1) { block = 6; continue; }
                case 5:
                    block = 3; continue;
                case 6:
                    i1 = 0;
                    o1 = null;
                case 7:
                    if (i1 >= iA1) { block = 11; continue; }
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o0).getRawParameterType(i1);
                    o3 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._recordFields;
                    o3 = ((Object[]) o3)[i1];
                    o3 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RawTypeName) o3).rawType;
                    i2 = ((api.java.lang.Object) o2).$equals(o3);
                    if (i2 != 0) { block = 10; continue; }
                case 9:
                    block = 3; continue;
                case 10:
                    i1 = i1 + 1;
                    block = 7; continue;
                case 11:
                    arg1 = o0;
                    block = 13; continue;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                case 13:
                    if (arg1 == null) { block = 15; continue; }
                case 14:
                    ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._primaryConstructor = arg1;
                    return;
                case 15:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Failed to find the canonical Record constructor of type ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._beanDesc;
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) o0).getType();
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(o0);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** locate(Ljava/util/List;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor; */
    public static Object locate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._constructors;
                    o0 = ((api.java.util.List) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.class);
                    o2 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._intr;
                    o3 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._config;
                    o2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o2).findCreatorAnnotation(o3, o1);
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    o3 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DISABLED;
                    if (o3 != o2) { block = 5; continue; }
                case 4:
                    block = 1; continue;
                case 5:
                    o3 = api.com.fasterxml.jackson.annotation.JsonCreator$Mode.DELEGATING;
                    i4 = 0;
                    o4 = null;
                    if (o3 != o2) { block = 7; continue; }
                case 6:
                    return o4;
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._primaryConstructor;
                    if (o1 == o2) { block = 1; continue; }
                case 8:
                    return o4;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._recordFields;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 10:
                    if (i2 >= i1) { block = 12; continue; }
                case 11:
                    o3 = ((Object[]) o0)[i2];
                    o3 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$RawTypeName) o3).name;
                    ((api.java.util.List) arg1).add(o3);
                    i2 = i2 + 1;
                    block = 10; continue;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.jdk14.JDK14Util$CreatorLocator) self)._primaryConstructor;
                    return arg1;
            }
        }
    }
}
