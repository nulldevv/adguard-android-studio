package p337i7;

import java.util.Iterator;
import p169S6.AnnotationDescriptor;
import p169S6.Annotations3;
import p386n6.Collections5;
import p417q7.FqName;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i7.c, reason: use source file name */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class typeEnhancement2 implements Annotations3 {

    /* JADX INFO: renamed from: e */
    public final FqName f13951e;

    public typeEnhancement2(FqName fqNameToMatch) {
        Intrinsics.m19859f(fqNameToMatch, "fqNameToMatch");
        this.f13951e = fqNameToMatch;
    }

    @Override // p169S6.Annotations3
    /* JADX INFO: renamed from: T */
    public boolean mo1765T(FqName fqName) {
        return Annotations3.b.m6147b(this, fqName);
    }

    @Override // p169S6.Annotations3
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public typeEnhancement mo1766f(FqName fqName) {
        Intrinsics.m19859f(fqName, "fqName");
        if (Intrinsics.m19854a(fqName, this.f13951e)) {
            return typeEnhancement.f13950a;
        }
        return null;
    }

    @Override // p169S6.Annotations3
    public boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return Collections5.m22325m().iterator();
    }
}
