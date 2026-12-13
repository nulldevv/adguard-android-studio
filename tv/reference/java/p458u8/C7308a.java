package p458u8;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.util.ContextInitializer;
import ch.qos.logback.classic.util.ContextSelectorStaticBinder;
import ch.qos.logback.core.joran.spi.JoranException;
import ch.qos.logback.core.status.StatusUtil;
import ch.qos.logback.core.util.StatusPrinter;
import p428r8.ILoggerFactory;
import p448t8.Util5;

/* JADX INFO: renamed from: u8.a */
/* JADX INFO: loaded from: classes3.dex */
public class C7308a {

    /* JADX INFO: renamed from: d */
    public static String f21049d = "1.6";

    /* JADX INFO: renamed from: e */
    public static C7308a f21050e;

    /* JADX INFO: renamed from: f */
    public static Object f21051f;

    /* JADX INFO: renamed from: a */
    public boolean f21052a = false;

    /* JADX INFO: renamed from: b */
    public LoggerContext f21053b = new LoggerContext();

    /* JADX INFO: renamed from: c */
    public final ContextSelectorStaticBinder f21054c = ContextSelectorStaticBinder.getSingleton();

    static {
        C7308a c7308a = new C7308a();
        f21050e = c7308a;
        f21051f = new Object();
        c7308a.m25409d();
    }

    public C7308a() {
        this.f21053b.setName("default");
    }

    /* JADX INFO: renamed from: c */
    public static C7308a m25406c() {
        return f21050e;
    }

    /* JADX INFO: renamed from: a */
    public ILoggerFactory m25407a() {
        if (!this.f21052a) {
            return this.f21053b;
        }
        if (this.f21054c.getContextSelector() != null) {
            return this.f21054c.getContextSelector().getLoggerContext();
        }
        throw new IllegalStateException("contextSelector cannot be null. See also http://logback.qos.ch/codes.html#null_CS");
    }

    /* JADX INFO: renamed from: b */
    public String m25408b() {
        return this.f21054c.getClass().getName();
    }

    /* JADX INFO: renamed from: d */
    public void m25409d() {
        try {
            try {
                new ContextInitializer(this.f21053b).autoConfig();
            } catch (JoranException e9) {
                Util5.m25087d("Failed to auto configure default logger context", e9);
            }
            if (!StatusUtil.contextHasStatusListener(this.f21053b)) {
                StatusPrinter.printInCaseOfErrorsOrWarnings(this.f21053b);
            }
            this.f21054c.init(this.f21053b, f21051f);
            this.f21052a = true;
        } catch (Exception e10) {
            Util5.m25087d("Failed to instantiate [" + LoggerContext.class.getName() + "]", e10);
        }
    }
}
