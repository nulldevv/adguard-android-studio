package p214X6;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import p007A6.JvmClassMapping;
import p327h7.InterfaceC5524a;
import p327h7.annotationArguments;
import p417q7.ClassId;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.e, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaAnnotation extends ReflectJavaElement implements InterfaceC5524a {

    /* JADX INFO: renamed from: a */
    public final Annotation f6375a;

    public ReflectJavaAnnotation(Annotation annotation) {
        Intrinsics.m19859f(annotation, "annotation");
        this.f6375a = annotation;
    }

    /* JADX INFO: renamed from: Q */
    public final Annotation m7728Q() {
        return this.f6375a;
    }

    @Override // p327h7.InterfaceC5524a
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public ReflectJavaClass2 mo7730a() {
        return new ReflectJavaClass2(JvmClassMapping.m219b(JvmClassMapping.m218a(this.f6375a)));
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaAnnotation) && this.f6375a == ((ReflectJavaAnnotation) obj).f6375a;
    }

    @Override // p327h7.InterfaceC5524a
    public Collection<annotationArguments> getArguments() throws IllegalAccessException, InvocationTargetException {
        Method[] declaredMethods = JvmClassMapping.m219b(JvmClassMapping.m218a(this.f6375a)).getDeclaredMethods();
        Intrinsics.m19858e(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            ReflectJavaAnnotationArguments.a aVar = ReflectJavaAnnotationArguments.f6376b;
            Object objInvoke = method.invoke(this.f6375a, null);
            Intrinsics.m19858e(objInvoke, "invoke(...)");
            arrayList.add(aVar.m7734a(objInvoke, Name2.m23594j(method.getName())));
        }
        return arrayList;
    }

    public int hashCode() {
        return System.identityHashCode(this.f6375a);
    }

    @Override // p327h7.InterfaceC5524a
    /* JADX INFO: renamed from: j */
    public ClassId mo7731j() {
        return reflectClassUtil.m7719a(JvmClassMapping.m219b(JvmClassMapping.m218a(this.f6375a)));
    }

    @Override // p327h7.InterfaceC5524a
    /* JADX INFO: renamed from: k */
    public boolean mo7732k() {
        return false;
    }

    public String toString() {
        return ReflectJavaAnnotation.class.getName() + ": " + this.f6375a;
    }

    @Override // p327h7.InterfaceC5524a
    /* JADX INFO: renamed from: x */
    public boolean mo7733x() {
        return false;
    }
}
