package lowered.com.fasterxml.jackson.databind;

/** com.fasterxml.jackson.databind.PropertyNamingStrategy$PropertyNamingStrategyBase */
public abstract class PropertyNamingStrategy$PropertyNamingStrategyBase {

    /** translate(Ljava/lang/String;)Ljava/lang/String; */
    public abstract String translate(String arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.PropertyNamingStrategy) self).$init();
        return;
    }

    /** translateLowerCaseWithSeparator(Ljava/lang/String;C)Ljava/lang/String; */
    public static Object translateLowerCaseWithSeparator(Object arg1, int arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = i0 >> 1;
                    i2 = i2 + i0;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                case 5:
                    if (i3 >= i0) { block = 15; continue; }
                case 6:
                    i5 = ((api.java.lang.String) arg1).charAt(i3);
                    i6 = api.java.lang.Character.toLowerCase(i5);
                    if (i6 != i5) { block = 10; continue; }
                case 7:
                    i5 = 1;
                    if (i4 <= i5) { block = 9; continue; }
                case 8:
                    i4 = ((api.java.lang.StringBuilder) o1).length();
                    i4 = i4 - i5;
                    ((api.java.lang.StringBuilder) o1).insert(i4, arg2);
                case 9:
                    i4 = i2;
                    block = 14; continue;
                case 10:
                    if (i4 != 0) { block = 13; continue; }
                case 11:
                    if (i3 <= 0) { block = 13; continue; }
                case 12:
                    ((api.java.lang.StringBuilder) o1).append$3(arg2);
                case 13:
                    i4 = i4 + 1;
                case 14:
                    ((api.java.lang.StringBuilder) o1).append$3(i6);
                    i3 = i3 + 1;
                    block = 5; continue;
                case 15:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
            }
        }
    }

    /** nameForConstructorParameter(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedParameter;Ljava/lang/String;)Ljava/lang/String; */
    public static Object nameForConstructorParameter(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.PropertyNamingStrategy$PropertyNamingStrategyBase) self).translate(arg3);
        return arg1;
    }

    /** nameForField(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedField;Ljava/lang/String;)Ljava/lang/String; */
    public static Object nameForField(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.PropertyNamingStrategy$PropertyNamingStrategyBase) self).translate(arg3);
        return arg1;
    }

    /** nameForGetterMethod(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Ljava/lang/String;)Ljava/lang/String; */
    public static Object nameForGetterMethod(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.PropertyNamingStrategy$PropertyNamingStrategyBase) self).translate(arg3);
        return arg1;
    }

    /** nameForSetterMethod(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod;Ljava/lang/String;)Ljava/lang/String; */
    public static Object nameForSetterMethod(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.PropertyNamingStrategy$PropertyNamingStrategyBase) self).translate(arg3);
        return arg1;
    }
}
