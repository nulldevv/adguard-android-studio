package p329i;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p016B6.InterfaceC0107a;
import p197V7.Charsets;
import p197V7.Regex4;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p197V7._Strings;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6._Arrays;
import p386n6._Collections;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: i.b, reason: use source file name */
/* JADX INFO: compiled from: ApkStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u0000 02\u00020\u0001:\u0002\u001a9B;\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001d¢\u0006\u0004\b \u0010!J!\u0010$\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b&\u0010\u001fJ\u0017\u0010'\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b'\u0010\u001fJ\u0019\u0010(\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u0010/J\u0019\u00101\u001a\u0004\u0018\u00010\u00062\u0006\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u00102J\u001b\u00103\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b3\u00102J\u0017\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00102J#\u00107\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u00108J\u0011\u00109\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b;\u0010<R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010>R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010>R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010?R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010@R\u0014\u0010A\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010>R\u0014\u0010C\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010B¨\u0006D"}, m19802d2 = {"Li/b;", "", "Lkotlin/Function0;", "", "Li/b$b;", "directoriesProvider", "", "apkFileName", "appPackageName", "", "installedVersionCode", "Landroid/content/pm/PackageManager;", "packageManager", "<init>", "(LB6/a;Ljava/lang/String;Ljava/lang/String;JLandroid/content/pm/PackageManager;)V", "version", "Ljava/io/File;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/io/File;", "q", "e", Action.FILE_ATTRIBUTE, "", "j", "(Ljava/io/File;Ljava/lang/String;)Z", "temp", "a", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "keep", "Lm6/E;", "o", "(Ljava/io/File;)V", "p", "()V", "apkVersionName", "announcedVersion", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/String;)Z", "m", "n", "l", "(Ljava/io/File;)Ljava/lang/String;", "Landroid/content/pm/PackageInfo;", "k", "(Ljava/io/File;)Landroid/content/pm/PackageInfo;", Action.NAME_ATTRIBUTE, "g", "(Ljava/lang/String;)Z", "h", "r", "(Ljava/lang/String;)Ljava/lang/String;", "s", "value", "f", "suffix", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "b", "()Ljava/io/File;", "t", "()Ljava/util/List;", "LB6/a;", "Ljava/lang/String;", "J", "Landroid/content/pm/PackageManager;", "stem", "Ljava/lang/Object;", "lock", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ApkStorage {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f13818i = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ApkStorage.class));

    /* JADX INFO: renamed from: j */
    public static final Regex4 f13819j = new Regex4("[^A-Za-z0-9._-]");

    /* JADX INFO: renamed from: k */
    public static final Regex4 f13820k = new Regex4("^[A-Za-z0-9._-]+(?:-[0-9a-f]{8})?$");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC0107a<List<Directory>> directoriesProvider;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String apkFileName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String appPackageName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final long installedVersionCode;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final PackageManager packageManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final String stem;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Object lock;

    /* JADX INFO: renamed from: i.b$b, reason: from toString */
    /* JADX INFO: compiled from: ApkStorage.kt */
    @Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"Li/b$b;", "", "Ljava/io/File;", Action.FILE_ATTRIBUTE, "", "public", "<init>", "(Ljava/io/File;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/io/File;", "()Ljava/io/File;", "b", "Z", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class Directory {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final File file;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean public;

        public Directory(File file, boolean z9) {
            Intrinsics.m19859f(file, "file");
            this.file = file;
            this.public = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final File getFile() {
            return this.file;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getPublic() {
            return this.public;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Directory)) {
                return false;
            }
            Directory directory = (Directory) other;
            return Intrinsics.m19854a(this.file, directory.file) && this.public == directory.public;
        }

        public int hashCode() {
            return (this.file.hashCode() * 31) + Boolean.hashCode(this.public);
        }

        public String toString() {
            return "Directory(file=" + this.file + ", public=" + this.public + ")";
        }
    }

    /* JADX INFO: renamed from: i.b$c */
    /* JADX INFO: compiled from: ApkStorage.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(B)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Byte, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final c f13830e = new c();

        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final CharSequence m15529a(byte b9) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b9)}, 1));
            Intrinsics.m19858e(str, "format(...)");
            return str;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Byte b9) {
            return m15529a(b9.byteValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApkStorage(InterfaceC0107a<? extends List<Directory>> directoriesProvider, String apkFileName, String appPackageName, long j9, PackageManager packageManager) {
        Intrinsics.m19859f(directoriesProvider, "directoriesProvider");
        Intrinsics.m19859f(apkFileName, "apkFileName");
        Intrinsics.m19859f(appPackageName, "appPackageName");
        Intrinsics.m19859f(packageManager, "packageManager");
        this.directoriesProvider = directoriesProvider;
        this.apkFileName = apkFileName;
        this.appPackageName = appPackageName;
        this.installedVersionCode = j9;
        this.packageManager = packageManager;
        this.stem = Strings2.m7213u0(apkFileName, ".apk");
        this.lock = new Object();
    }

    /* JADX INFO: renamed from: a */
    public final File m15507a(File temp, String version) {
        File fileM15510d;
        Intrinsics.m19859f(temp, "temp");
        synchronized (this.lock) {
            try {
                fileM15510d = m15510d(version);
                if (fileM15510d != null) {
                    if (fileM15510d.exists() && !fileM15510d.delete()) {
                        f13818i.warn("Cannot replace the stored APK " + fileM15510d.getName());
                    } else if (!temp.renameTo(fileM15510d)) {
                        f13818i.warn("Cannot rename " + temp.getName() + " to " + fileM15510d.getName());
                    }
                    fileM15510d = null;
                } else {
                    fileM15510d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fileM15510d;
    }

    /* JADX INFO: renamed from: b */
    public final File m15508b() {
        Directory directory = (Directory) _Collections.m21925o0(m15526t());
        if (directory != null) {
            return directory.getFile();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final File m15509c(String version, String suffix) throws NoSuchAlgorithmException {
        String str;
        File fileM15508b = m15508b();
        if (fileM15508b == null) {
            return null;
        }
        String strM15525s = m15525s(version);
        if (strM15525s == null) {
            str = this.stem + suffix;
        } else {
            str = this.stem + "-" + strM15525s + suffix;
        }
        return new File(fileM15508b, str);
    }

    /* JADX INFO: renamed from: d */
    public final File m15510d(String version) {
        return m15509c(version, ".apk");
    }

    /* JADX INFO: renamed from: e */
    public final File m15511e(String version) {
        File file;
        synchronized (this.lock) {
            String strM15525s = m15525s(version);
            file = null;
            if (strM15525s != null) {
                Iterator<Directory> it = m15526t().iterator();
                while (it.hasNext()) {
                    File file2 = new File(it.next().getFile(), this.stem + "-" + strM15525s + ".apk");
                    if (file2.isFile()) {
                        String strM15518l = m15518l(file2);
                        Intrinsics.m19856c(version);
                        if (m15515i(strM15518l, version)) {
                            file = file2;
                            break;
                        }
                        f13818i.info("Stored APK " + file2.getName() + " does not match the announced version, deleting it");
                        file2.delete();
                    }
                }
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: f */
    public final String m15512f(String value) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics.m19858e(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.m19856c(bArrDigest);
        return _Collections.m21932v0(_Arrays.m22205l0(bArrDigest, 4), "", null, null, 0, null, c.f13830e, 30, null);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m15513g(String name) {
        return StringsJVM.m7141w(name, ".apk", false, 2, null) && m15524r(name) != null;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m15514h(String name) {
        if (!StringsJVM.m7141w(name, ".apk.part", false, 2, null)) {
            return false;
        }
        String str = this.stem;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".apk.part");
        return Intrinsics.m19854a(name, sb.toString()) || m15524r(name) != null;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m15515i(String apkVersionName, String announcedVersion) {
        if (apkVersionName == null || StringsJVM.m7143y(apkVersionName)) {
            return false;
        }
        if (Intrinsics.m19854a(announcedVersion, apkVersionName)) {
            return true;
        }
        if (!StringsJVM.m7134K(announcedVersion, apkVersionName + ".", false, 2, null)) {
            return false;
        }
        String strM7211s0 = Strings2.m7211s0(announcedVersion, apkVersionName + ".");
        return strM7211s0.length() > 0 && !Strings2.m7162O(strM7211s0, CoreConstants.DOT, false, 2, null);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m15516j(File file, String version) {
        Intrinsics.m19859f(file, "file");
        if (version == null) {
            return false;
        }
        if (!(!StringsJVM.m7143y(version))) {
            version = null;
        }
        if (version == null) {
            return false;
        }
        return m15515i(m15518l(file), version);
    }

    /* JADX INFO: renamed from: k */
    public final PackageInfo m15517k(File file) {
        try {
            return this.packageManager.getPackageArchiveInfo(file.getAbsolutePath(), 0);
        } catch (Exception e9) {
            f13818i.warn("Cannot read the APK " + file.getName(), e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final String m15518l(File file) {
        PackageInfo packageInfoM15517k = m15517k(file);
        if (packageInfoM15517k == null) {
            return null;
        }
        if (!Intrinsics.m19854a(packageInfoM15517k.packageName, this.appPackageName)) {
            packageInfoM15517k = null;
        }
        if (packageInfoM15517k != null) {
            return packageInfoM15517k.versionName;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final void m15519m(File file) {
        if (System.currentTimeMillis() - file.lastModified() > CoreConstants.MILLIS_IN_ONE_HOUR) {
            f13818i.info("Deleting the abandoned download " + file.getName());
            file.delete();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m15520n(File file) {
        PackageInfo packageInfoM15517k = m15517k(file);
        if (packageInfoM15517k == null || !Intrinsics.m19854a(packageInfoM15517k.packageName, this.appPackageName) || packageInfoM15517k.versionCode <= this.installedVersionCode) {
            f13818i.info("Deleting the stale APK " + file.getName());
            file.delete();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m15521o(File keep) {
        Intrinsics.m19859f(keep, "keep");
        synchronized (this.lock) {
            try {
                Iterator<Directory> it = m15526t().iterator();
                while (it.hasNext()) {
                    File[] fileArrListFiles = it.next().getFile().listFiles();
                    if (fileArrListFiles != null) {
                        Intrinsics.m19856c(fileArrListFiles);
                        for (File file : fileArrListFiles) {
                            if (file.isFile() && !Intrinsics.m19854a(file.getAbsolutePath(), keep.getAbsolutePath())) {
                                String name = file.getName();
                                Intrinsics.m19858e(name, "getName(...)");
                                if (m15513g(name)) {
                                    f13818i.info("Deleting the APK of another version: " + file.getName());
                                    file.delete();
                                }
                            }
                        }
                    }
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m15522p() {
        synchronized (this.lock) {
            try {
                for (Directory directory : m15526t()) {
                    File[] fileArrListFiles = directory.getFile().listFiles();
                    if (fileArrListFiles != null) {
                        Intrinsics.m19856c(fileArrListFiles);
                        for (File file : fileArrListFiles) {
                            if (file.isFile()) {
                                String name = file.getName();
                                Intrinsics.m19858e(name, "getName(...)");
                                if (m15513g(name)) {
                                    Intrinsics.m19856c(file);
                                    m15520n(file);
                                } else {
                                    String name2 = file.getName();
                                    Intrinsics.m19858e(name2, "getName(...)");
                                    if (m15514h(name2)) {
                                        Intrinsics.m19856c(file);
                                        m15519m(file);
                                    } else if (Intrinsics.m19854a(file.getName(), this.apkFileName) && !directory.getPublic()) {
                                        file.delete();
                                    }
                                }
                            }
                        }
                    }
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final File m15523q(String version) {
        return m15509c(version, ".apk.part");
    }

    /* JADX INFO: renamed from: r */
    public final String m15524r(String name) {
        String strM7213u0;
        if (StringsJVM.m7141w(name, ".apk.part", false, 2, null)) {
            strM7213u0 = Strings2.m7213u0(name, ".apk.part");
        } else {
            if (!StringsJVM.m7141w(name, ".apk", false, 2, null)) {
                return null;
            }
            strM7213u0 = Strings2.m7213u0(name, ".apk");
        }
        if (!StringsJVM.m7134K(strM7213u0, this.stem + "-", false, 2, null)) {
            return null;
        }
        String strM7211s0 = Strings2.m7211s0(strM7213u0, this.stem + "-");
        if (f13820k.m7021e(strM7211s0)) {
            return strM7211s0;
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final String m15525s(String version) throws NoSuchAlgorithmException {
        if (version != null) {
            if (!(!StringsJVM.m7143y(version))) {
                version = null;
            }
            if (version != null) {
                String strM6982l1 = _Strings.m6982l1(f13819j.m7022f(version, "_"), 32);
                if (strM6982l1.length() == 0) {
                    return null;
                }
                if (Intrinsics.m19854a(strM6982l1, version)) {
                    return strM6982l1;
                }
                return strM6982l1 + "-" + m15512f(version);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public final List<Directory> m15526t() {
        if (StringsJVM.m7143y(this.stem)) {
            return Collections5.m22325m();
        }
        List<Directory> listInvoke = this.directoriesProvider.invoke();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listInvoke) {
            Directory directory = (Directory) obj;
            if (directory.getFile().isDirectory() || directory.getFile().mkdirs()) {
                if (directory.getFile().canWrite()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }
}
