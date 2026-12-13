package p214X6;

import java.lang.annotation.Annotation;
import java.util.List;
import p327h7.InterfaceC5521B;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.B, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaValueParameter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaValueParameter extends ReflectJavaElement implements InterfaceC5521B {

    /* JADX INFO: renamed from: a */
    public final ReflectJavaType f6348a;

    /* JADX INFO: renamed from: b */
    public final Annotation[] f6349b;

    /* JADX INFO: renamed from: c */
    public final String f6350c;

    /* JADX INFO: renamed from: d */
    public final boolean f6351d;

    public ReflectJavaValueParameter(ReflectJavaType type, Annotation[] reflectAnnotations, String str, boolean z9) {
        Intrinsics.m19859f(type, "type");
        Intrinsics.m19859f(reflectAnnotations, "reflectAnnotations");
        this.f6348a = type;
        this.f6349b = reflectAnnotations;
        this.f6350c = str;
        this.f6351d = z9;
    }

    @Override // p327h7.InterfaceC5521B
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType getType() {
        return this.f6348a;
    }

    @Override // p327h7.InterfaceC5521B
    public Name2 getName() {
        String str = this.f6350c;
        if (str != null) {
            return Name2.m23593i(str);
        }
        return null;
    }

    @Override // p327h7.InterfaceC5521B
    /* JADX INFO: renamed from: h */
    public boolean mo7693h() {
        return this.f6351d;
    }

    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: p */
    public boolean mo7690p() {
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(ReflectJavaValueParameter.class.getName());
        sb.append(": ");
        sb.append(mo7693h() ? "vararg " : "");
        sb.append(getName());
        sb.append(": ");
        sb.append(getType());
        return sb.toString();
    }

    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: f */
    public ReflectJavaAnnotation mo7689f(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        return ReflectJavaAnnotationOwner2.m7736a(this.f6349b, fqName);
    }

    @Override // p327h7.InterfaceC5527d
    public List<ReflectJavaAnnotation> getAnnotations() {
        return ReflectJavaAnnotationOwner2.m7737b(this.f6349b);
    }
}
