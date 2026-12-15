package androidx.core.text.util;

import androidx.core.text.util.FindAddress$ZipRange;
import java.util.Locale;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class FindAddress {
    private static final String HOUSE_COMPONENT = "(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)";
    private static final String HOUSE_END = "(?=[,\"'\t                　\n\u000b\f\r\u0085\u2028\u2029]|$)";
    private static final String HOUSE_POST_DELIM = ",\"'\t                　\n\u000b\f\r\u0085\u2028\u2029";
    private static final String HOUSE_PRE_DELIM = ":,\"'\t                　\n\u000b\f\r\u0085\u2028\u2029";
    private static final int MAX_ADDRESS_LINES = 5;
    private static final int MAX_ADDRESS_WORDS = 14;
    private static final int MAX_LOCATION_NAME_DISTANCE = 5;
    private static final int MIN_ADDRESS_WORDS = 4;
    private static final String NL = "\n\u000b\f\r\u0085\u2028\u2029";
    private static final String SP = "\t                　";
    private static final String WORD_DELIM = ",*•\t                　\n\u000b\f\r\u0085\u2028\u2029";
    private static final String WORD_END = "(?=[,*•\t                　\n\u000b\f\r\u0085\u2028\u2029]|$)";
    private static final String WS = "\t                　\n\u000b\f\r\u0085\u2028\u2029";
    private static final int kMaxAddressNameWordLength = 25;
    private static final Pattern sHouseNumberRe = Pattern.compile(
        "(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)(?:-(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?))*(?=[,\"'\t                　\n\u000b\f\r\u0085\u2028\u2029]|$)",
        2
    );
    private static final Pattern sLocationNameRe = Pattern.compile(
        "(?:alley|annex|arcade|ave[.]?|avenue|alameda|bayou|beach|bend|bluffs?|bottom|boulevard|branch|bridge|brooks?|burgs?|bypass|broadway|camino|camp|canyon|cape|causeway|centers?|circles?|cliffs?|club|common|corners?|course|courts?|coves?|creek|crescent|crest|crossing|crossroad|curve|circulo|dale|dam|divide|drives?|estates?|expressway|extensions?|falls?|ferry|fields?|flats?|fords?|forest|forges?|forks?|fort|freeway|gardens?|gateway|glens?|greens?|groves?|harbors?|haven|heights|highway|hills?|hollow|inlet|islands?|isle|junctions?|keys?|knolls?|lakes?|land|landing|lane|lights?|loaf|locks?|lodge|loop|mall|manors?|meadows?|mews|mills?|mission|motorway|mount|mountains?|neck|orchard|oval|overpass|parks?|parkways?|pass|passage|path|pike|pines?|plains?|plaza|points?|ports?|prairie|privada|radial|ramp|ranch|rapids?|rd[.]?|rest|ridges?|river|roads?|route|row|rue|run|shoals?|shores?|skyway|springs?|spurs?|squares?|station|stravenue|stream|st[.]?|streets?|summit|speedway|terrace|throughway|trace|track|trafficway|trail|tunnel|turnpike|underpass|unions?|valleys?|viaduct|views?|villages?|ville|vista|walks?|wall|ways?|wells?|xing|xrd)(?=[,*•\t                　\n\u000b\f\r\u0085\u2028\u2029]|$)",
        2
    );
    private static final Pattern sStateRe = Pattern.compile(
        "(?:(ak|alaska)|(al|alabama)|(ar|arkansas)|(as|american[\t                　]+samoa)|(az|arizona)|(ca|california)|(co|colorado)|(ct|connecticut)|(dc|district[\t                　]+of[\t                　]+columbia)|(de|delaware)|(fl|florida)|(fm|federated[\t                　]+states[\t                　]+of[\t                　]+micronesia)|(ga|georgia)|(gu|guam)|(hi|hawaii)|(ia|iowa)|(id|idaho)|(il|illinois)|(in|indiana)|(ks|kansas)|(ky|kentucky)|(la|louisiana)|(ma|massachusetts)|(md|maryland)|(me|maine)|(mh|marshall[\t                　]+islands)|(mi|michigan)|(mn|minnesota)|(mo|missouri)|(mp|northern[\t                　]+mariana[\t                　]+islands)|(ms|mississippi)|(mt|montana)|(nc|north[\t                　]+carolina)|(nd|north[\t                　]+dakota)|(ne|nebraska)|(nh|new[\t                　]+hampshire)|(nj|new[\t                　]+jersey)|(nm|new[\t                　]+mexico)|(nv|nevada)|(ny|new[\t                　]+york)|(oh|ohio)|(ok|oklahoma)|(or|oregon)|(pa|pennsylvania)|(pr|puerto[\t                　]+rico)|(pw|palau)|(ri|rhode[\t                　]+island)|(sc|south[\t                　]+carolina)|(sd|south[\t                　]+dakota)|(tn|tennessee)|(tx|texas)|(ut|utah)|(va|virginia)|(vi|virgin[\t                　]+islands)|(vt|vermont)|(wa|washington)|(wi|wisconsin)|(wv|west[\t                　]+virginia)|(wy|wyoming))(?=[,*•\t                　\n\u000b\f\r\u0085\u2028\u2029]|$)",
        2
    );
    private static final FindAddress$ZipRange[] sStateZipCodeRanges = new FindAddress$ZipRange[]{
        new FindAddress$ZipRange(99, 99, -1, -1),
        new FindAddress$ZipRange(35, 36, -1, -1),
        new FindAddress$ZipRange(71, 72, -1, -1),
        new FindAddress$ZipRange(96, 96, -1, -1),
        new FindAddress$ZipRange(85, 86, -1, -1),
        new FindAddress$ZipRange(90, 96, -1, -1),
        new FindAddress$ZipRange(80, 81, -1, -1),
        new FindAddress$ZipRange(6, 6, -1, -1),
        new FindAddress$ZipRange(20, 20, -1, -1),
        new FindAddress$ZipRange(19, 19, -1, -1),
        new FindAddress$ZipRange(32, 34, -1, -1),
        new FindAddress$ZipRange(96, 96, -1, -1),
        new FindAddress$ZipRange(30, 31, -1, -1),
        new FindAddress$ZipRange(96, 96, -1, -1),
        new FindAddress$ZipRange(96, 96, -1, -1),
        new FindAddress$ZipRange(50, 52, -1, -1),
        new FindAddress$ZipRange(83, 83, -1, -1),
        new FindAddress$ZipRange(60, 62, -1, -1),
        new FindAddress$ZipRange(46, 47, -1, -1),
        new FindAddress$ZipRange(66, 67, 73, -1),
        new FindAddress$ZipRange(40, 42, -1, -1),
        new FindAddress$ZipRange(70, 71, -1, -1),
        new FindAddress$ZipRange(1, 2, -1, -1),
        new FindAddress$ZipRange(20, 21, -1, -1),
        new FindAddress$ZipRange(3, 4, -1, -1),
        new FindAddress$ZipRange(96, 96, -1, -1),
        new FindAddress$ZipRange(48, 49, -1, -1),
        new FindAddress$ZipRange(55, 56, -1, -1),
        new FindAddress$ZipRange(63, 65, -1, -1),
        new FindAddress$ZipRange(96, 96, -1, -1),
        new FindAddress$ZipRange(38, 39, -1, -1),
        new FindAddress$ZipRange(55, 56, -1, -1),
        new FindAddress$ZipRange(27, 28, -1, -1),
        new FindAddress$ZipRange(58, 58, -1, -1),
        new FindAddress$ZipRange(68, 69, -1, -1),
        new FindAddress$ZipRange(3, 4, -1, -1),
        new FindAddress$ZipRange(7, 8, -1, -1),
        new FindAddress$ZipRange(87, 88, 86, -1),
        new FindAddress$ZipRange(88, 89, 96, -1),
        new FindAddress$ZipRange(10, 14, 0, 6),
        new FindAddress$ZipRange(43, 45, -1, -1),
        new FindAddress$ZipRange(73, 74, -1, -1),
        new FindAddress$ZipRange(97, 97, -1, -1),
        new FindAddress$ZipRange(15, 19, -1, -1),
        new FindAddress$ZipRange(6, 6, 0, 9),
        new FindAddress$ZipRange(96, 96, -1, -1),
        new FindAddress$ZipRange(2, 2, -1, -1),
        new FindAddress$ZipRange(29, 29, -1, -1),
        new FindAddress$ZipRange(57, 57, -1, -1),
        new FindAddress$ZipRange(37, 38, -1, -1),
        new FindAddress$ZipRange(75, 79, 87, 88),
        new FindAddress$ZipRange(84, 84, -1, -1),
        new FindAddress$ZipRange(22, 24, 20, -1),
        new FindAddress$ZipRange(6, 9, -1, -1),
        new FindAddress$ZipRange(5, 5, -1, -1),
        new FindAddress$ZipRange(98, 99, -1, -1),
        new FindAddress$ZipRange(53, 54, -1, -1),
        new FindAddress$ZipRange(24, 26, -1, -1),
        new FindAddress$ZipRange(82, 83, -1, -1)
    };
    private static final Pattern sSuffixedNumberRe = Pattern.compile("([0-9]+)(st|nd|rd|th)", 2);
    private static final Pattern sWordRe = Pattern.compile(
        "[^,*•\t                　\n\u000b\f\r\u0085\u2028\u2029]+(?=[,*•\t                　\n\u000b\f\r\u0085\u2028\u2029]|$)", 2
    );
    private static final Pattern sZipCodeRe = Pattern.compile("(?:[0-9]{5}(?:-[0-9]{4})?)(?=[,*•\t                　\n\u000b\f\r\u0085\u2028\u2029]|$)", 2);

    private FindAddress() {
    }

    private static int attemptMatch(String text, MatchResult matchResult) {
        int number = matchResult.end();
        Matcher matcher = sWordRe.matcher(text);
        String text2 = "";
        int number2 = -1;
        int number3 = -1;
        int number4 = 1;
        int number5 = 1;
        int number6 = number5;
        boolean flag = false;

        int number7;
        while (true) {
            number7 = number;
            if (number < text.length()) {
                if (!matcher.find(number)) {
                    number7 = text.length();
                    break;
                }

                number7 = number;
                if (matcher.end() - matcher.start() > 25) {
                    number7 = matcher.end();
                    break;
                }

                while (number7 < matcher.start()) {
                    number = number4;
                    if ("\n\u000b\f\r\u0085\u2028\u2029".indexOf(text.charAt(number7)) != -1) {
                        number = number4 + 1;
                    }

                    number7++;
                    number4 = number;
                }

                if (number4 <= 5) {
                    label75:
                    if (++number5 <= 14) {
                        int number8;
                        boolean flag2;
                        int number9;
                        if (matchHouseNumber(text, number7) != null) {
                            if (number6 != 0 && number4 > 1) {
                                return -number7;
                            }

                            number8 = number6;
                            flag2 = flag;
                            number9 = number2;
                            number = number3;
                            if (number2 == -1) {
                                number8 = number6;
                                flag2 = flag;
                                number9 = number7;
                                number = number3;
                            }
                        } else {
                            boolean flag3;
                            if (isValidLocationName(matcher.group(0))) {
                                flag3 = true;
                                number = number3;
                            } else {
                                if (number5 == 5 && !flag) {
                                    number7 = matcher.end();
                                    break label75;
                                }

                                flag3 = flag;
                                number = number3;
                                if (flag) {
                                    flag3 = flag;
                                    number = number3;
                                    if (number5 > 4) {
                                        MatchResult matchResult2 = matchState(text, number7);
                                        flag3 = flag;
                                        number = number3;
                                        if (matchResult2 != null) {
                                            if (text2.equals("et") && matchResult2.group(0).equals("al")) {
                                                number7 = matchResult2.end();
                                                break label75;
                                            }

                                            Matcher matcher2 = sWordRe.matcher(text);
                                            if (matcher2.find(matchResult2.end())) {
                                                flag3 = flag;
                                                number = number3;
                                                if (isValidZipCode(matcher2.group(0), matchResult2)) {
                                                    return matcher2.end();
                                                }
                                            } else {
                                                number = matchResult2.end();
                                                flag3 = flag;
                                            }
                                        }
                                    }
                                }
                            }

                            number8 = 0;
                            flag2 = flag3;
                            number9 = number2;
                        }

                        text2 = matcher.group(0);
                        number7 = matcher.end();
                        number6 = number8;
                        flag = flag2;
                        number2 = number9;
                        number3 = number;
                        number = number7;
                        continue;
                    }
                }
            }

            if (number3 > 0) {
                return number3;
            }

            if (number2 <= 0) {
                number2 = number7;
            }

            return -number2;
        }

        return -number7;
    }

    private static boolean checkHouseNumber(String text) {
        int number = 0;
        int number2 = 0;

        while (number < text.length()) {
            int number3 = number2;
            if (Character.isDigit(text.charAt(number))) {
                number3 = number2 + 1;
            }

            number++;
            number2 = number3;
        }

        if (number2 > 5) {
            return false;
        } else {
            Matcher matcher = sSuffixedNumberRe.matcher(text);
            if (matcher.find()) {
                number2 = Integer.parseInt(matcher.group(1));
                if (number2 == 0) {
                    return false;
                } else {
                    String text2 = matcher.group(2).toLowerCase(Locale.getDefault());
                    number = number2 % 10;
                    text = "th";
                    if (number != 1) {
                        if (number != 2) {
                            if (number != 3) {
                                return text2.equals("th");
                            } else {
                                if (number2 % 100 != 13) {
                                    text = "rd";
                                }

                                return text2.equals(text);
                            }
                        } else {
                            if (number2 % 100 != 12) {
                                text = "nd";
                            }

                            return text2.equals(text);
                        }
                    } else {
                        if (number2 % 100 != 11) {
                            text = "st";
                        }

                        return text2.equals(text);
                    }
                }
            } else {
                return true;
            }
        }
    }

    public static String findAddress(String text) {
        Matcher matcher = sHouseNumberRe.matcher(text);
        int number = 0;

        while (matcher.find(number)) {
            if (checkHouseNumber(matcher.group(0))) {
                number = matcher.start();
                int number2 = attemptMatch(text, matcher);
                if (number2 > 0) {
                    return text.substring(number, number2);
                }

                number = -number2;
            } else {
                number = matcher.end();
            }
        }

        return null;
    }

    public static boolean isValidLocationName(String text) {
        return sLocationNameRe.matcher(text).matches();
    }

    public static boolean isValidZipCode(String text) {
        return sZipCodeRe.matcher(text).matches();
    }

    public static boolean isValidZipCode(String text, String text2) {
        return isValidZipCode(text, matchState(text2, 0));
    }

    private static boolean isValidZipCode(String text, MatchResult matchResult) {
        boolean flag = false;
        if (matchResult == null) {
            return false;
        } else {
            int number = matchResult.groupCount();

            int number2;
            while (true) {
                number2 = number;
                if (number <= 0) {
                    break;
                }

                number2 = number - 1;
                if (matchResult.group(number) != null) {
                    break;
                }

                number = number2;
            }

            boolean flag2 = flag;
            if (sZipCodeRe.matcher(text).matches()) {
                flag2 = flag;
                if (sStateZipCodeRanges[number2].matches(text)) {
                    flag2 = true;
                }
            }

            return flag2;
        }
    }

    public static MatchResult matchHouseNumber(String text, int number) {
        if (number > 0 && ":,\"'\t                　\n\u000b\f\r\u0085\u2028\u2029".indexOf(text.charAt(number - 1)) == -1) {
            return null;
        } else {
            Matcher matcher = sHouseNumberRe.matcher(text).region(number, text.length());
            if (matcher.lookingAt()) {
                MatchResult matchResult = matcher.toMatchResult();
                if (checkHouseNumber(matchResult.group(0))) {
                    return matchResult;
                }
            }

            return null;
        }
    }

    public static MatchResult matchState(String text, int number) {
        Object value = null;
        if (number > 0 && ",*•\t                　\n\u000b\f\r\u0085\u2028\u2029".indexOf(text.charAt(number - 1)) == -1) {
            return null;
        } else {
            Matcher matcher = sStateRe.matcher(text).region(number, text.length());
            MatchResult matchResult = (MatchResult)value;
            if (matcher.lookingAt()) {
                matchResult = matcher.toMatchResult();
            }

            return matchResult;
        }
    }
}
