package p214X6;

import java.util.ArrayList;
import java.util.List;
import p327h7.annotationArguments3;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: X6.j, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaAnnotationArguments3 extends ReflectJavaAnnotationArguments implements annotationArguments3 {

    /* JADX INFO: renamed from: c */
    public final Object[] f6379c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectJavaAnnotationArguments3(Name2 name2, Object[] values) {
        super(name2, null);
        Intrinsics.m19859f(values, "values");
        this.f6379c = values;
    }

    @Override // p327h7.annotationArguments3
    /* JADX INFO: renamed from: e */
    public List<ReflectJavaAnnotationArguments> mo7738e() {
        Object[] objArr = this.f6379c;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            ReflectJavaAnnotationArguments.a aVar = ReflectJavaAnnotationArguments.f6376b;
            Intrinsics.m19856c(obj);
            arrayList.add(aVar.m7734a(obj, null));
        }
        return arrayList;
    }
}
