package androidx.window.core;

/** SpecificationComputer.kt */
public final class FailedSpecification$WhenMappings {
    public static final int[] $EnumSwitchMapping$0;

    private FailedSpecification$WhenMappings() {}

    static {
        androidx.window.core.SpecificationComputer$VerificationMode[] array = androidx.window.core.SpecificationComputer$VerificationMode.values();
        int length = array.length;
        int[] array2 = new int[length];
        androidx.window.core.SpecificationComputer$VerificationMode verificationMode = androidx.window.core.SpecificationComputer$VerificationMode.STRICT;
        int value = ((Enum) verificationMode).ordinal();
        array2[value] = 1;
        androidx.window.core.SpecificationComputer$VerificationMode verificationMode2 = androidx.window.core.SpecificationComputer$VerificationMode.LOG;
        int value2 = ((Enum) verificationMode2).ordinal();
        array2[value2] = 2;
        androidx.window.core.SpecificationComputer$VerificationMode verificationMode3 = androidx.window.core.SpecificationComputer$VerificationMode.QUIET;
        int value3 = ((Enum) verificationMode3).ordinal();
        array2[value3] = 3;
        $EnumSwitchMapping$0 = array2;
    }
}
