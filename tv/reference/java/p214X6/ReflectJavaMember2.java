package p214X6;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p160R6.Visibilities;
import p160R6.Visibility2;
import p196V6.JavaVisibilities;
import p196V6.JavaVisibilities2;
import p196V6.JavaVisibilities3;
import p327h7.InterfaceC5521B;
import p327h7.InterfaceC5524a;
import p327h7.InterfaceC5540q;
import p386n6.Collections5;
import p386n6._Arrays;
import p386n6._Collections;
import p417q7.FqName;
import p417q7.Name2;
import p417q7.SpecialNames;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.t, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaMember.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ReflectJavaMember2 extends ReflectJavaElement implements ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner, InterfaceC5540q {
    @Override // p214X6.ReflectJavaModifierListOwner
    /* JADX INFO: renamed from: E */
    public int mo7743E() {
        return mo7781R().getModifiers();
    }

    @Override // p327h7.InterfaceC5540q
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public ReflectJavaClass2 mo7790P() {
        Class<?> declaringClass = mo7781R().getDeclaringClass();
        Intrinsics.m19858e(declaringClass, "getDeclaringClass(...)");
        return new ReflectJavaClass2(declaringClass);
    }

    /* JADX INFO: renamed from: R */
    public abstract Member mo7781R();

    /* JADX INFO: renamed from: S */
    public final List<InterfaceC5521B> m7792S(Type[] parameterTypes, Annotation[][] parameterAnnotations, boolean z9) throws IllegalAccessException, InvocationTargetException {
        String str;
        Intrinsics.m19859f(parameterTypes, "parameterTypes");
        Intrinsics.m19859f(parameterAnnotations, "parameterAnnotations");
        ArrayList arrayList = new ArrayList(parameterTypes.length);
        List<String> listM7716b = ReflectJavaMember.f6365a.m7716b(mo7781R());
        int size = listM7716b != null ? listM7716b.size() - parameterTypes.length : 0;
        int length = parameterTypes.length;
        int i9 = 0;
        while (i9 < length) {
            ReflectJavaType reflectJavaTypeM7803a = ReflectJavaType.f6406a.m7803a(parameterTypes[i9]);
            if (listM7716b != null) {
                str = (String) _Collections.m21926p0(listM7716b, i9 + size);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i9 + '+' + size + " (name=" + getName() + " type=" + reflectJavaTypeM7803a + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            arrayList.add(new ReflectJavaValueParameter(reflectJavaTypeM7803a, parameterAnnotations[i9], str, z9 && i9 == _Arrays.m22180M(parameterTypes)));
            i9++;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaMember2) && Intrinsics.m19854a(mo7781R(), ((ReflectJavaMember2) obj).mo7781R());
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
        String name = mo7781R().getName();
        Name2 name2M23594j = name != null ? Name2.m23594j(name) : null;
        return name2M23594j == null ? SpecialNames.f19913b : name2M23594j;
    }

    @Override // p327h7.InterfaceC5542s
    public Visibility2 getVisibility() {
        int iMo7743E = mo7743E();
        if (Modifier.isPublic(iMo7743E)) {
            return Visibilities.h.f5117c;
        }
        if (Modifier.isPrivate(iMo7743E)) {
            return Visibilities.e.f5114c;
        }
        if (Modifier.isProtected(iMo7743E)) {
            return Modifier.isStatic(iMo7743E) ? JavaVisibilities3.f5952c : JavaVisibilities2.f5951c;
        }
        return JavaVisibilities.f5950c;
    }

    public int hashCode() {
        return mo7781R().hashCode();
    }

    @Override // p327h7.InterfaceC5542s
    public boolean isAbstract() {
        return Modifier.isAbstract(mo7743E());
    }

    @Override // p327h7.InterfaceC5542s
    public boolean isFinal() {
        return Modifier.isFinal(mo7743E());
    }

    @Override // p327h7.InterfaceC5542s
    /* JADX INFO: renamed from: l */
    public boolean mo7760l() {
        return Modifier.isStatic(mo7743E());
    }

    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: p */
    public boolean mo7690p() {
        return false;
    }

    public String toString() {
        return getClass().getName() + ": " + mo7781R();
    }

    @Override // p214X6.ReflectJavaAnnotationOwner
    /* JADX INFO: renamed from: y */
    public AnnotatedElement mo7691y() {
        Member memberMo7781R = mo7781R();
        Intrinsics.m19857d(memberMo7781R, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        return (AnnotatedElement) memberMo7781R;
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
