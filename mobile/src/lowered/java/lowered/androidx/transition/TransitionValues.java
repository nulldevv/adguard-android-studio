package lowered.androidx.transition;

/** TransitionValues.java (androidx.transition.TransitionValues) */
public final class TransitionValues {
    /** Ljava/util/ArrayList; */
    public Object mTargetedTransitions;
    /** Ljava/util/Map; */
    public Object values;
    /** Landroid/view/View; */
    public Object view;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.transition.TransitionValues) self).values = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.transition.TransitionValues) self).mTargetedTransitions = o0;
        return;
    }

    /** <init>(Landroid/view/View;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.transition.TransitionValues) self).values = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.transition.TransitionValues) self).mTargetedTransitions = o0;
        ((api.androidx.transition.TransitionValues) self).view = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.transition.TransitionValues ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.transition.TransitionValues) self).view;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.transition.TransitionValues.class);
                    o1 = ((api.androidx.transition.TransitionValues) arg1).view;
                    if (o0 != o1) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.transition.TransitionValues) self).values;
                    arg1 = ((api.androidx.transition.TransitionValues) arg1).values;
                    iA1 = ((api.java.util.Map) o0).$equals(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.androidx.transition.TransitionValues) self).view;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.androidx.transition.TransitionValues) self).values;
        i1 = ((api.java.util.Map) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "TransitionValues@";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.transition.TransitionValues) self).$hashCode();
                    o1 = api.java.lang.Integer.toHexString(i1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ":\n";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = "    view = ";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.androidx.transition.TransitionValues) self).view;
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = "\n";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "    values:";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = ((api.androidx.transition.TransitionValues) self).values;
                    o2 = ((api.java.util.Map) o2).keySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = "    ";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o1 = ": ";
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ((api.androidx.transition.TransitionValues) self).values;
                    o1 = ((api.java.util.Map) o1).get(o3);
                    ((api.java.lang.StringBuilder) o4).append$2(o1);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }
}
