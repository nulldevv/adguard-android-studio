package p158P7;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p258Z7.InterfaceC2675a;
import p258Z7.InterfaceC2699y;
import p334f7.Collections4;
import p334f7._Collections;
import p368i8.FqName;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.A, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaTypeParameter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaTypeParameter extends ReflectJavaElement implements ReflectJavaAnnotationOwner, InterfaceC2699y {

    /* JADX INFO: renamed from: a */
    public final TypeVariable<?> f8400a;

    public ReflectJavaTypeParameter(TypeVariable<?> typeVariable) {
        Intrinsics3.m34267g(typeVariable, "typeVariable");
        this.f8400a = typeVariable;
    }

    @Override // p258Z7.InterfaceC2699y
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public List<ReflectJavaClassifierType> getUpperBounds() {
        Type[] bounds = this.f8400a.getBounds();
        Intrinsics3.m34266f(bounds, "getBounds(...)");
        ArrayList arrayList = new ArrayList(bounds.length);
        for (Type type : bounds) {
            arrayList.add(new ReflectJavaClassifierType(type));
        }
        ReflectJavaClassifierType reflectJavaClassifierType = (ReflectJavaClassifierType) _Collections.m28181O0(arrayList);
        return Intrinsics3.m34262b(reflectJavaClassifierType != null ? reflectJavaClassifierType.mo9707Q() : null, Object.class) ? Collections4.m28624m() : arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaTypeParameter) && Intrinsics3.m34262b(this.f8400a, ((ReflectJavaTypeParameter) obj).f8400a);
    }

    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: f */
    public /* bridge */ /* synthetic */ InterfaceC2675a mo9700f(FqName fqName) {
        return mo9700f(fqName);
    }

    @Override // p258Z7.InterfaceC2678d
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // p258Z7.InterfaceC2694t
    public Name2 getName() {
        Name2 name2M29897j = Name2.m29897j(this.f8400a.getName());
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        return name2M29897j;
    }

    public int hashCode() {
        return this.f8400a.hashCode();
    }

    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: o */
    public boolean mo9701o() {
        return false;
    }

    public String toString() {
        return ReflectJavaTypeParameter.class.getName() + ": " + this.f8400a;
    }

    @Override // p158P7.ReflectJavaAnnotationOwner
    /* JADX INFO: renamed from: y */
    public AnnotatedElement mo9702y() {
        TypeVariable<?> typeVariable = this.f8400a;
        if (typeVariable instanceof AnnotatedElement) {
            return (AnnotatedElement) typeVariable;
        }
        return null;
    }

    @Override // p158P7.ReflectJavaAnnotationOwner, p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: f */
    public ReflectJavaAnnotation mo9700f(FqName fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics3.m34267g(fqName, "fqName");
        AnnotatedElement annotatedElementMo9702y = mo9702y();
        if (annotatedElementMo9702y == null || (declaredAnnotations = annotatedElementMo9702y.getDeclaredAnnotations()) == null) {
            return null;
        }
        return ReflectJavaAnnotationOwner2.m9747a(declaredAnnotations, fqName);
    }

    @Override // p158P7.ReflectJavaAnnotationOwner, p258Z7.InterfaceC2678d
    public List<ReflectJavaAnnotation> getAnnotations() {
        Annotation[] declaredAnnotations;
        List<ReflectJavaAnnotation> listM9748b;
        AnnotatedElement annotatedElementMo9702y = mo9702y();
        return (annotatedElementMo9702y == null || (declaredAnnotations = annotatedElementMo9702y.getDeclaredAnnotations()) == null || (listM9748b = ReflectJavaAnnotationOwner2.m9748b(declaredAnnotations)) == null) ? Collections4.m28624m() : listM9748b;
    }
}
