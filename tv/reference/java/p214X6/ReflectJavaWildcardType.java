package p214X6;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import p327h7.InterfaceC5524a;
import p327h7.javaTypes2;
import p386n6.Collections5;
import p386n6._Arrays;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.C, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaWildcardType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaWildcardType extends ReflectJavaType implements javaTypes2 {

    /* JADX INFO: renamed from: b */
    public final WildcardType f6352b;

    /* JADX INFO: renamed from: c */
    public final Collection<InterfaceC5524a> f6353c;

    /* JADX INFO: renamed from: d */
    public final boolean f6354d;

    public ReflectJavaWildcardType(WildcardType reflectType) {
        Intrinsics.m19859f(reflectType, "reflectType");
        this.f6352b = reflectType;
        this.f6353c = Collections5.m22325m();
    }

    @Override // p327h7.javaTypes2
    /* JADX INFO: renamed from: J */
    public boolean mo7695J() {
        Type[] upperBounds = mo7696Q().getUpperBounds();
        Intrinsics.m19858e(upperBounds, "getUpperBounds(...)");
        return !Intrinsics.m19854a(_Arrays.m22176J(upperBounds), Object.class);
    }

    @Override // p327h7.javaTypes2
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType mo7694D() {
        Type[] upperBounds = mo7696Q().getUpperBounds();
        Type[] lowerBounds = mo7696Q().getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + mo7696Q());
        }
        if (lowerBounds.length == 1) {
            ReflectJavaType.a aVar = ReflectJavaType.f6406a;
            Intrinsics.m19856c(lowerBounds);
            Object objM22201h0 = _Arrays.m22201h0(lowerBounds);
            Intrinsics.m19858e(objM22201h0, "single(...)");
            return aVar.m7803a((Type) objM22201h0);
        }
        if (upperBounds.length == 1) {
            Intrinsics.m19856c(upperBounds);
            Type type = (Type) _Arrays.m22201h0(upperBounds);
            if (!Intrinsics.m19854a(type, Object.class)) {
                ReflectJavaType.a aVar2 = ReflectJavaType.f6406a;
                Intrinsics.m19856c(type);
                return aVar2.m7803a(type);
            }
        }
        return null;
    }

    @Override // p214X6.ReflectJavaType
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public WildcardType mo7696Q() {
        return this.f6352b;
    }

    @Override // p327h7.InterfaceC5527d
    public Collection<InterfaceC5524a> getAnnotations() {
        return this.f6353c;
    }

    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: p */
    public boolean mo7690p() {
        return this.f6354d;
    }
}
