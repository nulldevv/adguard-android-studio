package p214X6;

import p327h7.annotationArguments6;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.s, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaAnnotationArguments6 extends ReflectJavaAnnotationArguments implements annotationArguments6 {

    /* JADX INFO: renamed from: c */
    public final Object f6399c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectJavaAnnotationArguments6(Name2 name2, Object value) {
        super(name2, null);
        Intrinsics.m19859f(value, "value");
        this.f6399c = value;
    }

    @Override // p327h7.annotationArguments6
    public Object getValue() {
        return this.f6399c;
    }
}
