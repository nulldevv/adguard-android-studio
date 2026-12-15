package lowered.K4;

/** MergePathsContent.java (K4.l) */
public final class MergePathsContent {
    /** Landroid/graphics/Path; */
    public Object a;
    /** Landroid/graphics/Path; */
    public Object b;
    /** Landroid/graphics/Path; */
    public Object c;
    public String d;
    /** Ljava/util/List; */
    public Object e;
    /** LP4/i; */
    public Object f;

    /** <init>(LP4/i;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        ((api.K4.MergePathsContent) self).a = o0;
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        ((api.K4.MergePathsContent) self).b = o0;
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        ((api.K4.MergePathsContent) self).c = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.K4.MergePathsContent) self).e = o0;
        o0 = ((api.P4.MergePaths) arg1).c();
        ((api.K4.MergePathsContent) self).d = o0;
        ((api.K4.MergePathsContent) self).f = arg1;
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.K4.MergePathsContent) self).e;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.K4.MergePathsContent) self).c;
                    o2 = ((api.K4.MergePathsContent) self).e;
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.K4.PathContent.class);
                    o2 = ((api.K4.PathContent) o2).getPath();
                    ((api.android.graphics.Path) o1).addPath(o2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** b(Ljava/util/List;Ljava/util/List;)V */
    public static void b(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.K4.MergePathsContent) self).e;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.K4.MergePathsContent) self).e;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.K4.PathContent.class);
                    ((api.K4.Content) o1).b(arg1, arg2);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** c(Landroid/graphics/Path$Op;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.MergePathsContent) self).b;
                    ((api.android.graphics.Path) o0).reset();
                    o0 = ((api.K4.MergePathsContent) self).a;
                    ((api.android.graphics.Path) o0).reset();
                    o0 = ((api.K4.MergePathsContent) self).e;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 1;
                    i0 = i0 - i1;
                case 1:
                    if (i0 < i1) { block = 8; continue; }
                case 2:
                    o2 = ((api.K4.MergePathsContent) self).e;
                    o2 = ((api.java.util.List) o2).get(i0);
                    o2 = bridge.Runtime.cast(o2, api.K4.PathContent.class);
                    i3 = (o2 instanceof api.K4.ContentGroup ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 3:
                    o2 = bridge.Runtime.cast(o2, api.K4.ContentGroup.class);
                    o3 = ((api.K4.ContentGroup) o2).j();
                    i4 = ((api.java.util.List) o3).size();
                    i4 = i4 - i1;
                case 4:
                    if (i4 < 0) { block = 7; continue; }
                case 5:
                    o5 = ((api.java.util.List) o3).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.K4.PathContent.class);
                    o5 = ((api.K4.PathContent) o5).getPath();
                    o6 = ((api.K4.ContentGroup) o2).k();
                    ((api.android.graphics.Path) o5).transform(o6);
                    o6 = ((api.K4.MergePathsContent) self).b;
                    ((api.android.graphics.Path) o6).addPath(o5);
                    i4 = i4 + -1;
                    block = 4; continue;
                case 6:
                    o3 = ((api.K4.MergePathsContent) self).b;
                    o2 = ((api.K4.PathContent) o2).getPath();
                    ((api.android.graphics.Path) o3).addPath(o2);
                case 7:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 8:
                    o0 = ((api.K4.MergePathsContent) self).e;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.K4.PathContent.class);
                    i2 = (o0 instanceof api.K4.ContentGroup ? 1 : 0);
                    if (i2 == 0) { block = 12; continue; }
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.K4.ContentGroup.class);
                    o2 = ((api.K4.ContentGroup) o0).j();
                case 10:
                    i3 = ((api.java.util.List) o2).size();
                    if (i1 >= i3) { block = 13; continue; }
                case 11:
                    o3 = ((api.java.util.List) o2).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.K4.PathContent.class);
                    o3 = ((api.K4.PathContent) o3).getPath();
                    o4 = ((api.K4.ContentGroup) o0).k();
                    ((api.android.graphics.Path) o3).transform(o4);
                    o4 = ((api.K4.MergePathsContent) self).a;
                    ((api.android.graphics.Path) o4).addPath(o3);
                    i1 = i1 + 1;
                    block = 10; continue;
                case 12:
                    o1 = ((api.K4.MergePathsContent) self).a;
                    o0 = ((api.K4.PathContent) o0).getPath();
                    ((api.android.graphics.Path) o1).set(o0);
                case 13:
                    o0 = ((api.K4.MergePathsContent) self).c;
                    o1 = ((api.K4.MergePathsContent) self).a;
                    o2 = ((api.K4.MergePathsContent) self).b;
                    ((api.android.graphics.Path) o0).op(o1, o2, arg1);
                    return;
            }
        }
    }

    /** f(Ljava/util/ListIterator;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.ListIterator) arg1).hasPrevious();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.util.ListIterator) arg1).previous();
                    if (o0 == self) { block = 3; continue; }
                case 2:
                    block = 0; continue;
                case 3:
                    i0 = ((api.java.util.ListIterator) arg1).hasPrevious();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.java.util.ListIterator) arg1).previous();
                    o0 = bridge.Runtime.cast(o0, api.K4.Content.class);
                    i1 = (o0 instanceof api.K4.PathContent ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 5:
                    o1 = ((api.K4.MergePathsContent) self).e;
                    o0 = bridge.Runtime.cast(o0, api.K4.PathContent.class);
                    ((api.java.util.List) o1).add(o0);
                    ((api.java.util.ListIterator) arg1).remove();
                    block = 3; continue;
                case 6:
                    return;
            }
        }
    }

    /** getPath()Landroid/graphics/Path; */
    public static Object getPath(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K4.MergePathsContent) self).c;
                    ((api.android.graphics.Path) o0).reset();
                    o0 = ((api.K4.MergePathsContent) self).f;
                    i0 = ((api.P4.MergePaths) o0).d();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.K4.MergePathsContent) self).c;
                    return o0;
                case 2:
                    o0 = api.K4.MergePathsContent$a.a;
                    o1 = ((api.K4.MergePathsContent) self).f;
                    o1 = ((api.P4.MergePaths) o1).b();
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 12; continue; }
                case 3:
                    i1 = 2;
                    if (i0 == i1) { block = 11; continue; }
                case 4:
                    i1 = 3;
                    if (i0 == i1) { block = 10; continue; }
                case 5:
                    i1 = 4;
                    if (i0 == i1) { block = 9; continue; }
                case 6:
                    i1 = 5;
                    if (i0 == i1) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    o0 = api.android.graphics.Path$Op.XOR;
                    ((api.K4.MergePathsContent) self).c(o0);
                    block = 13; continue;
                case 9:
                    o0 = api.android.graphics.Path$Op.INTERSECT;
                    ((api.K4.MergePathsContent) self).c(o0);
                    block = 13; continue;
                case 10:
                    o0 = api.android.graphics.Path$Op.REVERSE_DIFFERENCE;
                    ((api.K4.MergePathsContent) self).c(o0);
                    block = 13; continue;
                case 11:
                    o0 = api.android.graphics.Path$Op.UNION;
                    ((api.K4.MergePathsContent) self).c(o0);
                    block = 13; continue;
                case 12:
                    ((api.K4.MergePathsContent) self).a();
                case 13:
                    o0 = ((api.K4.MergePathsContent) self).c;
                    return o0;
            }
        }
    }
}
