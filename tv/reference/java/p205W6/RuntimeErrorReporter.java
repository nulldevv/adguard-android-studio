package p205W6;

import java.util.List;
import p044E7.ErrorReporter;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: W6.j, reason: use source file name */
/* JADX INFO: compiled from: RuntimeErrorReporter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class RuntimeErrorReporter implements ErrorReporter {

    /* JADX INFO: renamed from: b */
    public static final RuntimeErrorReporter f6141b = new RuntimeErrorReporter();

    @Override // p044E7.ErrorReporter
    /* JADX INFO: renamed from: a */
    public void mo1331a(ClassDescriptor descriptor, List<String> unresolvedSuperClasses) {
        Intrinsics.m19859f(descriptor, "descriptor");
        Intrinsics.m19859f(unresolvedSuperClasses, "unresolvedSuperClasses");
        throw new IllegalStateException("Incomplete hierarchy for class " + descriptor.getName() + ", unresolved classes " + unresolvedSuperClasses);
    }

    @Override // p044E7.ErrorReporter
    /* JADX INFO: renamed from: b */
    public void mo1332b(CallableMemberDescriptor descriptor) {
        Intrinsics.m19859f(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }
}
