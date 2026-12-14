package lowered.ch.qos.logback.core.subst;

/** ch.qos.logback.core.subst.Node */
public final class Node {
    /** Ljava/lang/Object; */
    public Object defaultPart;
    /** Lch/qos/logback/core/subst/Node; */
    public Object next;
    /** Ljava/lang/Object; */
    public Object payload;
    /** Lch/qos/logback/core/subst/Node$Type; */
    public Object type;

    /** <init>(Lch/qos/logback/core/subst/Node$Type;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.subst.Node) self).type = arg1;
        ((api.ch.qos.logback.core.subst.Node) self).payload = arg2;
        return;
    }

    /** <init>(Lch/qos/logback/core/subst/Node$Type;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.ch.qos.logback.core.subst.Node) self).type = arg1;
        ((api.ch.qos.logback.core.subst.Node) self).payload = arg2;
        ((api.ch.qos.logback.core.subst.Node) self).defaultPart = arg3;
        return;
    }

    /** append(Lch/qos/logback/core/subst/Node;)V */
    public static void append(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = self;
                case 3:
                    o1 = ((api.ch.qos.logback.core.subst.Node) o0).next;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    ((api.ch.qos.logback.core.subst.Node) o0).next = arg1;
                    return;
                case 5:
                    o0 = o1;
                    block = 3; continue;
            }
        }
    }

    /** dump()V */
    public static void dump(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.System.out;
                    o1 = ((api.ch.qos.logback.core.subst.Node) self).$toString();
                    ((api.java.io.PrintStream) o0).print(o1);
                    o1 = " -> ";
                    ((api.java.io.PrintStream) o0).print(o1);
                    o1 = ((api.ch.qos.logback.core.subst.Node) self).next;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.ch.qos.logback.core.subst.Node) o1).dump();
                    block = 3; continue;
                case 2:
                    o1 = " null";
                    ((api.java.io.PrintStream) o0).print(o1);
                case 3:
                    return;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 23; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) self).$getClass();
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    if (o2 == o3) { block = 5; continue; }
                case 4:
                    block = 23; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.subst.Node.class);
                    o2 = ((api.ch.qos.logback.core.subst.Node) self).type;
                    o3 = ((api.ch.qos.logback.core.subst.Node) arg1).type;
                    if (o2 == o3) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    o2 = ((api.ch.qos.logback.core.subst.Node) self).payload;
                    if (o2 == null) { block = 10; continue; }
                case 8:
                    o3 = ((api.ch.qos.logback.core.subst.Node) arg1).payload;
                    i2 = ((api.java.lang.Object) o2).$equals(o3);
                    if (i2 != 0) { block = 12; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o2 = ((api.ch.qos.logback.core.subst.Node) arg1).payload;
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    o2 = ((api.ch.qos.logback.core.subst.Node) self).defaultPart;
                    if (o2 == null) { block = 15; continue; }
                case 13:
                    o3 = ((api.ch.qos.logback.core.subst.Node) arg1).defaultPart;
                    i2 = ((api.java.lang.Object) o2).$equals(o3);
                    if (i2 != 0) { block = 17; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    o2 = ((api.ch.qos.logback.core.subst.Node) arg1).defaultPart;
                    if (o2 == null) { block = 17; continue; }
                case 16:
                    return i1;
                case 17:
                    o2 = ((api.ch.qos.logback.core.subst.Node) self).next;
                    arg1 = ((api.ch.qos.logback.core.subst.Node) arg1).next;
                    if (o2 == null) { block = 20; continue; }
                case 18:
                    iA1 = ((api.ch.qos.logback.core.subst.Node) o2).$equals(arg1);
                    if (iA1 != 0) { block = 22; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    if (arg1 == null) { block = 22; continue; }
                case 21:
                    return i1;
                case 22:
                    return i0;
                case 23:
                    return i1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.subst.Node) self).type;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.ch.qos.logback.core.subst.Node) self).payload;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.ch.qos.logback.core.subst.Node) self).defaultPart;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    block = 9; continue;
                case 8:
                    i2 = i1;
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.ch.qos.logback.core.subst.Node) self).next;
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    i1 = ((api.ch.qos.logback.core.subst.Node) o2).$hashCode();
                case 11:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** recursive(Lch/qos/logback/core/subst/Node;Ljava/lang/StringBuilder;)V */
    public static void recursive(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.subst.Node) arg1).$toString();
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = " --> ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg1 = ((api.ch.qos.logback.core.subst.Node) arg1).next;
                    block = 0; continue;
                case 2:
                    arg1 = "null ";
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    return;
            }
        }
    }

    /** setNext(Lch/qos/logback/core/subst/Node;)V */
    public static void setNext(Object self, Object arg1) throws Throwable {
        ((api.ch.qos.logback.core.subst.Node) self).next = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.ch.qos.logback.core.subst.Node$1.$SwitchMap$ch$qos$logback$core$subst$Node$Type;
                    o1 = ((api.ch.qos.logback.core.subst.Node) self).type;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    o2 = ", payload=\'";
                    o3 = "Node{type=";
                    if (i0 == i1) { block = 8; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o4 = ((api.ch.qos.logback.core.subst.Node) self).defaultPart;
                    if (o4 == null) { block = 5; continue; }
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.ch.qos.logback.core.subst.Node.class);
                    ((api.ch.qos.logback.core.subst.Node) self).recursive(o4, o1);
                case 5:
                    o4 = ((api.ch.qos.logback.core.subst.Node) self).payload;
                    o4 = bridge.Runtime.cast(o4, api.ch.qos.logback.core.subst.Node.class);
                    ((api.ch.qos.logback.core.subst.Node) self).recursive(o4, o0);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.ch.qos.logback.core.subst.Node) self).type;
                    ((api.java.lang.StringBuilder) o4).append$2(o3);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = "\'";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    o2 = ((api.ch.qos.logback.core.subst.Node) self).defaultPart;
                    if (o2 == null) { block = 7; continue; }
                case 6:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ", defaultPart=";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    i0 = 125;
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
                case 8:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    o1 = ((api.ch.qos.logback.core.subst.Node) self).type;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.ch.qos.logback.core.subst.Node) self).payload;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = "\'}";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }
}
