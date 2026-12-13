package p158P7;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import p258Z7.InterfaceC2672B;
import p258Z7.InterfaceC2692r;
import p258Z7.annotationArguments;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.u, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaMethod.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaMethod extends ReflectJavaMember2 implements InterfaceC2692r {

    /* JADX INFO: renamed from: a */
    public final Method f8453a;

    public ReflectJavaMethod(Method member) {
        Intrinsics3.m34267g(member, "member");
        this.f8453a = member;
    }

    @Override // p258Z7.InterfaceC2692r
    /* JADX INFO: renamed from: L */
    public boolean mo9804L() {
        return mo9808u() != null;
    }

    @Override // p158P7.ReflectJavaMember2
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public Method mo9792R() {
        return this.f8453a;
    }

    @Override // p258Z7.InterfaceC2692r
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType getReturnType() {
        ReflectJavaType.a aVar = ReflectJavaType.f8459a;
        Type genericReturnType = mo9792R().getGenericReturnType();
        Intrinsics3.m34266f(genericReturnType, "getGenericReturnType(...)");
        return aVar.m9814a(genericReturnType);
    }

    @Override // p258Z7.InterfaceC2700z
    public List<ReflectJavaTypeParameter> getTypeParameters() {
        TypeVariable<Method>[] typeParameters = mo9792R().getTypeParameters();
        Intrinsics3.m34266f(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new ReflectJavaTypeParameter(typeVariable));
        }
        return arrayList;
    }

    @Override // p258Z7.InterfaceC2692r
    /* JADX INFO: renamed from: i */
    public List<InterfaceC2672B> mo9807i() {
        Type[] genericParameterTypes = mo9792R().getGenericParameterTypes();
        Intrinsics3.m34266f(genericParameterTypes, "getGenericParameterTypes(...)");
        Annotation[][] parameterAnnotations = mo9792R().getParameterAnnotations();
        Intrinsics3.m34266f(parameterAnnotations, "getParameterAnnotations(...)");
        return m9803S(genericParameterTypes, parameterAnnotations, mo9792R().isVarArgs());
    }

    @Override // p258Z7.InterfaceC2692r
    /* JADX INFO: renamed from: u */
    public annotationArguments mo9808u() {
        Object defaultValue = mo9792R().getDefaultValue();
        if (defaultValue != null) {
            return ReflectJavaAnnotationArguments.f8429b.m9745a(defaultValue, null);
        }
        return null;
    }
}
