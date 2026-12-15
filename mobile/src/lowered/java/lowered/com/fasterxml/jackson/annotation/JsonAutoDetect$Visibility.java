package lowered.com.fasterxml.jackson.annotation;

/** JsonAutoDetect.java (com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) */
public final class JsonAutoDetect$Visibility {
    /** [Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object[] $VALUES;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object ANY;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object DEFAULT;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object NONE;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object NON_PRIVATE;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object PROTECTED_AND_PUBLIC;
    /** Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object PUBLIC_ONLY;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.$allocate();
        o1 = "ANY";
        i2 = 0;
        o2 = null;
        ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o0).$init(o1, i2);
        api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.ANY = o0;
        o1 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.$allocate();
        o2 = "NON_PRIVATE";
        i3 = 1;
        ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o1).$init(o2, i3);
        api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.NON_PRIVATE = o1;
        o2 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.$allocate();
        o3 = "PROTECTED_AND_PUBLIC";
        i4 = 2;
        ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o2).$init(o3, i4);
        api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.PROTECTED_AND_PUBLIC = o2;
        o3 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.$allocate();
        o4 = "PUBLIC_ONLY";
        i5 = 3;
        ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o3).$init(o4, i5);
        api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.PUBLIC_ONLY = o3;
        o4 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.$allocate();
        o5 = "NONE";
        i6 = 4;
        ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o4).$init(o5, i6);
        api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.NONE = o4;
        o5 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.$allocate();
        o6 = "DEFAULT";
        i7 = 5;
        ((api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o5).$init(o6, i7);
        api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.DEFAULT = o5;
        o0 = new api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility[] {(api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o0, (api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o1, (api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o2, (api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o3, (api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o4, (api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility) o5};
        api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.class);
        return arg1;
    }

    /** values()[Lcom/fasterxml/jackson/annotation/JsonAutoDetect$Visibility; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility.$VALUES;
        o0 = ((api.arrays.api_com_fasterxml_jackson_annotation_JsonAutoDetect$Visibility$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility[].class);
        return o0;
    }

    /** isVisible(Ljava/lang/reflect/Member;)Z */
    public static int isVisible(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.annotation.JsonAutoDetect$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonAutoDetect$Visibility;
                    i1 = ((api.java.lang.Enum) self).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 9; continue; }
                case 1:
                    i2 = 3;
                    if (i0 == i2) { block = 8; continue; }
                case 2:
                    i2 = 4;
                    if (i0 == i2) { block = 5; continue; }
                case 3:
                    i1 = 5;
                    if (i0 == i1) { block = 7; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 5:
                    i0 = ((api.java.lang.reflect.Member) arg1).getModifiers();
                    i0 = api.java.lang.reflect.Modifier.isProtected(i0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    iA1 = ((api.java.lang.reflect.Member) arg1).getModifiers();
                    iA1 = api.java.lang.reflect.Modifier.isPublic(iA1);
                    return iA1;
                case 8:
                    iA1 = ((api.java.lang.reflect.Member) arg1).getModifiers();
                    iA1 = api.java.lang.reflect.Modifier.isPrivate(iA1);
                    iA1 = iA1 ^ i1;
                    return iA1;
                case 9:
                    return i1;
            }
        }
    }
}
