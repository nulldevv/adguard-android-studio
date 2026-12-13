package p097K6;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import p079I6.KCallable;
import p079I6.KFunction;
import p079I6.KProperty;
import p079I6.KProperty4;
import p106L6.C7932N;
import p106L6.KCallableImpl;
import p115M6.Caller2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K6.a, reason: use source file name */
/* JADX INFO: compiled from: KCallablesJvm.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\",\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m19802d2 = {"LI6/c;", "", "value", "a", "(LI6/c;)Z", "b", "(LI6/c;Z)V", "isAccessible", "kotlin-reflection"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class KCallablesJvm {
    /* JADX INFO: renamed from: a */
    public static final boolean m3373a(KCallable<?> kCallable) {
        Caller2<?> caller2Mo3685E;
        Intrinsics.m19859f(kCallable, "<this>");
        if (kCallable instanceof KProperty) {
            KProperty4 kProperty4 = (KProperty4) kCallable;
            Field fieldM3380d = ReflectJvmMapping.m3380d(kProperty4);
            if (fieldM3380d != null && !fieldM3380d.isAccessible()) {
                return false;
            }
            Method methodM3381e = ReflectJvmMapping.m3381e(kProperty4);
            if (methodM3381e != null && !methodM3381e.isAccessible()) {
                return false;
            }
            Method methodM3383g = ReflectJvmMapping.m3383g((KProperty) kCallable);
            if (methodM3383g != null && !methodM3383g.isAccessible()) {
                return false;
            }
        } else if (kCallable instanceof KProperty4) {
            KProperty4 kProperty5 = (KProperty4) kCallable;
            Field fieldM3380d2 = ReflectJvmMapping.m3380d(kProperty5);
            if (fieldM3380d2 != null && !fieldM3380d2.isAccessible()) {
                return false;
            }
            Method methodM3381e2 = ReflectJvmMapping.m3381e(kProperty5);
            if (methodM3381e2 != null && !methodM3381e2.isAccessible()) {
                return false;
            }
        } else if (kCallable instanceof KProperty4.b) {
            Field fieldM3380d3 = ReflectJvmMapping.m3380d(((KProperty4.b) kCallable).mo2459n());
            if (fieldM3380d3 != null && !fieldM3380d3.isAccessible()) {
                return false;
            }
            Method methodM3382f = ReflectJvmMapping.m3382f((KFunction) kCallable);
            if (methodM3382f != null && !methodM3382f.isAccessible()) {
                return false;
            }
        } else if (kCallable instanceof KProperty.a) {
            Field fieldM3380d4 = ReflectJvmMapping.m3380d(((KProperty.a) kCallable).mo2459n());
            if (fieldM3380d4 != null && !fieldM3380d4.isAccessible()) {
                return false;
            }
            Method methodM3382f2 = ReflectJvmMapping.m3382f((KFunction) kCallable);
            if (methodM3382f2 != null && !methodM3382f2.isAccessible()) {
                return false;
            }
        } else {
            if (!(kCallable instanceof KFunction)) {
                throw new UnsupportedOperationException("Unknown callable: " + kCallable + " (" + kCallable.getClass() + CoreConstants.RIGHT_PARENTHESIS_CHAR);
            }
            KFunction kFunction = (KFunction) kCallable;
            Method methodM3382f3 = ReflectJvmMapping.m3382f(kFunction);
            if (methodM3382f3 != null && !methodM3382f3.isAccessible()) {
                return false;
            }
            KCallableImpl<?> kCallableImplM3764b = C7932N.m3764b(kCallable);
            Member member = (kCallableImplM3764b == null || (caller2Mo3685E = kCallableImplM3764b.mo3685E()) == null) ? null : caller2Mo3685E.getMember();
            AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
            if (accessibleObject != null && !accessibleObject.isAccessible()) {
                return false;
            }
            Constructor constructorM3379c = ReflectJvmMapping.m3379c(kFunction);
            if (constructorM3379c != null && !constructorM3379c.isAccessible()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m3374b(KCallable<?> kCallable, boolean z9) {
        Caller2<?> caller2Mo3685E;
        Intrinsics.m19859f(kCallable, "<this>");
        if (kCallable instanceof KProperty) {
            KProperty4 kProperty4 = (KProperty4) kCallable;
            Field fieldM3380d = ReflectJvmMapping.m3380d(kProperty4);
            if (fieldM3380d != null) {
                fieldM3380d.setAccessible(z9);
            }
            Method methodM3381e = ReflectJvmMapping.m3381e(kProperty4);
            if (methodM3381e != null) {
                methodM3381e.setAccessible(z9);
            }
            Method methodM3383g = ReflectJvmMapping.m3383g((KProperty) kCallable);
            if (methodM3383g == null) {
                return;
            }
            methodM3383g.setAccessible(z9);
            return;
        }
        if (kCallable instanceof KProperty4) {
            KProperty4 kProperty5 = (KProperty4) kCallable;
            Field fieldM3380d2 = ReflectJvmMapping.m3380d(kProperty5);
            if (fieldM3380d2 != null) {
                fieldM3380d2.setAccessible(z9);
            }
            Method methodM3381e2 = ReflectJvmMapping.m3381e(kProperty5);
            if (methodM3381e2 == null) {
                return;
            }
            methodM3381e2.setAccessible(z9);
            return;
        }
        if (kCallable instanceof KProperty4.b) {
            Field fieldM3380d3 = ReflectJvmMapping.m3380d(((KProperty4.b) kCallable).mo2459n());
            if (fieldM3380d3 != null) {
                fieldM3380d3.setAccessible(z9);
            }
            Method methodM3382f = ReflectJvmMapping.m3382f((KFunction) kCallable);
            if (methodM3382f == null) {
                return;
            }
            methodM3382f.setAccessible(z9);
            return;
        }
        if (kCallable instanceof KProperty.a) {
            Field fieldM3380d4 = ReflectJvmMapping.m3380d(((KProperty.a) kCallable).mo2459n());
            if (fieldM3380d4 != null) {
                fieldM3380d4.setAccessible(z9);
            }
            Method methodM3382f2 = ReflectJvmMapping.m3382f((KFunction) kCallable);
            if (methodM3382f2 == null) {
                return;
            }
            methodM3382f2.setAccessible(z9);
            return;
        }
        if (!(kCallable instanceof KFunction)) {
            throw new UnsupportedOperationException("Unknown callable: " + kCallable + " (" + kCallable.getClass() + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        KFunction kFunction = (KFunction) kCallable;
        Method methodM3382f3 = ReflectJvmMapping.m3382f(kFunction);
        if (methodM3382f3 != null) {
            methodM3382f3.setAccessible(z9);
        }
        KCallableImpl<?> kCallableImplM3764b = C7932N.m3764b(kCallable);
        Member member = (kCallableImplM3764b == null || (caller2Mo3685E = kCallableImplM3764b.mo3685E()) == null) ? null : caller2Mo3685E.getMember();
        AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
        if (accessibleObject != null) {
            accessibleObject.setAccessible(true);
        }
        Constructor constructorM3379c = ReflectJvmMapping.m3379c(kFunction);
        if (constructorM3379c == null) {
            return;
        }
        constructorM3379c.setAccessible(z9);
    }
}
