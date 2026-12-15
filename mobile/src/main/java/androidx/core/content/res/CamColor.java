package androidx.core.content.res;

import androidx.core.graphics.ColorUtils;

public class CamColor {
    private static final float CHROMA_SEARCH_ENDPOINT = 0.4F;
    private static final float DE_MAX = 1.0F;
    private static final float DL_MAX = 0.2F;
    private static final float LIGHTNESS_SEARCH_ENDPOINT = 0.01F;
    private final float mAstar;
    private final float mBstar;
    private final float mChroma;
    private final float mHue;
    private final float mJ;
    private final float mJstar;
    private final float mM;
    private final float mQ;
    private final float mS;

    public CamColor(float mHue, float mChroma, float amount, float amount2, float amount3, float amount4, float mJstar, float mAstar, float mBstar) {
        this.mHue = mHue;
        this.mChroma = mChroma;
        this.mJ = amount;
        this.mQ = amount2;
        this.mM = amount3;
        this.mS = amount4;
        this.mJstar = mJstar;
        this.mAstar = mAstar;
        this.mBstar = mBstar;
    }

    private static CamColor findCamByJ(float amount, float amount2, float amount3) {
        float amount4 = 100.0F;
        float amount5 = 1000.0F;
        float amount6 = 0.0F;
        CamColor camColor = null;
        float amount7 = 1000.0F;

        CamColor camColor2;
        while (true) {
            camColor2 = camColor;
            if (!(Math.abs(amount6 - amount4) > 0.01F)) {
                break;
            }

            float amount8 = (amount4 - amount6) / 2.0F + amount6;
            int number = fromJch(amount8, amount2, amount).viewedInSrgb();
            float amount9 = CamUtils.lStarFromInt(number);
            float amount10 = Math.abs(amount3 - amount9);
            float amount11 = amount5;
            float amount12 = amount7;
            camColor2 = camColor;
            if (amount10 < 0.2F) {
                CamColor camColor3 = fromColor(number);
                float amount13 = camColor3.distance(fromJch(camColor3.getJ(), camColor3.getChroma(), amount));
                amount11 = amount5;
                amount12 = amount7;
                camColor2 = camColor;
                if (amount13 <= 1.0F) {
                    camColor2 = camColor3;
                    amount11 = amount10;
                    amount12 = amount13;
                }
            }

            if (amount11 == 0.0F && amount12 == 0.0F) {
                break;
            }

            if (amount9 < amount3) {
                amount6 = amount8;
                amount5 = amount11;
                amount7 = amount12;
                camColor = camColor2;
            } else {
                amount4 = amount8;
                amount5 = amount11;
                amount7 = amount12;
                camColor = camColor2;
            }
        }

        return camColor2;
    }

    public static CamColor fromColor(int number) {
        float[] values = new float[7];
        float[] values2 = new float[3];
        fromColorInViewingConditions(number, ViewingConditions.DEFAULT, values, values2);
        return new CamColor(values2[0], values2[1], values[0], values[1], values[2], values[3], values[4], values[5], values[6]);
    }

    public static void fromColorInViewingConditions(int number, ViewingConditions viewingConditions, float[] values, float[] values2) {
        CamUtils.xyzFromInt(number, values2);
        float[][] values3 = CamUtils.XYZ_TO_CAM16RGB;
        float amount = values2[0];
        float[] values4 = values3[0];
        float amount2 = values4[0];
        float amount3 = values2[1];
        float amount4 = values4[1];
        float amount5 = values2[2];
        float rgbD = values4[2];
        values4 = values3[1];
        float amount6 = values4[0];
        float amount7 = values4[1];
        float rgbD2 = values4[2];
        float[] values5 = values3[2];
        float aw = values5[0];
        float rgbD3 = values5[1];
        float flRoot = values5[2];
        rgbD = viewingConditions.getRgbD()[0] * (amount2 * amount + amount4 * amount3 + rgbD * amount5);
        rgbD2 = viewingConditions.getRgbD()[1] * (amount6 * amount + amount7 * amount3 + rgbD2 * amount5);
        rgbD3 = viewingConditions.getRgbD()[2] * (amount * aw + amount3 * rgbD3 + amount5 * flRoot);
        amount = (float)Math.pow(viewingConditions.getFl() * Math.abs(rgbD) / 100.0, 0.42);
        amount3 = (float)Math.pow(viewingConditions.getFl() * Math.abs(rgbD2) / 100.0, 0.42);
        flRoot = (float)Math.pow(viewingConditions.getFl() * Math.abs(rgbD3) / 100.0, 0.42);
        rgbD = Math.signum(rgbD) * 400.0F * amount / (amount + 27.13F);
        amount3 = Math.signum(rgbD2) * 400.0F * amount3 / (amount3 + 27.13F);
        rgbD3 = Math.signum(rgbD3) * 400.0F * flRoot / (flRoot + 27.13F);
        double amount8 = rgbD;
        double amount9 = amount3;
        double amount10 = rgbD3;
        rgbD2 = (float)(amount8 * 11.0 + amount9 * -12.0 + amount10) / 11.0F;
        amount6 = (float)(rgbD + amount3 - amount10 * 2.0) / 9.0F;
        flRoot = amount3 * 20.0F;
        amount4 = (rgbD * 20.0F + flRoot + 21.0F * rgbD3) / 20.0F;
        flRoot = (rgbD * 40.0F + flRoot + rgbD3) / 20.0F;
        rgbD3 = (float)Math.atan2(amount6, rgbD2) * 180.0F / (float) Math.PI;
        if (rgbD3 < 0.0F) {
            rgbD = rgbD3 + 360.0F;
        } else {
            rgbD = rgbD3;
            if (rgbD3 >= 360.0F) {
                rgbD = rgbD3 - 360.0F;
            }
        }

        amount7 = (float) Math.PI * rgbD / 180.0F;
        amount = (float)Math.pow(flRoot * viewingConditions.getNbb() / viewingConditions.getAw(), viewingConditions.getC() * viewingConditions.getZ()) * 100.0F;
        amount3 = 4.0F / viewingConditions.getC();
        amount5 = (float)Math.sqrt(amount / 100.0F);
        aw = viewingConditions.getAw();
        flRoot = viewingConditions.getFlRoot();
        if (rgbD < 20.14) {
            rgbD3 = 360.0F + rgbD;
        } else {
            rgbD3 = rgbD;
        }

        rgbD3 = (float)(Math.cos(rgbD3 * Math.PI / 180.0 + 2.0) + 3.8)
            * 0.25F
            * 3846.1538F
            * viewingConditions.getNc()
            * viewingConditions.getNcb()
            * (float)Math.sqrt(rgbD2 * rgbD2 + amount6 * amount6)
            / (amount4 + 0.305F);
        amount6 = (float)Math.pow(1.64 - Math.pow(0.29, viewingConditions.getN()), 0.73) * (float)Math.pow(rgbD3, 0.9);
        rgbD3 = (float)Math.sqrt(amount / 100.0) * amount6;
        rgbD2 = viewingConditions.getFlRoot() * rgbD3;
        amount2 = (float)Math.sqrt(amount6 * viewingConditions.getC() / (viewingConditions.getAw() + 4.0F));
        amount6 = 1.7F * amount / (0.007F * amount + 1.0F);
        amount4 = (float)Math.log(0.0228F * rgbD2 + 1.0F) * 43.85965F;
        amount8 = amount7;
        amount7 = (float)Math.cos(amount8);
        float amount11 = (float)Math.sin(amount8);
        values2[0] = rgbD;
        values2[1] = rgbD3;
        if (values != null) {
            values[0] = amount;
            values[1] = amount3 * amount5 * (aw + 4.0F) * flRoot;
            values[2] = rgbD2;
            values[3] = amount2 * 50.0F;
            values[4] = amount6;
            values[5] = amount7 * amount4;
            values[6] = amount4 * amount11;
        }
    }

    private static CamColor fromJch(float amount, float amount2, float amount3) {
        return fromJchInFrame(amount, amount2, amount3, ViewingConditions.DEFAULT);
    }

    private static CamColor fromJchInFrame(float amount, float amount2, float amount3, ViewingConditions viewingConditions) {
        float amount4 = 4.0F / viewingConditions.getC();
        double amount5 = amount / 100.0;
        float amount6 = (float)Math.sqrt(amount5);
        float aw = viewingConditions.getAw();
        float flRoot = viewingConditions.getFlRoot();
        float amount7 = amount2 * viewingConditions.getFlRoot();
        float amount8 = (float)Math.sqrt(amount2 / (float)Math.sqrt(amount5) * viewingConditions.getC() / (viewingConditions.getAw() + 4.0F));
        float amount9 = (float) Math.PI * amount3 / 180.0F;
        float amount10 = 1.7F * amount / (0.007F * amount + 1.0F);
        float amount11 = (float)Math.log(amount7 * 0.0228 + 1.0) * 43.85965F;
        amount5 = amount9;
        return new CamColor(
            amount3, amount2, amount, amount4 * amount6 * (aw + 4.0F) * flRoot, amount7, amount8 * 50.0F, amount10, amount11 * (float)Math.cos(amount5), amount11 * (float)Math.sin(amount5)
        );
    }

    public static void getM3HCTfromColor(int number, float[] values) {
        fromColorInViewingConditions(number, ViewingConditions.DEFAULT, null, values);
        values[2] = CamUtils.lStarFromInt(number);
    }

    public static int toColor(float amount, float amount2, float amount3) {
        return toColor(amount, amount2, amount3, ViewingConditions.DEFAULT);
    }

    public static int toColor(float amount, float amount2, float amount3, ViewingConditions viewingConditions) {
        if (!(amount2 < 1.0) && !(Math.round(amount3) <= 0.0) && !(Math.round(amount3) >= 100.0)) {
            float amount4;
            if (amount < 0.0F) {
                amount4 = 0.0F;
            } else {
                amount4 = Math.min(360.0F, amount);
            }

            CamColor camColor = null;
            boolean flag = true;
            float amount5 = 0.0F;
            amount = amount2;

            while (Math.abs(amount5 - amount2) >= 0.4F) {
                CamColor camColor2 = findCamByJ(amount4, amount, amount3);
                if (flag) {
                    if (camColor2 != null) {
                        return camColor2.viewed(viewingConditions);
                    }

                    amount = (amount2 - amount5) / 2.0F + amount5;
                    flag = false;
                } else {
                    if (camColor2 == null) {
                        amount2 = amount;
                    } else {
                        camColor = camColor2;
                        amount5 = amount;
                    }

                    amount = (amount2 - amount5) / 2.0F + amount5;
                }
            }

            return camColor == null ? CamUtils.intFromLStar(amount3) : camColor.viewed(viewingConditions);
        } else {
            return CamUtils.intFromLStar(amount3);
        }
    }

    public float distance(CamColor camColor) {
        float jStar = this.getJStar() - camColor.getJStar();
        float aStar = this.getAStar() - camColor.getAStar();
        float bStar = this.getBStar() - camColor.getBStar();
        return (float)(Math.pow(Math.sqrt(jStar * jStar + aStar * aStar + bStar * bStar), 0.63) * 1.41);
    }

    public float getAStar() {
        return this.mAstar;
    }

    public float getBStar() {
        return this.mBstar;
    }

    public float getChroma() {
        return this.mChroma;
    }

    public float getHue() {
        return this.mHue;
    }

    public float getJ() {
        return this.mJ;
    }

    public float getJStar() {
        return this.mJstar;
    }

    public float getM() {
        return this.mM;
    }

    public float getQ() {
        return this.mQ;
    }

    public float getS() {
        return this.mS;
    }

    public int viewed(ViewingConditions viewingConditions) {
        float chroma;
        if (this.getChroma() != 0.0 && this.getJ() != 0.0) {
            chroma = this.getChroma() / (float)Math.sqrt(this.getJ() / 100.0);
        } else {
            chroma = 0.0F;
        }

        float amount = (float)Math.pow(chroma / Math.pow(1.64 - Math.pow(0.29, viewingConditions.getN()), 0.73), 1.1111111111111112);
        double hue = this.getHue() * (float) Math.PI / 180.0F;
        float amount2 = (float)(Math.cos(2.0 + hue) + 3.8);
        chroma = viewingConditions.getAw();
        float amount3 = (float)Math.pow(this.getJ() / 100.0, 1.0 / viewingConditions.getC() / viewingConditions.getZ());
        float nc = viewingConditions.getNc();
        float ncb = viewingConditions.getNcb();
        chroma = chroma * amount3 / viewingConditions.getNbb();
        amount3 = (float)Math.sin(hue);
        float amount4 = (float)Math.cos(hue);
        nc = (0.305F + chroma) * 23.0F * amount / (amount2 * 0.25F * 3846.1538F * nc * ncb * 23.0F + 11.0F * amount * amount4 + amount * 108.0F * amount3);
        amount = amount4 * nc;
        amount3 = nc * amount3;
        ncb = chroma * 460.0F;
        chroma = (451.0F * amount + ncb + 288.0F * amount3) / 1403.0F;
        nc = (ncb - 891.0F * amount - 261.0F * amount3) / 1403.0F;
        amount2 = (ncb - amount * 220.0F - amount3 * 6300.0F) / 1403.0F;
        amount = (float)Math.max(0.0, Math.abs(chroma) * 27.13 / (400.0 - Math.abs(chroma)));
        amount3 = Math.signum(chroma);
        chroma = 100.0F / viewingConditions.getFl();
        amount = (float)Math.pow(amount, 2.380952380952381);
        amount4 = (float)Math.max(0.0, Math.abs(nc) * 27.13 / (400.0 - Math.abs(nc)));
        nc = Math.signum(nc);
        ncb = 100.0F / viewingConditions.getFl();
        amount4 = (float)Math.pow(amount4, 2.380952380952381);
        float amount5 = (float)Math.max(0.0, Math.abs(amount2) * 27.13 / (400.0 - Math.abs(amount2)));
        float amount6 = Math.signum(amount2);
        amount2 = 100.0F / viewingConditions.getFl();
        amount5 = (float)Math.pow(amount5, 2.380952380952381);
        chroma = amount3 * chroma * amount / viewingConditions.getRgbD()[0];
        amount3 = nc * ncb * amount4 / viewingConditions.getRgbD()[1];
        ncb = amount6 * amount2 * amount5 / viewingConditions.getRgbD()[2];
        float[][] values = CamUtils.CAM16RGB_TO_XYZ;
        float[] values2 = values[0];
        float amount7 = values2[0];
        amount5 = values2[1];
        float amount8 = values2[2];
        values2 = values[1];
        amount6 = values2[0];
        amount4 = values2[1];
        amount = values2[2];
        float[] values3 = values[2];
        amount2 = values3[0];
        nc = values3[1];
        float amount9 = values3[2];
        return ColorUtils.XYZToColor(
            amount7 * chroma + amount5 * amount3 + amount8 * ncb, amount6 * chroma + amount4 * amount3 + amount * ncb, chroma * amount2 + amount3 * nc + ncb * amount9
        );
    }

    public int viewedInSrgb() {
        return this.viewed(ViewingConditions.DEFAULT);
    }
}
