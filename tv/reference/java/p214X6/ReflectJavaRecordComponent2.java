package p214X6;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import p327h7.InterfaceC5546w;
import p327h7.javaTypes6;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.y, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaRecordComponent.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaRecordComponent2 extends ReflectJavaMember2 implements InterfaceC5546w {

    /* JADX INFO: renamed from: a */
    public final Object f6405a;

    public ReflectJavaRecordComponent2(Object recordComponent) {
        Intrinsics.m19859f(recordComponent, "recordComponent");
        this.f6405a = recordComponent;
    }

    @Override // p214X6.ReflectJavaMember2
    /* JADX INFO: renamed from: R */
    public Member mo7781R() throws IllegalAccessException, InvocationTargetException {
        Method methodM7701c = ReflectJavaRecordComponent.f6355a.m7701c(this.f6405a);
        if (methodM7701c != null) {
            return methodM7701c;
        }
        throw new NoSuchMethodError("Can't find `getAccessor` method");
    }

    @Override // p327h7.InterfaceC5546w
    public javaTypes6 getType() throws IllegalAccessException, InvocationTargetException {
        Class<?> clsM7702d = ReflectJavaRecordComponent.f6355a.m7702d(this.f6405a);
        if (clsM7702d != null) {
            return new ReflectJavaClassifierType(clsM7702d);
        }
        throw new NoSuchMethodError("Can't find `getType` method");
    }

    @Override // p327h7.InterfaceC5546w
    /* JADX INFO: renamed from: h */
    public boolean mo7802h() {
        return false;
    }
}
