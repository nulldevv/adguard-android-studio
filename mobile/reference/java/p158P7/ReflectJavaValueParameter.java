package p158P7;

import java.lang.annotation.Annotation;
import java.util.List;
import p258Z7.InterfaceC2672B;
import p368i8.FqName;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.B, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaValueParameter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaValueParameter extends ReflectJavaElement implements InterfaceC2672B {

    /* JADX INFO: renamed from: a */
    public final ReflectJavaType f8401a;

    /* JADX INFO: renamed from: b */
    public final Annotation[] f8402b;

    /* JADX INFO: renamed from: c */
    public final String f8403c;

    /* JADX INFO: renamed from: d */
    public final boolean f8404d;

    public ReflectJavaValueParameter(ReflectJavaType type, Annotation[] reflectAnnotations, String str, boolean z9) {
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(reflectAnnotations, "reflectAnnotations");
        this.f8401a = type;
        this.f8402b = reflectAnnotations;
        this.f8403c = str;
        this.f8404d = z9;
    }

    @Override // p258Z7.InterfaceC2672B
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType getType() {
        return this.f8401a;
    }

    @Override // p258Z7.InterfaceC2672B
    public Name2 getName() {
        String str = this.f8403c;
        if (str != null) {
            return Name2.m29896i(str);
        }
        return null;
    }

    @Override // p258Z7.InterfaceC2672B
    /* JADX INFO: renamed from: h */
    public boolean mo9704h() {
        return this.f8404d;
    }

    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: o */
    public boolean mo9701o() {
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(ReflectJavaValueParameter.class.getName());
        sb.append(": ");
        sb.append(mo9704h() ? "vararg " : "");
        sb.append(getName());
        sb.append(": ");
        sb.append(getType());
        return sb.toString();
    }

    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: f */
    public ReflectJavaAnnotation mo9700f(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        return ReflectJavaAnnotationOwner2.m9747a(this.f8402b, fqName);
    }

    @Override // p258Z7.InterfaceC2678d
    public List<ReflectJavaAnnotation> getAnnotations() {
        return ReflectJavaAnnotationOwner2.m9748b(this.f8402b);
    }
}
