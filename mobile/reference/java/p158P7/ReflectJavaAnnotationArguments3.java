package p158P7;

import java.util.ArrayList;
import java.util.List;
import p258Z7.annotationArguments3;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P7.j, reason: use source file name */
/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ReflectJavaAnnotationArguments3 extends ReflectJavaAnnotationArguments implements annotationArguments3 {

    /* JADX INFO: renamed from: c */
    public final Object[] f8432c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReflectJavaAnnotationArguments3(Name2 name2, Object[] values) {
        super(name2, null);
        Intrinsics3.m34267g(values, "values");
        this.f8432c = values;
    }

    @Override // p258Z7.annotationArguments3
    /* JADX INFO: renamed from: e */
    public List<ReflectJavaAnnotationArguments> mo9749e() {
        Object[] objArr = this.f8432c;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            ReflectJavaAnnotationArguments.a aVar = ReflectJavaAnnotationArguments.f8429b;
            Intrinsics3.m34264d(obj);
            arrayList.add(aVar.m9745a(obj, null));
        }
        return arrayList;
    }
}
