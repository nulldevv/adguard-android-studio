package p214X6;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import p327h7.InterfaceC5524a;
import p327h7.javaTypes3;
import p386n6.Collections5;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.k, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaArrayType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaArrayType extends ReflectJavaType implements javaTypes3 {

    /* JADX INFO: renamed from: b */
    public final Type f6380b;

    /* JADX INFO: renamed from: c */
    public final ReflectJavaType f6381c;

    /* JADX INFO: renamed from: d */
    public final Collection<InterfaceC5524a> f6382d;

    /* JADX INFO: renamed from: e */
    public final boolean f6383e;

    public ReflectJavaArrayType(Type reflectType) {
        ReflectJavaType reflectJavaTypeM7803a;
        Intrinsics.m19859f(reflectType, "reflectType");
        this.f6380b = reflectType;
        Type typeMo7696Q = mo7696Q();
        if (!(typeMo7696Q instanceof GenericArrayType)) {
            if (typeMo7696Q instanceof Class) {
                Class cls = (Class) typeMo7696Q;
                if (cls.isArray()) {
                    ReflectJavaType.a aVar = ReflectJavaType.f6406a;
                    Class<?> componentType = cls.getComponentType();
                    Intrinsics.m19858e(componentType, "getComponentType(...)");
                    reflectJavaTypeM7803a = aVar.m7803a(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + mo7696Q().getClass() + "): " + mo7696Q());
        }
        ReflectJavaType.a aVar2 = ReflectJavaType.f6406a;
        Type genericComponentType = ((GenericArrayType) typeMo7696Q).getGenericComponentType();
        Intrinsics.m19858e(genericComponentType, "getGenericComponentType(...)");
        reflectJavaTypeM7803a = aVar2.m7803a(genericComponentType);
        this.f6381c = reflectJavaTypeM7803a;
        this.f6382d = Collections5.m22325m();
    }

    @Override // p214X6.ReflectJavaType
    /* JADX INFO: renamed from: Q */
    public Type mo7696Q() {
        return this.f6380b;
    }

    @Override // p327h7.javaTypes3
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType mo7740q() {
        return this.f6381c;
    }

    @Override // p327h7.InterfaceC5527d
    public Collection<InterfaceC5524a> getAnnotations() {
        return this.f6382d;
    }

    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: p */
    public boolean mo7690p() {
        return this.f6383e;
    }
}
