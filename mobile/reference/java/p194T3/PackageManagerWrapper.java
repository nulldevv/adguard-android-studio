package p194T3;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Process;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Strings2;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p334f7.Collections4;
import p334f7._Arrays;
import p385k3.AndroidVersion;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: T3.c, reason: use source file name */
/* JADX INFO: compiled from: PackageManagerWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u001aJ'\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0012R\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u00020\u0013*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, m34209d2 = {"LT3/c;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "packageName", "Landroid/content/pm/ApplicationInfo;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/pm/ApplicationInfo;", "Landroid/content/pm/PackageInfo;", "e", "(Landroid/content/Context;)Landroid/content/pm/PackageInfo;", "", "uid", "", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;I)Ljava/util/List;", "", "j", "(Landroid/content/Context;Ljava/lang/String;)Z", "flags", "f", "(Landroid/content/Context;Ljava/lang/String;I)Landroid/content/pm/PackageInfo;", "c", "(Landroid/content/Context;)Ljava/util/List;", "b", "h", "LC3/n;", "Le7/g;", DateTokenConverter.CONVERTER_KEY, "()LC3/n;", "LOG", "k", "(Landroid/content/pm/PackageInfo;)Z", "isVpnApp", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PackageManagerWrapper {

    /* JADX INFO: renamed from: a */
    public static final PackageManagerWrapper f9981a = new PackageManagerWrapper();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy5 LOG = LazyJVM.m27662b(a.f9983e);

    /* JADX INFO: renamed from: T3.c$a */
    /* JADX INFO: compiled from: PackageManagerWrapper.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LC3/n;", "a", "()LC3/n;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Logger2> {

        /* JADX INFO: renamed from: e */
        public static final a f9983e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Logger2 invoke() {
            return LoggerFactory.f756a.m1215b(Reflection.m34216b(PackageManagerWrapper.class));
        }
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ PackageInfo m11479g(PackageManagerWrapper packageManagerWrapper, Context context, String str, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = 0;
        }
        return packageManagerWrapper.m11485f(context, str, i10);
    }

    /* JADX INFO: renamed from: a */
    public final ApplicationInfo m11480a(Context context, String packageName) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(packageName, "packageName");
        try {
            return context.getPackageManager().getApplicationInfo(packageName, 0);
        } catch (Throwable unused) {
            m11483d().warn("Error getting application info for the " + packageName + " package. Likely, it hasn't been installed");
            return null;
        }
    }

    @SuppressLint({"QueryPermissionsNeeded", "NewApi"})
    /* JADX INFO: renamed from: b */
    public final List<PackageInfo> m11481b(Context context) {
        Intrinsics3.m34267g(context, "context");
        List<PackageInfo> listM28624m = Collections4.m28624m();
        Logger2 logger2M11483d = m11483d();
        try {
            List<PackageInfo> installedPackages = AndroidVersion.f36465a.m33752i() ? context.getPackageManager().getInstalledPackages(PackageManager.PackageInfoFlags.of(4224)) : context.getPackageManager().getInstalledPackages(4224);
            Intrinsics3.m34264d(installedPackages);
            return installedPackages;
        } catch (Throwable th) {
            logger2M11483d.error("The error occurred while getting list of installed application", th);
            return listM28624m;
        }
    }

    /* JADX INFO: renamed from: c */
    public final List<PackageInfo> m11482c(Context context) {
        Intrinsics3.m34267g(context, "context");
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(132);
        Intrinsics3.m34266f(installedPackages, "getInstalledPackages(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : installedPackages) {
            PackageInfo packageInfo = (PackageInfo) obj;
            if (!Intrinsics3.m34262b(packageInfo.packageName, context.getPackageName())) {
                PackageManagerWrapper packageManagerWrapper = f9981a;
                Intrinsics3.m34264d(packageInfo);
                if (packageManagerWrapper.m11489k(packageInfo)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final Logger2 m11483d() {
        return (Logger2) LOG.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final PackageInfo m11484e(Context context) {
        Intrinsics3.m34267g(context, "context");
        String packageName = context.getPackageName();
        Intrinsics3.m34266f(packageName, "getPackageName(...)");
        return m11479g(this, context, packageName, 0, 4, null);
    }

    /* JADX INFO: renamed from: f */
    public final PackageInfo m11485f(Context context, String packageName, int flags) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(packageName, "packageName");
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getPackageInfo(packageName, flags);
            }
            return null;
        } catch (Throwable th) {
            m11483d().warn("Error getting package info for the " + packageName + " package. Likely, it hasn't been installed", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final List<String> m11486h(Context context, int uid) {
        int i10;
        String[] packagesForUid;
        int i11;
        int iHashCode = Process.myUserHandle().hashCode();
        if (iHashCode == 0 || uid >= (i11 = 100000 * iHashCode)) {
            i10 = uid;
        } else {
            i10 = uid < 10000 ? i11 + uid : (iHashCode * 10000) + uid;
        }
        try {
            packagesForUid = context.getPackageManager().getPackagesForUid(i10);
        } catch (SecurityException e10) {
            if (m11483d().mo1122c()) {
                m11483d().warn("Cannot get package name by uid: " + uid, e10);
            }
            packagesForUid = null;
        }
        if (packagesForUid != null) {
            return _Arrays.m28519y0(packagesForUid);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final List<PackageInfo> m11487i(Context context, int uid) {
        Intrinsics3.m34267g(context, "context");
        List<String> listM11486h = m11486h(context, uid);
        ArrayList arrayList = new ArrayList();
        if (listM11486h != null) {
            for (String str : listM11486h) {
                try {
                    arrayList.add(context.getPackageManager().getPackageInfo(str, 4224));
                } catch (PackageManager.NameNotFoundException unused) {
                    f9981a.m11483d().warn("Cannot find package info for the installed package: " + str);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m11488j(Context context, String packageName) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(packageName, "packageName");
        try {
            return context.getPackageManager().getApplicationInfo(packageName, 0).packageName != null;
        } catch (Throwable unused) {
            m11483d().warn("Error getting application info for the " + packageName + " package. Likely, it hasn't been installed");
            return false;
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m11489k(PackageInfo packageInfo) {
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        if (applicationInfo == null || !applicationInfo.enabled) {
            return false;
        }
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        ServiceInfo serviceInfo = null;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo2 : serviceInfoArr) {
                String str = serviceInfo2.permission;
                if (str != null) {
                    Intrinsics3.m34264d(str);
                    if (Strings2.m9014N(str, "android.permission.BIND_VPN_SERVICE", true)) {
                        serviceInfo = serviceInfo2;
                        break;
                    }
                }
            }
        }
        boolean z9 = serviceInfo != null;
        if (z9) {
            f9981a.m11483d().debug("A VPN app has been detected: " + packageInfo.packageName);
        }
        return z9;
    }
}
