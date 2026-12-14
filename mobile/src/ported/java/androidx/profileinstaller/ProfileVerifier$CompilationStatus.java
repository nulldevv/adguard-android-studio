package androidx.profileinstaller;

/** ProfileVerifier.java */
public class ProfileVerifier$CompilationStatus {
    public static final int RESULT_CODE_COMPILED_WITH_PROFILE = 1;
    public static final int RESULT_CODE_COMPILED_WITH_PROFILE_NON_MATCHING = 3;
    public static final int RESULT_CODE_ERROR_CACHE_FILE_EXISTS_BUT_CANNOT_BE_READ = 0x20000;
    public static final int RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE = 0x30000;
    private static final int RESULT_CODE_ERROR_CODE_BIT_SHIFT = 16;
    public static final int RESULT_CODE_ERROR_PACKAGE_NAME_DOES_NOT_EXIST = 0x10000;
    public static final int RESULT_CODE_ERROR_UNSUPPORTED_API_VERSION = 0x40000;
    public static final int RESULT_CODE_NO_PROFILE = 0;
    public static final int RESULT_CODE_PROFILE_ENQUEUED_FOR_COMPILATION = 2;
    private final boolean mHasCurrentProfile;
    private final boolean mHasReferenceProfile;
    final int mResultCode;

    public ProfileVerifier$CompilationStatus(int value, boolean flag, boolean flag2) {
        this.mResultCode = value;
        this.mHasCurrentProfile = flag2;
        this.mHasReferenceProfile = flag;
    }

    public int getProfileInstallResultCode() {
        return this.mResultCode;
    }

    public boolean hasProfileEnqueuedForCompilation() {
        return this.mHasCurrentProfile;
    }

    public boolean isCompiledWithProfile() {
        return this.mHasReferenceProfile;
    }
}
