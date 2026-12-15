package lowered.b9;

/** StaggeredDelimiterProcessor.java (b9.s) */
public final class StaggeredDelimiterProcessor {
    public char a;
    public int b;
    /** Ljava/util/LinkedList; */
    public Object c;

    /** <init>(C)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.b9.StaggeredDelimiterProcessor) self).b = i0;
        o0 = api.java.util.LinkedList.$allocate();
        ((api.java.util.LinkedList) o0).$init();
        ((api.b9.StaggeredDelimiterProcessor) self).c = o0;
        ((api.b9.StaggeredDelimiterProcessor) self).a = arg1;
        return;
    }

    /** a(Le9/w;Le9/w;I)V */
    public static void a(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.b9.StaggeredDelimiterProcessor) self).g(arg3);
        ((api.h9.DelimiterProcessor) o0).a(arg1, arg2, arg3);
        return;
    }

    /** b()C */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.b9.StaggeredDelimiterProcessor) self).a;
        return i0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.b9.StaggeredDelimiterProcessor) self).b;
        return i0;
    }

    /** d(Lh9/b;Lh9/b;)I */
    public static int d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = ((api.h9.DelimiterRun) arg1).length();
        o0 = ((api.b9.StaggeredDelimiterProcessor) self).g(i0);
        iA1 = ((api.h9.DelimiterProcessor) o0).d(arg1, arg2);
        return iA1;
    }

    /** e()C */
    public static int e(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.b9.StaggeredDelimiterProcessor) self).a;
        return i0;
    }

    /** f(Lh9/a;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.h9.DelimiterProcessor) arg1).c();
                    o1 = ((api.b9.StaggeredDelimiterProcessor) self).c;
                    o1 = ((api.java.util.AbstractList) o1).listIterator();
                case 1:
                    i2 = ((api.java.util.ListIterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 2:
                    o2 = ((api.java.util.ListIterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.h9.DelimiterProcessor.class);
                    i2 = ((api.h9.DelimiterProcessor) o2).c();
                    if (i0 <= i2) { block = 4; continue; }
                case 3:
                    ((api.java.util.ListIterator) o1).previous();
                    ((api.java.util.ListIterator) o1).add(arg1);
                    block = 8; continue;
                case 4:
                    if (i0 == i2) { block = 6; continue; }
                case 5:
                    block = 1; continue;
                case 6:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot add two delimiter processors for char \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.b9.StaggeredDelimiterProcessor) self).a;
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    o2 = "\' and minimum length ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    o1 = ((api.b9.StaggeredDelimiterProcessor) self).c;
                    ((api.java.util.LinkedList) o1).add(arg1);
                    ((api.b9.StaggeredDelimiterProcessor) self).b = i0;
                case 8:
                    return;
            }
        }
    }

    /** g(I)Lh9/a; */
    public static Object g(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.b9.StaggeredDelimiterProcessor) self).c;
                    o0 = ((api.java.util.AbstractCollection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.h9.DelimiterProcessor.class);
                    i2 = ((api.h9.DelimiterProcessor) o1).c();
                    if (i2 > arg1) { block = 1; continue; }
                case 3:
                    return o1;
                case 4:
                    oA1 = ((api.b9.StaggeredDelimiterProcessor) self).c;
                    oA1 = ((api.java.util.LinkedList) oA1).getFirst();
                    oA1 = bridge.Runtime.cast(oA1, api.h9.DelimiterProcessor.class);
                    return oA1;
            }
        }
    }
}
