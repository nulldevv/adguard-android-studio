package p044E7;

import java.util.List;
import p160R6.CallableMemberDescriptor;
import p160R6.ClassDescriptor;

/* JADX INFO: renamed from: E7.r, reason: use source file name */
/* JADX INFO: compiled from: ErrorReporter.java */
/* JADX INFO: loaded from: classes3.dex */
public interface ErrorReporter {

    /* JADX INFO: renamed from: a */
    public static final ErrorReporter f1100a = new a();

    /* JADX INFO: renamed from: E7.r$a */
    /* JADX INFO: compiled from: ErrorReporter.java */
    public static class a implements ErrorReporter {
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m1333c(int i9) {
            Object[] objArr = new Object[3];
            if (i9 != 1) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "unresolvedSuperClasses";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (i9 != 2) {
                objArr[2] = "reportIncompleteHierarchy";
            } else {
                objArr[2] = "reportCannotInferVisibility";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p044E7.ErrorReporter
        /* JADX INFO: renamed from: a */
        public void mo1331a(ClassDescriptor classDescriptor, List<String> list) {
            if (classDescriptor == null) {
                m1333c(0);
            }
            if (list == null) {
                m1333c(1);
            }
        }

        @Override // p044E7.ErrorReporter
        /* JADX INFO: renamed from: b */
        public void mo1332b(CallableMemberDescriptor callableMemberDescriptor) {
            if (callableMemberDescriptor == null) {
                m1333c(2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void mo1331a(ClassDescriptor classDescriptor, List<String> list);

    /* JADX INFO: renamed from: b */
    void mo1332b(CallableMemberDescriptor callableMemberDescriptor);
}
