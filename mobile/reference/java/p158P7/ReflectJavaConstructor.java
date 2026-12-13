package p158P7;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import p258Z7.InterfaceC2672B;
import p258Z7.InterfaceC2685k;
import p334f7.Collections4;
import p334f7._ArraysJvm;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.o, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaConstructor extends ReflectJavaMember2 implements InterfaceC2685k {

    /* JADX INFO: renamed from: a */
    public final Constructor<?> f8449a;

    public ReflectJavaConstructor(Constructor<?> member) {
        Intrinsics3.m34267g(member, "member");
        this.f8449a = member;
    }

    @Override // p158P7.ReflectJavaMember2
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public Constructor<?> mo9792R() {
        return this.f8449a;
    }

    @Override // p258Z7.InterfaceC2700z
    public List<ReflectJavaTypeParameter> getTypeParameters() {
        TypeVariable<Constructor<?>>[] typeParameters = mo9792R().getTypeParameters();
        Intrinsics3.m34266f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Constructor<?>> typeVariable : typeParameters) {
            arrayList.add(new ReflectJavaTypeParameter(typeVariable));
        }
        return arrayList;
    }

    @Override // p258Z7.InterfaceC2685k
    /* JADX INFO: renamed from: i */
    public List<InterfaceC2672B> mo9794i() {
        Type[] genericParameterTypes = mo9792R().getGenericParameterTypes();
        Intrinsics3.m34264d(genericParameterTypes);
        if (genericParameterTypes.length == 0) {
            return Collections4.m28624m();
        }
        Class<?> declaringClass = mo9792R().getDeclaringClass();
        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
            genericParameterTypes = (Type[]) _ArraysJvm.m28436l(genericParameterTypes, 1, genericParameterTypes.length);
        }
        Annotation[][] parameterAnnotations = mo9792R().getParameterAnnotations();
        if (parameterAnnotations.length < genericParameterTypes.length) {
            throw new IllegalStateException("Illegal generic signature: " + mo9792R());
        }
        if (parameterAnnotations.length > genericParameterTypes.length) {
            Intrinsics3.m34264d(parameterAnnotations);
            parameterAnnotations = (Annotation[][]) _ArraysJvm.m28436l(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
        }
        Intrinsics3.m34264d(genericParameterTypes);
        Intrinsics3.m34264d(parameterAnnotations);
        return m9803S(genericParameterTypes, parameterAnnotations, mo9792R().isVarArgs());
    }
}
