package p188S7;

import p208U7.JavaClassDescriptor;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.q, reason: use source file name */
/* JADX INFO: compiled from: JavaClassesTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface JavaClassesTracker {

    /* JADX INFO: renamed from: S7.q$a */
    /* JADX INFO: compiled from: JavaClassesTracker.kt */
    public static final class a implements JavaClassesTracker {

        /* JADX INFO: renamed from: a */
        public static final a f9511a = new a();

        @Override // p188S7.JavaClassesTracker
        /* JADX INFO: renamed from: a */
        public void mo10984a(JavaClassDescriptor classDescriptor) {
            Intrinsics3.m34267g(classDescriptor, "classDescriptor");
        }
    }

    /* JADX INFO: renamed from: a */
    void mo10984a(JavaClassDescriptor javaClassDescriptor);
}
