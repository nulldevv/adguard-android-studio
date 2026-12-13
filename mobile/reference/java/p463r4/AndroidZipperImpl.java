package p463r4;

import android.net.Uri;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.storage.zip.NativeZipEntry;
import com.adguard.mobile.multikit.common.storage.zip.ZipperNative;
import com.adguard.mobile.multikit.common.storage.zip.ZipperNative2;
import com.adguard.mobile.multikit.common.storage.zip.ZipperNative4;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.StringsJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p397l4.FileDescriptor;
import p397l4.InterfaceC9494c;
import p397l4.InterfaceC9496e;
import p455q7.Closeable;
import p466r7.AutoCloseableJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: r4.g, reason: use source file name */
/* JADX INFO: compiled from: AndroidZipperImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0011\u0012\u0004\u0012\u00020\u00120\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010 \u001a\u00020\u00122\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001cH\u0016¢\u0006\u0004\b \u0010!JE\u0010$\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0014\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001cH\u0016¢\u0006\u0004\b$\u0010%J#\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00160\b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\bH\u0002¢\u0006\u0004\b&\u0010'J%\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00160\b2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010,J+\u00102\u001a\u00020\u001e2\u0006\u0010-\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\n\b\u0002\u00101\u001a\u0004\u0018\u000100H\u0002¢\u0006\u0004\b2\u00103J\u0013\u00105\u001a\u000204*\u00020\u0016H\u0002¢\u0006\u0004\b5\u00106J\u0013\u00107\u001a\u00020.*\u00020\u001aH\u0002¢\u0006\u0004\b7\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u00109R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010;¨\u0006="}, m34209d2 = {"Lr4/g;", "Lr4/a;", "Ll4/c;", "fileSystemAdapter", "<init>", "(Ll4/c;)V", "", "zipPath", "", "Lr4/i;", "c", "(Ljava/lang/String;)Ljava/util/List;", "entryPath", "", "a", "(Ljava/lang/String;Ljava/lang/String;)[B", "Lkotlin/Function2;", "Lkotlin/Function0;", "", "onEntry", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;)Z", "Lr4/k;", "zippables", "Landroid/net/Uri;", "destination", "Lr4/h;", "compression", "Lkotlin/Function1;", "", "Le7/E;", "onProgress", "b", "(Ljava/util/List;Landroid/net/Uri;Lr4/h;Lkotlin/jvm/functions/Function1;)Z", "directoryPath", "pathInZip", "e", "(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Lr4/h;Lkotlin/jvm/functions/Function1;)Z", "k", "(Ljava/util/List;)Ljava/util/List;", "Ll4/e;", "directoryUrl", "basePathInZip", "j", "(Ll4/e;Ljava/lang/String;)Ljava/util/List;", "operation", "", "result", "", "bytesWritten", "n", "(Ljava/lang/String;ILjava/lang/Long;)V", "Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;", "p", "(Lr4/k;)Lcom/adguard/mobile/multikit/common/storage/zip/NativeZipEntry;", "o", "(Lr4/h;)I", "Ll4/c;", "Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative;", "Lcom/adguard/mobile/multikit/common/storage/zip/ZipperNative;", "zipperNative", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AndroidZipperImpl implements AndroidZipper {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f39553d = LoggerFactory.f756a.m1215b(Reflection.m34216b(AndroidZipperImpl.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC9494c fileSystemAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ZipperNative zipperNative;

    /* JADX INFO: renamed from: r4.g$b */
    /* JADX INFO: compiled from: AndroidZipperImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39556a;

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
            f39556a = iArr;
        }
    }

    /* JADX INFO: renamed from: r4.g$c */
    /* JADX INFO: compiled from: AndroidZipperImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\u0012\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()[B"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<byte[]> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FileDescriptor f39558i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f39559j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(FileDescriptor fileDescriptor, String str) {
            super(0);
            this.f39558i = fileDescriptor;
            this.f39559j = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final byte[] invoke() {
            byte[] bArrNativeReadEntry = AndroidZipperImpl.this.zipperNative.nativeReadEntry(this.f39558i.getValue(), this.f39559j);
            return bArrNativeReadEntry == null ? new byte[0] : bArrNativeReadEntry;
        }
    }

    public AndroidZipperImpl(InterfaceC9494c fileSystemAdapter) {
        Intrinsics3.m34267g(fileSystemAdapter, "fileSystemAdapter");
        this.fileSystemAdapter = fileSystemAdapter;
        this.zipperNative = new ZipperNative();
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m37744l(Ref continueIteration, Function2 onEntry, AndroidZipperImpl this$0, FileDescriptor descriptor, String path, long j10, long j11, boolean z9) {
        Intrinsics3.m34267g(continueIteration, "$continueIteration");
        Intrinsics3.m34267g(onEntry, "$onEntry");
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(descriptor, "$descriptor");
        Intrinsics3.m34267g(path, "path");
        if (!continueIteration.f36704e) {
            return false;
        }
        boolean zBooleanValue = ((Boolean) onEntry.mo40893invoke(new ZipEntryInfo(path, z9, j10, j11), this$0.new c(descriptor, path))).booleanValue();
        continueIteration.f36704e = zBooleanValue;
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m37745m(List entries, String path, long j10, long j11, boolean z9) {
        Intrinsics3.m34267g(entries, "$entries");
        Intrinsics3.m34267g(path, "path");
        entries.add(new ZipEntryInfo(path, z9, j10, j11));
        return true;
    }

    /* JADX INFO: renamed from: q */
    public static final void m37746q(Function1 callback, double d10) {
        Intrinsics3.m34267g(callback, "$callback");
        callback.invoke(Double.valueOf(d10));
    }

    @Override // p463r4.Zipper
    /* JADX INFO: renamed from: a */
    public byte[] mo37747a(String zipPath, String entryPath) {
        Intrinsics3.m34267g(zipPath, "zipPath");
        Intrinsics3.m34267g(entryPath, "entryPath");
        if (StringsJVM.m8997y(zipPath) || StringsJVM.m8997y(entryPath)) {
            return null;
        }
        try {
            FileDescriptor fileDescriptorMo9425v = this.fileSystemAdapter.mo9425v(zipPath);
            if (fileDescriptorMo9425v == null) {
                return null;
            }
            try {
                byte[] bArrNativeReadEntry = this.zipperNative.nativeReadEntry(fileDescriptorMo9425v.getValue(), entryPath);
                Unit unit = Unit.f31232a;
                AutoCloseableJVM.m37778a(fileDescriptorMo9425v, null);
                return bArrNativeReadEntry;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m37778a(fileDescriptorMo9425v, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            f39553d.error("Exception while reading ZIP entry: " + zipPath + "/" + entryPath, e10);
            return null;
        }
    }

    @Override // p463r4.AndroidZipper
    /* JADX INFO: renamed from: b */
    public boolean mo37734b(List<? extends Zippable> zippables, Uri destination, ZipCompression compression, final Function1<? super Double, Unit> onProgress) {
        Intrinsics3.m34267g(zippables, "zippables");
        Intrinsics3.m34267g(destination, "destination");
        Intrinsics3.m34267g(compression, "compression");
        try {
            List<Zippable> listM37751k = m37751k(zippables);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM37751k) {
                if (ZippableValidator.f39572a.m37763a(((Zippable) obj).getPathInZip())) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                f39553d.warn("ZIP operation failed: No files to zip");
                return false;
            }
            OutputStream outputStreamMo9424u = this.fileSystemAdapter.mo9424u(destination);
            if (outputStreamMo9424u == null) {
                f39553d.error("Failed to create output stream for URI: " + destination);
                return false;
            }
            try {
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(m37754p((Zippable) it.next()));
                }
                NativeZipEntry[] nativeZipEntryArr = (NativeZipEntry[]) arrayList2.toArray(new NativeZipEntry[0]);
                ZipStreamWriteCallback zipStreamWriteCallback = new ZipStreamWriteCallback(outputStreamMo9424u);
                int iM23786b = this.zipperNative.m23786b(nativeZipEntryArr, m37753o(compression), zipStreamWriteCallback, onProgress != null ? new ZipperNative4() { // from class: r4.d
                    @Override // com.adguard.mobile.multikit.common.storage.zip.ZipperNative4
                    public final void onProgress(double d10) {
                        AndroidZipperImpl.m37746q(onProgress, d10);
                    }
                } : null);
                m37752n("ZIP (URI)", iM23786b, Long.valueOf(zipStreamWriteCallback.getTotalBytesWritten()));
                boolean z9 = iM23786b == 0;
                Closeable.m37581a(outputStreamMo9424u, null);
                return z9;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Closeable.m37581a(outputStreamMo9424u, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            f39553d.error("Failed to create ZIP archive with URI: " + destination, th3);
            return false;
        }
    }

    @Override // p463r4.Zipper
    /* JADX INFO: renamed from: c */
    public List<ZipEntryInfo> mo37748c(String zipPath) {
        Intrinsics3.m34267g(zipPath, "zipPath");
        if (StringsJVM.m8997y(zipPath)) {
            return null;
        }
        try {
            final ArrayList arrayList = new ArrayList();
            FileDescriptor fileDescriptorMo9425v = this.fileSystemAdapter.mo9425v(zipPath);
            if (fileDescriptorMo9425v == null) {
                return null;
            }
            try {
                this.zipperNative.m23785a(fileDescriptorMo9425v.getValue(), new ZipperNative2() { // from class: r4.f
                    @Override // com.adguard.mobile.multikit.common.storage.zip.ZipperNative2
                    public final boolean onEntry(String str, long j10, long j11, boolean z9) {
                        return AndroidZipperImpl.m37745m(arrayList, str, j10, j11, z9);
                    }
                });
                AutoCloseableJVM.m37778a(fileDescriptorMo9425v, null);
                return arrayList;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m37778a(fileDescriptorMo9425v, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            f39553d.error("Exception while listing ZIP entries: " + zipPath, e10);
            return null;
        }
    }

    @Override // p463r4.Zipper
    /* JADX INFO: renamed from: d */
    public boolean mo37749d(String zipPath, final Function2<? super ZipEntryInfo, ? super InterfaceC10177a<byte[]>, Boolean> onEntry) {
        Intrinsics3.m34267g(zipPath, "zipPath");
        Intrinsics3.m34267g(onEntry, "onEntry");
        if (StringsJVM.m8997y(zipPath)) {
            return false;
        }
        try {
            final FileDescriptor fileDescriptorMo9425v = this.fileSystemAdapter.mo9425v(zipPath);
            if (fileDescriptorMo9425v == null) {
                return false;
            }
            try {
                final Ref ref = new Ref();
                ref.f36704e = true;
                int iM23785a = this.zipperNative.m23785a(fileDescriptorMo9425v.getValue(), new ZipperNative2() { // from class: r4.e
                    @Override // com.adguard.mobile.multikit.common.storage.zip.ZipperNative2
                    public final boolean onEntry(String str, long j10, long j11, boolean z9) {
                        return AndroidZipperImpl.m37744l(ref, onEntry, this, fileDescriptorMo9425v, str, j10, j11, z9);
                    }
                });
                Unit unit = Unit.f31232a;
                AutoCloseableJVM.m37778a(fileDescriptorMo9425v, null);
                return iM23785a == 0;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m37778a(fileDescriptorMo9425v, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            f39553d.error("Exception while iterating ZIP entries: " + zipPath, e10);
            return false;
        }
    }

    @Override // p463r4.AndroidZipper
    /* JADX INFO: renamed from: e */
    public boolean mo37735e(String directoryPath, Uri destination, String pathInZip, ZipCompression compression, Function1<? super Double, Unit> onProgress) {
        Intrinsics3.m34267g(directoryPath, "directoryPath");
        Intrinsics3.m34267g(destination, "destination");
        Intrinsics3.m34267g(pathInZip, "pathInZip");
        Intrinsics3.m34267g(compression, "compression");
        return mo37734b(CollectionsJVM.m28616e(new Zippable.a(directoryPath, pathInZip)), destination, compression, onProgress);
    }

    /* JADX INFO: renamed from: j */
    public final List<Zippable> m37750j(InterfaceC9496e directoryUrl, String basePathInZip) {
        ArrayList arrayList = new ArrayList();
        try {
            for (InterfaceC9496e interfaceC9496e : this.fileSystemAdapter.mo9421r(directoryUrl)) {
                String strMo34368c = interfaceC9496e.mo34368c();
                if (!(!StringsJVM.m8997y(strMo34368c))) {
                    strMo34368c = null;
                }
                if (strMo34368c != null) {
                    if (basePathInZip.length() != 0) {
                        strMo34368c = basePathInZip + "/" + strMo34368c;
                    }
                    if (!ZippableValidator.f39572a.m37763a(strMo34368c)) {
                        f39553d.warn("Skipping unsafe path: " + strMo34368c);
                    } else if (this.fileSystemAdapter.mo9412i(interfaceC9496e)) {
                        arrayList.addAll(m37750j(interfaceC9496e, strMo34368c));
                    } else if (this.fileSystemAdapter.mo9420q(interfaceC9496e) >= 0) {
                        arrayList.add(new Zippable.b(interfaceC9496e.mo34366a(), strMo34368c));
                    } else {
                        f39553d.warn("Skipping inaccessible file: " + interfaceC9496e.mo34366a());
                    }
                }
            }
        } catch (Exception e10) {
            f39553d.error("Error processing directory: " + directoryUrl.mo34366a(), e10);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    public final List<Zippable> m37751k(List<? extends Zippable> zippables) {
        ArrayList arrayList = new ArrayList();
        for (Zippable zippable : zippables) {
            if (zippable instanceof Zippable.b) {
                arrayList.add(zippable);
            } else if (zippable instanceof Zippable.c) {
                arrayList.add(zippable);
            } else if (zippable instanceof Zippable.a) {
                Zippable.a aVar = (Zippable.a) zippable;
                if (StringsJVM.m8997y(aVar.getDirectoryPath())) {
                    f39553d.warn("Skipping directory with empty path");
                } else {
                    InterfaceC9496e interfaceC9496eMo9414k = this.fileSystemAdapter.mo9414k(aVar.getDirectoryPath());
                    if (!this.fileSystemAdapter.mo9418o(interfaceC9496eMo9414k)) {
                        f39553d.warn("Skipping non-existent directory: " + aVar.getDirectoryPath());
                    } else if (this.fileSystemAdapter.mo9412i(interfaceC9496eMo9414k)) {
                        arrayList.addAll(m37750j(interfaceC9496eMo9414k, zippable.getPathInZip()));
                    } else {
                        f39553d.warn("Skipping non-directory: " + aVar.getDirectoryPath());
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: n */
    public final void m37752n(String operation, int result, Long bytesWritten) {
        String str;
        if (result == 0) {
            if (bytesWritten != null) {
                str = operation + " completed successfully, bytes written: " + bytesWritten;
            } else {
                str = operation + " completed successfully";
            }
            f39553d.mo1127j(str);
            return;
        }
        if (result == 2) {
            f39553d.error(operation + " failed: Write failed");
            return;
        }
        if (result == 4) {
            f39553d.error(operation + " failed: Invalid input");
            return;
        }
        if (result == 99) {
            f39553d.error(operation + " failed: Unknown error");
            return;
        }
        f39553d.error(operation + " failed: Unexpected error code " + result);
    }

    /* JADX INFO: renamed from: o */
    public final int m37753o(ZipCompression zipCompression) {
        int i10 = b.f39556a[zipCompression.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 6;
        }
        if (i10 == 4) {
            return 9;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: p */
    public final NativeZipEntry m37754p(Zippable zippable) {
        if (zippable instanceof Zippable.b) {
            return new NativeZipEntry(0, zippable.getPathInZip(), ((Zippable.b) zippable).getPath(), null);
        }
        if (zippable instanceof Zippable.c) {
            return new NativeZipEntry(1, zippable.getPathInZip(), null, StringsJVM.m8993u(((Zippable.c) zippable).getData()));
        }
        if (!(zippable instanceof Zippable.a)) {
            throw new NoWhenBranchMatchedException();
        }
        f39553d.error("Directory should be expanded before conversion");
        throw new IllegalStateException("Directory should be expanded before conversion");
    }
}
