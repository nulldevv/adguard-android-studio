package lowered.androidx.navigation.fragment;

/** FragmentNavigator.kt (androidx.navigation.fragment.FragmentNavigator$Destination) */
public final class FragmentNavigator$Destination {
    public String _className;

    /** <init>(Landroidx/navigation/Navigator;)V */
    public static void initialize(Object self, Object fragmentNavigator) throws Throwable {
        Object o0 = null;
        o0 = "fragmentNavigator";
        api.kotlin.jvm.internal.Intrinsics.f(fragmentNavigator, o0);
        ((api.androidx.navigation.NavDestination) self).$init(fragmentNavigator);
        return;
    }

    /** <init>(Landroidx/navigation/NavigatorProvider;)V */
    public static void initialize$2(Object self, Object navigatorProvider) throws Throwable {
        Object o0 = null;
        o0 = "navigatorProvider";
        api.kotlin.jvm.internal.Intrinsics.f(navigatorProvider, o0);
        o0 = api.androidx.navigation.fragment.FragmentNavigator.class;
        navigatorProvider = ((api.androidx.navigation.NavigatorProvider) navigatorProvider).getNavigator(o0);
        ((api.androidx.navigation.fragment.FragmentNavigator$Destination) self).$init(navigatorProvider);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (other == null) { block = 10; continue; }
                case 3:
                    i2 = (other instanceof api.androidx.navigation.fragment.FragmentNavigator$Destination ? 1 : 0);
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    i2 = ((api.androidx.navigation.NavDestination) self).$parent$$equals(other);
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = ((api.androidx.navigation.fragment.FragmentNavigator$Destination) self)._className;
                    other = bridge.Runtime.cast(other, api.androidx.navigation.fragment.FragmentNavigator$Destination.class);
                    other = ((api.androidx.navigation.fragment.FragmentNavigator$Destination) other)._className;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o2, other);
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
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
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
    public static void onInflate(Object self, Object arg1, Object attrs) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "attrs";
                    api.kotlin.jvm.internal.Intrinsics.f(attrs, o0);
                    ((api.androidx.navigation.NavDestination) self).onInflate2(arg1, attrs);
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    o0 = api.androidx.navigation.fragment.R$styleable.FragmentNavigator;
                    arg1 = ((api.android.content.res.Resources) arg1).obtainAttributes(attrs, o0);
                    attrs = "context.resources.obtain\u2026leable.FragmentNavigator)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, attrs);
                    iA2 = api.androidx.navigation.fragment.R$styleable.FragmentNavigator_android_name;
                    attrs = ((api.android.content.res.TypedArray) arg1).getString(iA2);
                    if (attrs == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.navigation.fragment.FragmentNavigator$Destination) self).setClassName(attrs);
                case 2:
                    attrs = api.m6.Unit.a;
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** setClassName(Ljava/lang/String;)Landroidx/navigation/fragment/FragmentNavigator$Destination; */
    public static Object setClassName(Object self, Object className) throws Throwable {
        Object o0 = null;
        o0 = "className";
        api.kotlin.jvm.internal.Intrinsics.f(className, o0);
        ((api.androidx.navigation.fragment.FragmentNavigator$Destination) self)._className = className;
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
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    return o0;
            }
        }
    }
}
