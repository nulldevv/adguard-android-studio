package com.google.android.material.color.utilities;

public class HctSolver {
    static final double[] CRITICAL_PLANES = new double[]{
        0.015176349177441876,
        0.045529047532325624,
        0.07588174588720938,
        0.10623444424209313,
        0.13658714259697685,
        0.16693984095186062,
        0.19729253930674434,
        0.2276452376616281,
        0.2579979360165119,
        0.28835063437139563,
        0.3188300904430532,
        0.350925934958123,
        0.3848314933096426,
        0.42057480301049466,
        0.458183274052838,
        0.4976837250274023,
        0.5391024159806381,
        0.5824650784040898,
        0.6277969426914107,
        0.6751227633498623,
        0.7244668422128921,
        0.775853049866786,
        0.829304845476233,
        0.8848452951698498,
        0.942497089126609,
        1.0022825574869039,
        1.0642236851973577,
        1.1283421258858297,
        1.1946592148522128,
        1.2631959812511864,
        1.3339731595349034,
        1.407011200216447,
        1.4823302800086415,
        1.5599503113873272,
        1.6398909516233677,
        1.7221716113234105,
        1.8068114625156377,
        1.8938294463134073,
        1.9832442801866852,
        2.075074464868551,
        2.1693382909216234,
        2.2660538449872063,
        2.36523901573795,
        2.4669114995532007,
        2.5710888059345764,
        2.6777882626779785,
        2.7870270208169257,
        2.898822059350997,
        3.0131901897720907,
        3.1301480604002863,
        3.2497121605402226,
        3.3718988244681087,
        3.4967242352587946,
        3.624204428461639,
        3.754355295633311,
        3.887192587735158,
        4.022731918402185,
        4.160988767090289,
        4.301978482107941,
        4.445716283538092,
        4.592217266055746,
        4.741496401646282,
        4.893568542229298,
        5.048448422192488,
        5.20615066083972,
        5.3666897647573375,
        5.5300801301023865,
        5.696336044816294,
        5.865471690767354,
        6.037501145825082,
        6.212438385869475,
        6.390297286737924,
        6.571091626112461,
        6.7548350853498045,
        6.941541251256611,
        7.131223617812143,
        7.323895587840543,
        7.5195704746346665,
        7.7182615035334345,
        7.919981813454504,
        8.124744458384042,
        8.332562408825165,
        8.543448553206703,
        8.757415699253682,
        8.974476575321063,
        9.194643831691977,
        9.417930041841839,
        9.644347703669503,
        9.873909240696694,
        10.106627003236781,
        10.342513269534024,
        10.58158024687427,
        10.8238400726681,
        11.069304815507364,
        11.317986476196008,
        11.569896988756009,
        11.825048221409341,
        12.083451977536606,
        12.345119996613247,
        12.610063955123938,
        12.878295467455942,
        13.149826086772048,
        13.42466730586372,
        13.702830557985108,
        13.984327217668513,
        14.269168601521828,
        14.55736596900856,
        14.848930523210871,
        15.143873411576273,
        15.44220572664832,
        15.743938506781891,
        16.04908273684337,
        16.35764934889634,
        16.66964922287304,
        16.985093187232053,
        17.30399201960269,
        17.62635644741625,
        17.95219714852476,
        18.281524751807332,
        18.614349837764564,
        18.95068293910138,
        19.290534541298456,
        19.633915083172692,
        19.98083495742689,
        20.331304511189067,
        20.685334046541502,
        21.042933821039977,
        21.404114048223256,
        21.76888489811322,
        22.137256497705877,
        22.50923893145328,
        22.884842241736916,
        23.264076429332462,
        23.6469514538663,
        24.033477234264016,
        24.42366364919083,
        24.817520537484558,
        25.21505769858089,
        25.61628489293138,
        26.021211842414342,
        26.429848230738664,
        26.842203703840827,
        27.258287870275353,
        27.678110301598522,
        28.10168053274597,
        28.529008062403893,
        28.96010235337422,
        29.39497283293396,
        29.83362889318845,
        30.276079891419332,
        30.722335150426627,
        31.172403958865512,
        31.62629557157785,
        32.08401920991837,
        32.54558406207592,
        33.010999283389665,
        33.4802739966603,
        33.953417292456834,
        34.430438229418264,
        34.911345834551085,
        35.39614910352207,
        35.88485700094671,
        36.37747846067349,
        36.87402238606382,
        37.37449765026789,
        37.87891309649659,
        38.38727753828926,
        38.89959975977785,
        39.41588851594697,
        39.93615253289054,
        40.460400508064545,
        40.98864111053629,
        41.520882981230194,
        42.05713473317016,
        42.597404951718396,
        43.141702194811224,
        43.6900349931913,
        44.24241185063697,
        44.798841244188324,
        45.35933162437017,
        45.92389141541209,
        46.49252901546552,
        47.065252796817916,
        47.64207110610409,
        48.22299226451468,
        48.808024568002054,
        49.3971762874833,
        49.9904556690408,
        50.587870934119984,
        51.189430279724725,
        51.79514187861014,
        52.40501387947288,
        53.0190544071392,
        53.637271562750364,
        54.259673423945976,
        54.88626804504493,
        55.517063457223934,
        56.15206766869424,
        56.79128866487574,
        57.43473440856916,
        58.08241284012621,
        58.734331877617365,
        59.39049941699807,
        60.05092333227251,
        60.715611475655585,
        61.38457167773311,
        62.057811747619894,
        62.7353394731159,
        63.417162620860914,
        64.10328893648692,
        64.79372614476921,
        65.48848194977529,
        66.18756403501224,
        66.89098006357258,
        67.59873767827808,
        68.31084450182222,
        69.02730813691093,
        69.74813616640164,
        70.47333615344107,
        71.20291564160104,
        71.93688215501312,
        72.67524319850172,
        73.41800625771542,
        74.16517879925733,
        74.9167682708136,
        75.67278210128072,
        76.43322770089146,
        77.1981124613393,
        77.96744375590167,
        78.74122893956174,
        79.51947534912904,
        80.30219030335869,
        81.08938110306934,
        81.88105503125999,
        82.67721935322541,
        83.4778813166706,
        84.28304815182372,
        85.09272707154808,
        85.90692527145302,
        86.72564993000343,
        87.54890820862819,
        88.3767072518277,
        89.2090541872801,
        90.04595612594655,
        90.88742016217518,
        91.73345337380438,
        92.58406282226491,
        93.43925555268066,
        94.29903859396902,
        95.16341895893969,
        96.03240364439274,
        96.9059996312159,
        97.78421388448044,
        98.6670533535366,
        99.55452497210776
    };
    static final double[][] LINRGB_FROM_SCALED_DISCOUNT;
    static final double[][] SCALED_DISCOUNT_FROM_LINRGB = new double[][]{
        {0.001200833568784504, 0.002389694492170889, 2.795742885861124E-4},
        {5.891086651375999E-4, 0.0029785502573438758, 3.270666104008398E-4},
        {1.0146692491640572E-4, 5.364214359186694E-4, 0.0032979401770712076}
    };
    static final double[] Y_FROM_LINRGB = new double[]{0.2126, 0.7152, 0.0722};

    static {
        double[] values = new double[]{-271.815969077903, 559.6580465940733, -32.46047482791194};
        double[] values2 = new double[]{1.9622899599665666, -57.173814538844006, 308.7233197812385};
        LINRGB_FROM_SCALED_DISCOUNT = new double[][]{{1373.2198709594231, -1100.4251190754821, -7.278681089101213}, values, values2};
    }

    private HctSolver() {
    }

    public static boolean areInCyclicOrder(double amount, double amount2, double amount3) {
        boolean flag = sanitizeRadians(amount2 - amount) < sanitizeRadians(amount3 - amount);

        return flag;
    }

    public static double[] bisectToLimit(double amount, double amount2) {
        double[][] values = bisectToSegment(amount, amount2);
        double[] values2 = values[0];
        amount = hueOf(values2);
        double[] values3 = values[1];
        int number = 0;

        while (number < 3) {
            double amount3 = values2[number];
            double amount4 = values3[number];
            double[] values4 = values3;
            double[] values5 = values2;
            double amount5 = amount;
            if (amount3 != amount4) {
                int number2;
                int number3;
                if (amount3 < amount4) {
                    number3 = criticalPlaneBelow(trueDelinearized(amount3));
                    number2 = criticalPlaneAbove(trueDelinearized(values3[number]));
                } else {
                    number3 = criticalPlaneAbove(trueDelinearized(amount3));
                    number2 = criticalPlaneBelow(trueDelinearized(values3[number]));
                }

                int number4 = 0;
                int number5 = number2;
                number2 = number4;

                while (true) {
                    values4 = values3;
                    values5 = values2;
                    amount5 = amount;
                    if (number2 >= 8) {
                        break;
                    }

                    if (Math.abs(number5 - number3) <= 1) {
                        values4 = values3;
                        values5 = values2;
                        amount5 = amount;
                        break;
                    }

                    number4 = (int)Math.floor((number3 + number5) / 2.0);
                    values4 = setCoordinate(values2, CRITICAL_PLANES[number4], values3, number);
                    amount5 = hueOf(values4);
                    if (areInCyclicOrder(amount, amount2, amount5)) {
                        values3 = values4;
                        number5 = number4;
                    } else {
                        values2 = values4;
                        amount = amount5;
                        number3 = number4;
                    }

                    number2++;
                }
            }

            number++;
            values3 = values4;
            values2 = values5;
            amount = amount5;
        }

        return midpoint(values2, values3);
    }

    public static double[][] bisectToSegment(double amount, double amount2) {
        double[] values = new double[]{-1.0, -1.0, -1.0};
        double[] values2 = values;
        int number = 0;
        boolean flag = false;
        double amount3 = 0.0;
        double amount4 = 0.0;
        boolean flag2 = true;

        while (number < 12) {
            double[] values3 = nthVertex(amount, number);
            double amount5;
            double amount6;
            boolean flag3;
            double[] values4;
            double[] values5;
            if (values3[0] < 0.0) {
                values4 = values;
                values5 = values2;
                flag3 = flag;
                amount5 = amount3;
                amount6 = amount4;
            } else {
                double amount7 = hueOf(values3);
                if (!flag) {
                    flag3 = true;
                    values4 = values3;
                    values5 = values3;
                    amount5 = amount7;
                    amount6 = amount7;
                } else {
                    label23: {
                        if (!flag2) {
                            values4 = values;
                            values5 = values2;
                            flag3 = flag;
                            amount5 = amount3;
                            amount6 = amount4;
                            if (!areInCyclicOrder(amount3, amount7, amount4)) {
                                break label23;
                            }
                        }

                        if (areInCyclicOrder(amount3, amount2, amount7)) {
                            flag2 = false;
                            values5 = values3;
                            amount6 = amount7;
                            values4 = values;
                            flag3 = flag;
                            amount5 = amount3;
                        } else {
                            flag2 = false;
                            values4 = values3;
                            amount5 = amount7;
                            amount6 = amount4;
                            flag3 = flag;
                            values5 = values2;
                        }
                    }
                }
            }

            number++;
            values = values4;
            values2 = values5;
            flag = flag3;
            amount3 = amount5;
            amount4 = amount6;
        }

        return new double[][]{values, values2};
    }

    public static double chromaticAdaptation(double amount) {
        double amount2 = Math.pow(Math.abs(amount), 0.42);
        return MathUtils.signum(amount) * 400.0 * amount2 / (amount2 + 27.13);
    }

    public static int criticalPlaneAbove(double amount) {
        return (int)Math.ceil(amount - 0.5);
    }

    public static int criticalPlaneBelow(double amount) {
        return (int)Math.floor(amount - 0.5);
    }

    public static int findResultByJ(double amount, double amount2, double amount3) {
        double amount4 = Math.sqrt(amount3) * 11.0;
        ViewingConditions viewingConditions = ViewingConditions.DEFAULT;
        double amount5 = 1.0 / Math.pow(1.64 - Math.pow(0.29, viewingConditions.getN()), 0.73);
        double aw = (Math.cos(amount + 2.0) + 3.8) * 0.25 * 3846.153846153846 * viewingConditions.getNc() * viewingConditions.getNcb();
        double amount6 = Math.sin(amount);
        double amount7 = Math.cos(amount);
        int number = 0;
        amount = aw;

        while (number < 5) {
            double amount8 = amount4 / 100.0;
            if (amount2 != 0.0 && amount4 != 0.0) {
                aw = amount2 / Math.sqrt(amount8);
            } else {
                aw = 0.0;
            }

            double amount9 = Math.pow(aw * amount5, 1.1111111111111112);
            aw = viewingConditions.getAw() * Math.pow(amount8, 1.0 / viewingConditions.getC() / viewingConditions.getZ()) / viewingConditions.getNbb();
            amount9 = (0.305 + aw) * 23.0 * amount9 / (23.0 * amount + amount9 * 11.0 * amount7 + amount9 * 108.0 * amount6);
            amount8 = amount9 * amount7;
            double amount10 = amount9 * amount6;
            double amount11 = aw * 460.0;
            amount9 = (451.0 * amount8 + amount11 + 288.0 * amount10) / 1403.0;
            aw = (amount11 - 891.0 * amount8 - 261.0 * amount10) / 1403.0;
            amount8 = (amount11 - amount8 * 220.0 - amount10 * 6300.0) / 1403.0;
            amount9 = inverseChromaticAdaptation(amount9);
            aw = inverseChromaticAdaptation(aw);
            amount8 = inverseChromaticAdaptation(amount8);
            double[][] values = LINRGB_FROM_SCALED_DISCOUNT;
            double[] values2 = MathUtils.matrixMultiply(new double[]{amount9, aw, amount8}, values);
            amount8 = values2[0];
            if (amount8 < 0.0) {
                break;
            }

            aw = values2[1];
            if (aw < 0.0) {
                break;
            }

            amount9 = values2[2];
            if (amount9 < 0.0) {
                break;
            }

            double[] values3 = Y_FROM_LINRGB;
            amount8 = values3[0] * amount8 + values3[1] * aw + values3[2] * amount9;
            if (amount8 <= 0.0) {
                return 0;
            }

            if (number != 4) {
                aw = amount8 - amount3;
                if (!(Math.abs(aw) < 0.002)) {
                    amount4 -= aw * amount4 / (amount8 * 2.0);
                    number++;
                    continue;
                }
            }

            if (!(values2[0] > 100.01) && !(values2[1] > 100.01) && !(values2[2] > 100.01)) {
                return ColorUtils.argbFromLinrgb(values2);
            }
            break;
        }

        return 0;
    }

    public static double hueOf(double[] values) {
        values = MathUtils.matrixMultiply(values, SCALED_DISCOUNT_FROM_LINRGB);
        double amount = chromaticAdaptation(values[0]);
        double amount2 = chromaticAdaptation(values[1]);
        double amount3 = chromaticAdaptation(values[2]);
        double amount4 = (amount * 11.0 + -12.0 * amount2 + amount3) / 11.0;
        return Math.atan2((amount + amount2 - amount3 * 2.0) / 9.0, amount4);
    }

    public static double intercept(double amount, double amount2, double amount3) {
        return (amount2 - amount) / (amount3 - amount);
    }

    public static double inverseChromaticAdaptation(double amount) {
        double amount2 = Math.abs(amount);
        amount2 = Math.max(0.0, 27.13 * amount2 / (400.0 - amount2));
        return MathUtils.signum(amount) * Math.pow(amount2, 2.380952380952381);
    }

    public static boolean isBounded(double amount) {
        boolean flag = 0.0 <= amount && amount <= 100.0;

        return flag;
    }

    public static double[] lerpPoint(double[] values, double amount, double[] values2) {
        double amount2 = values[0];
        double amount3 = values2[0];
        double amount4 = values[1];
        double amount5 = values2[1];
        double amount6 = values[2];
        return new double[]{amount2 + (amount3 - amount2) * amount, amount4 + (amount5 - amount4) * amount, amount6 + (values2[2] - amount6) * amount};
    }

    public static double[] midpoint(double[] values, double[] values2) {
        return new double[]{(values[0] + values2[0]) / 2.0, (values[1] + values2[1]) / 2.0, (values[2] + values2[2]) / 2.0};
    }

    public static double[] nthVertex(double amount, int number) {
        double[] values = Y_FROM_LINRGB;
        double amount2 = values[0];
        double amount3 = values[1];
        double amount4 = values[2];
        double amount5 = 100.0;
        double amount6;
        if (number % 4 <= 1) {
            amount6 = 0.0;
        } else {
            amount6 = 100.0;
        }

        if (number % 2 == 0) {
            amount5 = 0.0;
        }

        if (number < 4) {
            amount = (amount - amount3 * amount6 - amount4 * amount5) / amount2;
            return isBounded(amount) ? new double[]{amount, amount6, amount5} : new double[]{-1.0, -1.0, -1.0};
        } else if (number < 8) {
            amount = (amount - amount2 * amount5 - amount4 * amount6) / amount3;
            return isBounded(amount) ? new double[]{amount5, amount, amount6} : new double[]{-1.0, -1.0, -1.0};
        } else {
            amount = (amount - amount2 * amount6 - amount3 * amount5) / amount4;
            return isBounded(amount) ? new double[]{amount6, amount5, amount} : new double[]{-1.0, -1.0, -1.0};
        }
    }

    public static double sanitizeRadians(double amount) {
        return (amount + (Math.PI * 8)) % (Math.PI * 2);
    }

    public static double[] setCoordinate(double[] values, double amount, double[] values2, int number) {
        return lerpPoint(values, intercept(values[number], amount, values2[number]), values2);
    }

    public static Cam16 solveToCam(double amount, double amount2, double amount3) {
        return Cam16.fromInt(solveToInt(amount, amount2, amount3));
    }

    public static int solveToInt(double amount, double amount2, double amount3) {
        if (!(amount2 < 1.0E-4) && !(amount3 < 1.0E-4) && !(amount3 > 99.9999)) {
            amount = MathUtils.sanitizeDegreesDouble(amount) / 180.0 * Math.PI;
            amount3 = ColorUtils.yFromLstar(amount3);
            int number = findResultByJ(amount, amount2, amount3);
            return number != 0 ? number : ColorUtils.argbFromLinrgb(bisectToLimit(amount3, amount));
        } else {
            return ColorUtils.argbFromLstar(amount3);
        }
    }

    public static double trueDelinearized(double amount) {
        amount /= 100.0;
        if (amount <= 0.0031308) {
            amount *= 12.92;
        } else {
            amount = Math.pow(amount, 0.4166666666666667) * 1.055 - 0.055;
        }

        return amount * 255.0;
    }
}
