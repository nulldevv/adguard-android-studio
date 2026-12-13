package p441p4;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import p397l4.FileDescriptor;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: p4.e, reason: use source file name */
/* JADX INFO: compiled from: ProcessFileSystemAdapterAndroidImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u00182\u0006\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\bJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\bJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020 2\u0006\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u0004\u0018\u00010&2\u0006\u0010%\u001a\u00020\u0014H\u0016¢\u0006\u0004\b'\u0010(¨\u0006)"}, m34209d2 = {"Lp4/e;", "Lp4/f;", "Ll4/c;", "adapter", "<init>", "(Ll4/c;)V", "Ll4/e;", "a", "()Ll4/e;", "Landroid/net/Uri;", "uri", "Ljava/io/OutputStream;", "u", "(Landroid/net/Uri;)Ljava/io/OutputStream;", "Ljava/io/InputStream;", "c", "(Landroid/net/Uri;)Ljava/io/InputStream;", "url", "n", "(Ll4/e;)Ljava/io/InputStream;", "", "e", "(Landroid/net/Uri;)Ljava/lang/String;", "directory", "", "r", "(Ll4/e;)Ljava/util/List;", "", "q", "(Ll4/e;)J", "b", DateTokenConverter.CONVERTER_KEY, "", "l", "(Landroid/net/Uri;)Z", IntegerTokenConverter.CONVERTER_KEY, "(Ll4/e;)Z", "path", "Ll4/a;", "v", "(Ljava/lang/String;)Ll4/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProcessFileSystemAdapterAndroidImpl extends ProcessFileSystemAdapterCommonImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProcessFileSystemAdapterAndroidImpl(InterfaceC9494c adapter) {
        super(adapter);
        Intrinsics3.m34267g(adapter, "adapter");
    }

    @Override // p441p4.ProcessFileSystemAdapter
    /* JADX INFO: renamed from: a */
    public InterfaceC9496e mo37249a() {
        InterfaceC9496e interfaceC9496eMo9407d = mo9407d();
        if (interfaceC9496eMo9407d == null) {
            interfaceC9496eMo9407d = mo9405b();
        }
        return interfaceC9496eMo9407d.mo34367b("log");
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: b */
    public InterfaceC9496e mo9405b() {
        return getAdapter().mo9405b();
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: c */
    public InputStream mo9406c(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        return getAdapter().mo9406c(uri);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: d */
    public InterfaceC9496e mo9407d() {
        return getAdapter().mo9407d();
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: e */
    public String mo9408e(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        return getAdapter().mo9408e(uri);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: i */
    public boolean mo9412i(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return getAdapter().mo9412i(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: l */
    public boolean mo9415l(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        return getAdapter().mo9415l(uri);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: n */
    public InputStream mo9417n(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return getAdapter().mo9417n(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: q */
    public long mo9420q(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return getAdapter().mo9420q(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: r */
    public List<InterfaceC9496e> mo9421r(InterfaceC9496e directory) {
        Intrinsics3.m34267g(directory, "directory");
        return getAdapter().mo9421r(directory);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: u */
    public OutputStream mo9424u(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        return getAdapter().mo9424u(uri);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: v */
    public FileDescriptor mo9425v(String path) {
        Intrinsics3.m34267g(path, "path");
        return getAdapter().mo9425v(path);
    }
}
