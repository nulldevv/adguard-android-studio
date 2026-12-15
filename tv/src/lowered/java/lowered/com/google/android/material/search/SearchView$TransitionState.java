package lowered.com.google.android.material.search;

/** SearchView.java (com.google.android.material.search.SearchView$TransitionState) */
public final class SearchView$TransitionState {
    /** [Lcom/google/android/material/search/SearchView$TransitionState; */
    public static Object[] $VALUES;
    /** Lcom/google/android/material/search/SearchView$TransitionState; */
    public static Object HIDDEN;
    /** Lcom/google/android/material/search/SearchView$TransitionState; */
    public static Object HIDING;
    /** Lcom/google/android/material/search/SearchView$TransitionState; */
    public static Object SHOWING;
    /** Lcom/google/android/material/search/SearchView$TransitionState; */
    public static Object SHOWN;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.com.google.android.material.search.SearchView$TransitionState.$allocate();
        o1 = "HIDING";
        i2 = 0;
        o2 = null;
        ((api.com.google.android.material.search.SearchView$TransitionState) o0).$init(o1, i2);
        api.com.google.android.material.search.SearchView$TransitionState.HIDING = o0;
        o1 = api.com.google.android.material.search.SearchView$TransitionState.$allocate();
        o2 = "HIDDEN";
        i3 = 1;
        ((api.com.google.android.material.search.SearchView$TransitionState) o1).$init(o2, i3);
        api.com.google.android.material.search.SearchView$TransitionState.HIDDEN = o1;
        o2 = api.com.google.android.material.search.SearchView$TransitionState.$allocate();
        o3 = "SHOWING";
        i4 = 2;
        ((api.com.google.android.material.search.SearchView$TransitionState) o2).$init(o3, i4);
        api.com.google.android.material.search.SearchView$TransitionState.SHOWING = o2;
        o3 = api.com.google.android.material.search.SearchView$TransitionState.$allocate();
        o4 = "SHOWN";
        i5 = 3;
        ((api.com.google.android.material.search.SearchView$TransitionState) o3).$init(o4, i5);
        api.com.google.android.material.search.SearchView$TransitionState.SHOWN = o3;
        o0 = new api.com.google.android.material.search.SearchView$TransitionState[] {(api.com.google.android.material.search.SearchView$TransitionState) o0, (api.com.google.android.material.search.SearchView$TransitionState) o1, (api.com.google.android.material.search.SearchView$TransitionState) o2, (api.com.google.android.material.search.SearchView$TransitionState) o3};
        api.com.google.android.material.search.SearchView$TransitionState.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lcom/google/android/material/search/SearchView$TransitionState; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.search.SearchView$TransitionState.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.search.SearchView$TransitionState.class);
        return arg1;
    }

    /** values()[Lcom/google/android/material/search/SearchView$TransitionState; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.search.SearchView$TransitionState.$VALUES;
        o0 = ((api.arrays.api_com_google_android_material_search_SearchView$TransitionState$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.google.android.material.search.SearchView$TransitionState[].class);
        return o0;
    }
}
