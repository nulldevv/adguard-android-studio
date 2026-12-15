package lowered.com.fasterxml.jackson.databind.introspect;

/** AnnotationCollector.java (com.fasterxml.jackson.databind.introspect.AnnotationCollector$NCollector) */
public final class AnnotationCollector$NCollector {
    /** Ljava/util/HashMap; */
    public Object _annotations;

    /** <init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/annotation/Annotation;Ljava/lang/Class;Ljava/lang/annotation/Annotation;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) self).$init(arg1);
        arg1 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) arg1).$init();
        ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$NCollector) self)._annotations = arg1;
        ((api.java.util.HashMap) arg1).put(arg2, arg3);
        ((api.java.util.HashMap) arg1).put(arg4, arg5);
        return;
    }

    /** addOrOverride(Ljava/lang/annotation/Annotation;)Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector; */
    public static Object addOrOverride(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$NCollector) self)._annotations;
        o1 = ((api.java.lang.annotation.Annotation) arg1).annotationType();
        ((api.java.util.HashMap) o0).put(o1, arg1);
        return self;
    }

    /** asAnnotationMap()Lcom/fasterxml/jackson/databind/introspect/AnnotationMap; */
    public static Object asAnnotationMap(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.introspect.AnnotationMap.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) o0).$init();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$NCollector) self)._annotations;
                    o1 = ((api.java.util.HashMap) o1).values();
                    o1 = ((api.java.util.Collection) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.annotation.Annotation.class);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) o0).add(o2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** asAnnotations()Lcom/fasterxml/jackson/databind/util/Annotations; */
    public static Object asAnnotations(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$NCollector) self)._annotations;
                    i0 = ((api.java.util.HashMap) o0).size();
                    i1 = 2;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$NCollector) self)._annotations;
                    o0 = ((api.java.util.HashMap) o0).entrySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o0 = ((api.java.util.Iterator) o0).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o2 = api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations.$allocate();
                    o3 = ((api.java.util.Map$Entry) o1).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Class.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.annotation.Annotation.class);
                    o4 = ((api.java.util.Map$Entry) o0).getKey();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Class.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.annotation.Annotation.class);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$TwoAnnotations) o2).$init(o3, o1, o4, o0);
                    return o2;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.introspect.AnnotationMap.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$NCollector) self)._annotations;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) o0).$init(o1);
                    return o0;
            }
        }
    }

    /** isPresent(Ljava/lang/annotation/Annotation;)Z */
    public static int isPresent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector$NCollector) self)._annotations;
        arg1 = ((api.java.lang.annotation.Annotation) arg1).annotationType();
        iA1 = ((api.java.util.HashMap) o0).containsKey(arg1);
        return iA1;
    }
}
