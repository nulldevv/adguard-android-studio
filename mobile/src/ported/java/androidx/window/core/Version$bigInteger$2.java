package androidx.window.core;

/** Version.kt */
final class Version$bigInteger$2 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.window.core.Version this$0;

    public Version$bigInteger$2(androidx.window.core.Version version) {
        super(0);
        this.this$0 = version;
    }

    public Object invoke() {
        java.math.BigInteger bigInteger = this.invokeTyped();
        return bigInteger;
    }

    public final java.math.BigInteger invokeTyped() {
        androidx.window.core.Version version = this.this$0;
        int value = version.getMajor();
        long value2 = (long) value;
        java.math.BigInteger bigInteger = java.math.BigInteger.valueOf(value2);
        java.math.BigInteger bigInteger2 = bigInteger.shiftLeft(32);
        androidx.window.core.Version version2 = this.this$0;
        int value3 = version2.getMinor();
        long value4 = (long) value3;
        java.math.BigInteger bigInteger3 = java.math.BigInteger.valueOf(value4);
        java.math.BigInteger bigInteger4 = bigInteger2.or(bigInteger3);
        java.math.BigInteger bigInteger5 = bigInteger4.shiftLeft(32);
        androidx.window.core.Version version3 = this.this$0;
        int value5 = version3.getPatch();
        long value6 = (long) value5;
        java.math.BigInteger bigInteger6 = java.math.BigInteger.valueOf(value6);
        return bigInteger5.or(bigInteger6);
    }
}
