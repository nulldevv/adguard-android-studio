package p435o9;

import p457q9.NOPMDCAdapter;
import p457q9.Util5;
import p468r9.C10087b;
import p479s9.MDCAdapter;

/* JADX INFO: renamed from: o9.e, reason: use source file name */
/* JADX INFO: compiled from: MDC.java */
/* JADX INFO: loaded from: classes3.dex */
public class MDC {

    /* JADX INFO: renamed from: a */
    public static MDCAdapter f38875a;

    static {
        try {
            f38875a = m36862a();
        } catch (Exception e10) {
            Util5.m37691d("MDC binding unsuccessful.", e10);
        } catch (NoClassDefFoundError e11) {
            f38875a = new NOPMDCAdapter();
            String message = e11.getMessage();
            if (message == null || !message.contains("StaticMDCBinder")) {
                throw e11;
            }
            Util5.m37690c("Failed to load class \"org.slf4j.impl.StaticMDCBinder\".");
            Util5.m37690c("Defaulting to no-operation MDCAdapter implementation.");
            Util5.m37690c("See http://www.slf4j.org/codes.html#no_static_mdc_binder for further details.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static MDCAdapter m36862a() {
        try {
            return C10087b.m37807b().m37808a();
        } catch (NoSuchMethodError unused) {
            return C10087b.f39597a.m37808a();
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m36863b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("key parameter cannot be null");
        }
        MDCAdapter mDCAdapter = f38875a;
        if (mDCAdapter != null) {
            return mDCAdapter.get(str);
        }
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }

    /* JADX INFO: renamed from: c */
    public static MDCAdapter m36864c() {
        return f38875a;
    }
}
