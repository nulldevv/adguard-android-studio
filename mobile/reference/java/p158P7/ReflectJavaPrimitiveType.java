package p158P7;

import java.util.Collection;
import p068G7.PrimitiveType;
import p258Z7.InterfaceC2675a;
import p258Z7.javaTypes5;
import p334f7.Collections4;
import p467r8.JvmPrimitiveType;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.x, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaPrimitiveType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaPrimitiveType extends ReflectJavaType implements javaTypes5 {

    /* JADX INFO: renamed from: b */
    public final Class<?> f8455b;

    /* JADX INFO: renamed from: c */
    public final Collection<InterfaceC2675a> f8456c;

    /* JADX INFO: renamed from: d */
    public final boolean f8457d;

    public ReflectJavaPrimitiveType(Class<?> reflectType) {
        Intrinsics3.m34267g(reflectType, "reflectType");
        this.f8455b = reflectType;
        this.f8456c = Collections4.m28624m();
    }

    @Override // p158P7.ReflectJavaType
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public Class<?> mo9707Q() {
        return this.f8455b;
    }

    @Override // p258Z7.InterfaceC2678d
    public Collection<InterfaceC2675a> getAnnotations() {
        return this.f8456c;
    }

    @Override // p258Z7.javaTypes5
    public PrimitiveType getType() {
        if (Intrinsics3.m34262b(mo9707Q(), Void.TYPE)) {
            return null;
        }
        return JvmPrimitiveType.get(mo9707Q().getName()).getPrimitiveType();
    }

    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: o */
    public boolean mo9701o() {
        return this.f8457d;
    }
}
