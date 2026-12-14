package lowered.com.fasterxml.jackson.databind.introspect;

/** com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$RecordNaming */
public final class DefaultAccessorNamingStrategy$RecordNaming {
    /** Ljava/util/Set; */
    public Object _fieldNames;

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0, i6 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o5 = "is";
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    o4 = "get";
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) o0).$init(o1, o2, o3, o4, o5, o6);
                    arg1 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) arg1).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$RecordNaming) self)._fieldNames = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) arg2).getRawType();
                    arg1 = api.com.fasterxml.jackson.databind.jdk14.JDK14Util.getRecordFieldNames(arg1);
                    iA2 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= iA2) { block = 3; continue; }
                case 2:
                    o1 = ((Object[]) arg1)[i0];
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$RecordNaming) self)._fieldNames;
                    ((api.java.util.Set) o2).add(o1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** findNameForRegularGetter(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Ljava/lang/String;)Ljava/lang/String; */
    public static Object findNameForRegularGetter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$RecordNaming) self)._fieldNames;
                    i0 = ((api.java.util.Set) o0).contains(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy) self).$parent$findNameForRegularGetter(arg1, arg2);
                    return arg1;
            }
        }
    }
}
