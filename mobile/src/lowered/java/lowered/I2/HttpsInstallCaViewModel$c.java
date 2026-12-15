package lowered.I2;

/** HttpsInstallCaViewModel.kt (I2.I$c) */
public final class HttpsInstallCaViewModel$c {
    public boolean certInstalled;
    public boolean certAndIntermediateCertInstalled;
    /** Ljava/util/List; */
    public Object installationSteps;
    /** LI2/I$a; */
    public Object additionalTooltipType;
    /** LI2/I$e; */
    public Object settingsNavigationType;
    public boolean tooltipExpanded;
    public String certificateLabelId;

    /** <init>(ZZLjava/util/List;LI2/I$a;LI2/I$e;ZLjava/lang/String;)V */
    public static void initialize(Object self, int certInstalled, int certAndIntermediateCertInstalled, Object installationSteps, Object additionalTooltipType, Object settingsNavigationType, int tooltipExpanded, Object certificateLabelId) throws Throwable {
        Object o0 = null;
        o0 = "installationSteps";
        api.kotlin.jvm.internal.Intrinsics.g(installationSteps, o0);
        o0 = "settingsNavigationType";
        api.kotlin.jvm.internal.Intrinsics.g(settingsNavigationType, o0);
        o0 = "certificateLabelId";
        api.kotlin.jvm.internal.Intrinsics.g(certificateLabelId, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.HttpsInstallCaViewModel$c) self).certInstalled = certInstalled;
        ((api.I2.HttpsInstallCaViewModel$c) self).certAndIntermediateCertInstalled = certAndIntermediateCertInstalled;
        ((api.I2.HttpsInstallCaViewModel$c) self).installationSteps = installationSteps;
        ((api.I2.HttpsInstallCaViewModel$c) self).additionalTooltipType = additionalTooltipType;
        ((api.I2.HttpsInstallCaViewModel$c) self).settingsNavigationType = settingsNavigationType;
        ((api.I2.HttpsInstallCaViewModel$c) self).tooltipExpanded = tooltipExpanded;
        ((api.I2.HttpsInstallCaViewModel$c) self).certificateLabelId = certificateLabelId;
        return;
    }

    /** b(LI2/I$c;ZZLjava/util/List;LI2/I$a;LI2/I$e;ZLjava/lang/String;ILjava/lang/Object;)LI2/I$c; */
    public static Object b(Object arg1, int arg2, int arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, oA2 = null, oA6 = null;
        int i3 = 0, iA3 = 0, iA4 = 0, iA9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA9 = arg9 & 1;
                    if (iA9 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.I2.HttpsInstallCaViewModel$c) arg1).certInstalled;
                case 2:
                    iA9 = arg9 & 2;
                    if (iA9 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.I2.HttpsInstallCaViewModel$c) arg1).certAndIntermediateCertInstalled;
                case 4:
                    iA9 = arg3;
                    arg3 = arg9 & 4;
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.I2.HttpsInstallCaViewModel$c) arg1).installationSteps;
                case 6:
                    o0 = arg4;
                    arg3 = arg9 & 8;
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.I2.HttpsInstallCaViewModel$c) arg1).additionalTooltipType;
                case 8:
                    o1 = arg5;
                    arg3 = arg9 & 16;
                    if (arg3 == 0) { block = 10; continue; }
                case 9:
                    arg6 = ((api.I2.HttpsInstallCaViewModel$c) arg1).settingsNavigationType;
                case 10:
                    o2 = arg6;
                    arg3 = arg9 & 32;
                    if (arg3 == 0) { block = 12; continue; }
                case 11:
                    arg7 = ((api.I2.HttpsInstallCaViewModel$c) arg1).tooltipExpanded;
                case 12:
                    i3 = arg7;
                    arg3 = arg9 & 64;
                    if (arg3 == 0) { block = 14; continue; }
                case 13:
                    arg8 = ((api.I2.HttpsInstallCaViewModel$c) arg1).certificateLabelId;
                case 14:
                    o4 = arg8;
                    oA2 = arg1;
                    iA3 = arg2;
                    iA4 = iA9;
                    arg6 = o0;
                    oA6 = o1;
                    arg8 = o2;
                    arg9 = i3;
                    arg10 = o4;
                    arg1 = ((api.I2.HttpsInstallCaViewModel$c) oA2).a(iA3, iA4, arg6, oA6, arg8, arg9, arg10);
                    return arg1;
            }
        }
    }

    /** a(ZZLjava/util/List;LI2/I$a;LI2/I$e;ZLjava/lang/String;)LI2/I$c; */
    public static Object a(Object self, int certInstalled, int certAndIntermediateCertInstalled, Object installationSteps, Object additionalTooltipType, Object settingsNavigationType, int tooltipExpanded, Object certificateLabelId) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i7 = 0;
        o0 = "installationSteps";
        o4 = installationSteps;
        api.kotlin.jvm.internal.Intrinsics.g(installationSteps, o0);
        o0 = "settingsNavigationType";
        o6 = settingsNavigationType;
        api.kotlin.jvm.internal.Intrinsics.g(settingsNavigationType, o0);
        o0 = "certificateLabelId";
        o8 = certificateLabelId;
        api.kotlin.jvm.internal.Intrinsics.g(o8, o0);
        o0 = api.I2.HttpsInstallCaViewModel$c.$allocate();
        o1 = o0;
        i2 = certInstalled;
        i3 = certAndIntermediateCertInstalled;
        o5 = additionalTooltipType;
        i7 = tooltipExpanded;
        ((api.I2.HttpsInstallCaViewModel$c) o1).$init(i2, i3, o4, o5, o6, i7, o8);
        return o0;
    }

    /** c()LI2/I$a; */
    public static Object getAdditionalTooltipType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HttpsInstallCaViewModel$c) self).additionalTooltipType;
        return o0;
    }

    /** d()Z */
    public static int getCertAndIntermediateCertInstalled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.HttpsInstallCaViewModel$c) self).certAndIntermediateCertInstalled;
        return i0;
    }

    /** e()Z */
    public static int getCertInstalled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.HttpsInstallCaViewModel$c) self).certInstalled;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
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
                    i1 = (other instanceof api.I2.HttpsInstallCaViewModel$c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.I2.HttpsInstallCaViewModel$c.class);
                    i1 = ((api.I2.HttpsInstallCaViewModel$c) self).certInstalled;
                    i3 = ((api.I2.HttpsInstallCaViewModel$c) other).certInstalled;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.I2.HttpsInstallCaViewModel$c) self).certAndIntermediateCertInstalled;
                    i3 = ((api.I2.HttpsInstallCaViewModel$c) other).certAndIntermediateCertInstalled;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I2.HttpsInstallCaViewModel$c) self).installationSteps;
                    o3 = ((api.I2.HttpsInstallCaViewModel$c) other).installationSteps;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.I2.HttpsInstallCaViewModel$c) self).additionalTooltipType;
                    o3 = ((api.I2.HttpsInstallCaViewModel$c) other).additionalTooltipType;
                    if (o1 == o3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.I2.HttpsInstallCaViewModel$c) self).settingsNavigationType;
                    o3 = ((api.I2.HttpsInstallCaViewModel$c) other).settingsNavigationType;
                    if (o1 == o3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.I2.HttpsInstallCaViewModel$c) self).tooltipExpanded;
                    i3 = ((api.I2.HttpsInstallCaViewModel$c) other).tooltipExpanded;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.I2.HttpsInstallCaViewModel$c) self).certificateLabelId;
                    other = ((api.I2.HttpsInstallCaViewModel$c) other).certificateLabelId;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object getCertificateLabelId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HttpsInstallCaViewModel$c) self).certificateLabelId;
        return o0;
    }

    /** g()Ljava/util/List; */
    public static Object getInstallationSteps(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HttpsInstallCaViewModel$c) self).installationSteps;
        return o0;
    }

    /** h()LI2/I$e; */
    public static Object getSettingsNavigationType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.HttpsInstallCaViewModel$c) self).settingsNavigationType;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I2.HttpsInstallCaViewModel$c) self).certInstalled;
                    i0 = api.java.lang.Boolean.$hashCode(i0);
                    i0 = i0 * 31;
                    i1 = ((api.I2.HttpsInstallCaViewModel$c) self).certAndIntermediateCertInstalled;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.I2.HttpsInstallCaViewModel$c) self).installationSteps;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.I2.HttpsInstallCaViewModel$c) self).additionalTooltipType;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.I2.HttpsInstallCaViewModel$c) self).settingsNavigationType;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    i1 = ((api.I2.HttpsInstallCaViewModel$c) self).tooltipExpanded;
                    i1 = api.java.lang.Boolean.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.I2.HttpsInstallCaViewModel$c) self).certificateLabelId;
                    i1 = ((api.java.lang.String) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Z */
    public static int getTooltipExpanded(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.HttpsInstallCaViewModel$c) self).tooltipExpanded;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        i0 = ((api.I2.HttpsInstallCaViewModel$c) self).certInstalled;
        i1 = ((api.I2.HttpsInstallCaViewModel$c) self).certAndIntermediateCertInstalled;
        o2 = ((api.I2.HttpsInstallCaViewModel$c) self).installationSteps;
        o3 = ((api.I2.HttpsInstallCaViewModel$c) self).additionalTooltipType;
        o4 = ((api.I2.HttpsInstallCaViewModel$c) self).settingsNavigationType;
        i5 = ((api.I2.HttpsInstallCaViewModel$c) self).tooltipExpanded;
        o6 = ((api.I2.HttpsInstallCaViewModel$c) self).certificateLabelId;
        o7 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o7).$init();
        o8 = "Configuration(certInstalled=";
        ((api.java.lang.StringBuilder) o7).append(o8);
        ((api.java.lang.StringBuilder) o7).append$2(i0);
        o0 = ", certAndIntermediateCertInstalled=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(i1);
        o0 = ", installationSteps=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o2);
        o0 = ", additionalTooltipType=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o3);
        o0 = ", settingsNavigationType=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o4);
        o0 = ", tooltipExpanded=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(i5);
        o0 = ", certificateLabelId=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append(o6);
        o0 = ")";
        ((api.java.lang.StringBuilder) o7).append(o0);
        o0 = ((api.java.lang.StringBuilder) o7).$toString();
        return o0;
    }
}
