package io.sentry.internal.gestures;

/** UiElement.java */
public final class b {
    public final java.lang.ref.WeakReference a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public b(Object object, String text, String text2, String text3, String text4) {
        java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference(object);
        this.a = weakReference;
        this.b = text;
        this.c = text2;
        this.d = text3;
        this.e = text4;
    }

    public String a() {
        return this.b;
    }

    public String b() {
        String text = this.c;
        if (text == null) {
            String text2 = this.d;
            Object object = io.sentry.util.p.c((Object) text2, "UiElement.tag can\'t be null");
            return (String) object;
        }
        return text;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                return false;
            }
            Class type = object.getClass();
            Class type2 = io.sentry.internal.gestures.b.class;
            if (type2 == type) {
                io.sentry.internal.gestures.b item = (io.sentry.internal.gestures.b) object;
                String text = this.b;
                String text2 = item.b;
                boolean flag = io.sentry.util.p.a((Object) text, (Object) text2);
                if (!flag) {
                    return false;
                }
                String text3 = this.c;
                String text4 = item.c;
                boolean flag2 = io.sentry.util.p.a((Object) text3, (Object) text4);
                if (!flag2) {
                    return false;
                }
                String text5 = this.d;
                String text6 = item.d;
                boolean flag3 = io.sentry.util.p.a((Object) text5, (Object) text6);
                if (!flag3) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public Object f() {
        java.lang.ref.WeakReference weakReference = this.a;
        return ((java.lang.ref.Reference) weakReference).get();
    }

    public int hashCode() {
        java.lang.ref.WeakReference weakReference = this.a;
        String text = this.c;
        String text2 = this.d;
        Object[] array = new Object[] {weakReference, text, text2};
        return io.sentry.util.p.b(array);
    }
}
