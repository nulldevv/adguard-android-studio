package lowered.com.google.android.material.animation;

/** ChildrenAlphaProperty.java (com.google.android.material.animation.ChildrenAlphaProperty) */
public final class ChildrenAlphaProperty {
    /** Landroid/util/Property; */
    public static Object CHILDREN_ALPHA;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.google.android.material.animation.ChildrenAlphaProperty.$allocate();
        o1 = "childrenAlpha";
        ((api.com.google.android.material.animation.ChildrenAlphaProperty) o0).$init(o1);
        api.com.google.android.material.animation.ChildrenAlphaProperty.CHILDREN_ALPHA = o0;
        return;
    }

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Float.class;
        ((api.android.util.Property) self).$init(o0, arg1);
        return;
    }

    /** get(Landroid/view/ViewGroup;)Ljava/lang/Float; */
    public static Object get(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.R$id.mtrl_internal_children_alpha_tag;
                    arg1 = ((api.android.view.View) arg1).getTag(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    iA1 = 0x3f800000;
                    arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                    return arg1;
            }
        }
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
        arg1 = ((api.com.google.android.material.animation.ChildrenAlphaProperty) self).get(arg1);
        return arg1;
    }

    /** set(Landroid/view/ViewGroup;Ljava/lang/Float;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
                    i1 = api.com.google.android.material.R$id.mtrl_internal_children_alpha_tag;
                    ((api.android.view.View) arg1).setTag(i1, arg2);
                    iA2 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= iA2) { block = 3; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) arg1).getChildAt(i1);
                    ((api.android.view.View) o2).setAlpha(Float.intBitsToFloat(i0));
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Float.class);
        ((api.com.google.android.material.animation.ChildrenAlphaProperty) self).set(arg1, arg2);
        return;
    }
}
