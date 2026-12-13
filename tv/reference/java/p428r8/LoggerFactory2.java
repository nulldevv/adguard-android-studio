package p428r8;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import p438s8.SubstituteLoggingEvent;
import p448t8.NOPLoggerFactory;
import p448t8.SubstituteLogger;
import p448t8.SubstituteLoggerFactory;
import p448t8.Util5;
import p458u8.C7308a;

/* JADX INFO: renamed from: r8.d, reason: use source file name */
/* JADX INFO: compiled from: LoggerFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class LoggerFactory2 {

    /* JADX INFO: renamed from: a */
    public static volatile int f20126a;

    /* JADX INFO: renamed from: b */
    public static final SubstituteLoggerFactory f20127b = new SubstituteLoggerFactory();

    /* JADX INFO: renamed from: c */
    public static final NOPLoggerFactory f20128c = new NOPLoggerFactory();

    /* JADX INFO: renamed from: d */
    public static boolean f20129d = Util5.m25089f("slf4j.detectLoggerNameMismatch");

    /* JADX INFO: renamed from: e */
    public static final String[] f20130e = {"1.6", "1.7"};

    /* JADX INFO: renamed from: f */
    public static String f20131f = "org/slf4j/impl/StaticLoggerBinder.class";

    /* JADX INFO: renamed from: a */
    public static final void m23790a() {
        Set<URL> setM23795f;
        try {
            try {
                if (m23801l()) {
                    setM23795f = null;
                } else {
                    setM23795f = m23795f();
                    m23809t(setM23795f);
                }
                C7308a.m25406c();
                f20126a = 3;
                m23808s(setM23795f);
            } catch (Exception e9) {
                m23794e(e9);
                throw new IllegalStateException("Unexpected initialization failure", e9);
            } catch (NoClassDefFoundError e10) {
                if (!m23802m(e10.getMessage())) {
                    m23794e(e10);
                    throw e10;
                }
                f20126a = 4;
                Util5.m25086c("Failed to load class \"org.slf4j.impl.StaticLoggerBinder\".");
                Util5.m25086c("Defaulting to no-operation (NOP) logger implementation");
                Util5.m25086c("See http://www.slf4j.org/codes.html#StaticLoggerBinder for further details.");
            } catch (NoSuchMethodError e11) {
                String message = e11.getMessage();
                if (message != null && message.contains("org.slf4j.impl.StaticLoggerBinder.getSingleton()")) {
                    f20126a = 2;
                    Util5.m25086c("slf4j-api 1.6.x (or later) is incompatible with this binding.");
                    Util5.m25086c("Your binding is version 1.5.5 or earlier.");
                    Util5.m25086c("Upgrade your binding to version 1.6.x.");
                }
                throw e11;
            }
            m23805p();
        } catch (Throwable th) {
            m23805p();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m23791b(SubstituteLoggingEvent substituteLoggingEvent, int i9) {
        if (substituteLoggingEvent.m24247a().m25075c()) {
            m23792c(i9);
        } else {
            if (substituteLoggingEvent.m24247a().m25076d()) {
                return;
            }
            m23793d();
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m23792c(int i9) {
        Util5.m25086c("A number (" + i9 + ") of logging calls during the initialization phase have been intercepted and are");
        Util5.m25086c("now being replayed. These are subject to the filtering rules of the underlying logging system.");
        Util5.m25086c("See also http://www.slf4j.org/codes.html#replay");
    }

    /* JADX INFO: renamed from: d */
    public static void m23793d() {
        Util5.m25086c("The following set of substitute loggers may have been accessed");
        Util5.m25086c("during the initialization phase. Logging calls during this");
        Util5.m25086c("phase were not honored. However, subsequent logging calls to these");
        Util5.m25086c("loggers will work as normally expected.");
        Util5.m25086c("See also http://www.slf4j.org/codes.html#substituteLogger");
    }

    /* JADX INFO: renamed from: e */
    public static void m23794e(Throwable th) {
        f20126a = 2;
        Util5.m25087d("Failed to instantiate SLF4J LoggerFactory", th);
    }

    /* JADX INFO: renamed from: f */
    public static Set<URL> m23795f() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        try {
            ClassLoader classLoader = LoggerFactory2.class.getClassLoader();
            Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources(f20131f) : classLoader.getResources(f20131f);
            while (systemResources.hasMoreElements()) {
                linkedHashSet.add(systemResources.nextElement());
            }
        } catch (IOException e9) {
            Util5.m25087d("Error getting resources from path", e9);
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: g */
    public static void m23796g() {
        SubstituteLoggerFactory substituteLoggerFactory = f20127b;
        synchronized (substituteLoggerFactory) {
            try {
                substituteLoggerFactory.m25083d();
                for (SubstituteLogger substituteLogger : substituteLoggerFactory.m25082c()) {
                    substituteLogger.m25079g(m23799j(substituteLogger.getName()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static ILoggerFactory m23797h() {
        if (f20126a == 0) {
            synchronized (LoggerFactory2.class) {
                try {
                    if (f20126a == 0) {
                        f20126a = 1;
                        m23804o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i9 = f20126a;
        if (i9 == 1) {
            return f20127b;
        }
        if (i9 == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also http://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i9 == 3) {
            return C7308a.m25406c().m25407a();
        }
        if (i9 == 4) {
            return f20128c;
        }
        throw new IllegalStateException("Unreachable code");
    }

    /* JADX INFO: renamed from: i */
    public static Logger4 m23798i(Class<?> cls) {
        Class<?> clsM25084a;
        Logger4 logger4M23799j = m23799j(cls.getName());
        if (f20129d && (clsM25084a = Util5.m25084a()) != null && m23803n(cls, clsM25084a)) {
            Util5.m25086c(String.format("Detected logger name mismatch. Given name: \"%s\"; computed name: \"%s\".", logger4M23799j.getName(), clsM25084a.getName()));
            Util5.m25086c("See http://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
        }
        return logger4M23799j;
    }

    /* JADX INFO: renamed from: j */
    public static Logger4 m23799j(String str) {
        return m23797h().getLogger(str);
    }

    /* JADX INFO: renamed from: k */
    public static boolean m23800k(Set<URL> set) {
        return set.size() > 1;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m23801l() {
        String strM25090g = Util5.m25090g("java.vendor.url");
        if (strM25090g == null) {
            return false;
        }
        return strM25090g.toLowerCase().contains("android");
    }

    /* JADX INFO: renamed from: m */
    public static boolean m23802m(String str) {
        if (str == null) {
            return false;
        }
        return str.contains("org/slf4j/impl/StaticLoggerBinder") || str.contains("org.slf4j.impl.StaticLoggerBinder");
    }

    /* JADX INFO: renamed from: n */
    public static boolean m23803n(Class<?> cls, Class<?> cls2) {
        return !cls2.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: o */
    public static final void m23804o() {
        m23790a();
        if (f20126a == 3) {
            m23810u();
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m23805p() {
        m23796g();
        m23806q();
        f20127b.m25080a();
    }

    /* JADX INFO: renamed from: q */
    public static void m23806q() {
        LinkedBlockingQueue<SubstituteLoggingEvent> linkedBlockingQueueM25081b = f20127b.m25081b();
        int size = linkedBlockingQueueM25081b.size();
        ArrayList<SubstituteLoggingEvent> arrayList = new ArrayList(128);
        int i9 = 0;
        while (linkedBlockingQueueM25081b.drainTo(arrayList, 128) != 0) {
            for (SubstituteLoggingEvent substituteLoggingEvent : arrayList) {
                m23807r(substituteLoggingEvent);
                int i10 = i9 + 1;
                if (i9 == 0) {
                    m23791b(substituteLoggingEvent, size);
                }
                i9 = i10;
            }
            arrayList.clear();
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m23807r(SubstituteLoggingEvent substituteLoggingEvent) {
        if (substituteLoggingEvent == null) {
            return;
        }
        SubstituteLogger substituteLoggerM24247a = substituteLoggingEvent.m24247a();
        String name = substituteLoggerM24247a.getName();
        if (substituteLoggerM24247a.m25077e()) {
            throw new IllegalStateException("Delegate logger cannot be null at this state.");
        }
        if (substituteLoggerM24247a.m25076d()) {
            return;
        }
        if (substituteLoggerM24247a.m25075c()) {
            substituteLoggerM24247a.m25078f(substituteLoggingEvent);
        } else {
            Util5.m25086c(name);
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m23808s(Set<URL> set) {
        if (set == null || !m23800k(set)) {
            return;
        }
        Util5.m25086c("Actual binding is of type [" + C7308a.m25406c().m25408b() + "]");
    }

    /* JADX INFO: renamed from: t */
    public static void m23809t(Set<URL> set) {
        if (m23800k(set)) {
            Util5.m25086c("Class path contains multiple SLF4J bindings.");
            Iterator<URL> it = set.iterator();
            while (it.hasNext()) {
                Util5.m25086c("Found binding in [" + it.next() + "]");
            }
            Util5.m25086c("See http://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }

    /* JADX INFO: renamed from: u */
    public static final void m23810u() {
        try {
            String str = C7308a.f21049d;
            boolean z9 = false;
            for (String str2 : f20130e) {
                if (str.startsWith(str2)) {
                    z9 = true;
                }
            }
            if (z9) {
                return;
            }
            Util5.m25086c("The requested version " + str + " by your slf4j binding is not compatible with " + Arrays.asList(f20130e).toString());
            Util5.m25086c("See http://www.slf4j.org/codes.html#version_mismatch for further details.");
        } catch (NoSuchFieldError unused) {
        } catch (Throwable th) {
            Util5.m25087d("Unexpected problem occured during version sanity check", th);
        }
    }
}
