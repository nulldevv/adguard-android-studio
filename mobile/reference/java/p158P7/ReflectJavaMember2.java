package p158P7;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p098J7.Visibilities;
import p098J7.Visibility2;
import p138N7.JavaVisibilities;
import p138N7.JavaVisibilities2;
import p138N7.JavaVisibilities3;
import p258Z7.InterfaceC2672B;
import p258Z7.InterfaceC2675a;
import p258Z7.InterfaceC2691q;
import p334f7.Collections4;
import p334f7._Arrays;
import p334f7._Collections;
import p368i8.FqName;
import p368i8.Name2;
import p368i8.SpecialNames;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.t, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaMember.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ReflectJavaMember2 extends ReflectJavaElement implements ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner, InterfaceC2691q {
    @Override // p158P7.ReflectJavaModifierListOwner
    /* JADX INFO: renamed from: E */
    public int mo9754E() {
        return mo9792R().getModifiers();
    }

    @Override // p258Z7.InterfaceC2691q
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public ReflectJavaClass2 mo9801P() {
        Class<?> declaringClass = mo9792R().getDeclaringClass();
        Intrinsics3.m34266f(declaringClass, "getDeclaringClass(...)");
        return new ReflectJavaClass2(declaringClass);
    }

    /* JADX INFO: renamed from: R */
    public abstract Member mo9792R();

    /* JADX INFO: renamed from: S */
    public final List<InterfaceC2672B> m9803S(Type[] parameterTypes, Annotation[][] parameterAnnotations, boolean z9) throws IllegalAccessException, InvocationTargetException {
        String str;
        Intrinsics3.m34267g(parameterTypes, "parameterTypes");
        Intrinsics3.m34267g(parameterAnnotations, "parameterAnnotations");
        ArrayList arrayList = new ArrayList(parameterTypes.length);
        List<String> listM9727b = ReflectJavaMember.f8418a.m9727b(mo9792R());
        int size = listM9727b != null ? listM9727b.size() - parameterTypes.length : 0;
        int length = parameterTypes.length;
        int i10 = 0;
        while (i10 < length) {
            ReflectJavaType reflectJavaTypeM9814a = ReflectJavaType.f8459a.m9814a(parameterTypes[i10]);
            if (listM9727b != null) {
                str = (String) _Collections.m28217o0(listM9727b, i10 + size);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i10 + '+' + size + " (name=" + getName() + " type=" + reflectJavaTypeM9814a + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            arrayList.add(new ReflectJavaValueParameter(reflectJavaTypeM9814a, parameterAnnotations[i10], str, z9 && i10 == _Arrays.m28476M(parameterTypes)));
            i10++;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaMember2) && Intrinsics3.m34262b(mo9792R(), ((ReflectJavaMember2) obj).mo9792R());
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
        String name = mo9792R().getName();
        Name2 name2M29897j = name != null ? Name2.m29897j(name) : null;
        return name2M29897j == null ? SpecialNames.f33775b : name2M29897j;
    }

    @Override // p258Z7.InterfaceC2693s
    public Visibility2 getVisibility() {
        int iMo9754E = mo9754E();
        if (Modifier.isPublic(iMo9754E)) {
            return Visibilities.h.f5880c;
        }
        if (Modifier.isPrivate(iMo9754E)) {
            return Visibilities.e.f5877c;
        }
        if (Modifier.isProtected(iMo9754E)) {
            return Modifier.isStatic(iMo9754E) ? JavaVisibilities3.f7595c : JavaVisibilities2.f7594c;
        }
        return JavaVisibilities.f7593c;
    }

    public int hashCode() {
        return mo9792R().hashCode();
    }

    @Override // p258Z7.InterfaceC2693s
    public boolean isAbstract() {
        return Modifier.isAbstract(mo9754E());
    }

    @Override // p258Z7.InterfaceC2693s
    public boolean isFinal() {
        return Modifier.isFinal(mo9754E());
    }

    @Override // p258Z7.InterfaceC2693s
    /* JADX INFO: renamed from: l */
    public boolean mo9771l() {
        return Modifier.isStatic(mo9754E());
    }

    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: o */
    public boolean mo9701o() {
        return false;
    }

    public String toString() {
        return getClass().getName() + ": " + mo9792R();
    }

    @Override // p158P7.ReflectJavaAnnotationOwner
    /* JADX INFO: renamed from: y */
    public AnnotatedElement mo9702y() {
        Member memberMo9792R = mo9792R();
        Intrinsics3.m34265e(memberMo9792R, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        return (AnnotatedElement) memberMo9792R;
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
