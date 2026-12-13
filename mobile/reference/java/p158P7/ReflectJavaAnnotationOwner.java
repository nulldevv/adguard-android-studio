package p158P7;

import java.lang.reflect.AnnotatedElement;
import java.util.List;
import p258Z7.InterfaceC2678d;
import p368i8.FqName;

/* JADX INFO: renamed from: P7.h, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ReflectJavaAnnotationOwner extends InterfaceC2678d {
    @Override // p258Z7.InterfaceC2678d
    /* JADX INFO: renamed from: f */
    ReflectJavaAnnotation mo9700f(FqName fqName);

    @Override // p258Z7.InterfaceC2678d
    List<ReflectJavaAnnotation> getAnnotations();

    /* JADX INFO: renamed from: y */
    AnnotatedElement mo9702y();
}
