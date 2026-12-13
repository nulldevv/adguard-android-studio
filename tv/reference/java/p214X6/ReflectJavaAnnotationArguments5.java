package p214X6;

import p327h7.annotationArguments5;
import p417q7.ClassId;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.q, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaAnnotationArguments5 extends ReflectJavaAnnotationArguments implements annotationArguments5 {

    /* JADX INFO: renamed from: c */
    public final Enum<?> f6397c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectJavaAnnotationArguments5(Name2 name2, Enum<?> value) {
        super(name2, null);
        Intrinsics.m19859f(value, "value");
        this.f6397c = value;
    }

    @Override // p327h7.annotationArguments5
    /* JADX INFO: renamed from: b */
    public ClassId mo7784b() {
        Class<?> enclosingClass = this.f6397c.getClass();
        if (!enclosingClass.isEnum()) {
            enclosingClass = enclosingClass.getEnclosingClass();
        }
        Intrinsics.m19856c(enclosingClass);
        return reflectClassUtil.m7719a(enclosingClass);
    }

    @Override // p327h7.annotationArguments5
    /* JADX INFO: renamed from: d */
    public Name2 mo7785d() {
        return Name2.m23594j(this.f6397c.name());
    }
}
