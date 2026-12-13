package p242a7;

import p266c7.JavaClassDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.q, reason: use source file name */
/* JADX INFO: compiled from: JavaClassesTracker.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface JavaClassesTracker {

    /* JADX INFO: renamed from: a7.q$a */
    /* JADX INFO: compiled from: JavaClassesTracker.kt */
    public static final class a implements JavaClassesTracker {

        /* JADX INFO: renamed from: a */
        public static final a f7075a = new a();

        @Override // p242a7.JavaClassesTracker
        /* JADX INFO: renamed from: a */
        public void mo8855a(JavaClassDescriptor classDescriptor) {
            Intrinsics.m19859f(classDescriptor, "classDescriptor");
        }
    }

    /* JADX INFO: renamed from: a */
    void mo8855a(JavaClassDescriptor javaClassDescriptor);
}
