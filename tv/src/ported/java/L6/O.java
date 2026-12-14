package L6;

/** moduleByClassLoader.kt */
public final class O {
    public final java.lang.ref.WeakReference a;
    public final int b;
    public ClassLoader c;

    public O(ClassLoader classLoader) {
        kotlin.jvm.internal.p.f((Object) classLoader, "classLoader");
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) classLoader);
        this.a = weakReference;
        int value = System.identityHashCode((Object) classLoader);
        this.b = value;
        this.c = classLoader;
    }

    public final void a(ClassLoader classLoader) {
        this.c = classLoader;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof L6.O;
        if (!flag) {
            return false;
        }
        java.lang.ref.WeakReference weakReference = this.a;
        Object object2 = ((java.lang.ref.Reference) weakReference).get();
        L6.O item = (L6.O) object;
        java.lang.ref.WeakReference weakReference2 = item.a;
        Object object3 = ((java.lang.ref.Reference) weakReference2).get();
        if (object2 != object3) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.b;
    }

    public String toString() {
        java.lang.ref.WeakReference weakReference = this.a;
        Object object = ((java.lang.ref.Reference) weakReference).get();
        ClassLoader classLoader = (ClassLoader) object;
        if (classLoader == null) {
            return "<null>";
        }
        String text = classLoader.toString();
        if (text != null) {
            return text;
        }
        return "<null>";
    }
}
