package p214X6;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import p327h7.InterfaceC5521B;
import p327h7.InterfaceC5534k;
import p386n6.Collections5;
import p386n6._ArraysJvm;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.o, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaConstructor extends ReflectJavaMember2 implements InterfaceC5534k {

    /* JADX INFO: renamed from: a */
    public final Constructor<?> f6396a;

    public ReflectJavaConstructor(Constructor<?> member) {
        Intrinsics.m19859f(member, "member");
        this.f6396a = member;
    }

    @Override // p214X6.ReflectJavaMember2
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public Constructor<?> mo7781R() {
        return this.f6396a;
    }

    @Override // p327h7.InterfaceC5549z
    public List<ReflectJavaTypeParameter> getTypeParameters() {
        TypeVariable<Constructor<?>>[] typeParameters = mo7781R().getTypeParameters();
        Intrinsics.m19858e(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Constructor<?>> typeVariable : typeParameters) {
            arrayList.add(new ReflectJavaTypeParameter(typeVariable));
        }
        return arrayList;
    }

    @Override // p327h7.InterfaceC5534k
    /* JADX INFO: renamed from: i */
    public List<InterfaceC5521B> mo7783i() {
        Type[] genericParameterTypes = mo7781R().getGenericParameterTypes();
        Intrinsics.m19856c(genericParameterTypes);
        if (genericParameterTypes.length == 0) {
            return Collections5.m22325m();
        }
        Class<?> declaringClass = mo7781R().getDeclaringClass();
        if (declaringClass.getDeclaringClass() != null && !Modifier.isStatic(declaringClass.getModifiers())) {
            genericParameterTypes = (Type[]) _ArraysJvm.m22142l(genericParameterTypes, 1, genericParameterTypes.length);
        }
        Annotation[][] parameterAnnotations = mo7781R().getParameterAnnotations();
        if (parameterAnnotations.length < genericParameterTypes.length) {
            throw new IllegalStateException("Illegal generic signature: " + mo7781R());
        }
        if (parameterAnnotations.length > genericParameterTypes.length) {
            Intrinsics.m19856c(parameterAnnotations);
            parameterAnnotations = (Annotation[][]) _ArraysJvm.m22142l(parameterAnnotations, parameterAnnotations.length - genericParameterTypes.length, parameterAnnotations.length);
        }
        Intrinsics.m19856c(genericParameterTypes);
        Intrinsics.m19856c(parameterAnnotations);
        return m7792S(genericParameterTypes, parameterAnnotations, mo7781R().isVarArgs());
    }
}
