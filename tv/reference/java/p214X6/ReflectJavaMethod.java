package p214X6;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.List;
import p327h7.InterfaceC5521B;
import p327h7.InterfaceC5541r;
import p327h7.annotationArguments;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.u, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaMethod.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaMethod extends ReflectJavaMember2 implements InterfaceC5541r {

    /* JADX INFO: renamed from: a */
    public final Method f6400a;

    public ReflectJavaMethod(Method member) {
        Intrinsics.m19859f(member, "member");
        this.f6400a = member;
    }

    @Override // p327h7.InterfaceC5541r
    /* JADX INFO: renamed from: L */
    public boolean mo7793L() {
        return mo7797u() != null;
    }

    @Override // p214X6.ReflectJavaMember2
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public Method mo7781R() {
        return this.f6400a;
    }

    @Override // p327h7.InterfaceC5541r
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public ReflectJavaType getReturnType() {
        ReflectJavaType.a aVar = ReflectJavaType.f6406a;
        Type genericReturnType = mo7781R().getGenericReturnType();
        Intrinsics.m19858e(genericReturnType, "getGenericReturnType(...)");
        return aVar.m7803a(genericReturnType);
    }

    @Override // p327h7.InterfaceC5549z
    public List<ReflectJavaTypeParameter> getTypeParameters() {
        TypeVariable<Method>[] typeParameters = mo7781R().getTypeParameters();
        Intrinsics.m19858e(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Method> typeVariable : typeParameters) {
            arrayList.add(new ReflectJavaTypeParameter(typeVariable));
        }
        return arrayList;
    }

    @Override // p327h7.InterfaceC5541r
    /* JADX INFO: renamed from: i */
    public List<InterfaceC5521B> mo7796i() {
        Type[] genericParameterTypes = mo7781R().getGenericParameterTypes();
        Intrinsics.m19858e(genericParameterTypes, "getGenericParameterTypes(...)");
        Annotation[][] parameterAnnotations = mo7781R().getParameterAnnotations();
        Intrinsics.m19858e(parameterAnnotations, "getParameterAnnotations(...)");
        return m7792S(genericParameterTypes, parameterAnnotations, mo7781R().isVarArgs());
    }

    @Override // p327h7.InterfaceC5541r
    /* JADX INFO: renamed from: u */
    public annotationArguments mo7797u() {
        Object defaultValue = mo7781R().getDefaultValue();
        if (defaultValue != null) {
            return ReflectJavaAnnotationArguments.f6376b.m7734a(defaultValue, null);
        }
        return null;
    }
}
