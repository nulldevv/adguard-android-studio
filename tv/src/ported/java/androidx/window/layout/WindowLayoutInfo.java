package androidx.window.layout;

/** WindowLayoutInfo.kt */
public final class WindowLayoutInfo {
    private final java.util.List displayFeatures;

    public WindowLayoutInfo(java.util.List displayFeatures) {
        kotlin.jvm.internal.p.f((Object) displayFeatures, "displayFeatures");
        this.displayFeatures = displayFeatures;
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                return false;
            }
            Class type = object.getClass();
            Class type2 = androidx.window.layout.WindowLayoutInfo.class;
            boolean flag = kotlin.jvm.internal.p.a((Object) type2, (Object) type);
            if (flag) {
                androidx.window.layout.WindowLayoutInfo windowLayoutInfo = (androidx.window.layout.WindowLayoutInfo) object;
                java.util.List list = this.displayFeatures;
                java.util.List list2 = windowLayoutInfo.displayFeatures;
                return kotlin.jvm.internal.p.a((Object) list, (Object) list2);
            }
            return false;
        }
        return true;
    }

    public final java.util.List getDisplayFeatures() {
        return this.displayFeatures;
    }

    public int hashCode() {
        java.util.List list = this.displayFeatures;
        return list.hashCode();
    }

    public String toString() {
        java.util.List list = this.displayFeatures;
        return n6.q.v0((Iterable) list, (CharSequence) ", ", (CharSequence) "WindowLayoutInfo{ DisplayFeatures[", (CharSequence) "] }", 0, (CharSequence) null, (kotlin.jvm.functions.Function1) null, 56, (Object) null);
    }
}
