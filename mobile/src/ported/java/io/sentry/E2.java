package io.sentry;

/** SentryValues.java */
public final class E2 {
    public final java.util.List a;

    public E2(java.util.List list) {
        if (list != null) {
            java.util.ArrayList arrayList = new java.util.ArrayList((java.util.Collection) list);
            this.a = arrayList;
            return;
        }
        java.util.ArrayList arrayList2 = new java.util.ArrayList(0);
        java.util.ArrayList arrayList3 = new java.util.ArrayList((java.util.Collection) arrayList2);
        this.a = arrayList3;
    }

    public java.util.List a() {
        return this.a;
    }
}
