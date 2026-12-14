package lowered.androidx.navigation.fragment;

/** androidx.navigation.fragment.FragmentNavigator$Destination */
public final class FragmentNavigator$Destination {
    public String _className;

    /** <init>(Landroidx/navigation/Navigator;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "fragmentNavigator";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.androidx.navigation.NavDestination) self).$init(arg1);
        return;
    }

    /** <init>(Landroidx/navigation/NavigatorProvider;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "navigatorProvider";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.androidx.navigation.fragment.FragmentNavigator.class;
        arg1 = ((api.androidx.navigation.NavigatorProvider) arg1).getNavigator(o0);
        ((api.androidx.navigation.fragment.FragmentNavigator$Destination) self).$init(arg1);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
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
                    if (arg1 == null) { block = 10; continue; }
                case 3:
                    i2 = (arg1 instanceof api.androidx.navigation.fragment.FragmentNavigator$Destination ? 1 : 0);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    i2 = ((api.androidx.navigation.NavDestination) self).$parent$$equals(arg1);
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.androidx.navigation.fragment.FragmentNavigator$Destination) self)._className;
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.navigation.fragment.FragmentNavigator$Destination.class);
                    arg1 = ((api.androidx.navigation.fragment.FragmentNavigator$Destination) arg1)._className;
                    iA1 = api.kotlin.jvm.internal.p.b(o2, arg1);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = i1;
                case 9:
                    return i0;
                case 10:
                    return i1;
            }
        }
    }

    /** getClassName()Ljava/lang/String; */
    public static Object getClassName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.navigation.fragment.FragmentNavigator$Destination) self)._className;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "null cannot be cast to non-null type kotlin.String";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = "Fragment class was not set";
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.navigation.NavDestination) self).$parent$$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.androidx.navigation.fragment.FragmentNavigator$Destination) self)._className;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** onInflate(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void onInflate(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "attrs";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    ((api.androidx.navigation.NavDestination) self).$parent$onInflate(arg1, arg2);
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    o0 = api.androidx.navigation.fragment.R$styleable.FragmentNavigator;
                    arg1 = ((api.android.content.res.Resources) arg1).obtainAttributes(arg2, o0);
                    arg2 = "context.resources.obtain\u2026leable.FragmentNavigator)";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    iA2 = api.androidx.navigation.fragment.R$styleable.FragmentNavigator_android_name;
                    arg2 = ((api.android.content.res.TypedArray) arg1).getString(iA2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.fragment.FragmentNavigator$Destination) self).setClassName(arg2);
                case 2:
                    arg2 = api.e7.E.a;
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** setClassName(Ljava/lang/String;)Landroidx/navigation/fragment/FragmentNavigator$Destination; */
    public static Object setClassName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "className";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        ((api.androidx.navigation.fragment.FragmentNavigator$Destination) self)._className = arg1;
        return self;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.androidx.navigation.NavDestination) self).$parent$$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = " class=";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.navigation.fragment.FragmentNavigator$Destination) self)._className;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = "null";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 3; continue;
                case 2:
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 3:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "sb.toString()";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    return o0;
            }
        }
    }
}
