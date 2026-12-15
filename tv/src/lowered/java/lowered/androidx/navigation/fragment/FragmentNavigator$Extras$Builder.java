package lowered.androidx.navigation.fragment;

/** FragmentNavigator.kt (androidx.navigation.fragment.FragmentNavigator$Extras$Builder) */
public final class FragmentNavigator$Extras$Builder {
    /** Ljava/util/LinkedHashMap; */
    public Object _sharedElements;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.LinkedHashMap.$allocate();
        ((api.java.util.LinkedHashMap) o0).$init();
        ((api.androidx.navigation.fragment.FragmentNavigator$Extras$Builder) self)._sharedElements = o0;
        return;
    }

    /** addSharedElement(Landroid/view/View;Ljava/lang/String;)Landroidx/navigation/fragment/FragmentNavigator$Extras$Builder; */
    public static Object addSharedElement(Object self, Object sharedElement, Object name) throws Throwable {
        Object o0 = null;
        o0 = "sharedElement";
        api.kotlin.jvm.internal.Intrinsics.f(sharedElement, o0);
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.f(name, o0);
        o0 = ((api.androidx.navigation.fragment.FragmentNavigator$Extras$Builder) self)._sharedElements;
        ((api.java.util.Map) o0).put(sharedElement, name);
        return self;
    }

    /** addSharedElements(Ljava/util/Map;)Landroidx/navigation/fragment/FragmentNavigator$Extras$Builder; */
    public static Object addSharedElements(Object self, Object sharedElements) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "sharedElements";
                    api.kotlin.jvm.internal.Intrinsics.f(sharedElements, o0);
                    sharedElements = ((api.java.util.Map) sharedElements).entrySet();
                    sharedElements = ((api.java.util.Set) sharedElements).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) sharedElements).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) sharedElements).next();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map$Entry.class);
                    o1 = ((api.java.util.Map$Entry) o0).getKey();
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    o0 = ((api.java.util.Map$Entry) o0).getValue();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.androidx.navigation.fragment.FragmentNavigator$Extras$Builder) self).addSharedElement(o1, o0);
                    block = 1; continue;
                case 3:
                    return self;
            }
        }
    }

    /** build()Landroidx/navigation/fragment/FragmentNavigator$Extras; */
    public static Object build(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.navigation.fragment.FragmentNavigator$Extras.$allocate();
        o1 = ((api.androidx.navigation.fragment.FragmentNavigator$Extras$Builder) self)._sharedElements;
        ((api.androidx.navigation.fragment.FragmentNavigator$Extras) o0).$init(o1);
        return o0;
    }
}
