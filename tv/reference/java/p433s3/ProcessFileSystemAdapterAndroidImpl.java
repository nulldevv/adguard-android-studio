package p433s3;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.e, reason: use source file name */
/* JADX INFO: compiled from: ProcessFileSystemAdapterAndroidImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00182\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\bJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\bJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m19802d2 = {"Ls3/e;", "Ls3/f;", "Lo3/a;", "adapter", "<init>", "(Lo3/a;)V", "Lo3/c;", "a", "()Lo3/c;", "Landroid/net/Uri;", "uri", "Ljava/io/OutputStream;", "s", "(Landroid/net/Uri;)Ljava/io/OutputStream;", "Ljava/io/InputStream;", DateTokenConverter.CONVERTER_KEY, "(Landroid/net/Uri;)Ljava/io/InputStream;", "url", "h", "(Lo3/c;)Ljava/io/InputStream;", "", "f", "(Landroid/net/Uri;)Ljava/lang/String;", "directory", "", "c", "(Lo3/c;)Ljava/util/List;", "", "k", "(Lo3/c;)J", "b", "e", "", "t", "(Lo3/c;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ProcessFileSystemAdapterAndroidImpl extends ProcessFileSystemAdapterCommonImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessFileSystemAdapterAndroidImpl(InterfaceC6790a adapter) {
        super(adapter);
        Intrinsics.m19859f(adapter, "adapter");
    }

    @Override // p433s3.ProcessFileSystemAdapter
    /* JADX INFO: renamed from: a */
    public InterfaceC6792c mo23869a() {
        InterfaceC6792c interfaceC6792cMo18810e = mo18810e();
        if (interfaceC6792cMo18810e == null) {
            interfaceC6792cMo18810e = mo18807b();
        }
        return interfaceC6792cMo18810e.mo22546b("log");
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: b */
    public InterfaceC6792c mo18807b() {
        return getAdapter().mo18807b();
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: c */
    public List<InterfaceC6792c> mo18808c(InterfaceC6792c directory) {
        Intrinsics.m19859f(directory, "directory");
        return getAdapter().mo18808c(directory);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: d */
    public InputStream mo18809d(Uri uri) {
        Intrinsics.m19859f(uri, "uri");
        return getAdapter().mo18809d(uri);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: e */
    public InterfaceC6792c mo18810e() {
        return getAdapter().mo18810e();
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: f */
    public String mo18811f(Uri uri) {
        Intrinsics.m19859f(uri, "uri");
        return getAdapter().mo18811f(uri);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: h */
    public InputStream mo18812h(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return getAdapter().mo18812h(url);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: k */
    public long mo18813k(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return getAdapter().mo18813k(url);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: s */
    public OutputStream mo18814s(Uri uri) {
        Intrinsics.m19859f(uri, "uri");
        return getAdapter().mo18814s(uri);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: t */
    public boolean mo18815t(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return getAdapter().mo18815t(url);
    }
}
