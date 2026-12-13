package p497y7;

import p160R6.CallableMemberDescriptor;
import p170S7.DFS;

/* JADX INFO: renamed from: y7.b */
/* JADX INFO: loaded from: classes3.dex */
public class C7595b implements DFS.c {

    /* JADX INFO: renamed from: a */
    public final boolean f21863a;

    public C7595b(boolean z9) {
        this.f21863a = z9;
    }

    @Override // p170S7.DFS.c
    /* JADX INFO: renamed from: a */
    public Iterable mo5575a(Object obj) {
        return DescriptorUtils2.m26259g(this.f21863a, (CallableMemberDescriptor) obj);
    }
}
