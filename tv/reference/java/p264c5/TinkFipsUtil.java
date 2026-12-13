package p264c5;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: renamed from: c5.b, reason: use source file name */
/* JADX INFO: compiled from: TinkFipsUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class TinkFipsUtil {

    /* JADX INFO: renamed from: a */
    public static final Logger f8531a = Logger.getLogger(TinkFipsUtil.class.getName());

    /* JADX INFO: renamed from: b */
    public static final AtomicBoolean f8532b = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: c5.b$b */
    /* JADX INFO: compiled from: TinkFipsUtil.java */
    public static abstract class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b ALGORITHM_NOT_FIPS;
        public static final b ALGORITHM_REQUIRES_BORINGCRYPTO;

        /* JADX INFO: renamed from: c5.b$b$a */
        /* JADX INFO: compiled from: TinkFipsUtil.java */
        public final enum a extends b {
            public a(String str, int i9) {
                super(str, i9);
            }

            @Override // p264c5.TinkFipsUtil.b
            public boolean isCompatible() {
                return !TinkFipsUtil.m10286c();
            }
        }

        /* JADX INFO: renamed from: c5.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TinkFipsUtil.java */
        public final enum C7773b extends b {
            public C7773b(String str, int i9) {
                super(str, i9);
            }

            @Override // p264c5.TinkFipsUtil.b
            public boolean isCompatible() {
                return !TinkFipsUtil.m10286c() || TinkFipsUtil.m10285b();
            }
        }

        static {
            a aVar = new a("ALGORITHM_NOT_FIPS", 0);
            ALGORITHM_NOT_FIPS = aVar;
            C7773b c7773b = new C7773b("ALGORITHM_REQUIRES_BORINGCRYPTO", 1);
            ALGORITHM_REQUIRES_BORINGCRYPTO = c7773b;
            $VALUES = new b[]{aVar, c7773b};
        }

        private b(String str, int i9) {
            super(str, i9);
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public abstract boolean isCompatible();
    }

    /* JADX INFO: renamed from: a */
    public static Boolean m10284a() {
        try {
            return (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception unused) {
            f8531a.info("Conscrypt is not available or does not support checking for FIPS build.");
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m10285b() {
        return m10284a().booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m10286c() {
        return TinkFipsDisabled.m10283a() || f8532b.get();
    }
}
