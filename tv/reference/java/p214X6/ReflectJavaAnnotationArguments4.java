package p214X6;

import p327h7.annotationArguments4;
import p327h7.javaTypes6;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.m, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaAnnotationArguments4 extends ReflectJavaAnnotationArguments implements annotationArguments4 {

    /* JADX INFO: renamed from: c */
    public final Class<?> f6393c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectJavaAnnotationArguments4(Name2 name2, Class<?> klass) {
        super(name2, null);
        Intrinsics.m19859f(klass, "klass");
        this.f6393c = klass;
    }

    @Override // p327h7.annotationArguments4
    /* JADX INFO: renamed from: c */
    public javaTypes6 mo7775c() {
        return ReflectJavaType.f6406a.m7803a(this.f6393c);
    }
}
