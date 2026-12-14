package lowered.com.fasterxml.jackson.datatype.jdk8;

/** com.fasterxml.jackson.datatype.jdk8.Jdk8BeanSerializerModifier */
public final class Jdk8BeanSerializerModifier {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier) self).$init();
        return;
    }

    /** changeProperties(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Ljava/util/List;)Ljava/util/List; */
    public static Object changeProperties(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 0;
                    arg1 = null;
                case 1:
                    iA2 = ((api.java.util.List) arg3).size();
                    if (iA1 >= iA2) { block = 12; continue; }
                case 2:
                    arg2 = ((api.java.util.List) arg3).get(iA1);
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.class);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg2).getType();
                    o1 = api.java.util.Optional.class;
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).isTypeOrSubTypeOf(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.util.Optional.empty();
                    block = 10; continue;
                case 4:
                    o1 = api.java.util.OptionalLong.class;
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).hasRawClass(o1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.java.util.OptionalLong.empty();
                    block = 10; continue;
                case 6:
                    o1 = api.java.util.OptionalInt.class;
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).hasRawClass(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.java.util.OptionalInt.empty();
                    block = 10; continue;
                case 8:
                    o1 = api.java.util.OptionalDouble.class;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).hasRawClass(o1);
                    if (i0 == 0) { block = 11; continue; }
                case 9:
                    o0 = api.java.util.OptionalDouble.empty();
                case 10:
                    o1 = api.com.fasterxml.jackson.datatype.jdk8.Jdk8OptionalBeanPropertyWriter.$allocate();
                    ((api.com.fasterxml.jackson.datatype.jdk8.Jdk8OptionalBeanPropertyWriter) o1).$init(arg2, o0);
                    ((api.java.util.List) arg3).set(iA1, o1);
                case 11:
                    iA1 = iA1 + 1;
                    block = 1; continue;
                case 12:
                    return arg3;
            }
        }
    }
}
