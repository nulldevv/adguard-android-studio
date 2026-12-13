package p444t4;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import java.io.File;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import p003A2.CloseableExtensions;
import p007A6.JvmPlatformAnnotations;
import p197V7.CharJVM;
import p197V7.StringsJVM;
import p201W2.PackageManagerWrapper;
import p386n6.Collections5;
import p386n6.Iterables2;
import p386n6._Arrays;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: t4.a, reason: use source file name */
/* JADX INFO: compiled from: Android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"Lt4/a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "b", "(Landroid/content/Context;)Ljava/lang/String;", "Landroid/content/pm/ApplicationInfo;", "applicationInfo", "", "a", "(Landroid/content/pm/ApplicationInfo;)Ljava/util/List;", "Landroid/net/Uri;", "uri", "Lm6/E;", "c", "(Landroid/content/Context;Landroid/net/Uri;)V", "LF2/n;", "LF2/n;", "LOG", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Android2 {

    /* JADX INFO: renamed from: a */
    public static final Android2 f20764a = new Android2();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 LOG = LoggerFactory.f1319a.m1582b(Reflection.m19809b(Android2.class));

    /* JADX INFO: renamed from: t4.a$a */
    /* JADX INFO: compiled from: Android.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "it", "", "a", "(B)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Byte, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f20766e = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final CharSequence m24701a(byte b9) {
            String string = Integer.toString((b9 & 255) + 256, CharJVM.m6993a(16));
            Intrinsics.m19858e(string, "toString(...)");
            String strSubstring = string.substring(1);
            Intrinsics.m19858e(strSubstring, "substring(...)");
            return strSubstring;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Byte b9) {
            return m24701a(b9.byteValue());
        }
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: b */
    public static final String m24698b(Context context) {
        Intrinsics.m19859f(context, "context");
        try {
            PackageInfo packageInfoM7313e = PackageManagerWrapper.f6089a.m7313e(context);
            if ((packageInfoM7313e != null ? packageInfoM7313e.applicationInfo : null) == null) {
                LOG.info("Application info doesn't exist, can't count the APK size");
                return null;
            }
            ApplicationInfo applicationInfo = packageInfoM7313e.applicationInfo;
            String str = applicationInfo != null ? applicationInfo.publicSourceDir : null;
            if (str == null) {
                LOG.info("Public source directory doesn't exist, can't count the APK size");
                return null;
            }
            long length = new File(str).length();
            LOG.debug("The APK size is " + length + " bytes");
            return BigDecimal.valueOf((length / ((long) 1024)) / 1024.0d).setScale(2, RoundingMode.HALF_UP).toString();
        } catch (Throwable th) {
            LOG.error("Error occurred while counting the APK size", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final List<String> m24699a(ApplicationInfo applicationInfo) {
        Intrinsics.m19859f(applicationInfo, "applicationInfo");
        List<String> listM22325m = Collections5.m22325m();
        Logger2 logger2 = LOG;
        try {
            JarFile jarFile = new JarFile(applicationInfo.sourceDir);
            Enumeration<JarEntry> enumerationEntries = jarFile.entries();
            Intrinsics.m19858e(enumerationEntries, "entries(...)");
            ArrayList list = Collections.list(enumerationEntries);
            Intrinsics.m19858e(list, "list(...)");
            ArrayList<JarEntry> arrayList = new ArrayList();
            for (Object obj : list) {
                String name = ((JarEntry) obj).getName();
                Intrinsics.m19858e(name, "getName(...)");
                if (StringsJVM.m7141w(name, "dex", false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m22336x(arrayList, 10));
            for (JarEntry jarEntry : arrayList) {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                InputStream inputStream = jarFile.getInputStream(jarEntry);
                byte[] bArr = new byte[8192];
                while (inputStream.available() != 0) {
                    messageDigest.update(bArr, 0, inputStream.read(bArr));
                }
                byte[] bArrDigest = messageDigest.digest();
                Intrinsics.m19858e(bArrDigest, "digest(...)");
                String strM22194a0 = _Arrays.m22194a0(bArrDigest, "", null, null, 0, null, a.f20766e, 30, null);
                Intrinsics.m19856c(inputStream);
                CloseableExtensions.m84a(inputStream);
                arrayList2.add(strM22194a0);
            }
            CloseableExtensions.m84a(jarFile);
            return arrayList2;
        } catch (Throwable th) {
            logger2.error("The error occurred while magic numbers generating the Lost serial", th);
            return listM22325m;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m24700c(Context context, Uri uri) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(uri, "uri");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        intent.addFlags(1);
        context.startActivity(intent);
    }
}
