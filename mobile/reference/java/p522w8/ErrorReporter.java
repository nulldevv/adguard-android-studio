package p522w8;

import java.util.List;
import p098J7.CallableMemberDescriptor;
import p098J7.ClassDescriptor;

/* JADX INFO: renamed from: w8.r, reason: use source file name */
/* JADX INFO: compiled from: ErrorReporter.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ErrorReporter {

    /* JADX INFO: renamed from: a */
    public static final ErrorReporter f41642a = new a();

    /* JADX INFO: renamed from: w8.r$a */
    /* JADX INFO: compiled from: ErrorReporter.java */
    public static class a implements ErrorReporter {
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m39694c(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "unresolvedSuperClasses";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (i10 != 2) {
                objArr[2] = "reportIncompleteHierarchy";
            } else {
                objArr[2] = "reportCannotInferVisibility";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p522w8.ErrorReporter
        /* JADX INFO: renamed from: a */
        public void mo9318a(ClassDescriptor classDescriptor, List<String> list) {
            if (classDescriptor == null) {
                m39694c(0);
            }
            if (list == null) {
                m39694c(1);
            }
        }

        @Override // p522w8.ErrorReporter
        /* JADX INFO: renamed from: b */
        public void mo9319b(CallableMemberDescriptor callableMemberDescriptor) {
            if (callableMemberDescriptor == null) {
                m39694c(2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo9318a(ClassDescriptor classDescriptor, List<String> list);

    /* JADX INFO: renamed from: b */
    void mo9319b(CallableMemberDescriptor callableMemberDescriptor);
}
