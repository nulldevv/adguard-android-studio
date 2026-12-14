package androidx.work;

/** Constraints.kt */
public final class Constraints$ContentUriTrigger {
    private final boolean isTriggeredForDescendants;
    private final android.net.Uri uri;

    public Constraints$ContentUriTrigger(android.net.Uri uri, boolean flag) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        this.uri = uri;
        this.isTriggeredForDescendants = flag;
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object == null) {
                Class type = androidx.work.Constraints$ContentUriTrigger.class;
                boolean flag = kotlin.jvm.internal.p.b((Object) type, (Object) null);
                if (flag) {
                    kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
                    androidx.work.Constraints$ContentUriTrigger contentUriTrigger = (androidx.work.Constraints$ContentUriTrigger) object;
                    android.net.Uri uri2 = this.uri;
                    android.net.Uri uri3 = contentUriTrigger.uri;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) uri2, (Object) uri3);
                    if (flag2) {
                        boolean flag3 = this.isTriggeredForDescendants;
                        boolean flag4 = contentUriTrigger.isTriggeredForDescendants;
                        if (flag3 == flag4) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            Class type2 = object.getClass();
            Class type3 = androidx.work.Constraints$ContentUriTrigger.class;
            boolean flag5 = kotlin.jvm.internal.p.b((Object) type3, (Object) type2);
            if (flag5) {
                kotlin.jvm.internal.p.e(object, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
                androidx.work.Constraints$ContentUriTrigger contentUriTrigger2 = (androidx.work.Constraints$ContentUriTrigger) object;
                android.net.Uri uri4 = this.uri;
                android.net.Uri uri5 = contentUriTrigger2.uri;
                boolean flag6 = kotlin.jvm.internal.p.b((Object) uri4, (Object) uri5);
                if (flag6) {
                    boolean flag7 = this.isTriggeredForDescendants;
                    boolean flag8 = contentUriTrigger2.isTriggeredForDescendants;
                    if (flag7 == flag8) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final android.net.Uri getUri() {
        return this.uri;
    }

    public int hashCode() {
        android.net.Uri uri2 = this.uri;
        int value = uri2.hashCode();
        int value2 = (value * 31);
        boolean flag = this.isTriggeredForDescendants;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public final boolean isTriggeredForDescendants() {
        return this.isTriggeredForDescendants;
    }
}
