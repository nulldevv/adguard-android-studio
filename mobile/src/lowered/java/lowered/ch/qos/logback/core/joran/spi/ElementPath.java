package lowered.ch.qos.logback.core.joran.spi;

/** ch.qos.logback.core.joran.spi.ElementPath */
public final class ElementPath {
    /** Ljava/util/ArrayList; */
    public Object partList;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList = o0;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = "/";
                    arg1 = ((api.java.lang.String) arg1).split(o0);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (i1 >= i0) { block = 9; continue; }
                case 6:
                    o2 = ((Object[]) arg1)[i1];
                    i3 = ((api.java.lang.String) o2).length();
                    if (i3 <= 0) { block = 8; continue; }
                case 7:
                    o3 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
                    ((api.java.util.ArrayList) o3).add(o2);
                case 8:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 9:
                    return;
            }
        }
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList = o0;
        ((api.java.util.ArrayList) o0).addAll(arg1);
        return;
    }

    /** equalityCheck(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int equalityCheck(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.lang.String) arg1).equalsIgnoreCase(arg2);
        return iA1;
    }

    /** duplicate()Lch/qos/logback/core/joran/spi/ElementPath; */
    public static Object duplicate(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.ch.qos.logback.core.joran.spi.ElementPath.$allocate();
        ((api.ch.qos.logback.core.joran.spi.ElementPath) o0).$init();
        o1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) o0).partList;
        o2 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
        ((api.java.util.ArrayList) o1).addAll(o2);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 11; continue; }
                case 1:
                    i1 = (arg1 instanceof api.ch.qos.logback.core.joran.spi.ElementPath ? 1 : 0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 11; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.core.joran.spi.ElementPath.class);
                    i1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).size();
                    i2 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).size();
                    if (i1 == i2) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).size();
                    i2 = i0;
                case 6:
                    if (i2 >= i1) { block = 10; continue; }
                case 7:
                    o3 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).get(i2);
                    o4 = ((api.ch.qos.logback.core.joran.spi.ElementPath) arg1).get(i2);
                    i3 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).equalityCheck(o3, o4);
                    if (i3 != 0) { block = 9; continue; }
                case 8:
                    return i0;
                case 9:
                    i2 = i2 + 1;
                    block = 6; continue;
                case 10:
                    iA1 = 1;
                    return iA1;
                case 11:
                    return i0;
            }
        }
    }

    /** get(I)Ljava/lang/String; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
        oA1 = ((api.java.util.ArrayList) o0).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.java.lang.String.class);
        return oA1;
    }

    /** getCopyOfPartList()Ljava/util/List; */
    public static Object getCopyOfPartList(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.util.ArrayList.$allocate();
        o1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
        ((api.java.util.ArrayList) o0).$init(o1);
        return o0;
    }

    /** peekLast()Ljava/lang/String; */
    public static Object peekLast(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    o1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
                    i0 = i0 + -1;
                    o0 = ((api.java.util.ArrayList) o1).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** pop()V */
    public static void pop(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
                    i0 = ((api.java.util.ArrayList) o0).isEmpty();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
                    i1 = ((api.java.util.ArrayList) o0).size();
                    i1 = i1 + -1;
                    ((api.java.util.ArrayList) o0).remove(i1);
                case 2:
                    return;
            }
        }
    }

    /** push(Ljava/lang/String;)V */
    public static void push(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
        ((api.java.util.ArrayList) o0).add(arg1);
        return;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
        i0 = ((api.java.util.ArrayList) o0).size();
        return i0;
    }

    /** toStableString()Ljava/lang/String; */
    public static Object toStableString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).partList;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = "[";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o2 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 1; continue;
                case 3:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.ch.qos.logback.core.joran.spi.ElementPath) self).toStableString();
        return o0;
    }
}
