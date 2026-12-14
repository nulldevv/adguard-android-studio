package lowered.com.google.android.material.color.utilities;

/** com.google.android.material.color.utilities.Scheme */
public final class Scheme {
    public int background;
    public int error;
    public int errorContainer;
    public int inverseOnSurface;
    public int inversePrimary;
    public int inverseSurface;
    public int onBackground;
    public int onError;
    public int onErrorContainer;
    public int onPrimary;
    public int onPrimaryContainer;
    public int onSecondary;
    public int onSecondaryContainer;
    public int onSurface;
    public int onSurfaceVariant;
    public int onTertiary;
    public int onTertiaryContainer;
    public int outline;
    public int outlineVariant;
    public int primary;
    public int primaryContainer;
    public int scrim;
    public int secondary;
    public int secondaryContainer;
    public int shadow;
    public int surface;
    public int surfaceVariant;
    public int tertiary;
    public int tertiaryContainer;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(IIIIIIIIIIIIIIIIIIIIIIIIIIIII)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16, int arg17, int arg18, int arg19, int arg20, int arg21, int arg22, int arg23, int arg24, int arg25, int arg26, int arg27, int arg28, int arg29) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = self;
        ((api.java.lang.Object) self).$init();
        i1 = arg1;
        ((api.com.google.android.material.color.utilities.Scheme) o0).primary = i1;
        i1 = arg2;
        ((api.com.google.android.material.color.utilities.Scheme) o0).onPrimary = i1;
        i1 = arg3;
        ((api.com.google.android.material.color.utilities.Scheme) o0).primaryContainer = i1;
        i1 = arg4;
        ((api.com.google.android.material.color.utilities.Scheme) o0).onPrimaryContainer = i1;
        i1 = arg5;
        ((api.com.google.android.material.color.utilities.Scheme) o0).secondary = i1;
        i1 = arg6;
        ((api.com.google.android.material.color.utilities.Scheme) o0).onSecondary = i1;
        i1 = arg7;
        ((api.com.google.android.material.color.utilities.Scheme) o0).secondaryContainer = i1;
        i1 = arg8;
        ((api.com.google.android.material.color.utilities.Scheme) o0).onSecondaryContainer = i1;
        i1 = arg9;
        ((api.com.google.android.material.color.utilities.Scheme) o0).tertiary = i1;
        i1 = arg10;
        ((api.com.google.android.material.color.utilities.Scheme) o0).onTertiary = i1;
        i1 = arg11;
        ((api.com.google.android.material.color.utilities.Scheme) o0).tertiaryContainer = i1;
        i1 = arg12;
        ((api.com.google.android.material.color.utilities.Scheme) o0).onTertiaryContainer = i1;
        i1 = arg13;
        ((api.com.google.android.material.color.utilities.Scheme) o0).error = i1;
        i1 = arg14;
        ((api.com.google.android.material.color.utilities.Scheme) o0).onError = i1;
        i1 = arg15;
        ((api.com.google.android.material.color.utilities.Scheme) o0).errorContainer = i1;
        i1 = arg16;
        ((api.com.google.android.material.color.utilities.Scheme) o0).onErrorContainer = i1;
        i1 = arg17;
        ((api.com.google.android.material.color.utilities.Scheme) o0).background = i1;
        i1 = arg18;
        ((api.com.google.android.material.color.utilities.Scheme) o0).onBackground = i1;
        i1 = arg19;
        ((api.com.google.android.material.color.utilities.Scheme) o0).surface = i1;
        i1 = arg20;
        ((api.com.google.android.material.color.utilities.Scheme) o0).onSurface = i1;
        i1 = arg21;
        ((api.com.google.android.material.color.utilities.Scheme) o0).surfaceVariant = i1;
        i1 = arg22;
        ((api.com.google.android.material.color.utilities.Scheme) o0).onSurfaceVariant = i1;
        i1 = arg23;
        ((api.com.google.android.material.color.utilities.Scheme) o0).outline = i1;
        i1 = arg24;
        ((api.com.google.android.material.color.utilities.Scheme) o0).outlineVariant = i1;
        i1 = arg25;
        ((api.com.google.android.material.color.utilities.Scheme) o0).shadow = i1;
        i1 = arg26;
        ((api.com.google.android.material.color.utilities.Scheme) o0).scrim = i1;
        i1 = arg27;
        ((api.com.google.android.material.color.utilities.Scheme) o0).inverseSurface = i1;
        i1 = arg28;
        ((api.com.google.android.material.color.utilities.Scheme) o0).inverseOnSurface = i1;
        i1 = arg29;
        ((api.com.google.android.material.color.utilities.Scheme) o0).inversePrimary = i1;
        return;
    }

    /** dark(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object dark(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.utilities.CorePalette.of(arg1);
        oA0 = api.com.google.android.material.color.utilities.Scheme.darkFromCorePalette(oA0);
        return oA0;
    }

    /** darkContent(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object darkContent(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.utilities.CorePalette.contentOf(arg1);
        oA0 = api.com.google.android.material.color.utilities.Scheme.darkFromCorePalette(oA0);
        return oA0;
    }

    /** darkFromCorePalette(Lcom/google/android/material/color/utilities/CorePalette;)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object darkFromCorePalette(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        o0 = api.com.google.android.material.color.utilities.Scheme.$allocate();
        ((api.com.google.android.material.color.utilities.Scheme) o0).$init();
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a1;
        i2 = 80;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withPrimary(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a1;
        i3 = 20;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i3);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnPrimary(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a1;
        i4 = 30;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i4);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withPrimaryContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a1;
        i5 = 90;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i5);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnPrimaryContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a2;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withSecondary(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a2;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i3);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnSecondary(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a2;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i4);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withSecondaryContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a2;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i5);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnSecondaryContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a3;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withTertiary(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a3;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i3);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnTertiary(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a3;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i4);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withTertiaryContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a3;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i5);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnTertiaryContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).error;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withError(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).error;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i3);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnError(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).error;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i4);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withErrorContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).error;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnErrorContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i6 = 10;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i6);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withBackground(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i5);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnBackground(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i6);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withSurface(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i5);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnSurface(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n2;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i4);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withSurfaceVariant(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n2;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnSurfaceVariant(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n2;
        i2 = 60;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOutline(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n2;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i4);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOutlineVariant(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i2 = 0;
        o2 = null;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withShadow(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withScrim(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i5);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withInverseSurface(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i3);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withInverseOnSurface(i1);
        arg1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a1;
        i1 = 40;
        iA0 = ((api.com.google.android.material.color.utilities.TonalPalette) arg1).tone(i1);
        arg1 = ((api.com.google.android.material.color.utilities.Scheme) o0).withInversePrimary(iA0);
        return arg1;
    }

    /** light(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object light(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.utilities.CorePalette.of(arg1);
        oA0 = api.com.google.android.material.color.utilities.Scheme.lightFromCorePalette(oA0);
        return oA0;
    }

    /** lightContent(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object lightContent(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.utilities.CorePalette.contentOf(arg1);
        oA0 = api.com.google.android.material.color.utilities.Scheme.lightFromCorePalette(oA0);
        return oA0;
    }

    /** lightFromCorePalette(Lcom/google/android/material/color/utilities/CorePalette;)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object lightFromCorePalette(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        o0 = api.com.google.android.material.color.utilities.Scheme.$allocate();
        ((api.com.google.android.material.color.utilities.Scheme) o0).$init();
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a1;
        i2 = 40;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withPrimary(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a1;
        i3 = 100;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i3);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnPrimary(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a1;
        i4 = 90;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i4);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withPrimaryContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a1;
        i5 = 10;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i5);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnPrimaryContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a2;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withSecondary(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a2;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i3);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnSecondary(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a2;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i4);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withSecondaryContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a2;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i5);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnSecondaryContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a3;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withTertiary(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a3;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i3);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnTertiary(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a3;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i4);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withTertiaryContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a3;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i5);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnTertiaryContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).error;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withError(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).error;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i3);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnError(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).error;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i4);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withErrorContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).error;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i5);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnErrorContainer(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i2 = 99;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withBackground(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i5);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnBackground(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withSurface(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i5);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnSurface(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n2;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i4);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withSurfaceVariant(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n2;
        i2 = 30;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOnSurfaceVariant(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n2;
        i2 = 50;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOutline(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n2;
        i2 = 80;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i2);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withOutlineVariant(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i3 = 0;
        o3 = null;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i3);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withShadow(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i3);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withScrim(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i3 = 20;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i3);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withInverseSurface(i1);
        o1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).n1;
        i3 = 95;
        i1 = ((api.com.google.android.material.color.utilities.TonalPalette) o1).tone(i3);
        o0 = ((api.com.google.android.material.color.utilities.Scheme) o0).withInverseOnSurface(i1);
        arg1 = ((api.com.google.android.material.color.utilities.CorePalette) arg1).a1;
        iA0 = ((api.com.google.android.material.color.utilities.TonalPalette) arg1).tone(i2);
        arg1 = ((api.com.google.android.material.color.utilities.Scheme) o0).withInversePrimary(iA0);
        return arg1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.com.google.android.material.color.utilities.Scheme ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i1 = ((api.java.lang.Object) self).$parent$$equals(arg1);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.color.utilities.Scheme.class);
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).primary;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).primary;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onPrimary;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).onPrimary;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).primaryContainer;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).primaryContainer;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onPrimaryContainer;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).onPrimaryContainer;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).secondary;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).secondary;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onSecondary;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).onSecondary;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).secondaryContainer;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).secondaryContainer;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onSecondaryContainer;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).onSecondaryContainer;
                    if (i1 == i3) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).tertiary;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).tertiary;
                    if (i1 == i3) { block = 24; continue; }
                case 23:
                    return i2;
                case 24:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onTertiary;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).onTertiary;
                    if (i1 == i3) { block = 26; continue; }
                case 25:
                    return i2;
                case 26:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).tertiaryContainer;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).tertiaryContainer;
                    if (i1 == i3) { block = 28; continue; }
                case 27:
                    return i2;
                case 28:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onTertiaryContainer;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).onTertiaryContainer;
                    if (i1 == i3) { block = 30; continue; }
                case 29:
                    return i2;
                case 30:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).error;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).error;
                    if (i1 == i3) { block = 32; continue; }
                case 31:
                    return i2;
                case 32:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onError;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).onError;
                    if (i1 == i3) { block = 34; continue; }
                case 33:
                    return i2;
                case 34:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).errorContainer;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).errorContainer;
                    if (i1 == i3) { block = 36; continue; }
                case 35:
                    return i2;
                case 36:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onErrorContainer;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).onErrorContainer;
                    if (i1 == i3) { block = 38; continue; }
                case 37:
                    return i2;
                case 38:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).background;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).background;
                    if (i1 == i3) { block = 40; continue; }
                case 39:
                    return i2;
                case 40:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onBackground;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).onBackground;
                    if (i1 == i3) { block = 42; continue; }
                case 41:
                    return i2;
                case 42:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).surface;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).surface;
                    if (i1 == i3) { block = 44; continue; }
                case 43:
                    return i2;
                case 44:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onSurface;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).onSurface;
                    if (i1 == i3) { block = 46; continue; }
                case 45:
                    return i2;
                case 46:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).surfaceVariant;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).surfaceVariant;
                    if (i1 == i3) { block = 48; continue; }
                case 47:
                    return i2;
                case 48:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onSurfaceVariant;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).onSurfaceVariant;
                    if (i1 == i3) { block = 50; continue; }
                case 49:
                    return i2;
                case 50:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).outline;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).outline;
                    if (i1 == i3) { block = 52; continue; }
                case 51:
                    return i2;
                case 52:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).outlineVariant;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).outlineVariant;
                    if (i1 == i3) { block = 54; continue; }
                case 53:
                    return i2;
                case 54:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).shadow;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).shadow;
                    if (i1 == i3) { block = 56; continue; }
                case 55:
                    return i2;
                case 56:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).scrim;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).scrim;
                    if (i1 == i3) { block = 58; continue; }
                case 57:
                    return i2;
                case 58:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).inverseSurface;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).inverseSurface;
                    if (i1 == i3) { block = 60; continue; }
                case 59:
                    return i2;
                case 60:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).inverseOnSurface;
                    i3 = ((api.com.google.android.material.color.utilities.Scheme) arg1).inverseOnSurface;
                    if (i1 == i3) { block = 62; continue; }
                case 61:
                    return i2;
                case 62:
                    i1 = ((api.com.google.android.material.color.utilities.Scheme) self).inversePrimary;
                    iA1 = ((api.com.google.android.material.color.utilities.Scheme) arg1).inversePrimary;
                    if (i1 == iA1) { block = 64; continue; }
                case 63:
                    return i2;
                case 64:
                    return i0;
            }
        }
    }

    /** getBackground()I */
    public static int getBackground(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).background;
        return i0;
    }

    /** getError()I */
    public static int getError(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).error;
        return i0;
    }

    /** getErrorContainer()I */
    public static int getErrorContainer(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).errorContainer;
        return i0;
    }

    /** getInverseOnSurface()I */
    public static int getInverseOnSurface(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).inverseOnSurface;
        return i0;
    }

    /** getInversePrimary()I */
    public static int getInversePrimary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).inversePrimary;
        return i0;
    }

    /** getInverseSurface()I */
    public static int getInverseSurface(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).inverseSurface;
        return i0;
    }

    /** getOnBackground()I */
    public static int getOnBackground(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).onBackground;
        return i0;
    }

    /** getOnError()I */
    public static int getOnError(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).onError;
        return i0;
    }

    /** getOnErrorContainer()I */
    public static int getOnErrorContainer(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).onErrorContainer;
        return i0;
    }

    /** getOnPrimary()I */
    public static int getOnPrimary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).onPrimary;
        return i0;
    }

    /** getOnPrimaryContainer()I */
    public static int getOnPrimaryContainer(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).onPrimaryContainer;
        return i0;
    }

    /** getOnSecondary()I */
    public static int getOnSecondary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).onSecondary;
        return i0;
    }

    /** getOnSecondaryContainer()I */
    public static int getOnSecondaryContainer(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).onSecondaryContainer;
        return i0;
    }

    /** getOnSurface()I */
    public static int getOnSurface(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).onSurface;
        return i0;
    }

    /** getOnSurfaceVariant()I */
    public static int getOnSurfaceVariant(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).onSurfaceVariant;
        return i0;
    }

    /** getOnTertiary()I */
    public static int getOnTertiary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).onTertiary;
        return i0;
    }

    /** getOnTertiaryContainer()I */
    public static int getOnTertiaryContainer(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).onTertiaryContainer;
        return i0;
    }

    /** getOutline()I */
    public static int getOutline(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).outline;
        return i0;
    }

    /** getOutlineVariant()I */
    public static int getOutlineVariant(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).outlineVariant;
        return i0;
    }

    /** getPrimary()I */
    public static int getPrimary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).primary;
        return i0;
    }

    /** getPrimaryContainer()I */
    public static int getPrimaryContainer(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).primaryContainer;
        return i0;
    }

    /** getScrim()I */
    public static int getScrim(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).scrim;
        return i0;
    }

    /** getSecondary()I */
    public static int getSecondary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).secondary;
        return i0;
    }

    /** getSecondaryContainer()I */
    public static int getSecondaryContainer(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).secondaryContainer;
        return i0;
    }

    /** getShadow()I */
    public static int getShadow(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).shadow;
        return i0;
    }

    /** getSurface()I */
    public static int getSurface(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).surface;
        return i0;
    }

    /** getSurfaceVariant()I */
    public static int getSurfaceVariant(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).surfaceVariant;
        return i0;
    }

    /** getTertiary()I */
    public static int getTertiary(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).tertiary;
        return i0;
    }

    /** getTertiaryContainer()I */
    public static int getTertiaryContainer(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.android.material.color.utilities.Scheme) self).tertiaryContainer;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = ((api.java.lang.Object) self).$parent$$hashCode();
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).primary;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onPrimary;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).primaryContainer;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onPrimaryContainer;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).secondary;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onSecondary;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).secondaryContainer;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onSecondaryContainer;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).tertiary;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onTertiary;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).tertiaryContainer;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onTertiaryContainer;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).error;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onError;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).errorContainer;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onErrorContainer;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).background;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onBackground;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).surface;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onSurface;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).surfaceVariant;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onSurfaceVariant;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).outline;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).outlineVariant;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).shadow;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).scrim;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).inverseSurface;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).inverseOnSurface;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).inversePrimary;
        i0 = i0 + i1;
        return i0;
    }

    /** setBackground(I)V */
    public static void setBackground(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).background = arg1;
        return;
    }

    /** setError(I)V */
    public static void setError(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).error = arg1;
        return;
    }

    /** setErrorContainer(I)V */
    public static void setErrorContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).errorContainer = arg1;
        return;
    }

    /** setInverseOnSurface(I)V */
    public static void setInverseOnSurface(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).inverseOnSurface = arg1;
        return;
    }

    /** setInversePrimary(I)V */
    public static void setInversePrimary(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).inversePrimary = arg1;
        return;
    }

    /** setInverseSurface(I)V */
    public static void setInverseSurface(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).inverseSurface = arg1;
        return;
    }

    /** setOnBackground(I)V */
    public static void setOnBackground(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onBackground = arg1;
        return;
    }

    /** setOnError(I)V */
    public static void setOnError(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onError = arg1;
        return;
    }

    /** setOnErrorContainer(I)V */
    public static void setOnErrorContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onErrorContainer = arg1;
        return;
    }

    /** setOnPrimary(I)V */
    public static void setOnPrimary(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onPrimary = arg1;
        return;
    }

    /** setOnPrimaryContainer(I)V */
    public static void setOnPrimaryContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onPrimaryContainer = arg1;
        return;
    }

    /** setOnSecondary(I)V */
    public static void setOnSecondary(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onSecondary = arg1;
        return;
    }

    /** setOnSecondaryContainer(I)V */
    public static void setOnSecondaryContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onSecondaryContainer = arg1;
        return;
    }

    /** setOnSurface(I)V */
    public static void setOnSurface(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onSurface = arg1;
        return;
    }

    /** setOnSurfaceVariant(I)V */
    public static void setOnSurfaceVariant(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onSurfaceVariant = arg1;
        return;
    }

    /** setOnTertiary(I)V */
    public static void setOnTertiary(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onTertiary = arg1;
        return;
    }

    /** setOnTertiaryContainer(I)V */
    public static void setOnTertiaryContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onTertiaryContainer = arg1;
        return;
    }

    /** setOutline(I)V */
    public static void setOutline(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).outline = arg1;
        return;
    }

    /** setOutlineVariant(I)V */
    public static void setOutlineVariant(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).outlineVariant = arg1;
        return;
    }

    /** setPrimary(I)V */
    public static void setPrimary(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).primary = arg1;
        return;
    }

    /** setPrimaryContainer(I)V */
    public static void setPrimaryContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).primaryContainer = arg1;
        return;
    }

    /** setScrim(I)V */
    public static void setScrim(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).scrim = arg1;
        return;
    }

    /** setSecondary(I)V */
    public static void setSecondary(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).secondary = arg1;
        return;
    }

    /** setSecondaryContainer(I)V */
    public static void setSecondaryContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).secondaryContainer = arg1;
        return;
    }

    /** setShadow(I)V */
    public static void setShadow(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).shadow = arg1;
        return;
    }

    /** setSurface(I)V */
    public static void setSurface(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).surface = arg1;
        return;
    }

    /** setSurfaceVariant(I)V */
    public static void setSurfaceVariant(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).surfaceVariant = arg1;
        return;
    }

    /** setTertiary(I)V */
    public static void setTertiary(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).tertiary = arg1;
        return;
    }

    /** setTertiaryContainer(I)V */
    public static void setTertiaryContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).tertiaryContainer = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Scheme{primary=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).primary;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", onPrimary=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onPrimary;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", primaryContainer=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).primaryContainer;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", onPrimaryContainer=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onPrimaryContainer;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", secondary=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).secondary;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", onSecondary=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onSecondary;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", secondaryContainer=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).secondaryContainer;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", onSecondaryContainer=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onSecondaryContainer;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", tertiary=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).tertiary;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", onTertiary=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onTertiary;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", tertiaryContainer=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).tertiaryContainer;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", onTertiaryContainer=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onTertiaryContainer;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", error=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).error;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", onError=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onError;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", errorContainer=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).errorContainer;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", onErrorContainer=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onErrorContainer;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", background=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).background;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", onBackground=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onBackground;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", surface=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).surface;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", onSurface=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onSurface;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", surfaceVariant=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).surfaceVariant;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", onSurfaceVariant=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).onSurfaceVariant;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", outline=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).outline;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", outlineVariant=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).outlineVariant;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", shadow=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).shadow;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", scrim=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).scrim;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", inverseSurface=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).inverseSurface;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", inverseOnSurface=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).inverseOnSurface;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ", inversePrimary=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.com.google.android.material.color.utilities.Scheme) self).inversePrimary;
        ((api.java.lang.StringBuilder) o0).append(i1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** withBackground(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withBackground(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).background = arg1;
        return self;
    }

    /** withError(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withError(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).error = arg1;
        return self;
    }

    /** withErrorContainer(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withErrorContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).errorContainer = arg1;
        return self;
    }

    /** withInverseOnSurface(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withInverseOnSurface(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).inverseOnSurface = arg1;
        return self;
    }

    /** withInversePrimary(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withInversePrimary(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).inversePrimary = arg1;
        return self;
    }

    /** withInverseSurface(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withInverseSurface(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).inverseSurface = arg1;
        return self;
    }

    /** withOnBackground(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withOnBackground(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onBackground = arg1;
        return self;
    }

    /** withOnError(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withOnError(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onError = arg1;
        return self;
    }

    /** withOnErrorContainer(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withOnErrorContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onErrorContainer = arg1;
        return self;
    }

    /** withOnPrimary(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withOnPrimary(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onPrimary = arg1;
        return self;
    }

    /** withOnPrimaryContainer(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withOnPrimaryContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onPrimaryContainer = arg1;
        return self;
    }

    /** withOnSecondary(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withOnSecondary(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onSecondary = arg1;
        return self;
    }

    /** withOnSecondaryContainer(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withOnSecondaryContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onSecondaryContainer = arg1;
        return self;
    }

    /** withOnSurface(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withOnSurface(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onSurface = arg1;
        return self;
    }

    /** withOnSurfaceVariant(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withOnSurfaceVariant(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onSurfaceVariant = arg1;
        return self;
    }

    /** withOnTertiary(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withOnTertiary(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onTertiary = arg1;
        return self;
    }

    /** withOnTertiaryContainer(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withOnTertiaryContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).onTertiaryContainer = arg1;
        return self;
    }

    /** withOutline(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withOutline(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).outline = arg1;
        return self;
    }

    /** withOutlineVariant(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withOutlineVariant(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).outlineVariant = arg1;
        return self;
    }

    /** withPrimary(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withPrimary(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).primary = arg1;
        return self;
    }

    /** withPrimaryContainer(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withPrimaryContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).primaryContainer = arg1;
        return self;
    }

    /** withScrim(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withScrim(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).scrim = arg1;
        return self;
    }

    /** withSecondary(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withSecondary(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).secondary = arg1;
        return self;
    }

    /** withSecondaryContainer(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withSecondaryContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).secondaryContainer = arg1;
        return self;
    }

    /** withShadow(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withShadow(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).shadow = arg1;
        return self;
    }

    /** withSurface(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withSurface(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).surface = arg1;
        return self;
    }

    /** withSurfaceVariant(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withSurfaceVariant(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).surfaceVariant = arg1;
        return self;
    }

    /** withTertiary(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withTertiary(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).tertiary = arg1;
        return self;
    }

    /** withTertiaryContainer(I)Lcom/google/android/material/color/utilities/Scheme; */
    public static Object withTertiaryContainer(Object self, int arg1) throws Throwable {
        ((api.com.google.android.material.color.utilities.Scheme) self).tertiaryContainer = arg1;
        return self;
    }
}
