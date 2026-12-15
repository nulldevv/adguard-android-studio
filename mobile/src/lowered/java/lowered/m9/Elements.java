package lowered.m9;

/** Elements.java (m9.c) */
public final class Elements {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.util.ArrayList) self).$init();
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        ((api.java.util.ArrayList) self).$init(arg1);
        return;
    }

    /** <init>(Ljava/util/List;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.java.util.ArrayList) self).$init(arg1);
        return;
    }

    /** a()Lm9/c; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m9.Elements.$allocate();
                    i1 = ((api.java.util.AbstractCollection) self).size();
                    ((api.m9.Elements) o0).$init(i1);
                    o1 = ((api.java.util.AbstractCollection) self).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.l9.Element.class);
                    o2 = ((api.l9.Element) o2).d0();
                    ((api.java.util.AbstractCollection) o0).add(o2);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** b()Ll9/h; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.AbstractCollection) self).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.java.util.AbstractList) self).get(i0);
                    o0 = bridge.Runtime.cast(o0, api.l9.Element.class);
                case 3:
                    return o0;
            }
        }
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k9.StringUtil.b();
                    o1 = ((api.java.util.AbstractCollection) self).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.l9.Element.class);
                    i3 = ((api.java.lang.StringBuilder) o0).length();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = "\n";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                case 4:
                    o2 = ((api.l9.Node) o2).w();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 1; continue;
                case 5:
                    o0 = api.k9.StringUtil.n(o0);
                    return o0;
            }
        }
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m9.Elements) self).a();
        return o0;
    }

    /** d()Lm9/c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.AbstractCollection) self).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.l9.Element.class);
                    ((api.l9.Node) o1).F();
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.m9.Elements) self).c();
        return o0;
    }
}
