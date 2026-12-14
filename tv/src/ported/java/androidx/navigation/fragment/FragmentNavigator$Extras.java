package androidx.navigation.fragment;

/** FragmentNavigator.kt */
public final class FragmentNavigator$Extras implements androidx.navigation.Navigator$Extras {
    private final java.util.LinkedHashMap _sharedElements;

    public FragmentNavigator$Extras(java.util.Map sharedElements) {
        kotlin.jvm.internal.p.f((Object) sharedElements, "sharedElements");
        java.util.LinkedHashMap linkedHashMap = new java.util.LinkedHashMap();
        this._sharedElements = linkedHashMap;
        ((java.util.AbstractMap) linkedHashMap).putAll(sharedElements);
    }

    public final java.util.Map getSharedElements() {
        java.util.LinkedHashMap linkedHashMap = this._sharedElements;
        return n6.L.u((java.util.Map) linkedHashMap);
    }
}
