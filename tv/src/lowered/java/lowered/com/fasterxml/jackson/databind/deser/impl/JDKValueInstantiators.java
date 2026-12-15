package lowered.com.fasterxml.jackson.databind.deser.impl;

/** JDKValueInstantiators.java (com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators) */
public final class JDKValueInstantiators {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** findStdValueInstantiator(Lcom/fasterxml/jackson/databind/DeserializationConfig;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object findStdValueInstantiator(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.fasterxml.jackson.core.JsonLocation.class;
                    if (arg2 != arg1) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.deser.std.JsonLocationInstantiator.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.JsonLocationInstantiator) arg1).$init();
                    return arg1;
                case 2:
                    arg1 = api.java.util.Collection.class;
                    iA0 = ((api.java.lang.Class) arg1).isAssignableFrom(arg2);
                    if (iA0 == 0) { block = 9; continue; }
                case 3:
                    arg1 = api.java.util.ArrayList.class;
                    if (arg2 != arg1) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$ArrayListInstantiator.INSTANCE;
                    return arg1;
                case 5:
                    arg1 = api.java.util.Collections.EMPTY_SET;
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    if (o0 != arg2) { block = 7; continue; }
                case 6:
                    arg2 = api.com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$ConstantValueInstantiator.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$ConstantValueInstantiator) arg2).$init(arg1);
                    return arg2;
                case 7:
                    arg1 = api.java.util.Collections.EMPTY_LIST;
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    if (o0 != arg2) { block = 16; continue; }
                case 8:
                    arg2 = api.com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$ConstantValueInstantiator.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$ConstantValueInstantiator) arg2).$init(arg1);
                    return arg2;
                case 9:
                    arg1 = api.java.util.Map.class;
                    iA0 = ((api.java.lang.Class) arg1).isAssignableFrom(arg2);
                    if (iA0 == 0) { block = 16; continue; }
                case 10:
                    arg1 = api.java.util.LinkedHashMap.class;
                    if (arg2 != arg1) { block = 12; continue; }
                case 11:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$LinkedHashMapInstantiator.INSTANCE;
                    return arg1;
                case 12:
                    arg1 = api.java.util.HashMap.class;
                    if (arg2 != arg1) { block = 14; continue; }
                case 13:
                    arg1 = api.com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$HashMapInstantiator.INSTANCE;
                    return arg1;
                case 14:
                    arg1 = api.java.util.Collections.EMPTY_MAP;
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    if (o0 != arg2) { block = 16; continue; }
                case 15:
                    arg2 = api.com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$ConstantValueInstantiator.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.impl.JDKValueInstantiators$ConstantValueInstantiator) arg2).$init(arg1);
                    return arg2;
                case 16:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }
}
