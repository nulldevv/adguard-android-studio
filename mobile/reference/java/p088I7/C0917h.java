package p088I7;

import p098J7.ClassDescriptor;
import p109K8.DFS;

/* JADX INFO: renamed from: I7.h */
/* JADX INFO: loaded from: classes3.dex */
public class C0917h implements DFS.c {

    /* JADX INFO: renamed from: a */
    public final JvmBuiltInsCustomizer2 f5495a;

    public C0917h(JvmBuiltInsCustomizer2 jvmBuiltInsCustomizer2) {
        this.f5495a = jvmBuiltInsCustomizer2;
    }

    @Override // p109K8.DFS.c
    /* JADX INFO: renamed from: a */
    public Iterable mo6424a(Object obj) {
        return JvmBuiltInsCustomizer2.m6431s(this.f5495a, (ClassDescriptor) obj);
    }
}
