package androidx.core.graphics;

import android.graphics.Path;
import io.sentry.android.core.w0;

/** PathParser.java */
public class PathParser$PathDataNode {
    private final float[] mParams;
    private char mType;

    public PathParser$PathDataNode(char mType, float[] mParams) {
        this.mType = mType;
        this.mParams = mParams;
    }

    public PathParser$PathDataNode(PathParser$PathDataNode pathDataNode) {
        this.mType = pathDataNode.mType;
        float[] values = pathDataNode.mParams;
        this.mParams = PathParser.copyOfRange(values, 0, values.length);
    }

    public static char access$000(PathParser$PathDataNode pathDataNode) {
        return pathDataNode.mType;
    }

    public static char access$002(PathParser$PathDataNode pathDataNode, char character) {
        pathDataNode.mType = character;
        return character;
    }

    public static float[] access$100(PathParser$PathDataNode pathDataNode) {
        return pathDataNode.mParams;
    }

    public static void access$200(Path path, float[] values, char character, char character2, float[] values2) {
        addCommand(path, values, character, character2, values2);
    }

    private static void addCommand(Path path, float[] values, char character, char character2, float[] values2) {
        float amount;
        float amount2;
        float amount3;
        float amount4;
        float amount5;
        float amount6;
        byte octet;
        label198: {
            label197: {
                float amount7 = values[0];
                float amount8 = values[1];
                float amount9 = values[2];
                float amount10 = values[3];
                amount6 = values[4];
                amount5 = values[5];
                amount = amount7;
                amount2 = amount8;
                amount3 = amount9;
                amount4 = amount10;
                switch (character2) {
                    case 'A':
                    case 'a':
                        octet = 7;
                        break;
                    case 'C':
                    case 'c':
                        octet = 6;
                        break;
                    case 'H':
                    case 'V':
                    case 'h':
                    case 'v':
                        octet = 1;
                        amount = amount7;
                        amount2 = amount8;
                        amount3 = amount9;
                        amount4 = amount10;
                        break label198;
                    case 'L':
                    case 'M':
                    case 'T':
                    case 'l':
                    case 'm':
                    case 't':
                        break label197;
                    case 'Q':
                    case 'S':
                    case 'q':
                    case 's':
                        octet = 4;
                        amount = amount7;
                        amount2 = amount8;
                        amount3 = amount9;
                        amount4 = amount10;
                        break label198;
                    case 'Z':
                    case 'z':
                        path.close();
                        path.moveTo(amount6, amount5);
                        amount = amount6;
                        amount3 = amount6;
                        amount2 = amount5;
                        amount4 = amount5;
                        break label197;
                    default:
                        amount4 = amount10;
                        amount3 = amount9;
                        amount2 = amount8;
                        amount = amount7;
                        break label197;
                }

                amount = amount7;
                amount2 = amount8;
                amount3 = amount9;
                amount4 = amount10;
                break label198;
            }

            octet = 2;
        }

        int number = 0;
        int number2 = character;
        float amount11 = amount5;
        float amount12 = amount6;
        byte octet2 = (byte)number;

        while (octet2 < values2.length) {
            label188: {
                if (character2 != 'A') {
                    if (character2 == 'C') {
                        amount4 = values2[octet2];
                        amount5 = values2[octet2 + 1];
                        int number3 = octet2 + 2;
                        amount = values2[number3];
                        number2 = octet2 + 3;
                        amount3 = values2[number2];
                        int number4 = octet2 + 4;
                        amount2 = values2[number4];
                        number = octet2 + 5;
                        path.cubicTo(amount4, amount5, amount, amount3, amount2, values2[number]);
                        amount = values2[number4];
                        amount2 = values2[number];
                        amount3 = values2[number3];
                        amount4 = values2[number2];
                        amount5 = amount11;
                        break label188;
                    }

                    if (character2 == 'H') {
                        path.lineTo(values2[octet2], amount2);
                        amount = values2[octet2];
                        amount5 = amount11;
                        break label188;
                    }

                    if (character2 == 'Q') {
                        amount = values2[octet2];
                        int number5 = octet2 + 1;
                        amount3 = values2[number5];
                        number2 = octet2 + 2;
                        amount2 = values2[number2];
                        number = octet2 + 3;
                        path.quadTo(amount, amount3, amount2, values2[number]);
                        amount3 = values2[octet2];
                        amount4 = values2[number5];
                        amount = values2[number2];
                        amount2 = values2[number];
                        amount5 = amount11;
                        break label188;
                    }

                    if (character2 == 'V') {
                        path.lineTo(amount, values2[octet2]);
                        amount2 = values2[octet2];
                        amount5 = amount11;
                        break label188;
                    }

                    if (character2 != 'a') {
                        label174: {
                            label173: {
                                label211: {
                                    label170: {
                                        if (character2 != 'c') {
                                            if (character2 == 'h') {
                                                path.rLineTo(values2[octet2], 0.0F);
                                                amount += values2[octet2];
                                                break label174;
                                            }

                                            if (character2 != 'q') {
                                                if (character2 == 'v') {
                                                    path.rLineTo(0.0F, values2[octet2]);
                                                    amount5 = values2[octet2];
                                                    break label170;
                                                }

                                                if (character2 == 'L') {
                                                    amount = values2[octet2];
                                                    number2 = octet2 + 1;
                                                    path.lineTo(amount, values2[number2]);
                                                    amount = values2[octet2];
                                                    amount2 = values2[number2];
                                                    break label174;
                                                }

                                                if (character2 == 'M') {
                                                    amount = values2[octet2];
                                                    amount2 = values2[octet2 + 1];
                                                    if (octet2 > 0) {
                                                        path.lineTo(amount, amount2);
                                                        break label174;
                                                    }

                                                    path.moveTo(amount, amount2);
                                                    break label173;
                                                }

                                                if (character2 == 'S') {
                                                    label144: {
                                                        if (number2 != 99 && number2 != 115 && number2 != 67) {
                                                            amount5 = amount2;
                                                            amount6 = amount;
                                                            if (number2 != 83) {
                                                                break label144;
                                                            }
                                                        }

                                                        amount6 = amount * 2.0F - amount3;
                                                        amount5 = amount2 * 2.0F - amount4;
                                                    }

                                                    amount3 = values2[octet2];
                                                    number = octet2 + 1;
                                                    amount2 = values2[number];
                                                    number2 = octet2 + 2;
                                                    amount = values2[number2];
                                                    int number6 = octet2 + 3;
                                                    path.cubicTo(amount6, amount5, amount3, amount2, amount, values2[number6]);
                                                    amount = values2[octet2];
                                                    amount3 = values2[number];
                                                    amount5 = values2[number2];
                                                    amount2 = values2[number6];
                                                    break label211;
                                                }

                                                if (character2 == 'T') {
                                                    label116: {
                                                        if (number2 != 113 && number2 != 116 && number2 != 81) {
                                                            amount6 = amount2;
                                                            amount5 = amount;
                                                            if (number2 != 84) {
                                                                break label116;
                                                            }
                                                        }

                                                        amount5 = amount * 2.0F - amount3;
                                                        amount6 = amount2 * 2.0F - amount4;
                                                    }

                                                    amount = values2[octet2];
                                                    number2 = octet2 + 1;
                                                    path.quadTo(amount5, amount6, amount, values2[number2]);
                                                    amount = values2[octet2];
                                                    amount2 = values2[number2];
                                                    amount4 = amount6;
                                                    amount3 = amount5;
                                                    amount5 = amount11;
                                                    break label188;
                                                }

                                                if (character2 == 'l') {
                                                    amount5 = values2[octet2];
                                                    number2 = octet2 + 1;
                                                    path.rLineTo(amount5, values2[number2]);
                                                    amount += values2[octet2];
                                                    amount5 = values2[number2];
                                                    break label170;
                                                }

                                                if (character2 == 'm') {
                                                    amount5 = values2[octet2];
                                                    amount += amount5;
                                                    amount6 = values2[octet2 + 1];
                                                    amount2 += amount6;
                                                    if (octet2 > 0) {
                                                        path.rLineTo(amount5, amount6);
                                                        break label174;
                                                    }

                                                    path.rMoveTo(amount5, amount6);
                                                    break label173;
                                                }

                                                if (character2 != 's') {
                                                    if (character2 == 't') {
                                                        if (number2 != 113 && number2 != 116 && number2 != 81 && number2 != 84) {
                                                            amount4 = 0.0F;
                                                            amount3 = 0.0F;
                                                        } else {
                                                            amount3 = amount - amount3;
                                                            amount4 = amount2 - amount4;
                                                        }

                                                        amount5 = values2[octet2];
                                                        number2 = octet2 + 1;
                                                        path.rQuadTo(amount3, amount4, amount5, values2[number2]);
                                                        amount5 = amount + values2[octet2];
                                                        amount6 = amount2 + values2[number2];
                                                        amount4 += amount2;
                                                        amount3 += amount;
                                                        amount2 = amount6;
                                                        amount = amount5;
                                                    }
                                                    break label174;
                                                }

                                                if (number2 != 99 && number2 != 115 && number2 != 67 && number2 != 83) {
                                                    amount3 = 0.0F;
                                                    amount4 = 0.0F;
                                                } else {
                                                    amount4 = amount2 - amount4;
                                                    amount3 = amount - amount3;
                                                }

                                                float amount13 = values2[octet2];
                                                number = octet2 + 1;
                                                amount6 = values2[number];
                                                int number7 = octet2 + 2;
                                                amount5 = values2[number7];
                                                number2 = octet2 + 3;
                                                path.rCubicTo(amount3, amount4, amount13, amount6, amount5, values2[number2]);
                                                amount6 = values2[octet2] + amount;
                                                amount3 = values2[number] + amount2;
                                                amount4 = amount + values2[number7];
                                                amount5 = values2[number2];
                                                amount = amount6;
                                            } else {
                                                amount3 = values2[octet2];
                                                int number8 = octet2 + 1;
                                                amount5 = values2[number8];
                                                number = octet2 + 2;
                                                amount4 = values2[number];
                                                number2 = octet2 + 3;
                                                path.rQuadTo(amount3, amount5, amount4, values2[number2]);
                                                amount6 = values2[octet2] + amount;
                                                amount3 = values2[number8] + amount2;
                                                amount4 = amount + values2[number];
                                                amount5 = values2[number2];
                                                amount = amount6;
                                            }
                                        } else {
                                            float amount14 = values2[octet2];
                                            amount4 = values2[octet2 + 1];
                                            int number9 = octet2 + 2;
                                            amount5 = values2[number9];
                                            number = octet2 + 3;
                                            amount3 = values2[number];
                                            number2 = octet2 + 4;
                                            amount6 = values2[number2];
                                            int number10 = octet2 + 5;
                                            path.rCubicTo(amount14, amount4, amount5, amount3, amount6, values2[number10]);
                                            amount6 = values2[number9] + amount;
                                            amount3 = values2[number] + amount2;
                                            amount4 = amount + values2[number2];
                                            amount5 = values2[number10];
                                            amount = amount6;
                                        }

                                        amount2 += amount5;
                                        amount5 = amount4;
                                        break label211;
                                    }

                                    amount2 += amount5;
                                    break label174;
                                }

                                amount4 = amount3;
                                amount3 = amount;
                                amount = amount5;
                                break label174;
                            }

                            amount5 = amount2;
                            amount12 = amount;
                            break label188;
                        }

                        amount5 = amount11;
                        break label188;
                    }

                    number = octet2 + 5;
                    amount4 = values2[number];
                    number2 = octet2 + 6;
                    amount3 = values2[number2];
                    float amount15 = values2[octet2];
                    amount5 = values2[octet2 + 1];
                    amount6 = values2[octet2 + 2];
                    boolean flag = values2[octet2 + 3] != 0.0F;

                    boolean flag2 = values2[octet2 + 4] != 0.0F;

                    drawArc(path, amount, amount2, amount4 + amount, amount3 + amount2, amount15, amount5, amount6, flag, flag2);
                    amount += values2[number];
                    amount2 += values2[number2];
                } else {
                    number2 = octet2 + 5;
                    amount3 = values2[number2];
                    number = octet2 + 6;
                    amount4 = values2[number];
                    float amount16 = values2[octet2];
                    amount6 = values2[octet2 + 1];
                    amount5 = values2[octet2 + 2];
                    boolean flag3 = values2[octet2 + 3] != 0.0F;

                    boolean flag4 = values2[octet2 + 4] != 0.0F;

                    drawArc(path, amount, amount2, amount3, amount4, amount16, amount6, amount5, flag3, flag4);
                    amount = values2[number2];
                    amount2 = values2[number];
                }

                amount4 = amount2;
                amount3 = amount;
                amount5 = amount11;
            }

            octet2 += octet;
            number2 = character2;
            amount11 = amount5;
        }

        values[0] = amount;
        values[1] = amount2;
        values[2] = amount3;
        values[3] = amount4;
        values[4] = amount12;
        values[5] = amount11;
    }

    private static void arcToBezier(
        Path var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17
    ) {
        int var43 = (int)Math.ceil(Math.abs(var17 * 4.0 / Math.PI));
        double var25 = Math.cos(var13);
        double var27 = Math.sin(var13);
        double var21 = Math.cos(var15);
        var13 = Math.sin(var15);
        double var19 = -var5;
        double var37 = var19 * var25;
        double var35 = var7 * var27;
        double var29 = var19 * var27;
        double var39 = var7 * var25;
        var17 /= var43;
        var19 = var13 * var29 + var21 * var39;
        var13 = var37 * var13 - var35 * var21;
        int var44 = 0;
        double var23 = var15;
        var21 = var11;
        var7 = var29;
        var15 = var9;
        var11 = var27;
        var9 = var25;

        while (var44 < var43) {
            var29 = var23 + var17;
            double var41 = Math.sin(var29);
            double var31 = Math.cos(var29);
            double var33 = var1 + var5 * var9 * var31 - var35 * var41;
            var25 = var3 + var5 * var11 * var31 + var39 * var41;
            var27 = var37 * var41 - var35 * var31;
            var31 = var41 * var7 + var31 * var39;
            var23 = var29 - var23;
            var41 = Math.tan(var23 / 2.0);
            var23 = Math.sin(var23) * (Math.sqrt(var41 * 3.0 * var41 + 4.0) - 1.0) / 3.0;
            var0.rLineTo(0.0F, 0.0F);
            var0.cubicTo(
                (float)(var15 + var13 * var23),
                (float)(var21 + var19 * var23),
                (float)(var33 - var23 * var27),
                (float)(var25 - var23 * var31),
                (float)var33,
                (float)var25
            );
            var44++;
            var15 = var33;
            var23 = var29;
            var19 = var31;
            var13 = var27;
            var21 = var25;
        }
    }

    private static void drawArc(Path path, float amount, float amount2, float amount3, float amount4, float amount5, float amount6, float amount7, boolean flag, boolean flag2) {
        double amount8 = Math.toRadians(amount7);
        double amount9 = Math.cos(amount8);
        double amount10 = Math.sin(amount8);
        double amount11 = amount;
        double amount12 = amount2;
        double amount13 = amount5;
        double amount14 = (amount11 * amount9 + amount12 * amount10) / amount13;
        double amount15 = -amount;
        double amount16 = amount6;
        double amount17 = (amount15 * amount10 + amount12 * amount9) / amount16;
        double amount18 = amount3;
        amount15 = amount4;
        double amount19 = (amount18 * amount9 + amount15 * amount10) / amount13;
        double amount20 = (-amount3 * amount10 + amount15 * amount9) / amount16;
        double amount21 = amount14 - amount19;
        double amount22 = amount17 - amount20;
        amount18 = (amount14 + amount19) / 2.0;
        amount15 = (amount17 + amount20) / 2.0;
        double amount23 = amount21 * amount21 + amount22 * amount22;
        if (amount23 == 0.0) {
            w0.f("PathParser", " Points are coincident");
        } else {
            double amount24 = 1.0 / amount23 - 0.25;
            if (amount24 < 0.0) {
                StringBuilder builder = new StringBuilder();
                builder.append("Points are too far apart ");
                builder.append(amount23);
                w0.f("PathParser", builder.toString());
                float amount25 = (float)(Math.sqrt(amount23) / 1.99999);
                drawArc(path, amount, amount2, amount3, amount4, amount5 * amount25, amount6 * amount25, amount7, flag, flag2);
            } else {
                amount24 = Math.sqrt(amount24);
                amount21 *= amount24;
                amount22 = amount24 * amount22;
                if (flag == flag2) {
                    amount18 -= amount22;
                    amount15 += amount21;
                } else {
                    amount18 += amount22;
                    amount15 -= amount21;
                }

                amount22 = Math.atan2(amount17 - amount15, amount14 - amount18);
                amount17 = Math.atan2(amount20 - amount15, amount19 - amount18) - amount22;
                double amount26;
                int number = (amount26 = amount17 - 0.0) == 0.0 ? 0 : (amount26 < 0.0 ? -1 : 1);
                flag = number >= 0;

                amount14 = amount17;
                if (flag2 != flag) {
                    if (number > 0) {
                        amount14 = amount17 - (Math.PI * 2);
                    } else {
                        amount14 = amount17 + (Math.PI * 2);
                    }
                }

                amount18 *= amount13;
                amount15 *= amount16;
                arcToBezier(path, amount18 * amount9 - amount15 * amount10, amount18 * amount10 + amount15 * amount9, amount13, amount16, amount11, amount12, amount8, amount22, amount14);
            }
        }
    }

    public static void nodesToPath(PathParser$PathDataNode[] values, Path path) {
        PathParser.nodesToPath(values, path);
    }

    public float[] getParams() {
        return this.mParams;
    }

    public char getType() {
        return this.mType;
    }

    public void interpolatePathDataNode(PathParser$PathDataNode pathDataNode, PathParser$PathDataNode pathDataNode2, float amount) {
        this.mType = pathDataNode.mType;
        int number = 0;

        while (true) {
            float[] values = pathDataNode.mParams;
            if (number >= values.length) {
                return;
            }

            this.mParams[number] = values[number] * (1.0F - amount) + pathDataNode2.mParams[number] * amount;
            number++;
        }
    }
}
