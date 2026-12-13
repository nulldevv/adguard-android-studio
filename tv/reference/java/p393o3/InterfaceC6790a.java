package p393o3;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: o3.a */
/* JADX INFO: compiled from: FileSystemAdapter.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0004H&¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u000eH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0004H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001f\u0010\tJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010\u0015J\u000f\u0010!\u001a\u00020\u0002H&¢\u0006\u0004\b!\u0010\u0018J\u0011\u0010\"\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\"\u0010\u0018J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u0004\u0018\u00010(2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u0004\u0018\u00010\u00042\u0006\u0010$\u001a\u00020#H&¢\u0006\u0004\b-\u0010.¨\u0006/"}, m19802d2 = {"Lo3/a;", "", "Lo3/c;", "url", "", "g", "(Lo3/c;)Ljava/lang/String;", "", "p", "(Lo3/c;)Ljava/util/List;", "content", "", "l", "(Lo3/c;Ljava/lang/String;)Z", "", "o", "(Lo3/c;[B)Z", "n", "(Lo3/c;)Lo3/c;", IntegerTokenConverter.CONVERTER_KEY, "m", "(Lo3/c;)Z", "r", "q", "()Lo3/c;", "absolutePath", "j", "(Ljava/lang/String;)Lo3/c;", "", "k", "(Lo3/c;)J", "c", "t", "b", "e", "Landroid/net/Uri;", "uri", "Ljava/io/OutputStream;", "s", "(Landroid/net/Uri;)Ljava/io/OutputStream;", "Ljava/io/InputStream;", DateTokenConverter.CONVERTER_KEY, "(Landroid/net/Uri;)Ljava/io/InputStream;", "h", "(Lo3/c;)Ljava/io/InputStream;", "f", "(Landroid/net/Uri;)Ljava/lang/String;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface InterfaceC6790a {
    /* JADX INFO: renamed from: b */
    InterfaceC6792c mo18807b();

    /* JADX INFO: renamed from: c */
    List<InterfaceC6792c> mo18808c(InterfaceC6792c url);

    /* JADX INFO: renamed from: d */
    InputStream mo18809d(Uri uri);

    /* JADX INFO: renamed from: e */
    InterfaceC6792c mo18810e();

    /* JADX INFO: renamed from: f */
    String mo18811f(Uri uri);

    /* JADX INFO: renamed from: g */
    String mo18824g(InterfaceC6792c url);

    /* JADX INFO: renamed from: h */
    InputStream mo18812h(InterfaceC6792c url);

    /* JADX INFO: renamed from: i */
    InterfaceC6792c mo18825i(InterfaceC6792c url);

    /* JADX INFO: renamed from: j */
    InterfaceC6792c mo18826j(String absolutePath);

    /* JADX INFO: renamed from: k */
    long mo18813k(InterfaceC6792c url);

    /* JADX INFO: renamed from: l */
    boolean mo18827l(InterfaceC6792c url, String content);

    /* JADX INFO: renamed from: m */
    boolean mo18828m(InterfaceC6792c url);

    /* JADX INFO: renamed from: n */
    InterfaceC6792c mo18829n(InterfaceC6792c url);

    /* JADX INFO: renamed from: o */
    boolean mo18830o(InterfaceC6792c url, byte[] content);

    /* JADX INFO: renamed from: p */
    List<String> mo18831p(InterfaceC6792c url);

    /* JADX INFO: renamed from: q */
    InterfaceC6792c mo18832q();

    /* JADX INFO: renamed from: r */
    boolean mo18833r(InterfaceC6792c url);

    /* JADX INFO: renamed from: s */
    OutputStream mo18814s(Uri uri);

    /* JADX INFO: renamed from: t */
    boolean mo18815t(InterfaceC6792c url);
}
