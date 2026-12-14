package lowered.com.fasterxml.jackson.databind.type;

/** com.fasterxml.jackson.databind.type.ClassStack */
public final class ClassStack {
    /** Ljava/lang/Class; */
    public Object _current;
    /** Lcom/fasterxml/jackson/databind/type/ClassStack; */
    public Object _parent;
    /** Ljava/util/ArrayList; */
    public Object _selfRefs;

    /** <init>(Lcom/fasterxml/jackson/databind/type/ClassStack;Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.com.fasterxml.jackson.databind.type.ClassStack) self)._parent = arg1;
        ((api.com.fasterxml.jackson.databind.type.ClassStack) self)._current = arg2;
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.type.ClassStack) self).$init(o0, arg1);
        return;
    }

    /** addSelfReference(Lcom/fasterxml/jackson/databind/type/ResolvedRecursiveType;)V */
    public static void addSelfReference(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ClassStack) self)._selfRefs;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.com.fasterxml.jackson.databind.type.ClassStack) self)._selfRefs = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ClassStack) self)._selfRefs;
                    ((api.java.util.ArrayList) o0).add(arg1);
                    return;
            }
        }
    }

    /** child(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/type/ClassStack; */
    public static Object child(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.ClassStack.$allocate();
        ((api.com.fasterxml.jackson.databind.type.ClassStack) o0).$init(self, arg1);
        return o0;
    }

    /** find(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/type/ClassStack; */
    public static Object find(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ClassStack) self)._current;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ClassStack) self)._parent;
                case 3:
                    if (o0 == null) { block = 7; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.type.ClassStack) o0)._current;
                    if (o1 != arg1) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ClassStack) o0)._parent;
                    block = 3; continue;
                case 7:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** resolveSelfReferences(Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void resolveSelfReferences(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ClassStack) self)._selfRefs;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType.class);
                    ((api.com.fasterxml.jackson.databind.type.ResolvedRecursiveType) o1).setReference(arg1);
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "[ClassStack (self-refs: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.type.ClassStack) self)._selfRefs;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = "0";
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.util.ArrayList) o1).size();
                    o1 = api.java.lang.String.valueOf$2(i1);
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = self;
                case 4:
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    i2 = 32;
                    ((api.java.lang.StringBuilder) o0).append$2(i2);
                    o2 = ((api.com.fasterxml.jackson.databind.type.ClassStack) o1)._current;
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.com.fasterxml.jackson.databind.type.ClassStack) o1)._parent;
                    block = 4; continue;
                case 6:
                    i1 = 93;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
