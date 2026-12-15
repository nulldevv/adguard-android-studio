package lowered.com.adguard.android.management.filtering;

/** ClientHelloSplitStrategy.kt (com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion) */
public final class ClientHelloSplitStrategy$Companion {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion$a.e;
        ((api.x5.Countable$a) self).$init(o0);
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion) self).$init();
        return;
    }

    /** toClientHelloSplitStrategy(Lcom/adguard/corelibs/proxy/SplitStrategy;)Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy; */
    public static Object toClientHelloSplitStrategy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    arg1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.SniRandom;
                    block = 8; continue;
                case 3:
                    arg1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.SniMiddle;
                    block = 8; continue;
                case 4:
                    arg1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.SniEnd;
                    block = 8; continue;
                case 5:
                    arg1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.SniStart;
                    block = 8; continue;
                case 6:
                    arg1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.Fixed;
                    block = 8; continue;
                case 7:
                    arg1 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy.TcpFixed;
                case 8:
                    return arg1;
            }
        }
    }

    /** toSplitStrategy(Lcom/adguard/android/management/filtering/ClientHelloSplitStrategy;)Lcom/adguard/corelibs/proxy/SplitStrategy; */
    public static Object toSplitStrategy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.com.adguard.android.management.filtering.ClientHelloSplitStrategy$Companion$b.b;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    switch (iA1) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 3; continue;
                        case 6: block = 2; continue;
                    }
                case 1:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 2:
                    arg1 = api.com.adguard.corelibs.proxy.SplitStrategy.SNI_RANDOM;
                    block = 8; continue;
                case 3:
                    arg1 = api.com.adguard.corelibs.proxy.SplitStrategy.SNI_MIDDLE;
                    block = 8; continue;
                case 4:
                    arg1 = api.com.adguard.corelibs.proxy.SplitStrategy.SNI_END;
                    block = 8; continue;
                case 5:
                    arg1 = api.com.adguard.corelibs.proxy.SplitStrategy.SNI_START;
                    block = 8; continue;
                case 6:
                    arg1 = api.com.adguard.corelibs.proxy.SplitStrategy.FIXED;
                    block = 8; continue;
                case 7:
                    arg1 = api.com.adguard.corelibs.proxy.SplitStrategy.TCP_FIXED;
                case 8:
                    return arg1;
            }
        }
    }
}
