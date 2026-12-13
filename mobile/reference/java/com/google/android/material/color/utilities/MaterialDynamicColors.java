package com.google.android.material.color.utilities;

import androidx.annotation.RestrictTo;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class MaterialDynamicColors {
    private static final double CONTAINER_ACCENT_TONE_DELTA = 15.0d;
    public static final DynamicColor background = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.G0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.C1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$1((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onBackground = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.O1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.a2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$3((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.m2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$4((DynamicScheme) obj);
        }
    });
    public static final DynamicColor surface = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.B
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.N
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$6((DynamicScheme) obj);
        }
    });
    public static final DynamicColor surfaceInverse = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.a0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.n0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$8((DynamicScheme) obj);
        }
    });
    public static final DynamicColor surfaceBright = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.z0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.b0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$10((DynamicScheme) obj);
        }
    });
    public static final DynamicColor surfaceDim = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.K0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.W0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$12((DynamicScheme) obj);
        }
    });
    public static final DynamicColor surfaceSub2 = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.i1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.u1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$14((DynamicScheme) obj);
        }
    });
    public static final DynamicColor surfaceSub1 = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.w1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.x1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$16((DynamicScheme) obj);
        }
    });
    public static final DynamicColor surfaceContainer = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.z1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.A1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$18((DynamicScheme) obj);
        }
    });
    public static final DynamicColor surfaceAdd1 = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.B1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.D1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$20((DynamicScheme) obj);
        }
    });
    public static final DynamicColor surfaceAdd2 = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.E1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.F1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$22((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onSurface = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.G1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.H1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$24((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.I1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onSurfaceInverse = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.K1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.L1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$27((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.M1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$28((DynamicScheme) obj);
        }
    });
    public static final DynamicColor surfaceVariant = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.N1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralVariantPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.P1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$30((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onSurfaceVariant = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.Q1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralVariantPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.R1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$32((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.S1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$33((DynamicScheme) obj);
        }
    });
    public static final DynamicColor outline = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.T1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralVariantPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.V1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$35((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.W1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    });
    public static final DynamicColor outlineVariant = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.X1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralVariantPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.Y1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$38((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.Z1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    });
    public static final DynamicColor primaryContainer = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.b2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).primaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.c2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$41((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.d2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onPrimaryContainer = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.e2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).primaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.g2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$44((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.h2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$45((DynamicScheme) obj);
        }
    }, null);
    public static final DynamicColor primary = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.i2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).primaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.j2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$47((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.k2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.l2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$49((DynamicScheme) obj);
        }
    });
    public static final DynamicColor primaryInverse = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.n2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).primaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.o2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$51((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.p2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$52((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onPrimary = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.u
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).primaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.v
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$54((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.w
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$55((DynamicScheme) obj);
        }
    });
    public static final DynamicColor secondaryContainer = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.x
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).secondaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.y
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$57((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.z
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onSecondaryContainer = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.A
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).secondaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.C
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$60((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.D
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$61((DynamicScheme) obj);
        }
    });
    public static final DynamicColor secondary = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.F
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).secondaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.G
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$63((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.H
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.I
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$65((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onSecondary = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.J
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).secondaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.K
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$67((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.L
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$68((DynamicScheme) obj);
        }
    });
    public static final DynamicColor tertiaryContainer = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.M
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).tertiaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.O
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$70((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.Q
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onTertiaryContainer = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.S
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).tertiaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.T
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$73((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.U
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$74((DynamicScheme) obj);
        }
    });
    public static final DynamicColor tertiary = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.V
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).tertiaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.W
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$76((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.X
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.Y
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$78((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onTertiary = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.Z
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).tertiaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.c0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$80((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.d0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$81((DynamicScheme) obj);
        }
    });
    public static final DynamicColor errorContainer = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.e0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).errorPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.f0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$83((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.g0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onErrorContainer = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.h0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).errorPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.i0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$86((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.j0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$87((DynamicScheme) obj);
        }
    });
    public static final DynamicColor error = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.k0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).errorPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.l0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$89((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.o0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.p0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$91((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onError = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.q0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).errorPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.r0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$93((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.s0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$94((DynamicScheme) obj);
        }
    });
    public static final DynamicColor primaryFixed = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.t0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).primaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.u0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$96((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.v0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    });
    public static final DynamicColor primaryFixedDarker = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.w0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).primaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.y0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$99((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.R0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onPrimaryFixed = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.c1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).primaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.n1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$102((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.y1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$103((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onPrimaryFixedVariant = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.J1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).primaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.U1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$105((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.f2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$106((DynamicScheme) obj);
        }
    });
    public static final DynamicColor secondaryFixed = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.q2
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).secondaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.E
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$108((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.P
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    });
    public static final DynamicColor secondaryFixedDarker = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.m0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).secondaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.x0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$111((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.B0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onSecondaryFixed = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.C0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).secondaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.D0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$114((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.E0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$115((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onSecondaryFixedVariant = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.F0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).secondaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.H0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$117((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.I0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$118((DynamicScheme) obj);
        }
    });
    public static final DynamicColor tertiaryFixed = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.J0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).tertiaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.L0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$120((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.M0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    });
    public static final DynamicColor tertiaryFixedDarker = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.N0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).tertiaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.O0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$123((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.P0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.highestSurface((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onTertiaryFixed = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.Q0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).tertiaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.S0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$126((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.T0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$127((DynamicScheme) obj);
        }
    });
    public static final DynamicColor onTertiaryFixedVariant = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.U0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).tertiaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.V0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$129((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.X0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$130((DynamicScheme) obj);
        }
    });
    public static final DynamicColor controlActivated = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.Y0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).primaryPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.Z0
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$132((DynamicScheme) obj);
        }
    }, null);
    public static final DynamicColor controlNormal = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.a1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralVariantPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.b1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$134((DynamicScheme) obj);
        }
    });
    public static final DynamicColor controlHighlight = new DynamicColor(new Function() { // from class: com.google.android.material.color.utilities.d1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$135((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.e1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$136((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.f1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$137((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.g1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$138((DynamicScheme) obj);
        }
    }, null, new Function() { // from class: com.google.android.material.color.utilities.h1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$140((DynamicScheme) obj);
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.j1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$142((DynamicScheme) obj);
        }
    }, null);
    public static final DynamicColor textPrimaryInverse = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.k1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.l1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$144((DynamicScheme) obj);
        }
    });
    public static final DynamicColor textSecondaryAndTertiaryInverse = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.m1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralVariantPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.o1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$146((DynamicScheme) obj);
        }
    });
    public static final DynamicColor textPrimaryInverseDisableOnly = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.p1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.q1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$148((DynamicScheme) obj);
        }
    });
    public static final DynamicColor textSecondaryAndTertiaryInverseDisabled = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.r1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.s1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$150((DynamicScheme) obj);
        }
    });
    public static final DynamicColor textHintInverse = DynamicColor.fromPalette(new Function() { // from class: com.google.android.material.color.utilities.t1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((DynamicScheme) obj).neutralPalette;
        }
    }, new Function() { // from class: com.google.android.material.color.utilities.v1
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MaterialDynamicColors.lambda$static$152((DynamicScheme) obj);
        }
    });

    private MaterialDynamicColors() {
    }

    public static double findDesiredChromaByTone(double d10, double d11, double d12, boolean z9) {
        Hct hctFrom = Hct.from(d10, d11, d12);
        if (hctFrom.getChroma() >= d11) {
            return d12;
        }
        Hct hct = hctFrom;
        double chroma = hctFrom.getChroma();
        double d13 = d12;
        while (hct.getChroma() < d11) {
            double d14 = d13 + (z9 ? -1.0d : 1.0d);
            Hct hctFrom2 = Hct.from(d10, d11, d14);
            if (chroma > hctFrom2.getChroma() || Math.abs(hctFrom2.getChroma() - d11) < 0.4d) {
                return d14;
            }
            if (Math.abs(hctFrom2.getChroma() - d11) < Math.abs(hct.getChroma() - d11)) {
                hct = hctFrom2;
            }
            chroma = Math.max(chroma, hctFrom2.getChroma());
            d13 = d14;
        }
        return d13;
    }

    public static DynamicColor highestSurface(DynamicScheme dynamicScheme) {
        return dynamicScheme.isDark ? surfaceBright : surfaceDim;
    }

    private static boolean isFidelity(DynamicScheme dynamicScheme) {
        Variant variant = dynamicScheme.variant;
        return variant == Variant.FIDELITY || variant == Variant.CONTENT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$1(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 6.0d : 98.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$10(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 24.0d : 98.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$102(DynamicScheme dynamicScheme) {
        return Double.valueOf(10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$103(DynamicScheme dynamicScheme) {
        return primaryFixedDarker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$105(DynamicScheme dynamicScheme) {
        return Double.valueOf(30.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$106(DynamicScheme dynamicScheme) {
        return primaryFixedDarker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$108(DynamicScheme dynamicScheme) {
        return Double.valueOf(90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$111(DynamicScheme dynamicScheme) {
        return Double.valueOf(80.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$114(DynamicScheme dynamicScheme) {
        return Double.valueOf(10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$115(DynamicScheme dynamicScheme) {
        return secondaryFixedDarker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$117(DynamicScheme dynamicScheme) {
        return Double.valueOf(30.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$118(DynamicScheme dynamicScheme) {
        return secondaryFixedDarker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$12(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 6.0d : 87.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$120(DynamicScheme dynamicScheme) {
        return Double.valueOf(90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$123(DynamicScheme dynamicScheme) {
        return Double.valueOf(80.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$126(DynamicScheme dynamicScheme) {
        return Double.valueOf(10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$127(DynamicScheme dynamicScheme) {
        return tertiaryFixedDarker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$129(DynamicScheme dynamicScheme) {
        return Double.valueOf(30.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$130(DynamicScheme dynamicScheme) {
        return tertiaryFixedDarker;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$132(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 30.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$134(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 80.0d : 30.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$135(DynamicScheme dynamicScheme) {
        return Double.valueOf(0.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$136(DynamicScheme dynamicScheme) {
        return Double.valueOf(0.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$137(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 100.0d : 0.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$138(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 0.2d : 0.12d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$139(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 100.0d : 0.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$14(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 4.0d : 100.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$140(DynamicScheme dynamicScheme) {
        return Double.valueOf(DynamicColor.toneMinContrastDefault(new Function() { // from class: com.google.android.material.color.utilities.t
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.lambda$static$139((DynamicScheme) obj);
            }
        }, null, dynamicScheme, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$141(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 100.0d : 0.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$142(DynamicScheme dynamicScheme) {
        return Double.valueOf(DynamicColor.toneMaxContrastDefault(new Function() { // from class: com.google.android.material.color.utilities.A0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return MaterialDynamicColors.lambda$static$141((DynamicScheme) obj);
            }
        }, null, dynamicScheme, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$144(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 10.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$146(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 30.0d : 80.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$148(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 10.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$150(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 10.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$152(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 10.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$16(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 10.0d : 96.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$18(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 12.0d : 94.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$20(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 17.0d : 92.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$22(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 22.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$24(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 90.0d : 10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$27(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 20.0d : 95.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$28(DynamicScheme dynamicScheme) {
        return surfaceInverse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$3(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 90.0d : 10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$30(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 30.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$32(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 80.0d : 30.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$33(DynamicScheme dynamicScheme) {
        return surfaceVariant;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$35(DynamicScheme dynamicScheme) {
        return Double.valueOf(50.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$38(DynamicScheme dynamicScheme) {
        return Double.valueOf(80.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$4(DynamicScheme dynamicScheme) {
        return background;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$41(DynamicScheme dynamicScheme) {
        if (isFidelity(dynamicScheme)) {
            return Double.valueOf(performAlbers(dynamicScheme.sourceColorHct, dynamicScheme));
        }
        return Double.valueOf(dynamicScheme.isDark ? 30.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$44(DynamicScheme dynamicScheme) {
        if (isFidelity(dynamicScheme)) {
            return Double.valueOf(DynamicColor.contrastingTone(primaryContainer.getTone(dynamicScheme), 4.5d));
        }
        return Double.valueOf(dynamicScheme.isDark ? 90.0d : 10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$45(DynamicScheme dynamicScheme) {
        return primaryContainer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$47(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 80.0d : 40.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ToneDeltaConstraint lambda$static$49(DynamicScheme dynamicScheme) {
        return new ToneDeltaConstraint(CONTAINER_ACCENT_TONE_DELTA, primaryContainer, dynamicScheme.isDark ? TonePolarity.DARKER : TonePolarity.LIGHTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$51(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 40.0d : 80.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$52(DynamicScheme dynamicScheme) {
        return surfaceInverse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$54(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 20.0d : 100.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$55(DynamicScheme dynamicScheme) {
        return primary;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$57(DynamicScheme dynamicScheme) {
        double d10 = dynamicScheme.isDark ? 30.0d : 90.0d;
        if (isFidelity(dynamicScheme)) {
            return Double.valueOf(performAlbers(dynamicScheme.secondaryPalette.getHct(findDesiredChromaByTone(dynamicScheme.secondaryPalette.getHue(), dynamicScheme.secondaryPalette.getChroma(), d10, !dynamicScheme.isDark)), dynamicScheme));
        }
        return Double.valueOf(d10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$6(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 6.0d : 98.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$60(DynamicScheme dynamicScheme) {
        if (isFidelity(dynamicScheme)) {
            return Double.valueOf(DynamicColor.contrastingTone(secondaryContainer.getTone(dynamicScheme), 4.5d));
        }
        return Double.valueOf(dynamicScheme.isDark ? 90.0d : 10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$61(DynamicScheme dynamicScheme) {
        return secondaryContainer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$63(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 80.0d : 40.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ToneDeltaConstraint lambda$static$65(DynamicScheme dynamicScheme) {
        return new ToneDeltaConstraint(CONTAINER_ACCENT_TONE_DELTA, secondaryContainer, dynamicScheme.isDark ? TonePolarity.DARKER : TonePolarity.LIGHTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$67(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 20.0d : 100.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$68(DynamicScheme dynamicScheme) {
        return secondary;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$70(DynamicScheme dynamicScheme) {
        if (isFidelity(dynamicScheme)) {
            return Double.valueOf(DislikeAnalyzer.fixIfDisliked(dynamicScheme.tertiaryPalette.getHct(performAlbers(dynamicScheme.tertiaryPalette.getHct(dynamicScheme.sourceColorHct.getTone()), dynamicScheme))).getTone());
        }
        return Double.valueOf(dynamicScheme.isDark ? 30.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$73(DynamicScheme dynamicScheme) {
        if (isFidelity(dynamicScheme)) {
            return Double.valueOf(DynamicColor.contrastingTone(tertiaryContainer.getTone(dynamicScheme), 4.5d));
        }
        return Double.valueOf(dynamicScheme.isDark ? 90.0d : 10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$74(DynamicScheme dynamicScheme) {
        return tertiaryContainer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$76(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 80.0d : 40.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ToneDeltaConstraint lambda$static$78(DynamicScheme dynamicScheme) {
        return new ToneDeltaConstraint(CONTAINER_ACCENT_TONE_DELTA, tertiaryContainer, dynamicScheme.isDark ? TonePolarity.DARKER : TonePolarity.LIGHTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$8(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 90.0d : 20.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$80(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 20.0d : 100.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$81(DynamicScheme dynamicScheme) {
        return tertiary;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$83(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 30.0d : 90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$86(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 90.0d : 10.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$87(DynamicScheme dynamicScheme) {
        return errorContainer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$89(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 80.0d : 40.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ToneDeltaConstraint lambda$static$91(DynamicScheme dynamicScheme) {
        return new ToneDeltaConstraint(CONTAINER_ACCENT_TONE_DELTA, errorContainer, dynamicScheme.isDark ? TonePolarity.DARKER : TonePolarity.LIGHTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$93(DynamicScheme dynamicScheme) {
        return Double.valueOf(dynamicScheme.isDark ? 20.0d : 100.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ DynamicColor lambda$static$94(DynamicScheme dynamicScheme) {
        return error;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$96(DynamicScheme dynamicScheme) {
        return Double.valueOf(90.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$static$99(DynamicScheme dynamicScheme) {
        return Double.valueOf(80.0d);
    }

    public static double performAlbers(Hct hct, DynamicScheme dynamicScheme) {
        Hct hctInViewingConditions = hct.inViewingConditions(viewingConditionsForAlbers(dynamicScheme));
        return (!DynamicColor.tonePrefersLightForeground(hct.getTone()) || DynamicColor.toneAllowsLightForeground(hctInViewingConditions.getTone())) ? DynamicColor.enableLightForeground(hctInViewingConditions.getTone()) : DynamicColor.enableLightForeground(hct.getTone());
    }

    private static ViewingConditions viewingConditionsForAlbers(DynamicScheme dynamicScheme) {
        return ViewingConditions.defaultWithBackgroundLstar(dynamicScheme.isDark ? 30.0d : 80.0d);
    }
}
