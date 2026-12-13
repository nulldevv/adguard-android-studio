package p214X6;

import java.util.Collection;
import p133O6.PrimitiveType;
import p327h7.InterfaceC5524a;
import p327h7.javaTypes5;
import p386n6.Collections5;
import p507z7.JvmPrimitiveType;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.x, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaPrimitiveType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaPrimitiveType extends ReflectJavaType implements javaTypes5 {

    /* JADX INFO: renamed from: b */
    public final Class<?> f6402b;

    /* JADX INFO: renamed from: c */
    public final Collection<InterfaceC5524a> f6403c;

    /* JADX INFO: renamed from: d */
    public final boolean f6404d;

    public ReflectJavaPrimitiveType(Class<?> reflectType) {
        Intrinsics.m19859f(reflectType, "reflectType");
        this.f6402b = reflectType;
        this.f6403c = Collections5.m22325m();
    }

    @Override // p214X6.ReflectJavaType
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public Class<?> mo7696Q() {
        return this.f6402b;
    }

    @Override // p327h7.InterfaceC5527d
    public Collection<InterfaceC5524a> getAnnotations() {
        return this.f6403c;
    }

    @Override // p327h7.javaTypes5
    public PrimitiveType getType() {
        if (Intrinsics.m19854a(mo7696Q(), Void.TYPE)) {
            return null;
        }
        return JvmPrimitiveType.get(mo7696Q().getName()).getPrimitiveType();
    }

    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: p */
    public boolean mo7690p() {
        return this.f6404d;
    }
}
