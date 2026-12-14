package androidx.window.embedding;

/** MatcherUtils.kt */
public final class MatcherUtils {
    public static final androidx.window.embedding.MatcherUtils INSTANCE;
    public static final boolean sDebugMatchers = false;
    public static final String sMatchersTag = "SplitRuleResolution";

    static {
        androidx.window.embedding.MatcherUtils matcherUtils = new androidx.window.embedding.MatcherUtils();
        INSTANCE = matcherUtils;
    }

    private MatcherUtils() {}

    private final boolean wildcardMatch(String text, String text2) {
        boolean flag = V7.o.P((CharSequence) text2, (CharSequence) "*", false, 2, (Object) null);
        if (flag) {
            boolean flag2 = kotlin.jvm.internal.p.a((Object) text2, (Object) "*");
            if (!flag2) {
                int value = V7.o.c0((CharSequence) text2, "*", 0, false, 6, (Object) null);
                int value2 = V7.o.h0((CharSequence) text2, "*", 0, false, 6, (Object) null);
                if (value != value2) {
                    String text3 = "Name pattern with a wildcard must only contain a single wildcard in the end".toString();
                    IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text3);
                    throw illegalArgumentException;
                }
                boolean flag3 = V7.o.w(text2, "*", false, 2, (Object) null);
                if (!flag3) {
                    String text4 = "Name pattern with a wildcard must only contain a single wildcard in the end".toString();
                    IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text4);
                    throw illegalArgumentException2;
                }
                int value3 = text2.length();
                int value4 = (value3 - 1);
                String text5 = text2.substring(0, value4);
                kotlin.jvm.internal.p.e((Object) text5, "this as java.lang.String\u2026ing(startIndex, endIndex)");
                return V7.o.K(text, text5, false, 2, (Object) null);
            }
            return true;
        }
        return false;
    }

    public final boolean areActivityOrIntentComponentsMatching$window_release(android.app.Activity activity, android.content.ComponentName ruleComponent) {
        kotlin.jvm.internal.p.f((Object) activity, "activity");
        kotlin.jvm.internal.p.f((Object) ruleComponent, "ruleComponent");
        android.content.ComponentName componentName = activity.getComponentName();
        boolean flag = this.areComponentsMatching$window_release(componentName, ruleComponent);
        if (!flag) {
            android.content.Intent intent = activity.getIntent();
            if (intent != null) {
                android.content.ComponentName componentName2 = intent.getComponent();
                if (componentName2 != null) {
                    androidx.window.embedding.MatcherUtils matcherUtils = androidx.window.embedding.MatcherUtils.INSTANCE;
                    return matcherUtils.areComponentsMatching$window_release(componentName2, ruleComponent);
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final boolean areComponentsMatching$window_release(android.content.ComponentName componentName, android.content.ComponentName ruleComponent) {
        kotlin.jvm.internal.p.f((Object) ruleComponent, "ruleComponent");
        if (componentName != null) {
            String text = componentName.toString();
            kotlin.jvm.internal.p.e((Object) text, "activityComponent.toString()");
            boolean flag = V7.o.P((CharSequence) text, (CharSequence) "*", false, 2, (Object) null);
            boolean flag2 = (flag ^ true);
            if (!flag2) {
                String text2 = "Wildcard can only be part of the rule.".toString();
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
                throw illegalArgumentException;
            }
            String text3 = componentName.getPackageName();
            String text4 = ruleComponent.getPackageName();
            boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
            if (flag3) {
                String text5 = componentName.getClassName();
                String text6 = ruleComponent.getClassName();
                boolean flag4 = kotlin.jvm.internal.p.a((Object) text5, (Object) text6);
                if (flag4) {
                    if (1 == 0) {
                        return false;
                    }
                    if (1 == 0) {
                        return false;
                    }
                    return true;
                }
                String text7 = componentName.getClassName();
                kotlin.jvm.internal.p.e((Object) text7, "activityComponent.className");
                String text8 = ruleComponent.getClassName();
                kotlin.jvm.internal.p.e((Object) text8, "ruleComponent.className");
                boolean flag5 = this.wildcardMatch(text7, text8);
                if (!flag5) {
                    if (1 == 0) {
                        return false;
                    }
                    if (0 == 0) {
                        return false;
                    }
                    return true;
                }
                if (1 == 0) {
                    return false;
                }
                if (1 == 0) {
                    return false;
                }
                return true;
            }
            String text9 = componentName.getPackageName();
            kotlin.jvm.internal.p.e((Object) text9, "activityComponent.packageName");
            String text10 = ruleComponent.getPackageName();
            kotlin.jvm.internal.p.e((Object) text10, "ruleComponent.packageName");
            boolean flag6 = this.wildcardMatch(text9, text10);
            if (!flag6) {
                String text11 = componentName.getClassName();
                String text12 = ruleComponent.getClassName();
                boolean flag7 = kotlin.jvm.internal.p.a((Object) text11, (Object) text12);
                if (flag7) {
                    if (0 == 0) {
                        return false;
                    }
                    if (1 == 0) {
                        return false;
                    }
                    return true;
                }
                String text13 = componentName.getClassName();
                kotlin.jvm.internal.p.e((Object) text13, "activityComponent.className");
                String text14 = ruleComponent.getClassName();
                kotlin.jvm.internal.p.e((Object) text14, "ruleComponent.className");
                boolean flag8 = this.wildcardMatch(text13, text14);
                if (!flag8) {
                    if (0 == 0) {
                        return false;
                    }
                    if (0 == 0) {
                        return false;
                    }
                    return true;
                }
                if (0 == 0) {
                    return false;
                }
                if (1 == 0) {
                    return false;
                }
                return true;
            }
            String text15 = componentName.getClassName();
            String text16 = ruleComponent.getClassName();
            boolean flag9 = kotlin.jvm.internal.p.a((Object) text15, (Object) text16);
            if (flag9) {
                if (1 == 0) {
                    return false;
                }
                if (1 == 0) {
                    return false;
                }
                return true;
            }
            String text17 = componentName.getClassName();
            kotlin.jvm.internal.p.e((Object) text17, "activityComponent.className");
            String text18 = ruleComponent.getClassName();
            kotlin.jvm.internal.p.e((Object) text18, "ruleComponent.className");
            boolean flag10 = this.wildcardMatch(text17, text18);
            if (!flag10) {
                if (1 == 0) {
                    return false;
                }
                if (0 == 0) {
                    return false;
                }
                return true;
            }
            if (1 == 0) {
                return false;
            }
            if (1 == 0) {
                return false;
            }
            return true;
        }
        String text19 = ruleComponent.getPackageName();
        boolean flag11 = kotlin.jvm.internal.p.a((Object) text19, (Object) "*");
        if (!flag11) {
            return false;
        }
        String text20 = ruleComponent.getClassName();
        boolean flag12 = kotlin.jvm.internal.p.a((Object) text20, (Object) "*");
        if (!flag12) {
            return false;
        }
        return true;
    }
}
