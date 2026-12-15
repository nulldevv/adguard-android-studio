package lowered.H;

/** HttpsFilteringState.kt (H.i) */
public final class HttpsFilteringState {
    public boolean httpsFilteringEnabled;
    /** LH/b; */
    public Object certificateInfo;

    /** <init>(ZLH/b;)V */
    public static void initialize(Object self, int httpsFilteringEnabled, Object certificateInfo) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.H.HttpsFilteringState) self).httpsFilteringEnabled = httpsFilteringEnabled;
        ((api.H.HttpsFilteringState) self).certificateInfo = certificateInfo;
        return;
    }

    /** a()Z */
    public static int getCertificateInSystemStore(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringState) self).certificateInfo;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.CertificateInfo) o0).g();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i0 = -1;
                    block = 6; continue;
                case 5:
                    o1 = api.H.HttpsFilteringState$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                case 6:
                    switch (i0) {
                        case -1: block = 9; continue;
                        case 0: block = 7; continue;
                        case 1: block = 8; continue;
                        case 2: block = 9; continue;
                        case 3: block = 9; continue;
                        case 4: block = 8; continue;
                        case 5: block = 9; continue;
                        case 6: block = 9; continue;
                        case 7: block = 8; continue;
                        case 8: block = 8; continue;
                        case 9: block = 9; continue;
                        case 10: block = 9; continue;
                        case 11: block = 8; continue;
                        case 12: block = 9; continue;
                        case 13: block = 8; continue;
                        case 14: block = 9; continue;
                        case 15: block = 8; continue;
                        case 16: block = 8; continue;
                    }
                case 7:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 8:
                    i0 = 1;
                    block = 10; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
                    return i0;
            }
        }
    }

    /** b()LH/b; */
    public static Object getCertificateInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.HttpsFilteringState) self).certificateInfo;
        return o0;
    }

    /** c()Z */
    public static int getHttpsFilteringAvailable(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H.HttpsFilteringState) self).httpsFilteringEnabled;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.H.HttpsFilteringState) self).certificateInfo;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.H.CertificateInfo) o0).g();
                    o1 = api.H.CertificateState.PersonalNotInstalledIntermediateNotInstalled;
                    if (o0 == o1) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** d()Z */
    public static int getHttpsFilteringEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.H.HttpsFilteringState) self).httpsFilteringEnabled;
        return i0;
    }

    /** e()Z */
    public static int getIntermediateCertificateIsInstalledInUserStore(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.HttpsFilteringState) self).certificateInfo;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.H.CertificateInfo) o0).g();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i0 = -1;
                    block = 6; continue;
                case 5:
                    o1 = api.H.HttpsFilteringState$a.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                case 6:
                    switch (i0) {
                        case -1: block = 9; continue;
                        case 0: block = 7; continue;
                        case 1: block = 8; continue;
                        case 2: block = 8; continue;
                        case 3: block = 8; continue;
                        case 4: block = 8; continue;
                        case 5: block = 9; continue;
                        case 6: block = 9; continue;
                        case 7: block = 9; continue;
                        case 8: block = 9; continue;
                        case 9: block = 9; continue;
                        case 10: block = 9; continue;
                        case 11: block = 9; continue;
                        case 12: block = 9; continue;
                        case 13: block = 9; continue;
                        case 14: block = 9; continue;
                        case 15: block = 9; continue;
                        case 16: block = 9; continue;
                    }
                case 7:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 8:
                    i0 = 1;
                    block = 10; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
                    return i0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.H.HttpsFilteringState ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.H.HttpsFilteringState.class);
                    i1 = ((api.H.HttpsFilteringState) self).httpsFilteringEnabled;
                    i3 = ((api.H.HttpsFilteringState) other).httpsFilteringEnabled;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.H.HttpsFilteringState) self).certificateInfo;
                    other = ((api.H.HttpsFilteringState) other).certificateInfo;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H.HttpsFilteringState) self).httpsFilteringEnabled;
                    i0 = api.java.lang.Boolean.$hashCode(i0);
                    i0 = i0 * 31;
                    o1 = ((api.H.HttpsFilteringState) self).certificateInfo;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.H.CertificateInfo) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        i0 = ((api.H.HttpsFilteringState) self).httpsFilteringEnabled;
        o1 = ((api.H.HttpsFilteringState) self).certificateInfo;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "HttpsFilteringState(httpsFilteringEnabled=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$3(i0);
        o0 = ", certificateInfo=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
