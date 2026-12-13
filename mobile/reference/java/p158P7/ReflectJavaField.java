package p158P7;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import p258Z7.InterfaceC2688n;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.r, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaField.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaField extends ReflectJavaMember2 implements InterfaceC2688n {

    /* JADX INFO: renamed from: a */
    public final Field f8451a;

    public ReflectJavaField(Field member) {
        Intrinsics3.m34267g(member, "member");
        this.f8451a = member;
    }

    @Override // p258Z7.InterfaceC2688n
    /* JADX INFO: renamed from: G */
    public boolean mo9797G() {
        return mo9792R().isEnumConstant();
    }

    @Override // p258Z7.InterfaceC2688n
    /* JADX INFO: renamed from: O */
    public boolean mo9798O() {
        return false;
    }

    @Override // p158P7.ReflectJavaMember2
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public Field mo9792R() {
        return this.f8451a;
    }

    @Override // p258Z7.InterfaceC2688n
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType getType() {
        ReflectJavaType.a aVar = ReflectJavaType.f8459a;
        Type genericType = mo9792R().getGenericType();
        Intrinsics3.m34266f(genericType, "getGenericType(...)");
        return aVar.m9814a(genericType);
    }
}
