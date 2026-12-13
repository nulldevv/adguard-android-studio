package p158P7;

import p258Z7.annotationArguments6;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.s, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaAnnotationArguments6 extends ReflectJavaAnnotationArguments implements annotationArguments6 {

    /* JADX INFO: renamed from: c */
    public final Object f8452c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectJavaAnnotationArguments6(Name2 name2, Object value) {
        super(name2, null);
        Intrinsics3.m34267g(value, "value");
        this.f8452c = value;
    }

    @Override // p258Z7.annotationArguments6
    public Object getValue() {
        return this.f8452c;
    }
}
