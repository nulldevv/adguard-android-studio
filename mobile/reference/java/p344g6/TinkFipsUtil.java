package p344g6;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* JADX INFO: renamed from: g6.b, reason: use source file name */
/* JADX INFO: compiled from: TinkFipsUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public final class TinkFipsUtil {

    /* JADX INFO: renamed from: a */
    public static final Logger f32391a = Logger.getLogger(TinkFipsUtil.class.getName());

    /* JADX INFO: renamed from: b */
    public static final AtomicBoolean f32392b = new AtomicBoolean(false);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: g6.b$b */
    /* JADX INFO: compiled from: TinkFipsUtil.java */
    public static abstract class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b ALGORITHM_NOT_FIPS;
        public static final b ALGORITHM_REQUIRES_BORINGCRYPTO;

        /* JADX INFO: renamed from: g6.b$b$a */
        /* JADX INFO: compiled from: TinkFipsUtil.java */
        public final enum a extends b {
            public a(String str, int i10) {
                super(str, i10);
            }

            @Override // p344g6.TinkFipsUtil.b
            public boolean isCompatible() {
                return !TinkFipsUtil.m29098c();
            }
        }

        /* JADX INFO: renamed from: g6.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TinkFipsUtil.java */
        public final enum C11589b extends b {
            public C11589b(String str, int i10) {
                super(str, i10);
            }

            @Override // p344g6.TinkFipsUtil.b
            public boolean isCompatible() {
                return !TinkFipsUtil.m29098c() || TinkFipsUtil.m29097b();
            }
        }

        static {
            a aVar = new a("ALGORITHM_NOT_FIPS", 0);
            ALGORITHM_NOT_FIPS = aVar;
            C11589b c11589b = new C11589b("ALGORITHM_REQUIRES_BORINGCRYPTO", 1);
            ALGORITHM_REQUIRES_BORINGCRYPTO = c11589b;
            $VALUES = new b[]{aVar, c11589b};
        }

        private b(String str, int i10) {
            super(str, i10);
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
    public static Boolean m29096a() {
        try {
            return (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
        } catch (Exception unused) {
            f32391a.info("Conscrypt is not available or does not support checking for FIPS build.");
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m29097b() {
        return m29096a().booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m29098c() {
        return TinkFipsDisabled.m29095a() || f32392b.get();
    }
}
