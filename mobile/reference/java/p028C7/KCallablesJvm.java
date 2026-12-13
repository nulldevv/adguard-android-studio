package p028C7;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import p008A7.KCallable;
import p008A7.KFunction;
import p008A7.KProperty;
import p008A7.KProperty4;
import p038D7.C11746N;
import p038D7.KCallableImpl;
import p048E7.Caller2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C7.a, reason: use source file name */
/* JADX INFO: compiled from: KCallablesJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\",\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m34209d2 = {"LA7/c;", "", "value", "a", "(LA7/c;)Z", "b", "(LA7/c;Z)V", "isAccessible", "kotlin-reflection"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class KCallablesJvm {
    /* JADX INFO: renamed from: a */
    public static final boolean m1375a(KCallable<?> kCallable) {
        Caller2<?> caller2Mo1841E;
        Intrinsics3.m34267g(kCallable, "<this>");
        if (kCallable instanceof KProperty) {
            KProperty4 kProperty4 = (KProperty4) kCallable;
            Field fieldM1382d = ReflectJvmMapping.m1382d(kProperty4);
            if (fieldM1382d != null && !fieldM1382d.isAccessible()) {
                return false;
            }
            Method methodM1383e = ReflectJvmMapping.m1383e(kProperty4);
            if (methodM1383e != null && !methodM1383e.isAccessible()) {
                return false;
            }
            Method methodM1385g = ReflectJvmMapping.m1385g((KProperty) kCallable);
            if (methodM1385g != null && !methodM1385g.isAccessible()) {
                return false;
            }
        } else if (kCallable instanceof KProperty4) {
            KProperty4 kProperty5 = (KProperty4) kCallable;
            Field fieldM1382d2 = ReflectJvmMapping.m1382d(kProperty5);
            if (fieldM1382d2 != null && !fieldM1382d2.isAccessible()) {
                return false;
            }
            Method methodM1383e2 = ReflectJvmMapping.m1383e(kProperty5);
            if (methodM1383e2 != null && !methodM1383e2.isAccessible()) {
                return false;
            }
        } else if (kCallable instanceof KProperty4.b) {
            Field fieldM1382d3 = ReflectJvmMapping.m1382d(((KProperty4.b) kCallable).mo227b());
            if (fieldM1382d3 != null && !fieldM1382d3.isAccessible()) {
                return false;
            }
            Method methodM1384f = ReflectJvmMapping.m1384f((KFunction) kCallable);
            if (methodM1384f != null && !methodM1384f.isAccessible()) {
                return false;
            }
        } else if (kCallable instanceof KProperty.a) {
            Field fieldM1382d4 = ReflectJvmMapping.m1382d(((KProperty.a) kCallable).mo227b());
            if (fieldM1382d4 != null && !fieldM1382d4.isAccessible()) {
                return false;
            }
            Method methodM1384f2 = ReflectJvmMapping.m1384f((KFunction) kCallable);
            if (methodM1384f2 != null && !methodM1384f2.isAccessible()) {
                return false;
            }
        } else {
            if (!(kCallable instanceof KFunction)) {
                throw new UnsupportedOperationException("Unknown callable: " + kCallable + " (" + kCallable.getClass() + CoreConstants.RIGHT_PARENTHESIS_CHAR);
            }
            KFunction kFunction = (KFunction) kCallable;
            Method methodM1384f3 = ReflectJvmMapping.m1384f(kFunction);
            if (methodM1384f3 != null && !methodM1384f3.isAccessible()) {
                return false;
            }
            KCallableImpl<?> kCallableImplM1920b = C11746N.m1920b(kCallable);
            Member member = (kCallableImplM1920b == null || (caller2Mo1841E = kCallableImplM1920b.mo1841E()) == null) ? null : caller2Mo1841E.getMember();
            AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
            if (accessibleObject != null && !accessibleObject.isAccessible()) {
                return false;
            }
            Constructor constructorM1381c = ReflectJvmMapping.m1381c(kFunction);
            if (constructorM1381c != null && !constructorM1381c.isAccessible()) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m1376b(KCallable<?> kCallable, boolean z9) {
        Caller2<?> caller2Mo1841E;
        Intrinsics3.m34267g(kCallable, "<this>");
        if (kCallable instanceof KProperty) {
            KProperty4 kProperty4 = (KProperty4) kCallable;
            Field fieldM1382d = ReflectJvmMapping.m1382d(kProperty4);
            if (fieldM1382d != null) {
                fieldM1382d.setAccessible(z9);
            }
            Method methodM1383e = ReflectJvmMapping.m1383e(kProperty4);
            if (methodM1383e != null) {
                methodM1383e.setAccessible(z9);
            }
            Method methodM1385g = ReflectJvmMapping.m1385g((KProperty) kCallable);
            if (methodM1385g == null) {
                return;
            }
            methodM1385g.setAccessible(z9);
            return;
        }
        if (kCallable instanceof KProperty4) {
            KProperty4 kProperty5 = (KProperty4) kCallable;
            Field fieldM1382d2 = ReflectJvmMapping.m1382d(kProperty5);
            if (fieldM1382d2 != null) {
                fieldM1382d2.setAccessible(z9);
            }
            Method methodM1383e2 = ReflectJvmMapping.m1383e(kProperty5);
            if (methodM1383e2 == null) {
                return;
            }
            methodM1383e2.setAccessible(z9);
            return;
        }
        if (kCallable instanceof KProperty4.b) {
            Field fieldM1382d3 = ReflectJvmMapping.m1382d(((KProperty4.b) kCallable).mo227b());
            if (fieldM1382d3 != null) {
                fieldM1382d3.setAccessible(z9);
            }
            Method methodM1384f = ReflectJvmMapping.m1384f((KFunction) kCallable);
            if (methodM1384f == null) {
                return;
            }
            methodM1384f.setAccessible(z9);
            return;
        }
        if (kCallable instanceof KProperty.a) {
            Field fieldM1382d4 = ReflectJvmMapping.m1382d(((KProperty.a) kCallable).mo227b());
            if (fieldM1382d4 != null) {
                fieldM1382d4.setAccessible(z9);
            }
            Method methodM1384f2 = ReflectJvmMapping.m1384f((KFunction) kCallable);
            if (methodM1384f2 == null) {
                return;
            }
            methodM1384f2.setAccessible(z9);
            return;
        }
        if (!(kCallable instanceof KFunction)) {
            throw new UnsupportedOperationException("Unknown callable: " + kCallable + " (" + kCallable.getClass() + CoreConstants.RIGHT_PARENTHESIS_CHAR);
        }
        KFunction kFunction = (KFunction) kCallable;
        Method methodM1384f3 = ReflectJvmMapping.m1384f(kFunction);
        if (methodM1384f3 != null) {
            methodM1384f3.setAccessible(z9);
        }
        KCallableImpl<?> kCallableImplM1920b = C11746N.m1920b(kCallable);
        Member member = (kCallableImplM1920b == null || (caller2Mo1841E = kCallableImplM1920b.mo1841E()) == null) ? null : caller2Mo1841E.getMember();
        AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
        if (accessibleObject != null) {
            accessibleObject.setAccessible(true);
        }
        Constructor constructorM1381c = ReflectJvmMapping.m1381c(kFunction);
        if (constructorM1381c == null) {
            return;
        }
        constructorM1381c.setAccessible(z9);
    }
}
