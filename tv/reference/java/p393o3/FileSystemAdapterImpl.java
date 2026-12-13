package p393o3;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.DocumentsContract;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import io.sentry.instrumentation.file.SentryFileInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p386n6.Collections5;
import p496y6.Closeable;
import p496y6.FileReadWrite2;
import p496y6.Utils4;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o3.b, reason: use source file name */
/* JADX INFO: compiled from: FileSystemAdapterImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u001cJ\u0011\u0010!\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b!\u0010\u001cJ\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u0004\u0018\u00010'2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010+J\u0019\u0010,\u001a\u0004\u0018\u00010\b2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b,\u0010-J\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010\rJ\u0017\u0010/\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b/\u0010\u0019J\u0017\u00101\u001a\u0002002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u00102J\u0019\u00103\u001a\u0004\u0018\u00010\b2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b3\u0010-J\u0017\u00105\u001a\u0002042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u00069"}, m19802d2 = {"Lo3/b;", "Lo3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Lo3/c;", "url", "", "g", "(Lo3/c;)Ljava/lang/String;", "", "p", "(Lo3/c;)Ljava/util/List;", "content", "", "l", "(Lo3/c;Ljava/lang/String;)Z", "", "o", "(Lo3/c;[B)Z", "n", "(Lo3/c;)Lo3/c;", IntegerTokenConverter.CONVERTER_KEY, "m", "(Lo3/c;)Z", "r", "q", "()Lo3/c;", "absolutePath", "j", "(Ljava/lang/String;)Lo3/c;", "b", "e", "Landroid/net/Uri;", "uri", "Ljava/io/OutputStream;", "s", "(Landroid/net/Uri;)Ljava/io/OutputStream;", "Ljava/io/InputStream;", DateTokenConverter.CONVERTER_KEY, "(Landroid/net/Uri;)Ljava/io/InputStream;", "h", "(Lo3/c;)Ljava/io/InputStream;", "f", "(Landroid/net/Uri;)Ljava/lang/String;", "c", "t", "", "k", "(Lo3/c;)J", "v", "Lm6/E;", "u", "(Lo3/c;)V", "a", "Landroid/content/Context;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FileSystemAdapterImpl implements InterfaceC6790a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public FileSystemAdapterImpl(Context context) {
        Intrinsics.m19859f(context, "context");
        this.context = context;
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: b */
    public InterfaceC6792c mo18807b() {
        String absolutePath = this.context.getCacheDir().getAbsolutePath();
        Intrinsics.m19858e(absolutePath, "getAbsolutePath(...)");
        return mo18826j(absolutePath);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: c */
    public List<InterfaceC6792c> mo18808c(InterfaceC6792c url) {
        File[] fileArrListFiles;
        Intrinsics.m19859f(url, "url");
        File file = new File(url.mo22545a());
        if (!file.isDirectory()) {
            file = null;
        }
        if (file == null || (fileArrListFiles = file.listFiles()) == null) {
            return Collections5.m22325m();
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file2 : fileArrListFiles) {
            String absolutePath = file2.getAbsolutePath();
            Intrinsics.m19858e(absolutePath, "getAbsolutePath(...)");
            arrayList.add(new C6794e(absolutePath));
        }
        return arrayList;
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: d */
    public InputStream mo18809d(Uri uri) {
        Intrinsics.m19859f(uri, "uri");
        try {
            return this.context.getContentResolver().openInputStream(uri);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: e */
    public InterfaceC6792c mo18810e() {
        File externalCacheDir = this.context.getExternalCacheDir();
        if (externalCacheDir == null) {
            return null;
        }
        String absolutePath = externalCacheDir.getAbsolutePath();
        Intrinsics.m19858e(absolutePath, "getAbsolutePath(...)");
        return mo18826j(absolutePath);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: f */
    public String mo18811f(Uri uri) {
        Intrinsics.m19859f(uri, "uri");
        String scheme = uri.getScheme();
        if (scheme == null) {
            return null;
        }
        int iHashCode = scheme.hashCode();
        if (iHashCode != 3143036) {
            if (iHashCode == 951530617 && scheme.equals("content")) {
                return m22544v(uri);
            }
            return null;
        }
        if (!scheme.equals(Action.FILE_ATTRIBUTE)) {
            return null;
        }
        String absolutePath = androidx.core.net.Uri.toFile(uri).getAbsolutePath();
        Intrinsics.m19858e(absolutePath, "getAbsolutePath(...)");
        return Strings2.m7175U0(absolutePath, "/", null, 2, null);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: g */
    public String mo18824g(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        try {
            return FileReadWrite2.m26234f(new File(url.mo22545a()), null, 1, null);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: h */
    public InputStream mo18812h(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        try {
            String strMo22545a = url.mo22545a();
            return SentryFileInputStream.b.m17597c(new FileInputStream(strMo22545a), strMo22545a);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: i */
    public InterfaceC6792c mo18825i(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        File file = new File(url.mo22545a());
        try {
            m22543u(url);
            if (!file.createNewFile() && !file.exists()) {
                url = null;
            }
            return url;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: j */
    public InterfaceC6792c mo18826j(String absolutePath) {
        Intrinsics.m19859f(absolutePath, "absolutePath");
        return new C6794e(absolutePath);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: k */
    public long mo18813k(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        try {
            File file = new File(url.mo22545a());
            if (!file.isFile()) {
                file = null;
            }
            if (file != null) {
                return file.length();
            }
            return 0L;
        } catch (Throwable unused) {
            return 0L;
        }
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: l */
    public boolean mo18827l(InterfaceC6792c url, String content) {
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(content, "content");
        try {
            m22543u(url);
            FileReadWrite2.m26237i(new File(url.mo22545a()), content, null, 2, null);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: m */
    public boolean mo18828m(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return Utils4.m26241l(new File(url.mo22545a()));
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: n */
    public InterfaceC6792c mo18829n(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        File file = new File(url.mo22545a());
        if (file.mkdirs() || file.exists()) {
            return url;
        }
        return null;
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: o */
    public boolean mo18830o(InterfaceC6792c url, byte[] content) {
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(content, "content");
        try {
            m22543u(url);
            FileReadWrite2.m26235g(new File(url.mo22545a()), content);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: p */
    public List<String> mo18831p(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        try {
            return FileReadWrite2.m26232d(new File(url.mo22545a()), null, 1, null);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: q */
    public InterfaceC6792c mo18832q() {
        String absolutePath = this.context.getDataDir().getAbsolutePath();
        Intrinsics.m19858e(absolutePath, "getAbsolutePath(...)");
        return mo18826j(absolutePath);
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: r */
    public boolean mo18833r(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return new File(url.mo22545a()).exists();
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: s */
    public OutputStream mo18814s(Uri uri) {
        Intrinsics.m19859f(uri, "uri");
        try {
            return this.context.getContentResolver().openOutputStream(uri);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p393o3.InterfaceC6790a
    /* JADX INFO: renamed from: t */
    public boolean mo18815t(InterfaceC6792c url) {
        Intrinsics.m19859f(url, "url");
        return new File(url.mo22545a()).isDirectory();
    }

    /* JADX INFO: renamed from: u */
    public final void m22543u(InterfaceC6792c url) {
        InterfaceC6792c parent = url.getParent();
        if (parent == null) {
            return;
        }
        mo18829n(parent);
    }

    /* JADX INFO: renamed from: v */
    public final String m22544v(Uri uri) {
        int columnIndex;
        try {
            Cursor cursorQuery = this.context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                String string = (!cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("_display_name")) < 0) ? null : cursorQuery.getString(columnIndex);
                Closeable.m26207a(cursorQuery, null);
                return string;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m26207a(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (SecurityException unused) {
            String documentId = DocumentsContract.getDocumentId(uri);
            Intrinsics.m19858e(documentId, "getDocumentId(...)");
            String strM7175U0 = Strings2.m7175U0(documentId, "/", null, 2, null);
            if (!StringsJVM.m7143y(strM7175U0)) {
                return strM7175U0;
            }
            return null;
        } catch (Throwable unused2) {
            return null;
        }
    }
}
