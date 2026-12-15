package lowered.androidx.profileinstaller;

/** ProfileInstaller.java (androidx.profileinstaller.ProfileInstaller$2) */
public final class ProfileInstaller$2 {
    public static final String TAG = "ProfileInstaller";

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onDiagnosticReceived(ILjava/lang/Object;)V */
    public static void onDiagnosticReceived(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA2 = 1;
                    if (arg1 == iA2) { block = 10; continue; }
                case 1:
                    iA2 = 2;
                    if (arg1 == iA2) { block = 9; continue; }
                case 2:
                    iA2 = 3;
                    if (arg1 == iA2) { block = 8; continue; }
                case 3:
                    iA2 = 4;
                    if (arg1 == iA2) { block = 7; continue; }
                case 4:
                    iA2 = 5;
                    if (arg1 == iA2) { block = 6; continue; }
                case 5:
                    oA1 = "";
                    block = 11; continue;
                case 6:
                    oA1 = "DIAGNOSTIC_PROFILE_IS_COMPRESSED";
                    block = 11; continue;
                case 7:
                    oA1 = "DIAGNOSTIC_REF_PROFILE_DOES_NOT_EXIST";
                    block = 11; continue;
                case 8:
                    oA1 = "DIAGNOSTIC_REF_PROFILE_EXISTS";
                    block = 11; continue;
                case 9:
                    oA1 = "DIAGNOSTIC_CURRENT_PROFILE_DOES_NOT_EXIST";
                    block = 11; continue;
                case 10:
                    oA1 = "DIAGNOSTIC_CURRENT_PROFILE_EXISTS";
                case 11:
                    arg2 = "ProfileInstaller";
                    api.android.util.Log.d(arg2, oA1);
                    return;
            }
        }
    }

    /** onResultReceived(ILjava/lang/Object;)V */
    public static void onResultReceived(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 1: block = 11; continue;
                        case 2: block = 10; continue;
                        case 3: block = 9; continue;
                        case 4: block = 8; continue;
                        case 5: block = 7; continue;
                        case 6: block = 6; continue;
                        case 7: block = 5; continue;
                        case 8: block = 4; continue;
                        case 9: block = 1; continue;
                        case 10: block = 3; continue;
                        case 11: block = 2; continue;
                    }
                case 1:
                    o0 = "";
                    block = 12; continue;
                case 2:
                    o0 = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                    block = 12; continue;
                case 3:
                    o0 = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                    block = 12; continue;
                case 4:
                    o0 = "RESULT_PARSE_EXCEPTION";
                    block = 12; continue;
                case 5:
                    o0 = "RESULT_IO_EXCEPTION";
                    block = 12; continue;
                case 6:
                    o0 = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                    block = 12; continue;
                case 7:
                    o0 = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                    block = 12; continue;
                case 8:
                    o0 = "RESULT_NOT_WRITABLE";
                    block = 12; continue;
                case 9:
                    o0 = "RESULT_UNSUPPORTED_ART_VERSION";
                    block = 12; continue;
                case 10:
                    o0 = "RESULT_ALREADY_INSTALLED";
                    block = 12; continue;
                case 11:
                    o0 = "RESULT_INSTALL_SUCCESS";
                case 12:
                    i1 = 6;
                    o2 = "ProfileInstaller";
                    if (arg1 == i1) { block = 16; continue; }
                case 13:
                    i1 = 7;
                    if (arg1 == i1) { block = 16; continue; }
                case 14:
                    i1 = 8;
                    if (arg1 == i1) { block = 16; continue; }
                case 15:
                    api.android.util.Log.d(o2, o0);
                    block = 17; continue;
                case 16:
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.Throwable.class);
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o2, o0, arg2);
                case 17:
                    return;
            }
        }
    }
}
