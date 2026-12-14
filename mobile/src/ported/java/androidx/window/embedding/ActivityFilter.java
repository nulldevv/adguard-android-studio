package androidx.window.embedding;

/** ActivityFilter.kt */
public final class ActivityFilter {
    private final android.content.ComponentName componentName;
    private final String intentAction;

    public ActivityFilter(android.content.ComponentName componentName, String text) {
        kotlin.jvm.internal.p.g((Object) componentName, "componentName");
        this.componentName = componentName;
        this.intentAction = text;
        String text2 = componentName.getPackageName();
        kotlin.jvm.internal.p.f((Object) text2, "componentName.packageName");
        String text3 = componentName.getClassName();
        kotlin.jvm.internal.p.f((Object) text3, "componentName.className");
        int value = ((CharSequence) text2).length();
        if (value <= 0) {
            String text4 = "Package name must not be empty".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text4);
            throw illegalArgumentException;
        }
        int value2 = ((CharSequence) text3).length();
        if (value2 <= 0) {
            String text5 = "Activity class name must not be empty.".toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text5);
            throw illegalArgumentException2;
        }
        boolean flag = N8.o.P((CharSequence) text2, (CharSequence) "*", false, 2, (Object) null);
        if (!flag) {
            boolean flag2 = N8.o.P((CharSequence) text3, (CharSequence) "*", false, 2, (Object) null);
            if (!flag2) {
                return;
            }
            int value3 = N8.o.c0((CharSequence) text3, "*", 0, false, 6, (Object) null);
            int value4 = text3.length();
            int value5 = (value4 + -1);
            if (value3 != value5) {
                String text6 = "Wildcard in class name is only allowed at the end.".toString();
                IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text6);
                throw illegalArgumentException3;
            }
            return;
        }
        int value6 = N8.o.c0((CharSequence) text2, "*", 0, false, 6, (Object) null);
        int value7 = text2.length();
        int value8 = (value7 + -1);
        if (value6 != value8) {
            String text7 = "Wildcard in package name is only allowed at the end.".toString();
            IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException(text7);
            throw illegalArgumentException4;
        }
        boolean flag3 = N8.o.P((CharSequence) text3, (CharSequence) "*", false, 2, (Object) null);
        if (!flag3) {
            return;
        }
        int value9 = N8.o.c0((CharSequence) text3, "*", 0, false, 6, (Object) null);
        int value10 = text3.length();
        int value11 = (value10 + -1);
        if (value9 != value11) {
            String text8 = "Wildcard in class name is only allowed at the end.".toString();
            IllegalArgumentException illegalArgumentException5 = new IllegalArgumentException(text8);
            throw illegalArgumentException5;
        }
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof androidx.window.embedding.ActivityFilter;
            if (flag) {
                android.content.ComponentName componentName2 = this.componentName;
                androidx.window.embedding.ActivityFilter activityFilter = (androidx.window.embedding.ActivityFilter) object;
                android.content.ComponentName componentName3 = activityFilter.componentName;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) componentName2, (Object) componentName3);
                if (flag2) {
                    String text = this.intentAction;
                    String text2 = activityFilter.intentAction;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag3) {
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

    public final android.content.ComponentName getComponentName() {
        return this.componentName;
    }

    public final String getIntentAction() {
        return this.intentAction;
    }

    public int hashCode() {
        android.content.ComponentName componentName2 = this.componentName;
        int value = componentName2.hashCode();
        int value2 = (value * 31);
        String text = this.intentAction;
        if (text != null) {
            int value3 = text.hashCode();
            return (value2 + value3);
        }
        return (value2 + 0);
    }

    public final boolean matchesActivity(android.app.Activity activity) {
        kotlin.jvm.internal.p.g((Object) activity, "activity");
        androidx.window.embedding.MatcherUtils matcherUtils = androidx.window.embedding.MatcherUtils.INSTANCE;
        android.content.ComponentName componentName2 = this.componentName;
        boolean flag = matcherUtils.areActivityOrIntentComponentsMatching$window_release(activity, componentName2);
        if (!flag) {
            return false;
        }
        String text = this.intentAction;
        if (text == null) {
            return true;
        }
        android.content.Intent intent = activity.getIntent();
        if (intent != null) {
            String text2 = intent.getAction();
            boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
            if (!flag2) {
                return false;
            }
            return true;
        }
        boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) null);
        if (!flag3) {
            return false;
        }
        return true;
    }

    public final boolean matchesIntent(android.content.Intent intent) {
        kotlin.jvm.internal.p.g((Object) intent, "intent");
        androidx.window.embedding.MatcherUtils matcherUtils = androidx.window.embedding.MatcherUtils.INSTANCE;
        android.content.ComponentName componentName = intent.getComponent();
        android.content.ComponentName componentName2 = this.componentName;
        boolean flag = matcherUtils.areComponentsMatching$window_release(componentName, componentName2);
        if (flag) {
            String text = this.intentAction;
            if (text == null) {
                return true;
            }
            String text2 = intent.getAction();
            boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
            if (!flag2) {
                return false;
            }
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ActivityFilter(componentName=");
        android.content.ComponentName componentName2 = this.componentName;
        stringBuilder.append((Object) componentName2);
        stringBuilder.append(", intentAction=");
        String text = this.intentAction;
        stringBuilder.append((Object) text);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
