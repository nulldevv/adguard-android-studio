package p201W2;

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
import p016B6.InterfaceC0107a;
import p197V7.Strings2;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p382n2.AndroidVersion;
import p386n6.Collections5;
import p386n6._Arrays;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: W2.c, reason: use source file name */
/* JADX INFO: compiled from: PackageManagerWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u000e¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u001aJ'\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u0012R\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u00020\u0013*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006%"}, m19802d2 = {"LW2/c;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "packageName", "Landroid/content/pm/ApplicationInfo;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/pm/ApplicationInfo;", "Landroid/content/pm/PackageInfo;", "e", "(Landroid/content/Context;)Landroid/content/pm/PackageInfo;", "", "uid", "", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;I)Ljava/util/List;", "", "j", "(Landroid/content/Context;Ljava/lang/String;)Z", "flags", "f", "(Landroid/content/Context;Ljava/lang/String;I)Landroid/content/pm/PackageInfo;", "c", "(Landroid/content/Context;)Ljava/util/List;", "b", "h", "LF2/n;", "Lm6/g;", DateTokenConverter.CONVERTER_KEY, "()LF2/n;", "LOG", "k", "(Landroid/content/pm/PackageInfo;)Z", "isVpnApp", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PackageManagerWrapper {

    /* JADX INFO: renamed from: a */
    public static final PackageManagerWrapper f6089a = new PackageManagerWrapper();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy5 LOG = LazyJVM.m21605a(a.f6091e);

    /* JADX INFO: renamed from: W2.c$a */
    /* JADX INFO: compiled from: PackageManagerWrapper.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LF2/n;", "a", "()LF2/n;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Logger2> {

        /* JADX INFO: renamed from: e */
        public static final a f6091e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Logger2 invoke() {
            return LoggerFactory.f1319a.m1582b(Reflection.m19809b(PackageManagerWrapper.class));
        }
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ PackageInfo m7308g(PackageManagerWrapper packageManagerWrapper, Context context, String str, int i9, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            i9 = 0;
        }
        return packageManagerWrapper.m7314f(context, str, i9);
    }

    /* JADX INFO: renamed from: a */
    public final ApplicationInfo m7309a(Context context, String packageName) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(packageName, "packageName");
        try {
            return context.getPackageManager().getApplicationInfo(packageName, 0);
        } catch (Throwable unused) {
            m7312d().warn("Error getting application info for the " + packageName + " package. Likely, it hasn't been installed");
            return null;
        }
    }

    @SuppressLint({"QueryPermissionsNeeded", "NewApi"})
    /* JADX INFO: renamed from: b */
    public final List<PackageInfo> m7310b(Context context) {
        Intrinsics.m19859f(context, "context");
        List<PackageInfo> listM22325m = Collections5.m22325m();
        Logger2 logger2M7312d = m7312d();
        try {
            List<PackageInfo> installedPackages = AndroidVersion.f18740a.m21836i() ? context.getPackageManager().getInstalledPackages(PackageManager.PackageInfoFlags.of(4224)) : context.getPackageManager().getInstalledPackages(4224);
            Intrinsics.m19856c(installedPackages);
            return installedPackages;
        } catch (Throwable th) {
            logger2M7312d.error("The error occurred while getting list of installed application", th);
            return listM22325m;
        }
    }

    /* JADX INFO: renamed from: c */
    public final List<PackageInfo> m7311c(Context context) {
        Intrinsics.m19859f(context, "context");
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(132);
        Intrinsics.m19858e(installedPackages, "getInstalledPackages(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : installedPackages) {
            PackageInfo packageInfo = (PackageInfo) obj;
            if (!Intrinsics.m19854a(packageInfo.packageName, context.getPackageName())) {
                PackageManagerWrapper packageManagerWrapper = f6089a;
                Intrinsics.m19856c(packageInfo);
                if (packageManagerWrapper.m7318k(packageInfo)) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final Logger2 m7312d() {
        return (Logger2) LOG.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final PackageInfo m7313e(Context context) {
        Intrinsics.m19859f(context, "context");
        String packageName = context.getPackageName();
        Intrinsics.m19858e(packageName, "getPackageName(...)");
        return m7308g(this, context, packageName, 0, 4, null);
    }

    /* JADX INFO: renamed from: f */
    public final PackageInfo m7314f(Context context, String packageName, int flags) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(packageName, "packageName");
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                return packageManager.getPackageInfo(packageName, flags);
            }
            return null;
        } catch (Throwable th) {
            m7312d().warn("Error getting package info for the " + packageName + " package. Likely, it hasn't been installed", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    public final List<String> m7315h(Context context, int uid) {
        int i9;
        String[] packagesForUid;
        int i10;
        int iHashCode = Process.myUserHandle().hashCode();
        if (iHashCode == 0 || uid >= (i10 = 100000 * iHashCode)) {
            i9 = uid;
        } else {
            i9 = uid < 10000 ? i10 + uid : (iHashCode * 10000) + uid;
        }
        try {
            packagesForUid = context.getPackageManager().getPackagesForUid(i9);
        } catch (SecurityException e9) {
            if (m7312d().mo1492d()) {
                m7312d().warn("Cannot get package name by uid: " + uid, e9);
            }
            packagesForUid = null;
        }
        if (packagesForUid != null) {
            return _Arrays.m22214u0(packagesForUid);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final List<PackageInfo> m7316i(Context context, int uid) {
        Intrinsics.m19859f(context, "context");
        List<String> listM7315h = m7315h(context, uid);
        ArrayList arrayList = new ArrayList();
        if (listM7315h != null) {
            for (String str : listM7315h) {
                try {
                    arrayList.add(context.getPackageManager().getPackageInfo(str, 4224));
                } catch (PackageManager.NameNotFoundException unused) {
                    f6089a.m7312d().warn("Cannot find package info for the installed package: " + str);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m7317j(Context context, String packageName) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(packageName, "packageName");
        try {
            return context.getPackageManager().getApplicationInfo(packageName, 0).packageName != null;
        } catch (Throwable unused) {
            m7312d().warn("Error getting application info for the " + packageName + " package. Likely, it hasn't been installed");
            return false;
        }
    }

    /* JADX INFO: renamed from: k */
    public final boolean m7318k(PackageInfo packageInfo) {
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
                    Intrinsics.m19856c(str);
                    if (Strings2.m7160N(str, "android.permission.BIND_VPN_SERVICE", true)) {
                        serviceInfo = serviceInfo2;
                        break;
                    }
                }
            }
        }
        boolean z9 = serviceInfo != null;
        if (z9) {
            f6089a.m7312d().debug("A VPN app has been detected: " + packageInfo.packageName);
        }
        return z9;
    }
}
