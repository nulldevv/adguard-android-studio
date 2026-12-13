package p214X6;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p327h7.InterfaceC5524a;
import p327h7.InterfaceC5548y;
import p386n6.Collections5;
import p386n6._Collections;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.A, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaTypeParameter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaTypeParameter extends ReflectJavaElement implements ReflectJavaAnnotationOwner, InterfaceC5548y {

    /* JADX INFO: renamed from: a */
    public final TypeVariable<?> f6347a;

    public ReflectJavaTypeParameter(TypeVariable<?> typeVariable) {
        Intrinsics.m19859f(typeVariable, "typeVariable");
        this.f6347a = typeVariable;
    }

    @Override // p327h7.InterfaceC5548y
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public List<ReflectJavaClassifierType> getUpperBounds() {
        Type[] bounds = this.f6347a.getBounds();
        Intrinsics.m19858e(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new ReflectJavaClassifierType(type));
        }
        ReflectJavaClassifierType reflectJavaClassifierType = (ReflectJavaClassifierType) _Collections.m21889O0(arrayList);
        return Intrinsics.m19854a(reflectJavaClassifierType != null ? reflectJavaClassifierType.mo7696Q() : null, Object.class) ? Collections5.m22325m() : arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaTypeParameter) && Intrinsics.m19854a(this.f6347a, ((ReflectJavaTypeParameter) obj).f6347a);
    }

    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ InterfaceC5524a mo7689f(FqName fqName) {
        return mo7689f(fqName);
    }

    @Override // p327h7.InterfaceC5527d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // p327h7.InterfaceC5543t
    public Name2 getName() {
        Name2 name2M23594j = Name2.m23594j(this.f6347a.getName());
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        return name2M23594j;
    }

    public int hashCode() {
        return this.f6347a.hashCode();
    }

    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: p */
    public boolean mo7690p() {
        return false;
    }

    public String toString() {
        return ReflectJavaTypeParameter.class.getName() + ": " + this.f6347a;
    }

    @Override // p214X6.ReflectJavaAnnotationOwner
    /* JADX INFO: renamed from: y */
    public AnnotatedElement mo7691y() {
        TypeVariable<?> typeVariable = this.f6347a;
        if (typeVariable instanceof AnnotatedElement) {
            return (AnnotatedElement) typeVariable;
        }
        return null;
    }

    @Override // p214X6.ReflectJavaAnnotationOwner, p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: f */
    public ReflectJavaAnnotation mo7689f(FqName fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics.m19859f(fqName, "fqName");
        AnnotatedElement annotatedElementMo7691y = mo7691y();
        if (annotatedElementMo7691y == null || (declaredAnnotations = annotatedElementMo7691y.getDeclaredAnnotations()) == null) {
            return null;
        }
        return ReflectJavaAnnotationOwner2.m7736a(declaredAnnotations, fqName);
    }

    @Override // p214X6.ReflectJavaAnnotationOwner, p327h7.InterfaceC5527d
    public List<ReflectJavaAnnotation> getAnnotations() {
        Annotation[] declaredAnnotations;
        List<ReflectJavaAnnotation> listM7737b;
        AnnotatedElement annotatedElementMo7691y = mo7691y();
        return (annotatedElementMo7691y == null || (declaredAnnotations = annotatedElementMo7691y.getDeclaredAnnotations()) == null || (listM7737b = ReflectJavaAnnotationOwner2.m7737b(declaredAnnotations)) == null) ? Collections5.m22325m() : listM7737b;
    }
}
