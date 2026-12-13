package p158P7;

import p258Z7.annotationArguments4;
import p258Z7.javaTypes6;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.m, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaAnnotationArguments4 extends ReflectJavaAnnotationArguments implements annotationArguments4 {

    /* JADX INFO: renamed from: c */
    public final Class<?> f8446c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectJavaAnnotationArguments4(Name2 name2, Class<?> klass) {
        super(name2, null);
        Intrinsics3.m34267g(klass, "klass");
        this.f8446c = klass;
    }

    @Override // p258Z7.annotationArguments4
    /* JADX INFO: renamed from: c */
    public javaTypes6 mo9786c() {
        return ReflectJavaType.f8459a.m9814a(this.f8446c);
    }
}
