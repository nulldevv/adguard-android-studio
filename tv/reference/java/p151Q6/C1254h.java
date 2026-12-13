package p151Q6;

import p160R6.ClassDescriptor;
import p170S7.DFS;

/* JADX INFO: renamed from: Q6.h */
/* JADX INFO: loaded from: classes3.dex */
public class C1254h implements DFS.c {

    /* JADX INFO: renamed from: a */
    public final JvmBuiltInsCustomizer2 f4926a;

    public C1254h(JvmBuiltInsCustomizer2 jvmBuiltInsCustomizer2) {
        this.f4926a = jvmBuiltInsCustomizer2;
    }

    @Override // p170S7.DFS.c
    /* JADX INFO: renamed from: a */
    public Iterable mo5575a(Object obj) {
        return JvmBuiltInsCustomizer2.m5582s(this.f4926a, (ClassDescriptor) obj);
    }
}
