package p530x5;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.CharJVM;
import p139N8.StringsJVM;
import p194T3.PackageManagerWrapper;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Arrays;
import p477s7.JvmPlatformAnnotations;
import p528x3.CloseableExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: x5.a, reason: use source file name */
/* JADX INFO: compiled from: Android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"Lx5/a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "b", "(Landroid/content/Context;)Ljava/lang/String;", "Landroid/content/pm/ApplicationInfo;", "applicationInfo", "", "a", "(Landroid/content/pm/ApplicationInfo;)Ljava/util/List;", "Landroid/net/Uri;", "uri", "Le7/E;", "c", "(Landroid/content/Context;Landroid/net/Uri;)V", "LC3/n;", "LC3/n;", "LOG", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Android2 {

    /* JADX INFO: renamed from: a */
    public static final Android2 f41758a = new Android2();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 LOG = LoggerFactory.f756a.m1215b(Reflection.m34216b(Android2.class));

    /* JADX INFO: renamed from: x5.a$a */
    /* JADX INFO: compiled from: Android.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "", "a", "(B)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Byte, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f41760e = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final CharSequence m39877a(byte b10) {
            String string = Integer.toString((b10 & 255) + 256, CharJVM.m8842a(16));
            Intrinsics3.m34266f(string, "toString(...)");
            String strSubstring = string.substring(1);
            Intrinsics3.m34266f(strSubstring, "substring(...)");
            return strSubstring;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ CharSequence invoke(Byte b10) {
            return m39877a(b10.byteValue());
        }
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: b */
    public static final String m39874b(Context context) {
        Intrinsics3.m34267g(context, "context");
        try {
            PackageInfo packageInfoM11484e = PackageManagerWrapper.f9981a.m11484e(context);
            if ((packageInfoM11484e != null ? packageInfoM11484e.applicationInfo : null) == null) {
                LOG.info("Application info doesn't exist, can't count the APK size");
                return null;
            }
            ApplicationInfo applicationInfo = packageInfoM11484e.applicationInfo;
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
    public final List<String> m39875a(ApplicationInfo applicationInfo) {
        Intrinsics3.m34267g(applicationInfo, "applicationInfo");
        List<String> listM28624m = Collections4.m28624m();
        Logger2 logger2 = LOG;
        try {
            JarFile jarFile = new JarFile(applicationInfo.sourceDir);
            Enumeration<JarEntry> enumerationEntries = jarFile.entries();
            Intrinsics3.m34266f(enumerationEntries, "entries(...)");
            ArrayList list = Collections.list(enumerationEntries);
            Intrinsics3.m34266f(list, "list(...)");
            ArrayList<JarEntry> arrayList = new ArrayList();
            for (Object obj : list) {
                String name = ((JarEntry) obj).getName();
                Intrinsics3.m34266f(name, "getName(...)");
                if (StringsJVM.m8995w(name, "dex", false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
            for (JarEntry jarEntry : arrayList) {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                InputStream inputStream = jarFile.getInputStream(jarEntry);
                byte[] bArr = new byte[8192];
                while (inputStream.available() != 0) {
                    messageDigest.update(bArr, 0, inputStream.read(bArr));
                }
                byte[] bArrDigest = messageDigest.digest();
                Intrinsics3.m34266f(bArrDigest, "digest(...)");
                String strM28495c0 = _Arrays.m28495c0(bArrDigest, "", null, null, 0, null, a.f41760e, 30, null);
                Intrinsics3.m34264d(inputStream);
                CloseableExtensions.m39813a(inputStream);
                arrayList2.add(strM28495c0);
            }
            CloseableExtensions.m39813a(jarFile);
            return arrayList2;
        } catch (Throwable th) {
            logger2.error("The error occurred while magic numbers generating the Lost serial", th);
            return listM28624m;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m39876c(Context context, Uri uri) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(uri, "uri");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        intent.addFlags(1);
        context.startActivity(intent);
    }
}
