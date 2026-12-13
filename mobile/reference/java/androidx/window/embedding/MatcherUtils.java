package androidx.window.embedding;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import androidx.window.core.ExperimentalWindowApi;
import ch.qos.logback.core.joran.action.Action;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: MatcherUtils.kt */
/* JADX INFO: loaded from: classes.dex */
@ExperimentalWindowApi
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001d\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\fJ\u001f\u0010\r\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u000fJ\u0018\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m34209d2 = {"Landroidx/window/embedding/MatcherUtils;", "", "()V", "sDebugMatchers", "", "sMatchersTag", "", "areActivityOrIntentComponentsMatching", "activity", "Landroid/app/Activity;", "ruleComponent", "Landroid/content/ComponentName;", "areActivityOrIntentComponentsMatching$window_release", "areComponentsMatching", "activityComponent", "areComponentsMatching$window_release", "wildcardMatch", Action.NAME_ATTRIBUTE, "pattern", "window_release"}, m34210k = 1, m34211mv = {1, 6, 0}, m34213xi = 48)
public final class MatcherUtils {
    public static final MatcherUtils INSTANCE = new MatcherUtils();
    public static final boolean sDebugMatchers = false;
    public static final String sMatchersTag = "SplitRuleResolution";

    private MatcherUtils() {
    }

    private final boolean wildcardMatch(String name, String pattern) {
        if (!Strings2.m9018P(pattern, "*", false, 2, null)) {
            return false;
        }
        if (Intrinsics3.m34262b(pattern, "*")) {
            return true;
        }
        if (Strings2.m9044c0(pattern, "*", 0, false, 6, null) != Strings2.m9054h0(pattern, "*", 0, false, 6, null) || !StringsJVM.m8995w(pattern, "*", false, 2, null)) {
            throw new IllegalArgumentException("Name pattern with a wildcard must only contain a single wildcard in the end".toString());
        }
        String strSubstring = pattern.substring(0, pattern.length() - 1);
        Intrinsics3.m34266f(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return StringsJVM.m8988K(name, strSubstring, false, 2, null);
    }

    public final boolean areActivityOrIntentComponentsMatching$window_release(Activity activity, ComponentName ruleComponent) {
        ComponentName component;
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(ruleComponent, "ruleComponent");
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
        Intrinsics3.m34267g(ruleComponent, "ruleComponent");
        if (activityComponent == null) {
            return Intrinsics3.m34262b(ruleComponent.getPackageName(), "*") && Intrinsics3.m34262b(ruleComponent.getClassName(), "*");
        }
        String string = activityComponent.toString();
        Intrinsics3.m34266f(string, "activityComponent.toString()");
        if (!(!Strings2.m9018P(string, "*", false, 2, null))) {
            throw new IllegalArgumentException("Wildcard can only be part of the rule.".toString());
        }
        if (Intrinsics3.m34262b(activityComponent.getPackageName(), ruleComponent.getPackageName())) {
            z9 = true;
        } else {
            String packageName = activityComponent.getPackageName();
            Intrinsics3.m34266f(packageName, "activityComponent.packageName");
            String packageName2 = ruleComponent.getPackageName();
            Intrinsics3.m34266f(packageName2, "ruleComponent.packageName");
            if (wildcardMatch(packageName, packageName2)) {
                z9 = true;
            } else {
                z9 = false;
            }
        }
        if (Intrinsics3.m34262b(activityComponent.getClassName(), ruleComponent.getClassName())) {
            z10 = true;
        } else {
            String className = activityComponent.getClassName();
            Intrinsics3.m34266f(className, "activityComponent.className");
            String className2 = ruleComponent.getClassName();
            Intrinsics3.m34266f(className2, "ruleComponent.className");
            if (wildcardMatch(className, className2)) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z9 && z10;
    }
}
