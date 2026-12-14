package lowered.com.fasterxml.jackson.databind.util;

/** com.fasterxml.jackson.databind.util.LinkedNode */
public final class LinkedNode {
    /** Lcom/fasterxml/jackson/databind/util/LinkedNode; */
    public Object next;
    /** Ljava/lang/Object; */
    public Object value;

    /** <init>(Ljava/lang/Object;Lcom/fasterxml/jackson/databind/util/LinkedNode;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.util.LinkedNode) self).value = arg1;
        ((api.com.fasterxml.jackson.databind.util.LinkedNode) self).next = arg2;
        return;
    }

    /** contains(Lcom/fasterxml/jackson/databind/util/LinkedNode;Ljava/lang/Object;)Z */
    public static int contains(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg1).value();
                    if (o0 != arg2) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    return iA0;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) arg1).next();
                    block = 0; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** linkNext(Lcom/fasterxml/jackson/databind/util/LinkedNode;)V */
    public static void linkNext(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) self).next;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.util.LinkedNode) self).next = arg1;
                    return;
                case 2:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** next()Lcom/fasterxml/jackson/databind/util/LinkedNode; */
    public static Object next(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) self).next;
        return o0;
    }

    /** value()Ljava/lang/Object; */
    public static Object value(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.util.LinkedNode) self).value;
        return o0;
    }
}
