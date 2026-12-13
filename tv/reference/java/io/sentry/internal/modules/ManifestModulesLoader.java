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
/* JADX INFO: loaded from: classes2.dex */
public final class ManifestModulesLoader extends ModulesLoader {

    /* JADX INFO: renamed from: d */
    public final Pattern f15498d;

    /* JADX INFO: renamed from: e */
    public final Pattern f15499e;

    /* JADX INFO: renamed from: f */
    public final ClassLoader f15500f;

    /* JADX INFO: renamed from: io.sentry.internal.modules.c$a */
    /* JADX INFO: compiled from: ManifestModulesLoader.java */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final String f15501a;

        /* JADX INFO: renamed from: b */
        public final String f15502b;

        public a(String str, String str2) {
            this.f15501a = str;
            this.f15502b = str2;
        }
    }

    public ManifestModulesLoader(ILogger iLogger) {
        this(ManifestModulesLoader.class.getClassLoader(), iLogger);
    }

    @Override // io.sentry.internal.modules.ModulesLoader
    /* JADX INFO: renamed from: b */
    public Map<String, String> mo16791b() {
        HashMap map = new HashMap();
        for (a aVar : m17622e()) {
            map.put(aVar.f15501a, aVar.f15502b);
        }
        return map;
    }

    /* JADX INFO: renamed from: d */
    public final a m17621d(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = this.f15499e.matcher(str);
        if (matcher.matches() && matcher.groupCount() == 2) {
            return new a(matcher.group(1), matcher.group(2));
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public final List<a> m17622e() {
        ArrayList arrayList = new ArrayList();
        try {
            Enumeration<URL> resources = this.f15500f.getResources("META-INF/MANIFEST.MF");
            while (resources.hasMoreElements()) {
                a aVarM17621d = m17621d(m17623f(resources.nextElement()));
                if (aVarM17621d != null) {
                    arrayList.add(aVarM17621d);
                }
            }
        } catch (Throwable th) {
            this.f15504a.mo15856b(SentryLevel.ERROR, "Unable to detect modules via manifest files.", th);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final String m17623f(URL url) {
        Matcher matcher = this.f15498d.matcher(url.toString());
        if (matcher.matches() && matcher.groupCount() == 1) {
            return matcher.group(1);
        }
        return null;
    }

    public ManifestModulesLoader(ClassLoader classLoader, ILogger iLogger) {
        super(iLogger);
        this.f15498d = Pattern.compile(".*/(.+)!/META-INF/MANIFEST.MF");
        this.f15499e = Pattern.compile("(.*?)-(\\d+\\.\\d+.*).jar");
        this.f15500f = ClassLoaderUtils.m18522a(classLoader);
    }
}
