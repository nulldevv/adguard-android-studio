package p468r9;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.util.ContextInitializer;
import ch.qos.logback.classic.util.ContextSelectorStaticBinder;
import ch.qos.logback.core.joran.spi.JoranException;
import ch.qos.logback.core.status.StatusUtil;
import ch.qos.logback.core.util.StatusPrinter;
import p435o9.ILoggerFactory;
import p457q9.Util5;

/* JADX INFO: renamed from: r9.a */
/* JADX INFO: loaded from: classes3.dex */
public class C10086a {

    /* JADX INFO: renamed from: d */
    public static String f39591d = "1.6";

    /* JADX INFO: renamed from: e */
    public static C10086a f39592e;

    /* JADX INFO: renamed from: f */
    public static Object f39593f;

    /* JADX INFO: renamed from: a */
    public boolean f39594a = false;

    /* JADX INFO: renamed from: b */
    public LoggerContext f39595b = new LoggerContext();

    /* JADX INFO: renamed from: c */
    public final ContextSelectorStaticBinder f39596c = ContextSelectorStaticBinder.getSingleton();

    static {
        C10086a c10086a = new C10086a();
        f39592e = c10086a;
        f39593f = new Object();
        c10086a.m37806d();
    }

    public C10086a() {
        this.f39595b.setName("default");
    }

    /* JADX INFO: renamed from: c */
    public static C10086a m37803c() {
        return f39592e;
    }

    /* JADX INFO: renamed from: a */
    public ILoggerFactory m37804a() {
        if (!this.f39594a) {
            return this.f39595b;
        }
        if (this.f39596c.getContextSelector() != null) {
            return this.f39596c.getContextSelector().getLoggerContext();
        }
        throw new IllegalStateException("contextSelector cannot be null. See also http://logback.qos.ch/codes.html#null_CS");
    }

    /* JADX INFO: renamed from: b */
    public String m37805b() {
        return this.f39596c.getClass().getName();
    }

    /* JADX INFO: renamed from: d */
    public void m37806d() {
        try {
            try {
                new ContextInitializer(this.f39595b).autoConfig();
            } catch (JoranException e10) {
                Util5.m37691d("Failed to auto configure default logger context", e10);
            }
            if (!StatusUtil.contextHasStatusListener(this.f39595b)) {
                StatusPrinter.printInCaseOfErrorsOrWarnings(this.f39595b);
            }
            this.f39596c.init(this.f39595b, f39593f);
            this.f39594a = true;
        } catch (Exception e11) {
            Util5.m37691d("Failed to instantiate [" + LoggerContext.class.getName() + "]", e11);
        }
    }
}
