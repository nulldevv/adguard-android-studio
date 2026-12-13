package p098K7;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import p080I7.KotlinType2;
import p080I7.TypeConstructor;
import p089J7.KotlinTypeRefiner;
import p133O6.DefaultBuiltIns;
import p133O6.KotlinBuiltIns;
import p160R6.ClassifierDescriptor;
import p160R6.TypeParameterDescriptor;
import p386n6.Collections5;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K7.i, reason: use source file name */
/* JADX INFO: compiled from: ErrorTypeConstructor.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ErrorTypeConstructor implements TypeConstructor {

    /* JADX INFO: renamed from: a */
    public final ErrorTypeKind f2800a;

    /* JADX INFO: renamed from: b */
    public final String[] f2801b;

    /* JADX INFO: renamed from: c */
    public final String f2802c;

    public ErrorTypeConstructor(ErrorTypeKind kind, String... formatParams) {
        Intrinsics.m19859f(kind, "kind");
        Intrinsics.m19859f(formatParams, "formatParams");
        this.f2800a = kind;
        this.f2801b = formatParams;
        String debugText = ErrorEntity.ERROR_TYPE.getDebugText();
        String debugMessage = kind.getDebugMessage();
        Object[] objArrCopyOf = Arrays.copyOf(formatParams, formatParams.length);
        String str = String.format(debugMessage, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.m19858e(str, "format(...)");
        String str2 = String.format(debugText, Arrays.copyOf(new Object[]{str}, 1));
        Intrinsics.m19858e(str2, "format(...)");
        this.f2802c = str2;
    }

    /* JADX INFO: renamed from: c */
    public final ErrorTypeKind m3451c() {
        return this.f2800a;
    }

    /* JADX INFO: renamed from: d */
    public final String m3452d(int i9) {
        return this.f2801b[i9];
    }

    @Override // p080I7.TypeConstructor
    public List<TypeParameterDescriptor> getParameters() {
        return Collections5.m22325m();
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: n */
    public KotlinBuiltIns mo2519n() {
        return DefaultBuiltIns.f4022h.m4839a();
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: o */
    public Collection<KotlinType2> mo2520o() {
        return Collections5.m22325m();
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: p */
    public TypeConstructor mo2521p(KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.m19859f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: q */
    public ClassifierDescriptor mo1839w() {
        return ErrorUtils.f2803a.m3462h();
    }

    @Override // p080I7.TypeConstructor
    /* JADX INFO: renamed from: r */
    public boolean mo1838r() {
        return false;
    }

    public String toString() {
        return this.f2802c;
    }
}
