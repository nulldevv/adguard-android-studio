package p029C8;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import p009A8.KotlinType2;
import p009A8.TypeConstructor;
import p019B8.KotlinTypeRefiner;
import p068G7.DefaultBuiltIns;
import p068G7.KotlinBuiltIns;
import p098J7.ClassifierDescriptor;
import p098J7.TypeParameterDescriptor;
import p334f7.Collections4;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C8.i, reason: use source file name */
/* JADX INFO: compiled from: ErrorTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: a */
    public final ErrorTypeKind f887a;

    /* JADX INFO: renamed from: b */
    public final String[] f888b;

    /* JADX INFO: renamed from: c */
    public final String f889c;

    public ErrorTypeConstructor(ErrorTypeKind kind, String... formatParams) {
        Intrinsics3.m34267g(kind, "kind");
        Intrinsics3.m34267g(formatParams, "formatParams");
        this.f887a = kind;
        this.f888b = formatParams;
        String debugText = ErrorEntity.ERROR_TYPE.getDebugText();
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics3.m34266f(str, "format(...)");
        String str2 = String.format(debugText, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics3.m34266f(str2, "format(...)");
        this.f889c = str2;
    }

    /* JADX INFO: renamed from: c */
    public final ErrorTypeKind m1466c() {
        return this.f887a;
    }

    /* JADX INFO: renamed from: d */
    public final String m1467d(int i10) {
        return this.f888b[i10];
    }

    @Override // p009A8.TypeConstructor
    public List<TypeParameterDescriptor> getParameters() {
        return Collections4.m28624m();
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: o */
    public KotlinBuiltIns mo287o() {
        return DefaultBuiltIns.f2688h.m3898a();
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: p */
    public Collection<KotlinType2> mo288p() {
        return Collections4.m28624m();
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: q */
    public TypeConstructor mo289q(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics3.m34267g(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: r */
    public ClassifierDescriptor mo290r() {
        return ErrorUtils.f890a.m1477h();
    }

    @Override // p009A8.TypeConstructor
    /* JADX INFO: renamed from: s */
    public boolean mo291s() {
        return false;
    }

    public String toString() {
        return this.f889c;
    }
}
