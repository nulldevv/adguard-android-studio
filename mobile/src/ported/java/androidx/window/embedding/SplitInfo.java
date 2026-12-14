package androidx.window.embedding;

/** SplitInfo.kt */
public final class SplitInfo {
    private final androidx.window.embedding.ActivityStack primaryActivityStack;
    private final androidx.window.embedding.ActivityStack secondaryActivityStack;
    private final float splitRatio;

    public SplitInfo(androidx.window.embedding.ActivityStack primaryActivityStack, androidx.window.embedding.ActivityStack secondaryActivityStack, float value) {
        kotlin.jvm.internal.p.g((Object) primaryActivityStack, "primaryActivityStack");
        kotlin.jvm.internal.p.g((Object) secondaryActivityStack, "secondaryActivityStack");
        this.primaryActivityStack = primaryActivityStack;
        this.secondaryActivityStack = secondaryActivityStack;
        this.splitRatio = value;
    }

    public final boolean contains(android.app.Activity activity) {
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        androidx.window.embedding.ActivityStack activityStack = this.primaryActivityStack;
        boolean flag = activityStack.contains(activity);
        if (flag) {
            return true;
        }
        androidx.window.embedding.ActivityStack activityStack2 = this.secondaryActivityStack;
        boolean flag2 = activityStack2.contains(activity);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.window.embedding.SplitInfo;
            if (flag) {
                androidx.window.embedding.ActivityStack activityStack = this.primaryActivityStack;
                androidx.window.embedding.SplitInfo splitInfo = (androidx.window.embedding.SplitInfo) object;
                androidx.window.embedding.ActivityStack activityStack2 = splitInfo.primaryActivityStack;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) activityStack, (Object) activityStack2);
                if (flag2) {
                    androidx.window.embedding.ActivityStack activityStack3 = this.secondaryActivityStack;
                    androidx.window.embedding.ActivityStack activityStack4 = splitInfo.secondaryActivityStack;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) activityStack3, (Object) activityStack4);
                    if (flag3) {
                        float value = this.splitRatio;
                        float value2 = splitInfo.splitRatio;
                        int value3 = (value == value2 ? 0 : value < value2 ? -1 : 1);
                        if (value3 != 0) {
                            return false;
                        }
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

    public final androidx.window.embedding.ActivityStack getPrimaryActivityStack() {
        return this.primaryActivityStack;
    }

    public final androidx.window.embedding.ActivityStack getSecondaryActivityStack() {
        return this.secondaryActivityStack;
    }

    public final float getSplitRatio() {
        return this.splitRatio;
    }

    public int hashCode() {
        androidx.window.embedding.ActivityStack activityStack = this.primaryActivityStack;
        int value = activityStack.hashCode();
        int value2 = (value * 31);
        androidx.window.embedding.ActivityStack activityStack2 = this.secondaryActivityStack;
        int value3 = activityStack2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        float value6 = this.splitRatio;
        int value7 = Float.hashCode(value6);
        return (value5 + value7);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SplitInfo:{");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("primaryActivityStack=");
        androidx.window.embedding.ActivityStack activityStack = this.getPrimaryActivityStack();
        stringBuilder2.append((Object) activityStack);
        stringBuilder2.append((char) 44);
        String text = stringBuilder2.toString();
        stringBuilder.append(text);
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append("secondaryActivityStack=");
        androidx.window.embedding.ActivityStack activityStack2 = this.getSecondaryActivityStack();
        stringBuilder3.append((Object) activityStack2);
        stringBuilder3.append((char) 44);
        String text2 = stringBuilder3.toString();
        stringBuilder.append(text2);
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("splitRatio=");
        float value = this.getSplitRatio();
        stringBuilder4.append(value);
        stringBuilder4.append((char) 125);
        String text3 = stringBuilder4.toString();
        stringBuilder.append(text3);
        String text4 = stringBuilder.toString();
        kotlin.jvm.internal.p.f((Object) text4, "StringBuilder().apply(builderAction).toString()");
        return text4;
    }
}
