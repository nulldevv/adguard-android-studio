package p158P7;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import p258Z7.InterfaceC2675a;
import p258Z7.javaTypes3;
import p334f7.Collections4;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.k, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaArrayType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaArrayType extends ReflectJavaType implements javaTypes3 {

    /* JADX INFO: renamed from: b */
    public final Type f8433b;

    /* JADX INFO: renamed from: c */
    public final ReflectJavaType f8434c;

    /* JADX INFO: renamed from: d */
    public final Collection<InterfaceC2675a> f8435d;

    /* JADX INFO: renamed from: e */
    public final boolean f8436e;

    public ReflectJavaArrayType(Type reflectType) {
        ReflectJavaType reflectJavaTypeM9814a;
        Intrinsics3.m34267g(reflectType, "reflectType");
        this.f8433b = reflectType;
        Type typeMo9707Q = mo9707Q();
        if (!(typeMo9707Q instanceof GenericArrayType)) {
            if (typeMo9707Q instanceof Class) {
                Class cls = (Class) typeMo9707Q;
                if (cls.isArray()) {
                    ReflectJavaType.a aVar = ReflectJavaType.f8459a;
                    Class<?> componentType = cls.getComponentType();
                    Intrinsics3.m34266f(componentType, "getComponentType(...)");
                    reflectJavaTypeM9814a = aVar.m9814a(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + mo9707Q().getClass() + "): " + mo9707Q());
        }
        ReflectJavaType.a aVar2 = ReflectJavaType.f8459a;
        Type genericComponentType = ((GenericArrayType) typeMo9707Q).getGenericComponentType();
        Intrinsics3.m34266f(genericComponentType, "getGenericComponentType(...)");
        reflectJavaTypeM9814a = aVar2.m9814a(genericComponentType);
        this.f8434c = reflectJavaTypeM9814a;
        this.f8435d = Collections4.m28624m();
    }

    @Override // p158P7.ReflectJavaType
    /* JADX INFO: renamed from: Q */
    public Type mo9707Q() {
        return this.f8433b;
    }

    @Override // p258Z7.javaTypes3
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType mo9751q() {
        return this.f8434c;
    }

    @Override // p258Z7.InterfaceC2678d
    public Collection<InterfaceC2675a> getAnnotations() {
        return this.f8435d;
    }

    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: o */
    public boolean mo9701o() {
        return this.f8436e;
    }
}
