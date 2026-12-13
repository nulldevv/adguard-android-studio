package p214X6;

import java.lang.reflect.AnnotatedElement;
import java.util.List;
import p327h7.InterfaceC5527d;
import p417q7.FqName;

/* JADX INFO: renamed from: X6.h, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationOwner.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface ReflectJavaAnnotationOwner extends InterfaceC5527d {
    @Override // p327h7.InterfaceC5527d
    /* JADX INFO: renamed from: f */
    ReflectJavaAnnotation mo7689f(FqName fqName);

    @Override // p327h7.InterfaceC5527d
    List<ReflectJavaAnnotation> getAnnotations();

    /* JADX INFO: renamed from: y */
    AnnotatedElement mo7691y();
}
