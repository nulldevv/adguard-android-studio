package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.window.core.ExperimentalWindowApi;
import ch.qos.logback.core.joran.action.Action;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MatcherUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalWindowApi
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ\u001f\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u000fJ\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m19802d2 = {"Landroidx/window/embedding/MatcherUtils;", "", "()V", "sDebugMatchers", "", "sMatchersTag", "", "areActivityOrIntentComponentsMatching", "activity", "Landroid/app/Activity;", "ruleComponent", "Landroid/content/ComponentName;", "areActivityOrIntentComponentsMatching$window_release", "areComponentsMatching", "activityComponent", "areComponentsMatching$window_release", "wildcardMatch", Action.NAME_ATTRIBUTE, "pattern", "window_release"}, m19803k = 1, m19804mv = {1, 6, 0}, m19806xi = 48)
public final class MatcherUtils {
    public static final MatcherUtils INSTANCE = new MatcherUtils();
    public static final boolean sDebugMatchers = false;
    public static final String sMatchersTag = "SplitRuleResolution";

    private MatcherUtils() {
    }

    private final boolean wildcardMatch(String name, String pattern) {
        if (!Strings2.m7164P(pattern, "*", false, 2, null)) {
            return false;
        }
        if (Intrinsics.m19854a(pattern, "*")) {
            return true;
        }
        if (Strings2.m7190c0(pattern, "*", 0, false, 6, null) != Strings2.m7200h0(pattern, "*", 0, false, 6, null) || !StringsJVM.m7141w(pattern, "*", false, 2, null)) {
            throw new IllegalArgumentException("Name pattern with a wildcard must only contain a single wildcard in the end".toString());
        }
        String strSubstring = pattern.substring(0, pattern.length() - 1);
        Intrinsics.m19858e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return StringsJVM.m7134K(name, strSubstring, false, 2, null);
    }

    public final boolean areActivityOrIntentComponentsMatching$window_release(Activity activity, ComponentName ruleComponent) {
        ComponentName component;
        Intrinsics.m19859f(activity, "activity");
        Intrinsics.m19859f(ruleComponent, "ruleComponent");
        if (areComponentsMatching$window_release(activity.getComponentName(), ruleComponent)) {
            return true;
        }
        Intent intent = activity.getIntent();
        if (intent == null || (component = intent.getComponent()) == null) {
            return false;
        }
        return INSTANCE.areComponentsMatching$window_release(component, ruleComponent);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0086  */
    public final boolean areComponentsMatching$window_release(ComponentName activityComponent, ComponentName ruleComponent) {
        boolean z9;
        boolean z10;
        Intrinsics.m19859f(ruleComponent, "ruleComponent");
        if (activityComponent == null) {
            return Intrinsics.m19854a(ruleComponent.getPackageName(), "*") && Intrinsics.m19854a(ruleComponent.getClassName(), "*");
        }
        String string = activityComponent.toString();
        Intrinsics.m19858e(string, "activityComponent.toString()");
        if (!(!Strings2.m7164P(string, "*", false, 2, null))) {
            throw new IllegalArgumentException("Wildcard can only be part of the rule.".toString());
        }
        if (Intrinsics.m19854a(activityComponent.getPackageName(), ruleComponent.getPackageName())) {
            z9 = true;
        } else {
            String packageName = activityComponent.getPackageName();
            Intrinsics.m19858e(packageName, "activityComponent.packageName");
            String packageName2 = ruleComponent.getPackageName();
            Intrinsics.m19858e(packageName2, "ruleComponent.packageName");
            if (wildcardMatch(packageName, packageName2)) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        if (Intrinsics.m19854a(activityComponent.getClassName(), ruleComponent.getClassName())) {
            z10 = true;
        } else {
            String className = activityComponent.getClassName();
            Intrinsics.m19858e(className, "activityComponent.className");
            String className2 = ruleComponent.getClassName();
            Intrinsics.m19858e(className2, "ruleComponent.className");
            if (wildcardMatch(className, className2)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z9 && z10;
    }
}
