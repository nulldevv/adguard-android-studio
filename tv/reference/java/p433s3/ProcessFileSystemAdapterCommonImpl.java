package p433s3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.List;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.f, reason: use source file name */
/* JADX INFO: compiled from: ProcessFileSystemAdapterCommonImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0012\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m19802d2 = {"Ls3/f;", "Ls3/d;", "Lo3/a;", "adapter", "<init>", "(Lo3/a;)V", "Lo3/c;", "url", "", "g", "(Lo3/c;)Ljava/lang/String;", "", "p", "(Lo3/c;)Ljava/util/List;", "content", "", "l", "(Lo3/c;Ljava/lang/String;)Z", "", "o", "(Lo3/c;[B)Z", "n", "(Lo3/c;)Lo3/c;", IntegerTokenConverter.CONVERTER_KEY, "m", "(Lo3/c;)Z", "r", "q", "()Lo3/c;", "absolutePath", "j", "(Ljava/lang/String;)Lo3/c;", "a", "Lo3/a;", "u", "()Lo3/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class ProcessFileSystemAdapterCommonImpl implements ProcessFileSystemAdapter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC6790a adapter;

    public ProcessFileSystemAdapterCommonImpl(InterfaceC6790a adapter) {
        Intrinsics.m19859f(adapter, "adapter");
        this.adapter = adapter;
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: g */
    public String mo18824g(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return this.adapter.mo18824g(url);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: i */
    public InterfaceC6792c mo18825i(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return this.adapter.mo18825i(url);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: j */
    public InterfaceC6792c mo18826j(String absolutePath) {
        Intrinsics.m19859f(absolutePath, "absolutePath");
        return this.adapter.mo18826j(absolutePath);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: l */
    public boolean mo18827l(InterfaceC6792c url, String content) {
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(content, "content");
        return this.adapter.mo18827l(url, content);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: m */
    public boolean mo18828m(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return this.adapter.mo18828m(url);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: n */
    public InterfaceC6792c mo18829n(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return this.adapter.mo18829n(url);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: o */
    public boolean mo18830o(InterfaceC6792c url, byte[] content) {
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(content, "content");
        return this.adapter.mo18830o(url, content);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: p */
    public List<String> mo18831p(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return this.adapter.mo18831p(url);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: q */
    public InterfaceC6792c mo18832q() {
        return this.adapter.mo18832q();
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: r */
    public boolean mo18833r(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return this.adapter.mo18833r(url);
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final InterfaceC6790a getAdapter() {
        return this.adapter;
    }
}
