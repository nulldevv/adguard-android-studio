package p158P7;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import p258Z7.InterfaceC2675a;
import p258Z7.annotationArguments;
import p368i8.ClassId;
import p368i8.Name2;
import p477s7.JvmClassMapping;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.e, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaAnnotation extends ReflectJavaElement implements InterfaceC2675a {

    /* JADX INFO: renamed from: a */
    public final Annotation f8428a;

    public ReflectJavaAnnotation(Annotation annotation) {
        Intrinsics3.m34267g(annotation, "annotation");
        this.f8428a = annotation;
    }

    /* JADX INFO: renamed from: Q */
    public final Annotation m9739Q() {
        return this.f8428a;
    }

    @Override // p258Z7.InterfaceC2675a
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public ReflectJavaClass2 mo9741a() {
        return new ReflectJavaClass2(JvmClassMapping.m37983b(JvmClassMapping.m37982a(this.f8428a)));
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaAnnotation) && this.f8428a == ((ReflectJavaAnnotation) obj).f8428a;
    }

    @Override // p258Z7.InterfaceC2675a
    public Collection<annotationArguments> getArguments() throws IllegalAccessException, InvocationTargetException {
        Method[] declaredMethods = JvmClassMapping.m37983b(JvmClassMapping.m37982a(this.f8428a)).getDeclaredMethods();
        Intrinsics3.m34266f(declaredMethods, "getDeclaredMethods(...)");
        ArrayList arrayList = new ArrayList(declaredMethods.length);
        for (Method method : declaredMethods) {
            ReflectJavaAnnotationArguments.a aVar = ReflectJavaAnnotationArguments.f8429b;
            Object objInvoke = method.invoke(this.f8428a, null);
            Intrinsics3.m34266f(objInvoke, "invoke(...)");
            arrayList.add(aVar.m9745a(objInvoke, Name2.m29897j(method.getName())));
        }
        return arrayList;
    }

    public int hashCode() {
        return System.identityHashCode(this.f8428a);
    }

    @Override // p258Z7.InterfaceC2675a
    /* JADX INFO: renamed from: j */
    public ClassId mo9742j() {
        return reflectClassUtil.m9730a(JvmClassMapping.m37983b(JvmClassMapping.m37982a(this.f8428a)));
    }

    @Override // p258Z7.InterfaceC2675a
    /* JADX INFO: renamed from: k */
    public boolean mo9743k() {
        return false;
    }

    public String toString() {
        return ReflectJavaAnnotation.class.getName() + ": " + this.f8428a;
    }

    @Override // p258Z7.InterfaceC2675a
    /* JADX INFO: renamed from: x */
    public boolean mo9744x() {
        return false;
    }
}
