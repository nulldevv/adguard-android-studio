package p148O7;

import java.util.List;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;
import p522w8.ErrorReporter;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: O7.j, reason: use source file name */
/* JADX INFO: compiled from: RuntimeErrorReporter.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class RuntimeErrorReporter implements ErrorReporter {

    /* JADX INFO: renamed from: b */
    public static final RuntimeErrorReporter f7971b = new RuntimeErrorReporter();

    @Override // p522w8.ErrorReporter
    /* JADX INFO: renamed from: a */
    public void mo9318a(ClassDescriptor descriptor, List<String> unresolvedSuperClasses) {
        Intrinsics3.m34267g(descriptor, "descriptor");
        Intrinsics3.m34267g(unresolvedSuperClasses, "unresolvedSuperClasses");
        throw new IllegalStateException("Incomplete hierarchy for class " + descriptor.getName() + ", unresolved classes " + unresolvedSuperClasses);
    }

    @Override // p522w8.ErrorReporter
    /* JADX INFO: renamed from: b */
    public void mo9319b(CallableMemberDescriptor descriptor) {
        Intrinsics3.m34267g(descriptor, "descriptor");
        throw new IllegalStateException("Cannot infer visibility for " + descriptor);
    }
}
