package p453u3;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry;
import com.adguard.mobile.multikit.common.storage.zip.ZipperNative;
import com.adguard.mobile.multikit.common.storage.zip.ZipperNative4;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p197V7.StringsJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.CollectionsJVM;
import p386n6.Iterables2;
import p393o3.InterfaceC6790a;
import p393o3.InterfaceC6792c;
import p496y6.Closeable;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: u3.e, reason: use source file name */
/* JADX INFO: compiled from: AndroidZipperImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 02\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JC\u0010\u0012\u001a\u00020\u00112\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013JE\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000b2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010%\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020'*\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010)J\u0013\u0010*\u001a\u00020!*\u00020\u000bH\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010.¨\u00061"}, m19802d2 = {"Lu3/e;", "Lu3/a;", "Lo3/a;", "fileSystemAdapter", "<init>", "(Lo3/a;)V", "", "Lu3/h;", "zippables", "Landroid/net/Uri;", "destination", "Lu3/f;", "compression", "Lkotlin/Function1;", "", "Lm6/E;", "onProgress", "", "b", "(Ljava/util/List;Landroid/net/Uri;Lu3/f;Lkotlin/jvm/functions/Function1;)Z", "", "directoryPath", "pathInZip", "a", "(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lu3/f;Lkotlin/jvm/functions/Function1;)Z", "e", "(Ljava/util/List;)Ljava/util/List;", "Lo3/c;", "directoryUrl", "basePathInZip", DateTokenConverter.CONVERTER_KEY, "(Lo3/c;Ljava/lang/String;)Ljava/util/List;", "operation", "", "result", "", "bytesWritten", "f", "(Ljava/lang/String;ILjava/lang/Long;)V", "Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;", "h", "(Lu3/h;)Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;", "g", "(Lu3/f;)I", "Lo3/a;", "Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative;", "Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative;", "zipperNative", "c", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AndroidZipperImpl implements AndroidZipper {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f20949d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(AndroidZipperImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC6790a fileSystemAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ZipperNative zipperNative;

    /* JADX INFO: renamed from: u3.e$b */
    /* JADX INFO: compiled from: AndroidZipperImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20952a;

        static {
            int[] iArr = new int[ZipCompression.values().length];
            try {
                iArr[ZipCompression.NoCompression.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ZipCompression.BestSpeed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ZipCompression.Default.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ZipCompression.BestCompression.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20952a = iArr;
        }
    }

    public AndroidZipperImpl(InterfaceC6790a fileSystemAdapter) {
        Intrinsics.m19859f(fileSystemAdapter, "fileSystemAdapter");
        this.fileSystemAdapter = fileSystemAdapter;
        this.zipperNative = new ZipperNative();
    }

    /* JADX INFO: renamed from: i */
    public static final void m25110i(Function1 callback, double d9) {
        Intrinsics.m19859f(callback, "$callback");
        callback.invoke(Double.valueOf(d9));
    }

    @Override // p453u3.AndroidZipper
    /* JADX INFO: renamed from: a */
    public boolean mo25103a(String directoryPath, Uri destination, String pathInZip, ZipCompression compression, Function1<? super Double, Unit> onProgress) {
        Intrinsics.m19859f(directoryPath, "directoryPath");
        Intrinsics.m19859f(destination, "destination");
        Intrinsics.m19859f(pathInZip, "pathInZip");
        Intrinsics.m19859f(compression, "compression");
        return mo25104b(CollectionsJVM.m22317e(new Zippable.a(directoryPath, pathInZip)), destination, compression, onProgress);
    }

    @Override // p453u3.AndroidZipper
    /* JADX INFO: renamed from: b */
    public boolean mo25104b(List<? extends Zippable> zippables, Uri destination, ZipCompression compression, final Function1<? super Double, Unit> onProgress) {
        Intrinsics.m19859f(zippables, "zippables");
        Intrinsics.m19859f(destination, "destination");
        Intrinsics.m19859f(compression, "compression");
        try {
            List<Zippable> listM25112e = m25112e(zippables);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM25112e) {
                if (ZippableValidator.f20961a.m25121a(((Zippable) obj).getPathInZip())) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                f20949d.warn("ZIP operation failed: No files to zip");
                return false;
            }
            OutputStream outputStreamMo18814s = this.fileSystemAdapter.mo18814s(destination);
            if (outputStreamMo18814s == null) {
                f20949d.error("Failed to create output stream for URI: " + destination);
                return false;
            }
            try {
                ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(m25115h((Zippable) it.next()));
                }
                NativeZipEntry[] nativeZipEntryArr = (NativeZipEntry[]) arrayList2.toArray(new NativeZipEntry[0]);
                ZipStreamWriteCallback zipStreamWriteCallback = new ZipStreamWriteCallback(outputStreamMo18814s);
                int iM11862a = this.zipperNative.m11862a(nativeZipEntryArr, m25114g(compression), zipStreamWriteCallback, onProgress != null ? new ZipperNative4() { // from class: u3.d
                    @Override // com.adguard.mobile.multikit.common.storage.zip.ZipperNative4
                    public final void onProgress(double d9) {
                        AndroidZipperImpl.m25110i(onProgress, d9);
                    }
                } : null);
                m25113f("ZIP (URI)", iM11862a, Long.valueOf(zipStreamWriteCallback.getTotalBytesWritten()));
                boolean z9 = iM11862a == 0;
                Closeable.m26207a(outputStreamMo18814s, null);
                return z9;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m26207a(outputStreamMo18814s, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            f20949d.error("Failed to create ZIP archive with URI: " + destination, th3);
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public final List<Zippable> m25111d(InterfaceC6792c directoryUrl, String basePathInZip) {
        ArrayList arrayList = new ArrayList();
        try {
            for (InterfaceC6792c interfaceC6792c : this.fileSystemAdapter.mo18808c(directoryUrl)) {
                String strMo22547c = interfaceC6792c.mo22547c();
                if (!(!StringsJVM.m7143y(strMo22547c))) {
                    strMo22547c = null;
                }
                if (strMo22547c != null) {
                    if (basePathInZip.length() != 0) {
                        strMo22547c = basePathInZip + "/" + strMo22547c;
                    }
                    if (!ZippableValidator.f20961a.m25121a(strMo22547c)) {
                        f20949d.warn("Skipping unsafe path: " + strMo22547c);
                    } else if (this.fileSystemAdapter.mo18815t(interfaceC6792c)) {
                        arrayList.addAll(m25111d(interfaceC6792c, strMo22547c));
                    } else if (this.fileSystemAdapter.mo18813k(interfaceC6792c) >= 0) {
                        arrayList.add(new Zippable.b(interfaceC6792c.mo22545a(), strMo22547c));
                    } else {
                        f20949d.warn("Skipping inaccessible file: " + interfaceC6792c.mo22545a());
                    }
                }
            }
        } catch (Exception e9) {
            f20949d.error("Error processing directory: " + directoryUrl.mo22545a(), e9);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final List<Zippable> m25112e(List<? extends Zippable> zippables) {
        ArrayList arrayList = new ArrayList();
        for (Zippable zippable : zippables) {
            if (zippable instanceof Zippable.b) {
                arrayList.add(zippable);
            } else if (zippable instanceof Zippable.c) {
                arrayList.add(zippable);
            } else if (zippable instanceof Zippable.a) {
                Zippable.a aVar = (Zippable.a) zippable;
                if (StringsJVM.m7143y(aVar.getDirectoryPath())) {
                    f20949d.warn("Skipping directory with empty path");
                } else {
                    InterfaceC6792c interfaceC6792cMo18826j = this.fileSystemAdapter.mo18826j(aVar.getDirectoryPath());
                    if (!this.fileSystemAdapter.mo18833r(interfaceC6792cMo18826j)) {
                        f20949d.warn("Skipping non-existent directory: " + aVar.getDirectoryPath());
                    } else if (this.fileSystemAdapter.mo18815t(interfaceC6792cMo18826j)) {
                        arrayList.addAll(m25111d(interfaceC6792cMo18826j, zippable.getPathInZip()));
                    } else {
                        f20949d.warn("Skipping non-directory: " + aVar.getDirectoryPath());
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final void m25113f(String operation, int result, Long bytesWritten) {
        String str;
        if (result == 0) {
            if (bytesWritten != null) {
                str = operation + " completed successfully, bytes written: " + bytesWritten;
            } else {
                str = operation + " completed successfully";
            }
            f20949d.mo1495i(str);
            return;
        }
        if (result == 2) {
            f20949d.error(operation + " failed: Write failed");
            return;
        }
        if (result == 4) {
            f20949d.error(operation + " failed: Invalid input");
            return;
        }
        if (result == 99) {
            f20949d.error(operation + " failed: Unknown error");
            return;
        }
        f20949d.error(operation + " failed: Unexpected error code " + result);
    }

    /* JADX INFO: renamed from: g */
    public final int m25114g(ZipCompression zipCompression) {
        int i9 = b.f20952a[zipCompression.ordinal()];
        if (i9 == 1) {
            return 0;
        }
        if (i9 == 2) {
            return 1;
        }
        if (i9 == 3) {
            return 6;
        }
        if (i9 == 4) {
            return 9;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: h */
    public final NativeZipEntry m25115h(Zippable zippable) {
        if (zippable instanceof Zippable.b) {
            return new NativeZipEntry(0, zippable.getPathInZip(), ((Zippable.b) zippable).getPath(), null);
        }
        if (zippable instanceof Zippable.c) {
            return new NativeZipEntry(1, zippable.getPathInZip(), null, StringsJVM.m7139u(((Zippable.c) zippable).getData()));
        }
        if (!(zippable instanceof Zippable.a)) {
            throw new NoWhenBranchMatchedException();
        }
        f20949d.error("Directory should be expanded before conversion");
        throw new IllegalStateException("Directory should be expanded before conversion");
    }
}
