package lowered.com.fasterxml.jackson.databind;

/** InjectableValues.java (com.fasterxml.jackson.databind.InjectableValues$Std) */
public final class InjectableValues$Std {
    public static final long serialVersionUID = 1L;
    /** Ljava/util/Map; */
    public Object _values;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.com.fasterxml.jackson.databind.InjectableValues$Std) self).$init(o0);
        return;
    }

    /** <init>(Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.InjectableValues) self).$init();
        ((api.com.fasterxml.jackson.databind.InjectableValues$Std) self)._values = arg1;
        return;
    }

    /** addValue(Ljava/lang/Class;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/InjectableValues$Std; */
    public static Object addValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.InjectableValues$Std) self)._values;
        arg1 = ((api.java.lang.Class) arg1).getName();
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }

    /** addValue(Ljava/lang/String;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/InjectableValues$Std; */
    public static Object addValue$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.InjectableValues$Std) self)._values;
        ((api.java.util.Map) o0).put(arg1, arg2);
        return self;
    }

    /** findInjectableValue(Ljava/lang/Object;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object findInjectableValue(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (iA4 != 0) { block = 2; continue; }
                case 1:
                    arg4 = api.com.fasterxml.jackson.databind.util.ClassUtil.classOf(arg1);
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(arg1);
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o1 = "Unrecognized inject value id type (%s), expecting String";
                    o0 = api.java.lang.String.format(o1, o0);
                    ((api.com.fasterxml.jackson.databind.DatabindContext) arg2).reportBadDefinition$2(arg4, o0);
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.InjectableValues$Std) self)._values;
                    arg2 = ((api.java.util.Map) arg2).get(arg1);
                    if (arg2 != null) { block = 6; continue; }
                case 3:
                    arg4 = ((api.com.fasterxml.jackson.databind.InjectableValues$Std) self)._values;
                    iA4 = ((api.java.util.Map) arg4).containsKey(arg1);
                    if (iA4 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg2 = api.java.lang.IllegalArgumentException.$allocate();
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    o0 = "No injectable id with value \'";
                    ((api.java.lang.StringBuilder) arg4).append(o0);
                    ((api.java.lang.StringBuilder) arg4).append(arg1);
                    arg1 = "\' found (for property \'";
                    ((api.java.lang.StringBuilder) arg4).append(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg3).getName();
                    ((api.java.lang.StringBuilder) arg4).append(arg1);
                    arg1 = "\')";
                    ((api.java.lang.StringBuilder) arg4).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg4).$toString();
                    ((api.java.lang.IllegalArgumentException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 6:
                    return arg2;
            }
        }
    }
}
