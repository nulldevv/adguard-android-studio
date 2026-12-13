package p214X6;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import p327h7.InterfaceC5537n;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.r, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaField.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaField extends ReflectJavaMember2 implements InterfaceC5537n {

    /* JADX INFO: renamed from: a */
    public final Field f6398a;

    public ReflectJavaField(Field member) {
        Intrinsics.m19859f(member, "member");
        this.f6398a = member;
    }

    @Override // p327h7.InterfaceC5537n
    /* JADX INFO: renamed from: G */
    public boolean mo7786G() {
        return mo7781R().isEnumConstant();
    }

    @Override // p327h7.InterfaceC5537n
    /* JADX INFO: renamed from: O */
    public boolean mo7787O() {
        return false;
    }

    @Override // p214X6.ReflectJavaMember2
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public Field mo7781R() {
        return this.f6398a;
    }

    @Override // p327h7.InterfaceC5537n
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType getType() {
        ReflectJavaType.a aVar = ReflectJavaType.f6406a;
        Type genericType = mo7781R().getGenericType();
        Intrinsics.m19858e(genericType, "getGenericType(...)");
        return aVar.m7803a(genericType);
    }
}
