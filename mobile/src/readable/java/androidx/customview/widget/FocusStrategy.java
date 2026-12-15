package androidx.customview.widget;

import android.graphics.Rect;
import androidx.customview.widget.FocusStrategy$BoundsAdapter;
import androidx.customview.widget.FocusStrategy$CollectionAdapter;
import androidx.customview.widget.FocusStrategy$SequentialComparator;
import java.util.ArrayList;
import java.util.Collections;

class FocusStrategy {
    private FocusStrategy() {
    }

    private static boolean beamBeats(int number, Rect rect, Rect rect2, Rect rect3) {
        boolean flag = beamsOverlap(number, rect, rect2);
        boolean flag2 = beamsOverlap(number, rect, rect3);
        boolean flag3 = false;
        if (flag2 || !flag) {
            return false;
        } else if (!isToDirectionOf(number, rect, rect3)) {
            return true;
        } else if (number != 17 && number != 66) {
            if (majorAxisDistance(number, rect, rect2) < majorAxisDistanceToFarEdge(number, rect, rect3)) {
                flag3 = true;
            }

            return flag3;
        } else {
            return true;
        }
    }

    private static boolean beamsOverlap(int number, Rect rect, Rect rect2) {
        boolean flag;
        label33: {
            boolean flag2 = false;
            flag = false;
            if (number != 17) {
                if (number == 33) {
                    break label33;
                }

                if (number != 66) {
                    if (number != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    break label33;
                }
            }

            boolean flag3 = flag2;
            if (rect2.bottom >= rect.top) {
                flag3 = flag2;
                if (rect2.top <= rect.bottom) {
                    flag3 = true;
                }
            }

            return flag3;
        }

        boolean flag4 = flag;
        if (rect2.right >= rect.left) {
            flag4 = flag;
            if (rect2.left <= rect.right) {
                flag4 = true;
            }
        }

        return flag4;
    }

    public static Object findNextFocusInAbsoluteDirection(Object value, FocusStrategy$CollectionAdapter collectionAdapter, FocusStrategy$BoundsAdapter boundsAdapter, Object value2, Rect rect, int number) {
        Rect rect2 = new Rect(rect);
        int number2 = 0;
        if (number != 17) {
            if (number != 33) {
                if (number != 66) {
                    if (number != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }

                    rect2.offset(0, -(rect.height() + 1));
                } else {
                    rect2.offset(-(rect.width() + 1), 0);
                }
            } else {
                rect2.offset(0, rect.height() + 1);
            }
        } else {
            rect2.offset(rect.width() + 1, 0);
        }

        int number3 = collectionAdapter.size(value);
        Rect rect3 = new Rect();

        Object value3;
        for (value3 = null; number2 < number3; number2++) {
            Object value4 = collectionAdapter.get(value, number2);
            if (value4 != value2) {
                boundsAdapter.obtainBounds(value4, rect3);
                if (isBetterCandidate(number, rect, rect3, rect2)) {
                    rect2.set(rect3);
                    value3 = value4;
                }
            }
        }

        return value3;
    }

    public static Object findNextFocusInRelativeDirection(
        Object var0, FocusStrategy$CollectionAdapter var1, FocusStrategy$BoundsAdapter var2, Object var3, int var4, boolean var5, boolean var6
    ) {
        int var8 = var1.size(var0);
        ArrayList var9 = new ArrayList(var8);

        for (int var7 = 0; var7 < var8; var7++) {
            var9.add(var1.get(var0, var7));
        }

        Collections.sort(var9, new FocusStrategy$SequentialComparator(var5, var2));
        if (var4 != 1) {
            if (var4 == 2) {
                return getNextFocusable(var3, var9, var6);
            } else {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
            }
        } else {
            return getPreviousFocusable(var3, var9, var6);
        }
    }

    private static Object getNextFocusable(Object value, ArrayList arrayList, boolean flag) {
        int number = arrayList.size();
        int number2;
        if (value == null) {
            number2 = -1;
        } else {
            number2 = arrayList.lastIndexOf(value);
        }

        if (++number2 < number) {
            return arrayList.get(number2);
        } else {
            return flag && number > 0 ? arrayList.get(0) : null;
        }
    }

    private static Object getPreviousFocusable(Object value, ArrayList arrayList, boolean flag) {
        int number = arrayList.size();
        int number2;
        if (value == null) {
            number2 = number;
        } else {
            number2 = arrayList.indexOf(value);
        }

        if (--number2 >= 0) {
            return arrayList.get(number2);
        } else {
            return flag && number > 0 ? arrayList.get(number - 1) : null;
        }
    }

    private static int getWeightedDistanceFor(int number, int number2) {
        return number * 13 * number + number2 * number2;
    }

    private static boolean isBetterCandidate(int number, Rect rect, Rect rect2, Rect rect3) {
        boolean flag = isCandidate(rect, rect2, number);
        boolean flag2 = false;
        if (!flag) {
            return false;
        } else if (!isCandidate(rect, rect3, number)) {
            return true;
        } else if (beamBeats(number, rect, rect2, rect3)) {
            return true;
        } else if (beamBeats(number, rect, rect3, rect2)) {
            return false;
        } else {
            if (getWeightedDistanceFor(majorAxisDistance(number, rect, rect2), minorAxisDistance(number, rect, rect2))
                < getWeightedDistanceFor(majorAxisDistance(number, rect, rect3), minorAxisDistance(number, rect, rect3))) {
                flag2 = true;
            }

            return flag2;
        }
    }

    private static boolean isCandidate(Rect rect, Rect rect2, int number) {
        boolean flag = false;
        boolean flag2 = false;
        boolean flag3 = false;
        boolean flag4 = false;
        if (number != 17) {
            if (number != 33) {
                if (number != 66) {
                    if (number != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    } else {
                        number = rect.top;
                        int number2 = rect2.top;
                        if (number >= number2 && rect.bottom > number2) {
                            return flag4;
                        } else {
                            boolean flag5 = flag4;
                            if (rect.bottom < rect2.bottom) {
                                flag5 = true;
                            }

                            return flag5;
                        }
                    }
                } else {
                    number = rect.left;
                    int number3 = rect2.left;
                    if (number >= number3 && rect.right > number3) {
                        return flag;
                    } else {
                        boolean flag6 = flag;
                        if (rect.right < rect2.right) {
                            flag6 = true;
                        }

                        return flag6;
                    }
                }
            } else {
                number = rect.bottom;
                int number4 = rect2.bottom;
                if (number <= number4 && rect.top < number4) {
                    return flag2;
                } else {
                    boolean flag7 = flag2;
                    if (rect.top > rect2.top) {
                        flag7 = true;
                    }

                    return flag7;
                }
            }
        } else {
            int number5 = rect.right;
            number = rect2.right;
            if (number5 <= number && rect.left < number) {
                return flag3;
            } else {
                boolean flag8 = flag3;
                if (rect.left > rect2.left) {
                    flag8 = true;
                }

                return flag8;
            }
        }
    }

    private static boolean isToDirectionOf(int number, Rect rect, Rect rect2) {
        boolean flag = false;
        boolean flag2 = false;
        boolean flag3 = false;
        boolean flag4 = false;
        if (number != 17) {
            if (number != 33) {
                if (number != 66) {
                    if (number == 130) {
                        flag2 = flag4;
                        if (rect.bottom <= rect2.top) {
                            flag2 = true;
                        }

                        return flag2;
                    } else {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                } else {
                    flag2 = flag;
                    if (rect.right <= rect2.left) {
                        flag2 = true;
                    }

                    return flag2;
                }
            } else {
                if (rect.top >= rect2.bottom) {
                    flag2 = true;
                }

                return flag2;
            }
        } else {
            flag2 = flag3;
            if (rect.left >= rect2.right) {
                flag2 = true;
            }

            return flag2;
        }
    }

    private static int majorAxisDistance(int number, Rect rect, Rect rect2) {
        return Math.max(0, majorAxisDistanceRaw(number, rect, rect2));
    }

    private static int majorAxisDistanceRaw(int number, Rect rect, Rect rect2) {
        int number2;
        if (number != 17) {
            if (number != 33) {
                if (number != 66) {
                    if (number != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }

                    number = rect2.top;
                    number2 = rect.bottom;
                } else {
                    number = rect2.left;
                    number2 = rect.right;
                }
            } else {
                number = rect.top;
                number2 = rect2.bottom;
            }
        } else {
            number = rect.left;
            number2 = rect2.right;
        }

        return number - number2;
    }

    private static int majorAxisDistanceToFarEdge(int number, Rect rect, Rect rect2) {
        return Math.max(1, majorAxisDistanceToFarEdgeRaw(number, rect, rect2));
    }

    private static int majorAxisDistanceToFarEdgeRaw(int number, Rect rect, Rect rect2) {
        int number2;
        if (number != 17) {
            if (number != 33) {
                if (number != 66) {
                    if (number != 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }

                    number = rect2.bottom;
                    number2 = rect.bottom;
                } else {
                    number = rect2.right;
                    number2 = rect.right;
                }
            } else {
                number = rect.top;
                number2 = rect2.top;
            }
        } else {
            number = rect.left;
            number2 = rect2.left;
        }

        return number - number2;
    }

    private static int minorAxisDistance(int number, Rect rect, Rect rect2) {
        if (number != 17) {
            if (number == 33) {
                return Math.abs(rect.left + rect.width() / 2 - (rect2.left + rect2.width() / 2));
            }

            if (number != 66) {
                if (number != 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }

                return Math.abs(rect.left + rect.width() / 2 - (rect2.left + rect2.width() / 2));
            }
        }

        return Math.abs(rect.top + rect.height() / 2 - (rect2.top + rect2.height() / 2));
    }
}
