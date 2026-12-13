package p158P7;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import p258Z7.InterfaceC2697w;
import p258Z7.javaTypes6;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.y, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaRecordComponent2 extends ReflectJavaMember2 implements InterfaceC2697w {

    /* JADX INFO: renamed from: a */
    public final Object f8458a;

    public ReflectJavaRecordComponent2(Object recordComponent) {
        Intrinsics3.m34267g(recordComponent, "recordComponent");
        this.f8458a = recordComponent;
    }

    @Override // p158P7.ReflectJavaMember2
    /* JADX INFO: renamed from: R */
    public Member mo9792R() throws IllegalAccessException, InvocationTargetException {
        Method methodM9712c = ReflectJavaRecordComponent.f8408a.m9712c(this.f8458a);
        if (methodM9712c != null) {
            return methodM9712c;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // p258Z7.InterfaceC2697w
    public javaTypes6 getType() throws IllegalAccessException, InvocationTargetException {
        Class<?> clsM9713d = ReflectJavaRecordComponent.f8408a.m9713d(this.f8458a);
        if (clsM9713d != null) {
            return new ReflectJavaClassifierType(clsM9713d);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }

    @Override // p258Z7.InterfaceC2697w
    /* JADX INFO: renamed from: h */
    public boolean mo9813h() {
        return false;
    }
}
