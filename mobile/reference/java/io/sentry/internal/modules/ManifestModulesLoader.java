package io.sentry.internal.modules;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.util.ClassLoaderUtils;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: io.sentry.internal.modules.c, reason: use source file name */
/* JADX INFO: compiled from: ManifestModulesLoader.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ManifestModulesLoader extends ModulesLoader {

    /* JADX INFO: renamed from: d */
    public final Pattern f35350d;

    /* JADX INFO: renamed from: e */
    public final Pattern f35351e;

    /* JADX INFO: renamed from: f */
    public final ClassLoader f35352f;

    /* JADX INFO: renamed from: io.sentry.internal.modules.c$a */
    /* JADX INFO: compiled from: ManifestModulesLoader.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f35353a;

        /* JADX INFO: renamed from: b */
        public final String f35354b;

        public a(String str, String str2) {
            this.f35353a = str;
            this.f35354b = str2;
        }
    }

    public ManifestModulesLoader(ILogger iLogger) {
        this(ManifestModulesLoader.class.getClassLoader(), iLogger);
    }

    @Override // io.sentry.internal.modules.ModulesLoader
    /* JADX INFO: renamed from: b */
    public Map<String, String> mo30971b() {
        HashMap map = new HashMap();
        for (a aVar : m31802e()) {
            map.put(aVar.f35353a, aVar.f35354b);
        }
        return map;
    }

    /* JADX INFO: renamed from: d */
    public final a m31801d(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = this.f35351e.matcher(str);
        if (matcher.matches() && matcher.groupCount() == 2) {
            return new a(matcher.group(1), matcher.group(2));
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final List<a> m31802e() {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = this.f35352f.getResources("META-INF/MANIFEST.MF");
            while (resources.hasMoreElements()) {
                a aVarM31801d = m31801d(m31803f(resources.nextElement()));
                if (aVarM31801d != null) {
                    arrayList.add(aVarM31801d);
                }
            }
        } catch (Throwable th) {
            this.f35356a.mo30036b(SentryLevel.ERROR, "Unable to detect modules via manifest files.", th);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final String m31803f(URL url) {
        Matcher matcher = this.f35350d.matcher(url.toString());
        if (matcher.matches() && matcher.groupCount() == 1) {
            return matcher.group(1);
        }
        return null;
    }

    public ManifestModulesLoader(ClassLoader classLoader, ILogger iLogger) {
        super(iLogger);
        this.f35350d = Pattern.compile(".*/(.+)!/META-INF/MANIFEST.MF");
        this.f35351e = Pattern.compile("(.*?)-(\\d+\\.\\d+.*).jar");
        this.f35352f = ClassLoaderUtils.m32702a(classLoader);
    }
}
