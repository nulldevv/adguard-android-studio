package lowered.T2;

/** RequestDetailsViewModel.kt (T2.g$b$b$g) */
public final class RequestDetailsViewModel$b$b$g {
    /** LH0/a; */
    public Object originalCertificateInfo;
    /** LG/r; */
    public Object tlsConnectionDetails;

    /** <init>(LG/h$o;Ljava/lang/Integer;Ljava/lang/String;LH0/a;LG/r;)V */
    public static void initialize(Object self, Object event, Object uid, Object label, Object originalCertificateInfo, Object tlsConnectionDetails) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "event";
                    api.kotlin.jvm.internal.Intrinsics.g(event, o0);
                    o0 = "label";
                    api.kotlin.jvm.internal.Intrinsics.g(label, o0);
                    if (uid == null) { block = 2; continue; }
                case 1:
                    iA2 = ((api.java.lang.Integer) uid).intValue();
                    block = 3; continue;
                case 2:
                    iA2 = -1;
                case 3:
                    ((api.T2.RequestDetailsViewModel$b$b) self).$init(event, iA2, label);
                    ((api.T2.RequestDetailsViewModel$b$b$g) self).originalCertificateInfo = originalCertificateInfo;
                    ((api.T2.RequestDetailsViewModel$b$b$g) self).tlsConnectionDetails = tlsConnectionDetails;
                    return;
            }
        }
    }

    /** d()LH0/a; */
    public static Object getOriginalCertificateInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.RequestDetailsViewModel$b$b$g) self).originalCertificateInfo;
        return o0;
    }

    /** e()LG/r; */
    public static Object getTlsConnectionDetails(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.RequestDetailsViewModel$b$b$g) self).tlsConnectionDetails;
        return o0;
    }
}
