package p397l4;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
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
import p139N8.Strings2;
import p139N8.StringsJVM;
import p334f7.Collections4;
import p455q7.Closeable;
import p455q7.FileReadWrite2;
import p455q7.Utils4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: l4.d, reason: use source file name */
/* JADX INFO: compiled from: FileSystemAdapterImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\u001cJ\u0011\u0010%\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b%\u0010\u001cJ\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u0010.\u001a\u0004\u0018\u00010+2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b0\u00101J\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010\rJ\u0017\u00103\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b3\u0010\u0019J\u0017\u00105\u001a\u0002042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u0004\u0018\u00010\b2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b9\u00101J\u0017\u0010;\u001a\u00020:2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010<R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006?"}, m34209d2 = {"Ll4/d;", "Ll4/c;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "Ll4/e;", "url", "", "p", "(Ll4/e;)Ljava/lang/String;", "", "t", "(Ll4/e;)Ljava/util/List;", "content", "", "j", "(Ll4/e;Ljava/lang/String;)Z", "", "h", "(Ll4/e;[B)Z", "f", "(Ll4/e;)Ll4/e;", "g", "m", "(Ll4/e;)Z", "o", "s", "()Ll4/e;", "absolutePath", "k", "(Ljava/lang/String;)Ll4/e;", "path", "Ll4/a;", "v", "(Ljava/lang/String;)Ll4/a;", "b", DateTokenConverter.CONVERTER_KEY, "Landroid/net/Uri;", "uri", "Ljava/io/OutputStream;", "u", "(Landroid/net/Uri;)Ljava/io/OutputStream;", "Ljava/io/InputStream;", "c", "(Landroid/net/Uri;)Ljava/io/InputStream;", "n", "(Ll4/e;)Ljava/io/InputStream;", "e", "(Landroid/net/Uri;)Ljava/lang/String;", "r", IntegerTokenConverter.CONVERTER_KEY, "", "q", "(Ll4/e;)J", "l", "(Landroid/net/Uri;)Z", "x", "Le7/E;", "w", "(Ll4/e;)V", "a", "Landroid/content/Context;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FileSystemAdapterImpl implements InterfaceC9494c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public FileSystemAdapterImpl(Context context) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: b */
    public InterfaceC9496e mo9405b() {
        String absolutePath = this.context.getCacheDir().getAbsolutePath();
        Intrinsics3.m34266f(absolutePath, "getAbsolutePath(...)");
        return mo9414k(absolutePath);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: c */
    public InputStream mo9406c(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        try {
            return this.context.getContentResolver().openInputStream(uri);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: d */
    public InterfaceC9496e mo9407d() {
        File externalCacheDir = this.context.getExternalCacheDir();
        if (externalCacheDir == null) {
            return null;
        }
        String absolutePath = externalCacheDir.getAbsolutePath();
        Intrinsics3.m34266f(absolutePath, "getAbsolutePath(...)");
        return mo9414k(absolutePath);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: e */
    public String mo9408e(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        String scheme = uri.getScheme();
        if (scheme == null) {
            return null;
        }
        int iHashCode = scheme.hashCode();
        if (iHashCode != 3143036) {
            if (iHashCode == 951530617 && scheme.equals("content")) {
                return m34365x(uri);
            }
            return null;
        }
        if (!scheme.equals(Action.FILE_ATTRIBUTE)) {
            return null;
        }
        String absolutePath = androidx.core.net.Uri.toFile(uri).getAbsolutePath();
        Intrinsics3.m34266f(absolutePath, "getAbsolutePath(...)");
        return Strings2.m9029U0(absolutePath, "/", null, 2, null);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: f */
    public InterfaceC9496e mo9409f(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        File file = new File(url.mo34366a());
        if (file.mkdirs() || file.exists()) {
            return url;
        }
        return null;
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: g */
    public InterfaceC9496e mo9410g(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        File file = new File(url.mo34366a());
        try {
            m34364w(url);
            if (!file.createNewFile() && !file.exists()) {
                url = null;
            }
            return url;
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: h */
    public boolean mo9411h(InterfaceC9496e url, byte[] content) {
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(content, "content");
        try {
            m34364w(url);
            FileReadWrite2.m37610g(new File(url.mo34366a()), content);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: i */
    public boolean mo9412i(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return new File(url.mo34366a()).isDirectory();
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: j */
    public boolean mo9413j(InterfaceC9496e url, String content) {
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(content, "content");
        try {
            m34364w(url);
            FileReadWrite2.m37612i(new File(url.mo34366a()), content, null, 2, null);
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: k */
    public InterfaceC9496e mo9414k(String absolutePath) {
        Intrinsics3.m34267g(absolutePath, "absolutePath");
        return new C9498g(absolutePath);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: l */
    public boolean mo9415l(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        try {
            return DocumentsContract.deleteDocument(this.context.getContentResolver(), uri);
        } catch (Exception unused) {
            boolean z9 = false;
            try {
                if (this.context.getContentResolver().delete(uri, null, null) > 0) {
                    z9 = true;
                }
            } catch (Exception unused2) {
            }
            return z9;
        }
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: m */
    public boolean mo9416m(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return Utils4.m37616l(new File(url.mo34366a()));
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: n */
    public InputStream mo9417n(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        try {
            String strMo34366a = url.mo34366a();
            return SentryFileInputStream.b.m31777c(new FileInputStream(strMo34366a), strMo34366a);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: o */
    public boolean mo9418o(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        return new File(url.mo34366a()).exists();
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: p */
    public String mo9419p(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        try {
            return FileReadWrite2.m37609f(new File(url.mo34366a()), null, 1, null);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: q */
    public long mo9420q(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        try {
            File file = new File(url.mo34366a());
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

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: r */
    public List<InterfaceC9496e> mo9421r(InterfaceC9496e url) {
        File[] fileArrListFiles;
        Intrinsics3.m34267g(url, "url");
        File file = new File(url.mo34366a());
        if (!file.isDirectory()) {
            file = null;
        }
        if (file == null || (fileArrListFiles = file.listFiles()) == null) {
            return Collections4.m28624m();
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file2 : fileArrListFiles) {
            String absolutePath = file2.getAbsolutePath();
            Intrinsics3.m34266f(absolutePath, "getAbsolutePath(...)");
            arrayList.add(new C9498g(absolutePath));
        }
        return arrayList;
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: s */
    public InterfaceC9496e getVirtualRootDir() {
        String absolutePath = this.context.getDataDir().getAbsolutePath();
        Intrinsics3.m34266f(absolutePath, "getAbsolutePath(...)");
        return mo9414k(absolutePath);
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: t */
    public List<String> mo9423t(InterfaceC9496e url) {
        Intrinsics3.m34267g(url, "url");
        try {
            return FileReadWrite2.m37607d(new File(url.mo34366a()), null, 1, null);
        } catch (IOException unused) {
            return null;
        }
    }

    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: u */
    public OutputStream mo9424u(Uri uri) {
        Intrinsics3.m34267g(uri, "uri");
        try {
            return this.context.getContentResolver().openOutputStream(uri);
        } catch (IOException unused) {
            return null;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003b -> B:13:0x003c). Please report as a decompilation issue!!! */
    @Override // p397l4.InterfaceC9494c
    /* JADX INFO: renamed from: v */
    public FileDescriptor mo9425v(String path) {
        ParcelFileDescriptor parcelFileDescriptorOpen;
        Intrinsics3.m34267g(path, "path");
        try {
            Uri uri = Uri.parse(path);
            if (Intrinsics3.m34262b(uri.getScheme(), "content")) {
                parcelFileDescriptorOpen = this.context.getContentResolver().openFileDescriptor(uri, "r");
            } else {
                File file = new File(path);
                parcelFileDescriptorOpen = (file.exists() && file.canRead()) ? ParcelFileDescriptor.open(file, 268435456) : null;
            }
        } catch (Exception unused) {
        }
        if (parcelFileDescriptorOpen != null) {
            return new FileDescriptorImpl(parcelFileDescriptorOpen);
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    public final void m34364w(InterfaceC9496e url) {
        InterfaceC9496e parent = url.getParent();
        if (parent == null) {
            return;
        }
        mo9409f(parent);
    }

    /* JADX INFO: renamed from: x */
    public final String m34365x(Uri uri) {
        int columnIndex;
        try {
            Cursor cursorQuery = this.context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
            if (cursorQuery == null) {
                return null;
            }
            try {
                String string = (!cursorQuery.moveToFirst() || (columnIndex = cursorQuery.getColumnIndex("_display_name")) < 0) ? null : cursorQuery.getString(columnIndex);
                Closeable.m37581a(cursorQuery, null);
                return string;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m37581a(cursorQuery, th);
                    throw th2;
                }
            }
        } catch (SecurityException unused) {
            String documentId = DocumentsContract.getDocumentId(uri);
            Intrinsics3.m34266f(documentId, "getDocumentId(...)");
            String strM9029U0 = Strings2.m9029U0(documentId, "/", null, 2, null);
            if (!StringsJVM.m8997y(strM9029U0)) {
                return strM9029U0;
            }
            return null;
        } catch (Throwable unused2) {
            return null;
        }
    }
}
