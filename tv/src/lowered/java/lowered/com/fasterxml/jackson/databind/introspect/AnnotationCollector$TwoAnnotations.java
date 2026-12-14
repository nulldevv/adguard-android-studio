package lowered.com.fasterxml.jackson.databind.introspect;

/** com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations */
public final class AnnotationCollector$TwoAnnotations {
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/Class; */
    public Object _type1;
    /** Ljava/lang/Class; */
    public Object _type2;
    /** Ljava/lang/annotation/Annotation; */
    public Object _value1;
    /** Ljava/lang/annotation/Annotation; */
    public Object _value2;

    /** <init>(Ljava/lang/Class;Ljava/lang/annotation/Annotation;Ljava/lang/Class;Ljava/lang/annotation/Annotation;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations) self)._type1 = arg1;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations) self)._value1 = arg2;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations) self)._type2 = arg3;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations) self)._value2 = arg4;
        return;
    }

    /** get(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations) self)._type1;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations) self)._value1;
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations) self)._type2;
                    if (o0 != arg1) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations) self)._value2;
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** has(Ljava/lang/Class;)Z */
    public static int has(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations) self)._type1;
                    if (o0 == arg1) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations) self)._type2;
                    if (o0 != arg1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** hasOneOf([Ljava/lang/Class;)Z */
    public static int hasOneOf(Object self, Object arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 7; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations) self)._type1;
                    if (o3 == o4) { block = 6; continue; }
                case 3:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations) self)._type2;
                    if (o3 != o4) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 6:
                    iA1 = 1;
                    return iA1;
                case 7:
                    return i1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = 2;
        return i0;
    }
}
