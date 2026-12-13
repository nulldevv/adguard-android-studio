package androidx.core.graphics;

import android.graphics.Path;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.net.SyslogConstants;
import io.sentry.android.core.SentryLogcatAdapter;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class PathParser {
    private static final String LOGTAG = "PathParser";

    public static class ExtractFloatResult {
        int mEndPosition;
        boolean mEndWithNegOrDot;
    }

    private PathParser() {
    }

    private static void addNode(ArrayList<PathDataNode> arrayList, char c9, float[] fArr) {
        arrayList.add(new PathDataNode(c9, fArr));
    }

    public static boolean canMorph(@Nullable PathDataNode[] pathDataNodeArr, @Nullable PathDataNode[] pathDataNodeArr2) {
        if (pathDataNodeArr == null || pathDataNodeArr2 == null || pathDataNodeArr.length != pathDataNodeArr2.length) {
            return false;
        }
        for (int i9 = 0; i9 < pathDataNodeArr.length; i9++) {
            if (pathDataNodeArr[i9].mType != pathDataNodeArr2[i9].mType || pathDataNodeArr[i9].mParams.length != pathDataNodeArr2[i9].mParams.length) {
                return false;
            }
        }
        return true;
    }

    public static float[] copyOfRange(float[] fArr, int i9, int i10) {
        if (i9 > i10) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (i9 < 0 || i9 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i11 = i10 - i9;
        int iMin = Math.min(i11, length - i9);
        float[] fArr2 = new float[i11];
        System.arraycopy(fArr, i9, fArr2, 0, iMin);
        return fArr2;
    }

    @NonNull
    public static PathDataNode[] createNodesFromPathData(@NonNull String str) {
        ArrayList arrayList = new ArrayList();
        int i9 = 0;
        int i10 = 1;
        while (i10 < str.length()) {
            int iNextStart = nextStart(str, i10);
            String strTrim = str.substring(i9, iNextStart).trim();
            if (!strTrim.isEmpty()) {
                addNode(arrayList, strTrim.charAt(0), getFloats(strTrim));
            }
            i9 = iNextStart;
            i10 = iNextStart + 1;
        }
        if (i10 - i9 == 1 && i9 < str.length()) {
            addNode(arrayList, str.charAt(i9), new float[0]);
        }
        return (PathDataNode[]) arrayList.toArray(new PathDataNode[0]);
    }

    @NonNull
    public static Path createPathFromPathData(@NonNull String str) {
        Path path = new Path();
        try {
            PathDataNode.nodesToPath(createNodesFromPathData(str), path);
            return path;
        } catch (RuntimeException e9) {
            throw new RuntimeException("Error in parsing " + str, e9);
        }
    }

    @NonNull
    public static PathDataNode[] deepCopyNodes(@NonNull PathDataNode[] pathDataNodeArr) {
        PathDataNode[] pathDataNodeArr2 = new PathDataNode[pathDataNodeArr.length];
        for (int i9 = 0; i9 < pathDataNodeArr.length; i9++) {
            pathDataNodeArr2[i9] = new PathDataNode(pathDataNodeArr[i9]);
        }
        return pathDataNodeArr2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    private static void extract(String str, int i9, ExtractFloatResult extractFloatResult) {
        extractFloatResult.mEndWithNegOrDot = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        for (int i10 = i9; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == ' ') {
                z9 = false;
                z11 = true;
            } else if (cCharAt != 'E' && cCharAt != 'e') {
                switch (cCharAt) {
                    case ',':
                        z9 = false;
                        z11 = true;
                        break;
                    case '-':
                        if (i10 == i9 || z9) {
                            z9 = false;
                        } else {
                            extractFloatResult.mEndWithNegOrDot = true;
                            z9 = false;
                            z11 = true;
                        }
                        break;
                    case '.':
                        if (z10) {
                            extractFloatResult.mEndWithNegOrDot = true;
                            z9 = false;
                            z11 = true;
                        } else {
                            z9 = false;
                            z10 = true;
                        }
                        break;
                    default:
                        z9 = false;
                        break;
                }
            } else {
                z9 = true;
            }
            if (z11) {
                extractFloatResult.mEndPosition = i10;
            }
        }
        extractFloatResult.mEndPosition = i10;
    }

    private static float[] getFloats(String str) {
        if (str.charAt(0) == 'z' || str.charAt(0) == 'Z') {
            return new float[0];
        }
        try {
            float[] fArr = new float[str.length()];
            ExtractFloatResult extractFloatResult = new ExtractFloatResult();
            int length = str.length();
            int i9 = 1;
            int i10 = 0;
            while (i9 < length) {
                extract(str, i9, extractFloatResult);
                int i11 = extractFloatResult.mEndPosition;
                if (i9 < i11) {
                    fArr[i10] = Float.parseFloat(str.substring(i9, i11));
                    i10++;
                }
                i9 = extractFloatResult.mEndWithNegOrDot ? i11 : i11 + 1;
            }
            return copyOfRange(fArr, 0, i10);
        } catch (NumberFormatException e9) {
            throw new RuntimeException("error in parsing \"" + str + "\"", e9);
        }
    }

    public static void interpolatePathDataNodes(@NonNull PathDataNode[] pathDataNodeArr, float f9, @NonNull PathDataNode[] pathDataNodeArr2, @NonNull PathDataNode[] pathDataNodeArr3) {
        if (!interpolatePathDataNodes(pathDataNodeArr, pathDataNodeArr2, pathDataNodeArr3, f9)) {
            throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
        }
    }

    private static int nextStart(String str, int i9) {
        while (i9 < str.length()) {
            char cCharAt = str.charAt(i9);
            if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                return i9;
            }
            i9++;
        }
        return i9;
    }

    public static void nodesToPath(@NonNull PathDataNode[] pathDataNodeArr, @NonNull Path path) {
        float[] fArr = new float[6];
        char c9 = 'm';
        for (PathDataNode pathDataNode : pathDataNodeArr) {
            PathDataNode.addCommand(path, fArr, c9, pathDataNode.mType, pathDataNode.mParams);
            c9 = pathDataNode.mType;
        }
    }

    public static void updateNodes(@NonNull PathDataNode[] pathDataNodeArr, @NonNull PathDataNode[] pathDataNodeArr2) {
        for (int i9 = 0; i9 < pathDataNodeArr2.length; i9++) {
            pathDataNodeArr[i9].mType = pathDataNodeArr2[i9].mType;
            for (int i10 = 0; i10 < pathDataNodeArr2[i9].mParams.length; i10++) {
                pathDataNodeArr[i9].mParams[i10] = pathDataNodeArr2[i9].mParams[i10];
            }
        }
    }

    public static class PathDataNode {
        private final float[] mParams;
        private char mType;

        public PathDataNode(char c9, float[] fArr) {
            this.mType = c9;
            this.mParams = fArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public static void addCommand(Path path, float[] fArr, char c9, char c10, float[] fArr2) {
            int i9;
            int i10;
            int i11;
            float f9;
            float f10;
            float f11;
            float f12;
            float f13;
            float f14;
            float f15;
            float f16;
            char c11 = c10;
            boolean z9 = false;
            float f17 = fArr[0];
            float f18 = fArr[1];
            float f19 = fArr[2];
            float f20 = fArr[3];
            float f21 = fArr[4];
            float f22 = fArr[5];
            switch (c11) {
                case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HEIGHT /* 65 */:
                case 'a':
                    i9 = 7;
                    i10 = i9;
                    break;
                case 'C':
                case 'c':
                    i9 = 6;
                    i10 = i9;
                    break;
                case SyslogConstants.LOG_CRON /* 72 */:
                case 'V':
                case 'h':
                case 'v':
                    i10 = 1;
                    break;
                case 'L':
                case 'M':
                case 'T':
                case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR /* 108 */:
                case AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY /* 109 */:
                case 't':
                default:
                    i10 = 2;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i10 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f21, f22);
                    f17 = f21;
                    f19 = f17;
                    f18 = f22;
                    f20 = f18;
                    i10 = 2;
                    break;
            }
            float f23 = f17;
            float f24 = f18;
            float f25 = f21;
            float f26 = f22;
            int i12 = 0;
            char c12 = c9;
            while (i12 < fArr2.length) {
                if (c11 != 'A') {
                    if (c11 == 'C') {
                        i11 = i12;
                        int i13 = i11 + 2;
                        int i14 = i11 + 3;
                        int i15 = i11 + 4;
                        int i16 = i11 + 5;
                        path.cubicTo(fArr2[i11], fArr2[i11 + 1], fArr2[i13], fArr2[i14], fArr2[i15], fArr2[i16]);
                        f23 = fArr2[i15];
                        float f27 = fArr2[i16];
                        float f28 = fArr2[i13];
                        float f29 = fArr2[i14];
                        f24 = f27;
                        f20 = f29;
                        f19 = f28;
                    } else if (c11 == 'H') {
                        i11 = i12;
                        path.lineTo(fArr2[i11], f24);
                        f23 = fArr2[i11];
                    } else if (c11 == 'Q') {
                        i11 = i12;
                        int i17 = i11 + 1;
                        int i18 = i11 + 2;
                        int i19 = i11 + 3;
                        path.quadTo(fArr2[i11], fArr2[i17], fArr2[i18], fArr2[i19]);
                        float f30 = fArr2[i11];
                        float f31 = fArr2[i17];
                        f23 = fArr2[i18];
                        f24 = fArr2[i19];
                        f19 = f30;
                        f20 = f31;
                    } else if (c11 == 'V') {
                        i11 = i12;
                        path.lineTo(f23, fArr2[i11]);
                        f24 = fArr2[i11];
                    } else if (c11 != 'a') {
                        if (c11 != 'c') {
                            if (c11 == 'h') {
                                path.rLineTo(fArr2[i12], 0.0f);
                                f23 += fArr2[i12];
                            } else if (c11 != 'q') {
                                if (c11 == 'v') {
                                    path.rLineTo(0.0f, fArr2[i12]);
                                    f12 = fArr2[i12];
                                } else if (c11 == 'L') {
                                    int i20 = i12 + 1;
                                    path.lineTo(fArr2[i12], fArr2[i20]);
                                    f23 = fArr2[i12];
                                    f24 = fArr2[i20];
                                } else if (c11 == 'M') {
                                    f23 = fArr2[i12];
                                    f24 = fArr2[i12 + 1];
                                    if (i12 > 0) {
                                        path.lineTo(f23, f24);
                                    } else {
                                        path.moveTo(f23, f24);
                                        i11 = i12;
                                        f26 = f24;
                                        f25 = f23;
                                    }
                                } else if (c11 == 'S') {
                                    if (c12 == 'c' || c12 == 's' || c12 == 'C' || c12 == 'S') {
                                        f23 = (f23 * 2.0f) - f19;
                                        f24 = (f24 * 2.0f) - f20;
                                    }
                                    float f32 = f24;
                                    float f33 = f23;
                                    int i21 = i12 + 1;
                                    int i22 = i12 + 2;
                                    int i23 = i12 + 3;
                                    path.cubicTo(f33, f32, fArr2[i12], fArr2[i21], fArr2[i22], fArr2[i23]);
                                    f9 = fArr2[i12];
                                    f10 = fArr2[i21];
                                    f23 = fArr2[i22];
                                    f24 = fArr2[i23];
                                    f19 = f9;
                                    f20 = f10;
                                } else if (c11 == 'T') {
                                    if (c12 == 'q' || c12 == 't' || c12 == 'Q' || c12 == 'T') {
                                        f23 = (f23 * 2.0f) - f19;
                                        f24 = (f24 * 2.0f) - f20;
                                    }
                                    int i24 = i12 + 1;
                                    path.quadTo(f23, f24, fArr2[i12], fArr2[i24]);
                                    i11 = i12;
                                    f20 = f24;
                                    f19 = f23;
                                    f23 = fArr2[i12];
                                    f24 = fArr2[i24];
                                } else if (c11 == 'l') {
                                    int i25 = i12 + 1;
                                    path.rLineTo(fArr2[i12], fArr2[i25]);
                                    f23 += fArr2[i12];
                                    f12 = fArr2[i25];
                                } else if (c11 == 'm') {
                                    float f34 = fArr2[i12];
                                    f23 += f34;
                                    float f35 = fArr2[i12 + 1];
                                    f24 += f35;
                                    if (i12 > 0) {
                                        path.rLineTo(f34, f35);
                                    } else {
                                        path.rMoveTo(f34, f35);
                                        i11 = i12;
                                        f26 = f24;
                                        f25 = f23;
                                    }
                                } else if (c11 == 's') {
                                    if (c12 == 'c' || c12 == 's' || c12 == 'C' || c12 == 'S') {
                                        float f36 = f23 - f19;
                                        f13 = f24 - f20;
                                        f14 = f36;
                                    } else {
                                        f14 = 0.0f;
                                        f13 = 0.0f;
                                    }
                                    int i26 = i12 + 1;
                                    int i27 = i12 + 2;
                                    int i28 = i12 + 3;
                                    path.rCubicTo(f14, f13, fArr2[i12], fArr2[i26], fArr2[i27], fArr2[i28]);
                                    f9 = fArr2[i12] + f23;
                                    f10 = fArr2[i26] + f24;
                                    f23 += fArr2[i27];
                                    f11 = fArr2[i28];
                                } else if (c11 == 't') {
                                    if (c12 == 'q' || c12 == 't' || c12 == 'Q' || c12 == 'T') {
                                        f15 = f23 - f19;
                                        f16 = f24 - f20;
                                    } else {
                                        f16 = 0.0f;
                                        f15 = 0.0f;
                                    }
                                    int i29 = i12 + 1;
                                    path.rQuadTo(f15, f16, fArr2[i12], fArr2[i29]);
                                    float f37 = f15 + f23;
                                    float f38 = f16 + f24;
                                    f23 += fArr2[i12];
                                    f24 += fArr2[i29];
                                    f20 = f38;
                                    f19 = f37;
                                }
                                f24 += f12;
                            } else {
                                int i30 = i12 + 1;
                                int i31 = i12 + 2;
                                int i32 = i12 + 3;
                                path.rQuadTo(fArr2[i12], fArr2[i30], fArr2[i31], fArr2[i32]);
                                f9 = fArr2[i12] + f23;
                                f10 = fArr2[i30] + f24;
                                f23 += fArr2[i31];
                                f11 = fArr2[i32];
                            }
                            i11 = i12;
                        } else {
                            int i33 = i12 + 2;
                            int i34 = i12 + 3;
                            int i35 = i12 + 4;
                            int i36 = i12 + 5;
                            path.rCubicTo(fArr2[i12], fArr2[i12 + 1], fArr2[i33], fArr2[i34], fArr2[i35], fArr2[i36]);
                            f9 = fArr2[i33] + f23;
                            f10 = fArr2[i34] + f24;
                            f23 += fArr2[i35];
                            f11 = fArr2[i36];
                        }
                        f24 += f11;
                        f19 = f9;
                        f20 = f10;
                        i11 = i12;
                    } else {
                        int i37 = i12 + 5;
                        int i38 = i12 + 6;
                        i11 = i12;
                        drawArc(path, f23, f24, fArr2[i37] + f23, fArr2[i38] + f24, fArr2[i12], fArr2[i12 + 1], fArr2[i12 + 2], fArr2[i12 + 3] != 0.0f, fArr2[i12 + 4] != 0.0f);
                        f23 += fArr2[i37];
                        f24 += fArr2[i38];
                    }
                    i12 = i11 + i10;
                    c12 = c10;
                    c11 = c12;
                    z9 = false;
                } else {
                    i11 = i12;
                    int i39 = i11 + 5;
                    int i40 = i11 + 6;
                    drawArc(path, f23, f24, fArr2[i39], fArr2[i40], fArr2[i11], fArr2[i11 + 1], fArr2[i11 + 2], fArr2[i11 + 3] != 0.0f, fArr2[i11 + 4] != 0.0f);
                    f23 = fArr2[i39];
                    f24 = fArr2[i40];
                }
                f20 = f24;
                f19 = f23;
                i12 = i11 + i10;
                c12 = c10;
                c11 = c12;
                z9 = false;
            }
            fArr[z9 ? 1 : 0] = f23;
            fArr[1] = f24;
            fArr[2] = f19;
            fArr[3] = f20;
            fArr[4] = f25;
            fArr[5] = f26;
        }

        private static void arcToBezier(Path path, double d9, double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17) {
            double d18 = d11;
            int iCeil = (int) Math.ceil(Math.abs((d17 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d15);
            double dSin = Math.sin(d15);
            double dCos2 = Math.cos(d16);
            double dSin2 = Math.sin(d16);
            double d19 = -d18;
            double d20 = d19 * dCos;
            double d21 = d12 * dSin;
            double d22 = (d20 * dSin2) - (d21 * dCos2);
            double d23 = d19 * dSin;
            double d24 = d12 * dCos;
            double d25 = (dSin2 * d23) + (dCos2 * d24);
            double d26 = d17 / ((double) iCeil);
            double d27 = d25;
            double d28 = d22;
            int i9 = 0;
            double d29 = d13;
            double d30 = d14;
            double d31 = d16;
            while (i9 < iCeil) {
                double d32 = d31 + d26;
                double dSin3 = Math.sin(d32);
                double dCos3 = Math.cos(d32);
                double d33 = (d9 + ((d18 * dCos) * dCos3)) - (d21 * dSin3);
                double d34 = d10 + (d18 * dSin * dCos3) + (d24 * dSin3);
                double d35 = (d20 * dSin3) - (d21 * dCos3);
                double d36 = (dSin3 * d23) + (dCos3 * d24);
                double d37 = d32 - d31;
                double dTan = Math.tan(d37 / 2.0d);
                double dSin4 = (Math.sin(d37) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                double d38 = d29 + (d28 * dSin4);
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) d38, (float) (d30 + (d27 * dSin4)), (float) (d33 - (dSin4 * d35)), (float) (d34 - (dSin4 * d36)), (float) d33, (float) d34);
                i9++;
                d26 = d26;
                dSin = dSin;
                d29 = d33;
                d23 = d23;
                dCos = dCos;
                d31 = d32;
                d27 = d36;
                d28 = d35;
                iCeil = iCeil;
                d30 = d34;
                d18 = d11;
            }
        }

        private static void drawArc(Path path, float f9, float f10, float f11, float f12, float f13, float f14, float f15, boolean z9, boolean z10) {
            double d9;
            double d10;
            double radians = Math.toRadians(f15);
            double dCos = Math.cos(radians);
            double dSin = Math.sin(radians);
            double d11 = f9;
            double d12 = d11 * dCos;
            double d13 = f10;
            double d14 = f13;
            double d15 = (d12 + (d13 * dSin)) / d14;
            double d16 = (((double) (-f9)) * dSin) + (d13 * dCos);
            double d17 = f14;
            double d18 = d16 / d17;
            double d19 = f12;
            double d20 = ((((double) f11) * dCos) + (d19 * dSin)) / d14;
            double d21 = ((((double) (-f11)) * dSin) + (d19 * dCos)) / d17;
            double d22 = d15 - d20;
            double d23 = d18 - d21;
            double d24 = (d15 + d20) / 2.0d;
            double d25 = (d18 + d21) / 2.0d;
            double d26 = (d22 * d22) + (d23 * d23);
            if (d26 == 0.0d) {
                SentryLogcatAdapter.m16948f(PathParser.LOGTAG, " Points are coincident");
                return;
            }
            double d27 = (1.0d / d26) - 0.25d;
            if (d27 < 0.0d) {
                SentryLogcatAdapter.m16948f(PathParser.LOGTAG, "Points are too far apart " + d26);
                float fSqrt = (float) (Math.sqrt(d26) / 1.99999d);
                drawArc(path, f9, f10, f11, f12, f13 * fSqrt, f14 * fSqrt, f15, z9, z10);
                return;
            }
            double dSqrt = Math.sqrt(d27);
            double d28 = d22 * dSqrt;
            double d29 = dSqrt * d23;
            if (z9 == z10) {
                d9 = d24 - d29;
                d10 = d25 + d28;
            } else {
                d9 = d24 + d29;
                d10 = d25 - d28;
            }
            double dAtan2 = Math.atan2(d18 - d10, d15 - d9);
            double dAtan3 = Math.atan2(d21 - d10, d20 - d9) - dAtan2;
            if (z10 != (dAtan3 >= 0.0d)) {
                dAtan3 = dAtan3 > 0.0d ? dAtan3 - 6.283185307179586d : dAtan3 + 6.283185307179586d;
            }
            double d30 = d9 * d14;
            double d31 = d10 * d17;
            arcToBezier(path, (d30 * dCos) - (d31 * dSin), (d30 * dSin) + (d31 * dCos), d14, d17, d11, d13, radians, dAtan2, dAtan3);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        @Deprecated
        public static void nodesToPath(@NonNull PathDataNode[] pathDataNodeArr, @NonNull Path path) {
            PathParser.nodesToPath(pathDataNodeArr, path);
        }

        @NonNull
        public float[] getParams() {
            return this.mParams;
        }

        public char getType() {
            return this.mType;
        }

        public void interpolatePathDataNode(@NonNull PathDataNode pathDataNode, @NonNull PathDataNode pathDataNode2, float f9) {
            this.mType = pathDataNode.mType;
            int i9 = 0;
            while (true) {
                float[] fArr = pathDataNode.mParams;
                if (i9 >= fArr.length) {
                    return;
                }
                this.mParams[i9] = (fArr[i9] * (1.0f - f9)) + (pathDataNode2.mParams[i9] * f9);
                i9++;
            }
        }

        public PathDataNode(PathDataNode pathDataNode) {
            this.mType = pathDataNode.mType;
            float[] fArr = pathDataNode.mParams;
            this.mParams = PathParser.copyOfRange(fArr, 0, fArr.length);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Deprecated
    public static boolean interpolatePathDataNodes(@NonNull PathDataNode[] pathDataNodeArr, @NonNull PathDataNode[] pathDataNodeArr2, @NonNull PathDataNode[] pathDataNodeArr3, float f9) {
        if (pathDataNodeArr.length == pathDataNodeArr2.length && pathDataNodeArr2.length == pathDataNodeArr3.length) {
            if (!canMorph(pathDataNodeArr2, pathDataNodeArr3)) {
                return false;
            }
            for (int i9 = 0; i9 < pathDataNodeArr.length; i9++) {
                pathDataNodeArr[i9].interpolatePathDataNode(pathDataNodeArr2[i9], pathDataNodeArr3[i9], f9);
            }
            return true;
        }
        throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes must have the same length");
    }
}
