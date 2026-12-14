package lowered.com.fasterxml.jackson.databind.introspect;

/** com.fasterxml.jackson.databind.introspect.CollectorBase */
public final class CollectorBase {
    /** [Ljava/lang/annotation/Annotation; */
    public static Object[] NO_ANNOTATIONS;
    /** [Lcom/fasterxml/jackson/databind/introspect/AnnotationMap; */
    public static Object[] NO_ANNOTATION_MAPS;
    /** Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public Object _intr;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = new api.com.fasterxml.jackson.databind.introspect.AnnotationMap[i0];
        api.com.fasterxml.jackson.databind.introspect.CollectorBase.NO_ANNOTATION_MAPS = o1;
        o0 = new api.java.lang.annotation.Annotation[i0];
        api.com.fasterxml.jackson.databind.introspect.CollectorBase.NO_ANNOTATIONS = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self)._intr = arg1;
        return;
    }

    /** _emptyAnnotationMap()Lcom/fasterxml/jackson/databind/introspect/AnnotationMap; */
    public static Object _emptyAnnotationMap() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.AnnotationMap.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) o0).$init();
        return o0;
    }

    /** _emptyAnnotationMaps(I)[Lcom/fasterxml/jackson/databind/introspect/AnnotationMap; */
    public static Object _emptyAnnotationMaps(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA0 = api.com.fasterxml.jackson.databind.introspect.CollectorBase.NO_ANNOTATION_MAPS;
                    return oA0;
                case 2:
                    o0 = new api.com.fasterxml.jackson.databind.introspect.AnnotationMap[arg1];
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= arg1) { block = 5; continue; }
                case 4:
                    o2 = api.com.fasterxml.jackson.databind.introspect.CollectorBase._emptyAnnotationMap();
                    ((Object[]) o0)[i1] = o2;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** _ignorableAnnotation(Ljava/lang/annotation/Annotation;)Z */
    public static int _ignorableAnnotation(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.annotation.Target ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA0 = (arg1 instanceof api.java.lang.annotation.Retention ? 1 : 0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** collectAnnotations(Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector;[Ljava/lang/annotation/Annotation;)Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector; */
    public static Object collectAnnotations(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) arg1).addOrOverride(o2);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self)._intr;
                    i3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o3).isAnnotationBundle(o2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectFromBundle(arg1, o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return arg1;
            }
        }
    }

    /** collectAnnotations([Ljava/lang/annotation/Annotation;)Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector; */
    public static Object collectAnnotations$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.introspect.AnnotationCollector.emptyCollector();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) o0).addOrOverride(o3);
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self)._intr;
                    i4 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o4).isAnnotationBundle(o3);
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectFromBundle(o0, o3);
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** collectDefaultAnnotations(Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector;[Ljava/lang/annotation/Annotation;)Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector; */
    public static Object collectDefaultAnnotations(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 6; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) arg1).isPresent(o2);
                    if (i3 != 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) arg1).addOrOverride(o2);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self)._intr;
                    i3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o3).isAnnotationBundle(o2);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectDefaultFromBundle(arg1, o2);
                case 5:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 6:
                    return arg1;
            }
        }
    }

    /** collectDefaultFromBundle(Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector;Ljava/lang/annotation/Annotation;)Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector; */
    public static Object collectDefaultFromBundle(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.lang.annotation.Annotation) arg2).annotationType();
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.findClassAnnotations(arg2);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 8; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                    i3 = api.com.fasterxml.jackson.databind.introspect.CollectorBase._ignorableAnnotation(o2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) arg1).isPresent(o2);
                    if (i3 != 0) { block = 7; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) arg1).addOrOverride(o2);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self)._intr;
                    i3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o3).isAnnotationBundle(o2);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectFromBundle(arg1, o2);
                case 7:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 8:
                    return arg1;
            }
        }
    }

    /** collectFromBundle(Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector;Ljava/lang/annotation/Annotation;)Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector; */
    public static Object collectFromBundle(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.lang.annotation.Annotation) arg2).annotationType();
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.findClassAnnotations(arg2);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 9; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                    i3 = api.com.fasterxml.jackson.databind.introspect.CollectorBase._ignorableAnnotation(o2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    block = 8; continue;
                case 4:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self)._intr;
                    i3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o3).isAnnotationBundle(o2);
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) arg1).isPresent(o2);
                    if (i3 != 0) { block = 8; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) arg1).addOrOverride(o2);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectFromBundle(arg1, o2);
                    block = 8; continue;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) arg1).addOrOverride(o2);
                case 8:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 9:
                    return arg1;
            }
        }
    }
}
