package p435o9;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import p446p9.SubstituteLoggingEvent;
import p457q9.NOPLoggerFactory;
import p457q9.SubstituteLogger;
import p457q9.SubstituteLoggerFactory;
import p457q9.Util5;
import p468r9.C10086a;

/* JADX INFO: renamed from: o9.d, reason: use source file name */
/* JADX INFO: compiled from: LoggerFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class LoggerFactory2 {

    /* JADX INFO: renamed from: a */
    public static volatile int f38869a;

    /* JADX INFO: renamed from: b */
    public static final SubstituteLoggerFactory f38870b = new SubstituteLoggerFactory();

    /* JADX INFO: renamed from: c */
    public static final NOPLoggerFactory f38871c = new NOPLoggerFactory();

    /* JADX INFO: renamed from: d */
    public static boolean f38872d = Util5.m37693f("slf4j.detectLoggerNameMismatch");

    /* JADX INFO: renamed from: e */
    public static final String[] f38873e = {"1.6", "1.7"};

    /* JADX INFO: renamed from: f */
    public static String f38874f = "org/slf4j/impl/StaticLoggerBinder.class";

    /* JADX INFO: renamed from: a */
    public static final void m36841a() {
        Set<URL> setM36846f;
        try {
            try {
                if (m36852l()) {
                    setM36846f = null;
                } else {
                    setM36846f = m36846f();
                    m36860t(setM36846f);
                }
                C10086a.m37803c();
                f38869a = 3;
                m36859s(setM36846f);
            } catch (Exception e10) {
                m36845e(e10);
                throw new IllegalStateException("Unexpected initialization failure", e10);
            } catch (NoClassDefFoundError e11) {
                if (!m36853m(e11.getMessage())) {
                    m36845e(e11);
                    throw e11;
                }
                f38869a = 4;
                Util5.m37690c("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
                Util5.m37690c("Defaulting to no-operation (NOP) logger implementation");
                Util5.m37690c("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
            } catch (NoSuchMethodError e12) {
                String message = e12.getMessage();
                if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                    f38869a = 2;
                    Util5.m37690c("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                    Util5.m37690c("Your binding is version 1.5.5 or earlier.");
                    Util5.m37690c("Upgrade your binding to version 1.6.x.");
                }
                throw e12;
            }
            m36856p();
        } catch (Throwable th) {
            m36856p();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m36842b(SubstituteLoggingEvent substituteLoggingEvent, int i10) {
        if (substituteLoggingEvent.m37303a().m37679c()) {
            m36843c(i10);
        } else {
            if (substituteLoggingEvent.m37303a().m37680d()) {
                return;
            }
            m36844d();
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m36843c(int i10) {
        Util5.m37690c("A number (" + i10 + ") of logging calls during the initialization phase have been intercepted and are");
        Util5.m37690c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        Util5.m37690c("See also http://www.slf4j.org/codes.html#replay");
    }

    /* JADX INFO: renamed from: d */
    public static void m36844d() {
        Util5.m37690c("The following set of substitute loggers may have been accessed");
        Util5.m37690c("during the initialization phase. Logging calls during this");
        Util5.m37690c("phase were not honored. However, subsequent logging calls to these");
        Util5.m37690c("loggers will work as normally expected.");
        Util5.m37690c("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    /* JADX INFO: renamed from: e */
    public static void m36845e(Throwable th) {
        f38869a = 2;
        Util5.m37691d("Failed to instantiate SLF4J LoggerFactory", th);
    }

    /* JADX INFO: renamed from: f */
    public static Set<URL> m36846f() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = LoggerFactory2.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources(f38874f) : classLoader.getResources(f38874f);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
        } catch (IOException e10) {
            Util5.m37691d("Error getting resources from path", e10);
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: g */
    public static void m36847g() {
        SubstituteLoggerFactory substituteLoggerFactory = f38870b;
        synchronized (substituteLoggerFactory) {
            try {
                substituteLoggerFactory.m37687d();
                for (SubstituteLogger substituteLogger : substituteLoggerFactory.m37686c()) {
                    substituteLogger.m37683g(m36850j(substituteLogger.getName()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static ILoggerFactory m36848h() {
        if (f38869a == 0) {
            synchronized (LoggerFactory2.class) {
                try {
                    if (f38869a == 0) {
                        f38869a = 1;
                        m36855o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i10 = f38869a;
        if (i10 == 1) {
            return f38870b;
        }
        if (i10 == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i10 == 3) {
            return C10086a.m37803c().m37804a();
        }
        if (i10 == 4) {
            return f38871c;
        }
        throw new IllegalStateException("Unreachable code");
    }

    /* JADX INFO: renamed from: i */
    public static Logger4 m36849i(Class<?> cls) {
        Class<?> clsM37688a;
        Logger4 logger4M36850j = m36850j(cls.getName());
        if (f38872d && (clsM37688a = Util5.m37688a()) != null && m36854n(cls, clsM37688a)) {
            Util5.m37690c(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", logger4M36850j.getName(), clsM37688a.getName()));
            Util5.m37690c("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return logger4M36850j;
    }

    /* JADX INFO: renamed from: j */
    public static Logger4 m36850j(String str) {
        return m36848h().getLogger(str);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m36851k(Set<URL> set) {
        return set.size() > 1;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m36852l() {
        String strM37694g = Util5.m37694g("java.vendor.url");
        if (strM37694g == null) {
            return false;
        }
        return strM37694g.toLowerCase().contains("android");
    }

    /* JADX INFO: renamed from: m */
    public static boolean m36853m(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("org/slf4j/impl/StaticLoggerBinder") || str.contains("org.slf4j.impl.StaticLoggerBinder");
    }

    /* JADX INFO: renamed from: n */
    public static boolean m36854n(Class<?> cls, Class<?> cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: o */
    public static final void m36855o() {
        m36841a();
        if (f38869a == 3) {
            m36861u();
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m36856p() {
        m36847g();
        m36857q();
        f38870b.m37684a();
    }

    /* JADX INFO: renamed from: q */
    public static void m36857q() {
        LinkedBlockingQueue<SubstituteLoggingEvent> linkedBlockingQueueM37685b = f38870b.m37685b();
        int size = linkedBlockingQueueM37685b.size();
        ArrayList<SubstituteLoggingEvent> arrayList = new ArrayList(128);
        int i10 = 0;
        while (linkedBlockingQueueM37685b.drainTo(arrayList, 128) != 0) {
            for (SubstituteLoggingEvent substituteLoggingEvent : arrayList) {
                m36858r(substituteLoggingEvent);
                int i11 = i10 + 1;
                if (i10 == 0) {
                    m36842b(substituteLoggingEvent, size);
                }
                i10 = i11;
            }
            arrayList.clear();
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m36858r(SubstituteLoggingEvent substituteLoggingEvent) {
        if (substituteLoggingEvent == null) {
            return;
        }
        SubstituteLogger substituteLoggerM37303a = substituteLoggingEvent.m37303a();
        String name = substituteLoggerM37303a.getName();
        if (substituteLoggerM37303a.m37681e()) {
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
        }
        if (substituteLoggerM37303a.m37680d()) {
            return;
        }
        if (substituteLoggerM37303a.m37679c()) {
            substituteLoggerM37303a.m37682f(substituteLoggingEvent);
        } else {
            Util5.m37690c(name);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m36859s(Set<URL> set) {
        if (set == null || !m36851k(set)) {
            return;
        }
        Util5.m37690c("Actual binding is of type [" + C10086a.m37803c().m37805b() + "]");
    }

    /* JADX INFO: renamed from: t */
    public static void m36860t(Set<URL> set) {
        if (m36851k(set)) {
            Util5.m37690c("Class path contains multiple SLF4J bindings.");
            Iterator<URL> it = set.iterator();
            while (it.hasNext()) {
                Util5.m37690c("Found binding in [" + it.next() + "]");
            }
            Util5.m37690c("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    /* JADX INFO: renamed from: u */
    public static final void m36861u() {
        try {
            String str = C10086a.f39591d;
            boolean z9 = false;
            for (String str2 : f38873e) {
                if (str.startsWith(str2)) {
                    z9 = true;
                }
            }
            if (z9) {
                return;
            }
            Util5.m37690c("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(f38873e).toString());
            Util5.m37690c("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            Util5.m37691d("Unexpected problem occured during version sanity check", th);
        }
    }
}
