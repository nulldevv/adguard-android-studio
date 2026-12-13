package p158P7;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import p258Z7.InterfaceC2675a;
import p258Z7.javaTypes2;
import p334f7.Collections4;
import p334f7._Arrays;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.C, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaWildcardType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaWildcardType extends ReflectJavaType implements javaTypes2 {

    /* JADX INFO: renamed from: b */
    public final WildcardType f8405b;

    /* JADX INFO: renamed from: c */
    public final Collection<InterfaceC2675a> f8406c;

    /* JADX INFO: renamed from: d */
    public final boolean f8407d;

    public ReflectJavaWildcardType(WildcardType reflectType) {
        Intrinsics3.m34267g(reflectType, "reflectType");
        this.f8405b = reflectType;
        this.f8406c = Collections4.m28624m();
    }

    @Override // p258Z7.javaTypes2
    /* JADX INFO: renamed from: J */
    public boolean mo9706J() {
        Type[] upperBounds = mo9707Q().getUpperBounds();
        Intrinsics3.m34266f(upperBounds, "getUpperBounds(...)");
        return !Intrinsics3.m34262b(_Arrays.m28470J(upperBounds), Object.class);
    }

    @Override // p258Z7.javaTypes2
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType mo9705D() {
        Type[] upperBounds = mo9707Q().getUpperBounds();
        Type[] lowerBounds = mo9707Q().getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + mo9707Q());
        }
        if (lowerBounds.length == 1) {
            ReflectJavaType.a aVar = ReflectJavaType.f8459a;
            Intrinsics3.m34264d(lowerBounds);
            Object objM28503k0 = _Arrays.m28503k0(lowerBounds);
            Intrinsics3.m34266f(objM28503k0, "single(...)");
            return aVar.m9814a((Type) objM28503k0);
        }
        if (upperBounds.length == 1) {
            Intrinsics3.m34264d(upperBounds);
            Type type = (Type) _Arrays.m28503k0(upperBounds);
            if (!Intrinsics3.m34262b(type, Object.class)) {
                ReflectJavaType.a aVar2 = ReflectJavaType.f8459a;
                Intrinsics3.m34264d(type);
                return aVar2.m9814a(type);
            }
        }
        return null;
    }

    @Override // p158P7.ReflectJavaType
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public WildcardType mo9707Q() {
        return this.f8405b;
    }

    @Override // p258Z7.InterfaceC2678d
    public Collection<InterfaceC2675a> getAnnotations() {
        return this.f8406c;
    }

    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: o */
    public boolean mo9701o() {
        return this.f8407d;
    }
}
