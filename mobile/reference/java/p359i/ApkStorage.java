package p359i;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Charsets;
import p139N8.Regex4;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p139N8._Strings;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7._Arrays;
import p334f7._Collections;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: i.b, reason: use source file name */
/* JADX INFO: compiled from: ApkStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u0000 02\u00020\u0001:\u0002\u001a9B;\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0014\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u001d¢\u0006\u0004\b \u0010!J!\u0010$\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b&\u0010\u001fJ\u0017\u0010'\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b'\u0010\u001fJ\u0019\u0010(\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u0010/J\u0019\u00101\u001a\u0004\u0018\u00010\u00062\u0006\u0010-\u001a\u00020\u0006H\u0002¢\u0006\u0004\b1\u00102J\u001b\u00103\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b3\u00102J\u0017\u00105\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u00102J#\u00107\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b7\u00108J\u0011\u00109\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b9\u0010:J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0002¢\u0006\u0004\b;\u0010<R \u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010>R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010>R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010?R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010@R\u0014\u0010A\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010>R\u0014\u0010C\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010B¨\u0006D"}, m34209d2 = {"Li/b;", "", "Lkotlin/Function0;", "", "Li/b$b;", "directoriesProvider", "", "apkFileName", "appPackageName", "", "installedVersionCode", "Landroid/content/pm/PackageManager;", "packageManager", "<init>", "(Lt7/a;Ljava/lang/String;Ljava/lang/String;JLandroid/content/pm/PackageManager;)V", "version", "Ljava/io/File;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)Ljava/io/File;", "q", "e", Action.FILE_ATTRIBUTE, "", "j", "(Ljava/io/File;Ljava/lang/String;)Z", "temp", "a", "(Ljava/io/File;Ljava/lang/String;)Ljava/io/File;", "keep", "Le7/E;", "o", "(Ljava/io/File;)V", "p", "()V", "apkVersionName", "announcedVersion", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Ljava/lang/String;)Z", "m", "n", "l", "(Ljava/io/File;)Ljava/lang/String;", "Landroid/content/pm/PackageInfo;", "k", "(Ljava/io/File;)Landroid/content/pm/PackageInfo;", Action.NAME_ATTRIBUTE, "g", "(Ljava/lang/String;)Z", "h", "r", "(Ljava/lang/String;)Ljava/lang/String;", "s", "value", "f", "suffix", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "b", "()Ljava/io/File;", "t", "()Ljava/util/List;", "Lt7/a;", "Ljava/lang/String;", "J", "Landroid/content/pm/PackageManager;", "stem", "Ljava/lang/Object;", "lock", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ApkStorage {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f32861i = LoggerFactory.f756a.m1215b(Reflection.m34216b(ApkStorage.class));

    /* JADX INFO: renamed from: j */
    public static final Regex4 f32862j = new Regex4("[^A-Za-z0-9._-]");

    /* JADX INFO: renamed from: k */
    public static final Regex4 f32863k = new Regex4("^[A-Za-z0-9._-]+(?:-[0-9a-f]{8})?$");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC10177a<List<Directory>> directoriesProvider;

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
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Li/b$b;", "", "Ljava/io/File;", Action.FILE_ATTRIBUTE, "", "public", "<init>", "(Ljava/io/File;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/io/File;", "()Ljava/io/File;", "b", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Directory {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final File file;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean public;

        public Directory(File file, boolean z9) {
            Intrinsics3.m34267g(file, "file");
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
            return Intrinsics3.m34262b(this.file, directory.file) && this.public == directory.public;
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
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(B)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Byte, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final c f32873e = new c();

        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final CharSequence m29660a(byte b10) {
            String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b10)}, 1));
            Intrinsics3.m34266f(str, "format(...)");
            return str;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Byte b10) {
            return m29660a(b10.byteValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApkStorage(InterfaceC10177a<? extends List<Directory>> directoriesProvider, String apkFileName, String appPackageName, long j10, PackageManager packageManager) {
        Intrinsics3.m34267g(directoriesProvider, "directoriesProvider");
        Intrinsics3.m34267g(apkFileName, "apkFileName");
        Intrinsics3.m34267g(appPackageName, "appPackageName");
        Intrinsics3.m34267g(packageManager, "packageManager");
        this.directoriesProvider = directoriesProvider;
        this.apkFileName = apkFileName;
        this.appPackageName = appPackageName;
        this.installedVersionCode = j10;
        this.packageManager = packageManager;
        this.stem = Strings2.m9067u0(apkFileName, ".apk");
        this.lock = new Object();
    }

    /* JADX INFO: renamed from: a */
    public final File m29638a(File temp, String version) {
        File fileM29641d;
        Intrinsics3.m34267g(temp, "temp");
        synchronized (this.lock) {
            try {
                fileM29641d = m29641d(version);
                if (fileM29641d != null) {
                    if (fileM29641d.exists() && !fileM29641d.delete()) {
                        f32861i.warn("Cannot replace the stored APK " + fileM29641d.getName());
                    } else if (!temp.renameTo(fileM29641d)) {
                        f32861i.warn("Cannot rename " + temp.getName() + " to " + fileM29641d.getName());
                    }
                    fileM29641d = null;
                } else {
                    fileM29641d = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fileM29641d;
    }

    /* JADX INFO: renamed from: b */
    public final File m29639b() {
        Directory directory = (Directory) _Collections.m28216n0(m29657t());
        if (directory != null) {
            return directory.getFile();
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final File m29640c(String version, String suffix) throws NoSuchAlgorithmException {
        String str;
        File fileM29639b = m29639b();
        if (fileM29639b == null) {
            return null;
        }
        String strM29656s = m29656s(version);
        if (strM29656s == null) {
            str = this.stem + suffix;
        } else {
            str = this.stem + "-" + strM29656s + suffix;
        }
        return new File(fileM29639b, str);
    }

    /* JADX INFO: renamed from: d */
    public final File m29641d(String version) {
        return m29640c(version, ".apk");
    }

    /* JADX INFO: renamed from: e */
    public final File m29642e(String version) {
        File file;
        synchronized (this.lock) {
            String strM29656s = m29656s(version);
            file = null;
            if (strM29656s != null) {
                Iterator<Directory> it = m29657t().iterator();
                while (it.hasNext()) {
                    File file2 = new File(it.next().getFile(), this.stem + "-" + strM29656s + ".apk");
                    if (file2.isFile()) {
                        String strM29649l = m29649l(file2);
                        Intrinsics3.m34264d(version);
                        if (m29646i(strM29649l, version)) {
                            file = file2;
                            break;
                        }
                        f32861i.info("Stored APK " + file2.getName() + " does not match the announced version, deleting it");
                        file2.delete();
                    }
                }
            }
        }
        return file;
    }

    /* JADX INFO: renamed from: f */
    public final String m29643f(String value) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        Intrinsics3.m34266f(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics3.m34264d(bArrDigest);
        return _Collections.m28223u0(_Arrays.m28507o0(bArrDigest, 4), "", null, null, 0, null, c.f32873e, 30, null);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m29644g(String name) {
        return StringsJVM.m8995w(name, ".apk", false, 2, null) && m29655r(name) != null;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m29645h(String name) {
        if (!StringsJVM.m8995w(name, ".apk.part", false, 2, null)) {
            return false;
        }
        String str = this.stem;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".apk.part");
        return Intrinsics3.m34262b(name, sb.toString()) || m29655r(name) != null;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m29646i(String apkVersionName, String announcedVersion) {
        if (apkVersionName == null || StringsJVM.m8997y(apkVersionName)) {
            return false;
        }
        if (Intrinsics3.m34262b(announcedVersion, apkVersionName)) {
            return true;
        }
        if (!StringsJVM.m8988K(announcedVersion, apkVersionName + ".", false, 2, null)) {
            return false;
        }
        String strM9065s0 = Strings2.m9065s0(announcedVersion, apkVersionName + ".");
        return strM9065s0.length() > 0 && !Strings2.m9016O(strM9065s0, CoreConstants.DOT, false, 2, null);
    }

    /* JADX INFO: renamed from: j */
    public final boolean m29647j(File file, String version) {
        Intrinsics3.m34267g(file, "file");
        if (version == null) {
            return false;
        }
        if (!(!StringsJVM.m8997y(version))) {
            version = null;
        }
        if (version == null) {
            return false;
        }
        return m29646i(m29649l(file), version);
    }

    /* JADX INFO: renamed from: k */
    public final PackageInfo m29648k(File file) {
        try {
            return this.packageManager.getPackageArchiveInfo(file.getAbsolutePath(), 0);
        } catch (Exception e10) {
            f32861i.warn("Cannot read the APK " + file.getName(), e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final String m29649l(File file) {
        PackageInfo packageInfoM29648k = m29648k(file);
        if (packageInfoM29648k == null) {
            return null;
        }
        if (!Intrinsics3.m34262b(packageInfoM29648k.packageName, this.appPackageName)) {
            packageInfoM29648k = null;
        }
        if (packageInfoM29648k != null) {
            return packageInfoM29648k.versionName;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final void m29650m(File file) {
        if (System.currentTimeMillis() - file.lastModified() > CoreConstants.MILLIS_IN_ONE_HOUR) {
            f32861i.info("Deleting the abandoned download " + file.getName());
            file.delete();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m29651n(File file) {
        PackageInfo packageInfoM29648k = m29648k(file);
        if (packageInfoM29648k == null || !Intrinsics3.m34262b(packageInfoM29648k.packageName, this.appPackageName) || packageInfoM29648k.versionCode <= this.installedVersionCode) {
            f32861i.info("Deleting the stale APK " + file.getName());
            file.delete();
        }
    }

    /* JADX INFO: renamed from: o */
    public final void m29652o(File keep) {
        Intrinsics3.m34267g(keep, "keep");
        synchronized (this.lock) {
            try {
                Iterator<Directory> it = m29657t().iterator();
                while (it.hasNext()) {
                    File[] fileArrListFiles = it.next().getFile().listFiles();
                    if (fileArrListFiles != null) {
                        Intrinsics3.m34264d(fileArrListFiles);
                        for (File file : fileArrListFiles) {
                            if (file.isFile() && !Intrinsics3.m34262b(file.getAbsolutePath(), keep.getAbsolutePath())) {
                                String name = file.getName();
                                Intrinsics3.m34266f(name, "getName(...)");
                                if (m29644g(name)) {
                                    f32861i.info("Deleting the APK of another version: " + file.getName());
                                    file.delete();
                                }
                            }
                        }
                    }
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m29653p() {
        synchronized (this.lock) {
            try {
                for (Directory directory : m29657t()) {
                    File[] fileArrListFiles = directory.getFile().listFiles();
                    if (fileArrListFiles != null) {
                        Intrinsics3.m34264d(fileArrListFiles);
                        for (File file : fileArrListFiles) {
                            if (file.isFile()) {
                                String name = file.getName();
                                Intrinsics3.m34266f(name, "getName(...)");
                                if (m29644g(name)) {
                                    Intrinsics3.m34264d(file);
                                    m29651n(file);
                                } else {
                                    String name2 = file.getName();
                                    Intrinsics3.m34266f(name2, "getName(...)");
                                    if (m29645h(name2)) {
                                        Intrinsics3.m34264d(file);
                                        m29650m(file);
                                    } else if (Intrinsics3.m34262b(file.getName(), this.apkFileName) && !directory.getPublic()) {
                                        file.delete();
                                    }
                                }
                            }
                        }
                    }
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    public final File m29654q(String version) {
        return m29640c(version, ".apk.part");
    }

    /* JADX INFO: renamed from: r */
    public final String m29655r(String name) {
        String strM9067u0;
        if (StringsJVM.m8995w(name, ".apk.part", false, 2, null)) {
            strM9067u0 = Strings2.m9067u0(name, ".apk.part");
        } else {
            if (!StringsJVM.m8995w(name, ".apk", false, 2, null)) {
                return null;
            }
            strM9067u0 = Strings2.m9067u0(name, ".apk");
        }
        if (!StringsJVM.m8988K(strM9067u0, this.stem + "-", false, 2, null)) {
            return null;
        }
        String strM9065s0 = Strings2.m9065s0(strM9067u0, this.stem + "-");
        if (f32863k.m8871e(strM9065s0)) {
            return strM9065s0;
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public final String m29656s(String version) throws NoSuchAlgorithmException {
        if (version != null) {
            if (!(!StringsJVM.m8997y(version))) {
                version = null;
            }
            if (version != null) {
                String strM8830m1 = _Strings.m8830m1(f32862j.m8872f(version, "_"), 32);
                if (strM8830m1.length() == 0) {
                    return null;
                }
                if (Intrinsics3.m34262b(strM8830m1, version)) {
                    return strM8830m1;
                }
                return strM8830m1 + "-" + m29643f(version);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public final List<Directory> m29657t() {
        if (StringsJVM.m8997y(this.stem)) {
            return Collections4.m28624m();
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
