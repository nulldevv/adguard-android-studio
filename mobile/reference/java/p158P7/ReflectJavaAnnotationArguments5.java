package p158P7;

import p258Z7.annotationArguments5;
import p368i8.ClassId;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.q, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaAnnotationArguments5 extends ReflectJavaAnnotationArguments implements annotationArguments5 {

    /* JADX INFO: renamed from: c */
    public final Enum<?> f8450c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectJavaAnnotationArguments5(Name2 name2, Enum<?> value) {
        super(name2, null);
        Intrinsics3.m34267g(value, "value");
        this.f8450c = value;
    }

    @Override // p258Z7.annotationArguments5
    /* JADX INFO: renamed from: b */
    public ClassId mo9795b() {
        Class<?> enclosingClass = this.f8450c.getClass();
        if (!enclosingClass.isEnum()) {
            enclosingClass = enclosingClass.getEnclosingClass();
        }
        Intrinsics3.m34264d(enclosingClass);
        return reflectClassUtil.m9730a(enclosingClass);
    }

    @Override // p258Z7.annotationArguments5
    /* JADX INFO: renamed from: d */
    public Name2 mo9796d() {
        return Name2.m29897j(this.f8450c.name());
    }
}
