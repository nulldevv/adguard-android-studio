package p441p4;

import java.util.List;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: p4.f, reason: use source file name */
/* JADX INFO: compiled from: ProcessFileSystemAdapterCommonImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0012\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m34209d2 = {"Lp4/f;", "Lp4/d;", "Ll4/c;", "adapter", "<init>", "(Ll4/c;)V", "Ll4/e;", "url", "", "p", "(Ll4/e;)Ljava/lang/String;", "", "t", "(Ll4/e;)Ljava/util/List;", "content", "", "j", "(Ll4/e;Ljava/lang/String;)Z", "", "h", "(Ll4/e;[B)Z", "f", "(Ll4/e;)Ll4/e;", "g", "m", "(Ll4/e;)Z", "o", "s", "()Ll4/e;", "absolutePath", "k", "(Ljava/lang/String;)Ll4/e;", "a", "Ll4/c;", "w", "()Ll4/c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class ProcessFileSystemAdapterCommonImpl implements ProcessFileSystemAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9494c adapter;

    public ProcessFileSystemAdapterCommonImpl(InterfaceC9494c adapter) {
        Intrinsics3.m34267g(adapter, "adapter");
        this.adapter = adapter;
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: f */
    public InterfaceC9496e mo9409f(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.adapter.mo9409f(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: g */
    public InterfaceC9496e mo9410g(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.adapter.mo9410g(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: h */
    public boolean mo9411h(InterfaceC9496e url, byte[] content) {
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(content, "content");
        return this.adapter.mo9411h(url, content);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: j */
    public boolean mo9413j(InterfaceC9496e url, String content) {
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(content, "content");
        return this.adapter.mo9413j(url, content);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: k */
    public InterfaceC9496e mo9414k(String absolutePath) {
        Intrinsics3.m34267g(absolutePath, "absolutePath");
        return this.adapter.mo9414k(absolutePath);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: m */
    public boolean mo9416m(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.adapter.mo9416m(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: o */
    public boolean mo9418o(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.adapter.mo9418o(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: p */
    public String mo9419p(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.adapter.mo9419p(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: s */
    public InterfaceC9496e getVirtualRootDir() {
        return this.adapter.getVirtualRootDir();
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: t */
    public List<String> mo9423t(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.adapter.mo9423t(url);
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final InterfaceC9494c getAdapter() {
        return this.adapter;
    }
}
