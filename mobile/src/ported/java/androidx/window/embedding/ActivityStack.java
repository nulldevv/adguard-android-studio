package androidx.window.embedding;

/** ActivityStack.kt */
public final class ActivityStack {
    private final java.util.List activities;
    private final boolean isEmpty;

    public ActivityStack(java.util.List activities, boolean flag) {
        kotlin.jvm.internal.p.g((Object) activities, "activities");
        this.activities = activities;
        this.isEmpty = flag;
    }

    public ActivityStack(java.util.List list, boolean flag, int value, kotlin.jvm.internal.h item) {
        this(list, ((value & 2) != 0 ? false : flag));
    }

    public final boolean contains(android.app.Activity activity) {
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        java.util.List list = this.activities;
        return list.contains((Object) activity);
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.window.embedding.ActivityStack;
            if (flag) {
                java.util.List list = this.activities;
                androidx.window.embedding.ActivityStack activityStack = (androidx.window.embedding.ActivityStack) object;
                java.util.List list2 = activityStack.activities;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    return false;
                }
                boolean flag3 = this.isEmpty;
                boolean flag4 = activityStack.isEmpty;
                if (flag3 == flag4) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final java.util.List getActivities$window_release() {
        return this.activities;
    }

    public int hashCode() {
        boolean flag = this.isEmpty;
        int value = ((flag ? 1 : 0) * 31);
        java.util.List list = this.activities;
        int value2 = list.hashCode();
        return (value + value2);
    }

    public final boolean isEmpty() {
        return this.isEmpty;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ActivityStack{");
        java.util.List list = this.getActivities$window_release();
        String text = kotlin.jvm.internal.p.p("activities=", (Object) list);
        stringBuilder.append(text);
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("isEmpty=");
        boolean flag = this.isEmpty;
        stringBuilder2.append(flag);
        stringBuilder2.append((char) 125);
        String text2 = stringBuilder2.toString();
        stringBuilder.append(text2);
        String text3 = stringBuilder.toString();
        kotlin.jvm.internal.p.f((Object) text3, "StringBuilder().apply(builderAction).toString()");
        return text3;
    }
}
