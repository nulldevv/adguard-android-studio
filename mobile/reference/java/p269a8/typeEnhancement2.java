package p269a8;

import java.util.Iterator;
import p108K7.AnnotationDescriptor;
import p108K7.Annotations3;
import p334f7.Collections4;
import p368i8.FqName;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: a8.c, reason: use source file name */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeEnhancement2 implements Annotations3 {

    /* JADX INFO: renamed from: e */
    public final FqName f12944e;

    public typeEnhancement2(FqName fqNameToMatch) {
        Intrinsics3.m34267g(fqNameToMatch, "fqNameToMatch");
        this.f12944e = fqNameToMatch;
    }

    @Override // p108K7.Annotations3
    /* JADX INFO: renamed from: E0 */
    public boolean mo7215E0(FqName fqName) {
        return Annotations3.b.m7221b(this, fqName);
    }

    @Override // p108K7.Annotations3
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public typeEnhancement mo7216f(FqName fqName) {
        Intrinsics3.m34267g(fqName, "fqName");
        if (Intrinsics3.m34262b(fqName, this.f12944e)) {
            return typeEnhancement.f12943a;
        }
        return null;
    }

    @Override // p108K7.Annotations3
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return Collections4.m28624m().iterator();
    }
}
