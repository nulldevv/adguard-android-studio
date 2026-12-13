package p397l4;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: l4.c */
/* JADX INFO: compiled from: FileSystemAdapter.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0004H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010\tJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010\u0015J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020\u0004H&¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0002H&¢\u0006\u0004\b%\u0010\u0018J\u0011\u0010&\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b&\u0010\u0018J\u0019\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b*\u0010+J\u0019\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b-\u0010.J\u0019\u0010/\u001a\u0004\u0018\u00010,2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u0004\u0018\u00010\u00042\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020'H&¢\u0006\u0004\b3\u00104¨\u00065"}, m34209d2 = {"Ll4/c;", "", "Ll4/e;", "url", "", "p", "(Ll4/e;)Ljava/lang/String;", "", "t", "(Ll4/e;)Ljava/util/List;", "content", "", "j", "(Ll4/e;Ljava/lang/String;)Z", "", "h", "(Ll4/e;[B)Z", "f", "(Ll4/e;)Ll4/e;", "g", "m", "(Ll4/e;)Z", "o", "s", "()Ll4/e;", "absolutePath", "k", "(Ljava/lang/String;)Ll4/e;", "", "q", "(Ll4/e;)J", "r", IntegerTokenConverter.CONVERTER_KEY, "path", "Ll4/a;", "v", "(Ljava/lang/String;)Ll4/a;", "b", DateTokenConverter.CONVERTER_KEY, "Landroid/net/Uri;", "uri", "Ljava/io/OutputStream;", "u", "(Landroid/net/Uri;)Ljava/io/OutputStream;", "Ljava/io/InputStream;", "c", "(Landroid/net/Uri;)Ljava/io/InputStream;", "n", "(Ll4/e;)Ljava/io/InputStream;", "e", "(Landroid/net/Uri;)Ljava/lang/String;", "l", "(Landroid/net/Uri;)Z", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface InterfaceC9494c {
    /* JADX INFO: renamed from: b */
    InterfaceC9496e mo9405b();

    /* JADX INFO: renamed from: c */
    InputStream mo9406c(Uri uri);

    /* JADX INFO: renamed from: d */
    InterfaceC9496e mo9407d();

    /* JADX INFO: renamed from: e */
    String mo9408e(Uri uri);

    /* JADX INFO: renamed from: f */
    InterfaceC9496e mo9409f(InterfaceC9496e url);

    /* JADX INFO: renamed from: g */
    InterfaceC9496e mo9410g(InterfaceC9496e url);

    /* JADX INFO: renamed from: h */
    boolean mo9411h(InterfaceC9496e url, byte[] content);

    /* JADX INFO: renamed from: i */
    boolean mo9412i(InterfaceC9496e url);

    /* JADX INFO: renamed from: j */
    boolean mo9413j(InterfaceC9496e url, String content);

    /* JADX INFO: renamed from: k */
    InterfaceC9496e mo9414k(String absolutePath);

    /* JADX INFO: renamed from: l */
    boolean mo9415l(Uri uri);

    /* JADX INFO: renamed from: m */
    boolean mo9416m(InterfaceC9496e url);

    /* JADX INFO: renamed from: n */
    InputStream mo9417n(InterfaceC9496e url);

    /* JADX INFO: renamed from: o */
    boolean mo9418o(InterfaceC9496e url);

    /* JADX INFO: renamed from: p */
    String mo9419p(InterfaceC9496e url);

    /* JADX INFO: renamed from: q */
    long mo9420q(InterfaceC9496e url);

    /* JADX INFO: renamed from: r */
    List<InterfaceC9496e> mo9421r(InterfaceC9496e url);

    /* JADX INFO: renamed from: s */
    InterfaceC9496e mo9422s();

    /* JADX INFO: renamed from: t */
    List<String> mo9423t(InterfaceC9496e url);

    /* JADX INFO: renamed from: u */
    OutputStream mo9424u(Uri uri);

    /* JADX INFO: renamed from: v */
    FileDescriptor mo9425v(String path);
}
