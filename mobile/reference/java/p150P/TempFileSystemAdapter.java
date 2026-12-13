package p150P;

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

/* JADX INFO: renamed from: P.c, reason: use source file name */
/* JADX INFO: compiled from: TempFileSystemAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0003H\u0016¢\u0006\u0004\b \u0010\u001cJ\u0011\u0010!\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b!\u0010\u001cJ\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u0004\u0018\u00010'2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u0004\u0018\u00010\b2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b,\u0010-J\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u0006\u0010.\u001a\u00020\u0003H\u0016¢\u0006\u0004\b/\u0010\rJ\u0017\u00100\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b0\u0010\u0019J\u0019\u00103\u001a\u0004\u0018\u0001022\u0006\u00101\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u0002052\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b8\u00109R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010<¨\u0006="}, m34209d2 = {"LP/c;", "Ll4/c;", "fsAdapter", "Ll4/e;", "virtualRootDir", "<init>", "(Ll4/c;Ll4/e;)V", "url", "", "p", "(Ll4/e;)Ljava/lang/String;", "", "t", "(Ll4/e;)Ljava/util/List;", "content", "", "j", "(Ll4/e;Ljava/lang/String;)Z", "", "h", "(Ll4/e;[B)Z", "f", "(Ll4/e;)Ll4/e;", "g", "m", "(Ll4/e;)Z", "o", "s", "()Ll4/e;", "absolutePath", "k", "(Ljava/lang/String;)Ll4/e;", "b", DateTokenConverter.CONVERTER_KEY, "Landroid/net/Uri;", "uri", "Ljava/io/OutputStream;", "u", "(Landroid/net/Uri;)Ljava/io/OutputStream;", "Ljava/io/InputStream;", "c", "(Landroid/net/Uri;)Ljava/io/InputStream;", "n", "(Ll4/e;)Ljava/io/InputStream;", "e", "(Landroid/net/Uri;)Ljava/lang/String;", "directory", "r", IntegerTokenConverter.CONVERTER_KEY, "path", "Ll4/a;", "v", "(Ljava/lang/String;)Ll4/a;", "", "q", "(Ll4/e;)J", "l", "(Landroid/net/Uri;)Z", "a", "Ll4/c;", "Ll4/e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TempFileSystemAdapter implements InterfaceC9494c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9494c fsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC9496e virtualRootDir;

    public TempFileSystemAdapter(InterfaceC9494c fsAdapter, InterfaceC9496e virtualRootDir) {
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(virtualRootDir, "virtualRootDir");
        this.fsAdapter = fsAdapter;
        this.virtualRootDir = virtualRootDir;
        fsAdapter.mo9409f(virtualRootDir);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: b */
    public InterfaceC9496e mo9405b() {
        return this.virtualRootDir.mo34367b("cache");
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: c */
    public InputStream mo9406c(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        return this.fsAdapter.mo9406c(uri);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: d */
    public InterfaceC9496e mo9407d() {
        return this.virtualRootDir.mo34367b("external_cache");
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: e */
    public String mo9408e(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        return this.fsAdapter.mo9408e(uri);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: f */
    public InterfaceC9496e mo9409f(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.fsAdapter.mo9409f(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: g */
    public InterfaceC9496e mo9410g(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.fsAdapter.mo9410g(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: h */
    public boolean mo9411h(InterfaceC9496e url, byte[] content) {
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(content, "content");
        return this.fsAdapter.mo9411h(url, content);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: i */
    public boolean mo9412i(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.fsAdapter.mo9412i(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: j */
    public boolean mo9413j(InterfaceC9496e url, String content) {
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(content, "content");
        return this.fsAdapter.mo9413j(url, content);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: k */
    public InterfaceC9496e mo9414k(String absolutePath) {
        Intrinsics3.m34267g(absolutePath, "absolutePath");
        return this.fsAdapter.mo9414k(absolutePath);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: l */
    public boolean mo9415l(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        return this.fsAdapter.mo9415l(uri);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: m */
    public boolean mo9416m(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.fsAdapter.mo9416m(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: n */
    public InputStream mo9417n(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.fsAdapter.mo9417n(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: o */
    public boolean mo9418o(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.fsAdapter.mo9418o(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: p */
    public String mo9419p(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.fsAdapter.mo9419p(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: q */
    public long mo9420q(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.fsAdapter.mo9420q(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: r */
    public List<InterfaceC9496e> mo9421r(InterfaceC9496e directory) {
        Intrinsics3.m34267g(directory, "directory");
        return this.fsAdapter.mo9421r(directory);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: s, reason: from getter */
    public InterfaceC9496e getVirtualRootDir() {
        return this.virtualRootDir;
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: t */
    public List<String> mo9423t(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return this.fsAdapter.mo9423t(url);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: u */
    public OutputStream mo9424u(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        return this.fsAdapter.mo9424u(uri);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: v */
    public FileDescriptor mo9425v(String path) {
        Intrinsics3.m34267g(path, "path");
        return this.fsAdapter.mo9425v(path);
    }
}
