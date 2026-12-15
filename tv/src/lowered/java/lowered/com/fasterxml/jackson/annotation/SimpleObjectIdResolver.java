package lowered.com.fasterxml.jackson.annotation;

/** SimpleObjectIdResolver.java (com.fasterxml.jackson.annotation.SimpleObjectIdResolver) */
public final class SimpleObjectIdResolver {
    /** Ljava/util/Map; */
    public Object _items;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** bindItem(Lcom/fasterxml/jackson/annotation/ObjectIdGenerator$IdKey;Ljava/lang/Object;)V */
    public static void bindItem(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.SimpleObjectIdResolver) self)._items;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.com.fasterxml.jackson.annotation.SimpleObjectIdResolver) self)._items = o0;
                    block = 6; continue;
                case 2:
                    o0 = ((api.java.util.Map) o0).get(arg1);
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    if (o0 != arg2) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Already had POJO for id (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.annotation.ObjectIdGenerator$IdKey) arg1).key;
                    o1 = ((api.java.lang.Object) o1).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ") [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg1);
                    arg1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.annotation.SimpleObjectIdResolver) self)._items;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    return;
            }
        }
    }

    /** canUseFor(Lcom/fasterxml/jackson/annotation/ObjectIdResolver;)Z */
    public static int canUseFor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.java.lang.Object) self).$getClass();
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** newForDeserialization(Ljava/lang/Object;)Lcom/fasterxml/jackson/annotation/ObjectIdResolver; */
    public static Object newForDeserialization(Object self, Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.annotation.SimpleObjectIdResolver.$allocate();
        ((api.com.fasterxml.jackson.annotation.SimpleObjectIdResolver) arg1).$init();
        return arg1;
    }

    /** resolveId(Lcom/fasterxml/jackson/annotation/ObjectIdGenerator$IdKey;)Ljava/lang/Object; */
    public static Object resolveId(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.annotation.SimpleObjectIdResolver) self)._items;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                case 3:
                    return arg1;
            }
        }
    }
}
