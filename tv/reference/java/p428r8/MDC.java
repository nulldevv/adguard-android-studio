package p428r8;

import p448t8.NOPMDCAdapter;
import p448t8.Util5;
import p458u8.C7309b;
import p468v8.MDCAdapter;

/* JADX INFO: renamed from: r8.e, reason: use source file name */
/* JADX INFO: compiled from: MDC.java */
/* JADX INFO: loaded from: classes3.dex */
public class MDC {

    /* JADX INFO: renamed from: a */
    public static MDCAdapter f20132a;

    static {
        try {
            f20132a = m23811a();
        } catch (Exception e9) {
            Util5.m25087d("MDC binding unsuccessful.", e9);
        } catch (NoClassDefFoundError e10) {
            f20132a = new NOPMDCAdapter();
            String message = e10.getMessage();
            if (message == null || !message.contains("StaticMDCBinder")) {
                throw e10;
            }
            Util5.m25086c("Failed to load class \"org.slf4j.impl.StaticMDCBinder\".");
            Util5.m25086c("Defaulting to no-operation MDCAdapter implementation.");
            Util5.m25086c("See http://www.slf4j.org/codes.html#no_static_mdc_binder for further details.");
        }
    }

    /* JADX INFO: renamed from: a */
    public static MDCAdapter m23811a() {
        try {
            return C7309b.m25410b().m25411a();
        } catch (NoSuchMethodError unused) {
            return C7309b.f21055a.m25411a();
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m23812b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("key parameter cannot be null");
        }
        MDCAdapter mDCAdapter = f20132a;
        if (mDCAdapter != null) {
            return mDCAdapter.get(str);
        }
        throw new IllegalStateException("MDCAdapter cannot be null. See also http://www.slf4j.org/codes.html#null_MDCA");
    }

    /* JADX INFO: renamed from: c */
    public static MDCAdapter m23813c() {
        return f20132a;
    }
}
