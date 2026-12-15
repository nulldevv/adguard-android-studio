package lowered.com.fasterxml.jackson.databind.introspect;

/** AnnotationMap.java (com.fasterxml.jackson.databind.introspect.AnnotationMap) */
public final class AnnotationMap {
    /** Ljava/util/HashMap; */
    public Object _annotations;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Ljava/util/HashMap;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._annotations = arg1;
        return;
    }

    /** merge(Lcom/fasterxml/jackson/databind/introspect/AnnotationMap;Lcom/fasterxml/jackson/databind/introspect/AnnotationMap;)Lcom/fasterxml/jackson/databind/introspect/AnnotationMap; */
    public static Object merge(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 16; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) arg1)._annotations;
                    if (o0 == null) { block = 16; continue; }
                case 2:
                    i0 = ((api.java.util.HashMap) o0).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 16; continue;
                case 4:
                    if (arg2 == null) { block = 15; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) arg2)._annotations;
                    if (o0 == null) { block = 15; continue; }
                case 6:
                    i0 = ((api.java.util.HashMap) o0).isEmpty();
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    block = 15; continue;
                case 8:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) arg2)._annotations;
                    arg2 = ((api.java.util.HashMap) arg2).values();
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.annotation.Annotation.class);
                    o2 = ((api.java.lang.annotation.Annotation) o1).annotationType();
                    ((api.java.util.HashMap) o0).put(o2, o1);
                    block = 9; continue;
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) arg1)._annotations;
                    arg1 = ((api.java.util.HashMap) arg1).values();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 12:
                    iA1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.annotation.Annotation.class);
                    o1 = ((api.java.lang.annotation.Annotation) arg2).annotationType();
                    ((api.java.util.HashMap) o0).put(o1, arg2);
                    block = 12; continue;
                case 14:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.AnnotationMap.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) arg1).$init(o0);
                case 15:
                    return arg1;
                case 16:
                    return arg2;
            }
        }
    }

    /** of(Ljava/lang/Class;Ljava/lang/annotation/Annotation;)Lcom/fasterxml/jackson/databind/introspect/AnnotationMap; */
    public static Object of(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.java.util.HashMap.$allocate();
        i1 = 4;
        ((api.java.util.HashMap) o0).$init(i1);
        ((api.java.util.HashMap) o0).put(arg1, arg2);
        arg1 = api.com.fasterxml.jackson.databind.introspect.AnnotationMap.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) arg1).$init(o0);
        return arg1;
    }

    /** _add(Ljava/lang/annotation/Annotation;)Z */
    public static int _add(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._annotations;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._annotations = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._annotations;
                    o1 = ((api.java.lang.annotation.Annotation) arg1).annotationType();
                    o0 = ((api.java.util.HashMap) o0).put(o1, arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.annotation.Annotation.class);
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    iA1 = ((api.java.lang.annotation.Annotation) o0).$equals(arg1);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA1 = 1;
                case 7:
                    return iA1;
            }
        }
    }

    /** add(Ljava/lang/annotation/Annotation;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._add(arg1);
        return iA1;
    }

    /** addIfNotPresent(Ljava/lang/annotation/Annotation;)Z */
    public static int addIfNotPresent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._annotations;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = ((api.java.lang.annotation.Annotation) arg1).annotationType();
                    i0 = ((api.java.util.HashMap) o0).containsKey(o1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._add(arg1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** annotations()Ljava/lang/Iterable; */
    public static Object annotations(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._annotations;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.util.HashMap) o0).size();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._annotations;
                    o0 = ((api.java.util.HashMap) o0).values();
                    return o0;
                case 4:
                    o0 = api.java.util.Collections.emptyList();
                    return o0;
            }
        }
    }

    /** get(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._annotations;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.annotation.Annotation.class);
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
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._annotations;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    iA1 = ((api.java.util.HashMap) o0).containsKey(arg1);
                    return iA1;
            }
        }
    }

    /** hasOneOf([Ljava/lang/Class;)Z */
    public static int hasOneOf(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._annotations;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i1;
                case 2:
                    if (i2 >= i0) { block = 6; continue; }
                case 3:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._annotations;
                    o4 = ((Object[]) arg1)[i2];
                    i3 = ((api.java.util.HashMap) o3).containsKey(o4);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    return i1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._annotations;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.util.HashMap) o0).size();
                case 3:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationMap) self)._annotations;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "[null]";
                    return o0;
                case 2:
                    o0 = ((api.java.lang.Object) o0).$toString();
                    return o0;
            }
        }
    }
}
