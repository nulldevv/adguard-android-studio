package androidx.core.widget;

/** NestedScrollView.java */
class NestedScrollView$AccessibilityDelegate extends androidx.core.view.AccessibilityDelegateCompat {
    public NestedScrollView$AccessibilityDelegate() {
        super();
    }

    public void onInitializeAccessibilityEvent(android.view.View view, android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        androidx.core.widget.NestedScrollView nestedScrollView = (androidx.core.widget.NestedScrollView) view;
        Class type = android.widget.ScrollView.class;
        String text = type.getName();
        ((android.view.accessibility.AccessibilityRecord) accessibilityEvent).setClassName((CharSequence) text);
        int value = nestedScrollView.getScrollRange();
        if (value <= 0) {
            ((android.view.accessibility.AccessibilityRecord) accessibilityEvent).setScrollable(false);
            int value2 = ((android.view.View) nestedScrollView).getScrollX();
            ((android.view.accessibility.AccessibilityRecord) accessibilityEvent).setScrollX(value2);
            int value3 = ((android.view.View) nestedScrollView).getScrollY();
            ((android.view.accessibility.AccessibilityRecord) accessibilityEvent).setScrollY(value3);
            int value4 = ((android.view.View) nestedScrollView).getScrollX();
            androidx.core.view.accessibility.AccessibilityRecordCompat.setMaxScrollX((android.view.accessibility.AccessibilityRecord) accessibilityEvent, value4);
            int value5 = nestedScrollView.getScrollRange();
            androidx.core.view.accessibility.AccessibilityRecordCompat.setMaxScrollY((android.view.accessibility.AccessibilityRecord) accessibilityEvent, value5);
            return;
        }
        ((android.view.accessibility.AccessibilityRecord) accessibilityEvent).setScrollable(true);
        int value6 = ((android.view.View) nestedScrollView).getScrollX();
        ((android.view.accessibility.AccessibilityRecord) accessibilityEvent).setScrollX(value6);
        int value7 = ((android.view.View) nestedScrollView).getScrollY();
        ((android.view.accessibility.AccessibilityRecord) accessibilityEvent).setScrollY(value7);
        int value8 = ((android.view.View) nestedScrollView).getScrollX();
        androidx.core.view.accessibility.AccessibilityRecordCompat.setMaxScrollX((android.view.accessibility.AccessibilityRecord) accessibilityEvent, value8);
        int value9 = nestedScrollView.getScrollRange();
        androidx.core.view.accessibility.AccessibilityRecordCompat.setMaxScrollY((android.view.accessibility.AccessibilityRecord) accessibilityEvent, value9);
    }

    public void onInitializeAccessibilityNodeInfo(android.view.View view, androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        androidx.core.widget.NestedScrollView nestedScrollView = (androidx.core.widget.NestedScrollView) view;
        Class type = android.widget.ScrollView.class;
        String text = type.getName();
        accessibilityNodeInfoCompat.setClassName((CharSequence) text);
        boolean flag = ((android.view.View) nestedScrollView).isEnabled();
        if (!flag) {
            return;
        }
        int value = nestedScrollView.getScrollRange();
        if (value <= 0) {
            return;
        }
        accessibilityNodeInfoCompat.setScrollable(true);
        int value2 = ((android.view.View) nestedScrollView).getScrollY();
        if (value2 <= 0) {
            int value3 = ((android.view.View) nestedScrollView).getScrollY();
            if (value3 >= value) {
                return;
            }
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat accessibilityActionCompat = androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_FORWARD;
            accessibilityNodeInfoCompat.addAction(accessibilityActionCompat);
            androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat accessibilityActionCompat2 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_DOWN;
            accessibilityNodeInfoCompat.addAction(accessibilityActionCompat2);
            return;
        }
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat accessibilityActionCompat3 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_BACKWARD;
        accessibilityNodeInfoCompat.addAction(accessibilityActionCompat3);
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat accessibilityActionCompat4 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_UP;
        accessibilityNodeInfoCompat.addAction(accessibilityActionCompat4);
        int value4 = ((android.view.View) nestedScrollView).getScrollY();
        if (value4 >= value) {
            return;
        }
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat accessibilityActionCompat5 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_FORWARD;
        accessibilityNodeInfoCompat.addAction(accessibilityActionCompat5);
        androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat accessibilityActionCompat6 = androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_DOWN;
        accessibilityNodeInfoCompat.addAction(accessibilityActionCompat6);
    }

    public boolean performAccessibilityAction(android.view.View view, int value, android.os.Bundle bundle) {
        boolean flag = super.performAccessibilityAction(view, value, bundle);
        if (!flag) {
            androidx.core.widget.NestedScrollView nestedScrollView = (androidx.core.widget.NestedScrollView) view;
            boolean flag2 = ((android.view.View) nestedScrollView).isEnabled();
            if (flag2) {
                int value2 = ((android.view.View) nestedScrollView).getHeight();
                android.graphics.Rect rect = new android.graphics.Rect();
                android.graphics.Matrix matrix = ((android.view.View) nestedScrollView).getMatrix();
                boolean flag3 = matrix.isIdentity();
                if (!flag3) {
                    if (value == 4096) {
                        int value3 = ((android.view.View) nestedScrollView).getPaddingBottom();
                        int value4 = (value2 - value3);
                        int value5 = ((android.view.View) nestedScrollView).getPaddingTop();
                        int value6 = (value4 - value5);
                        int value7 = ((android.view.View) nestedScrollView).getScrollY();
                        int value8 = (value7 + value6);
                        int value9 = nestedScrollView.getScrollRange();
                        int value10 = Math.min(value8, value9);
                        int value11 = ((android.view.View) nestedScrollView).getScrollY();
                        if (value10 == value11) {
                            return false;
                        }
                        nestedScrollView.smoothScrollTo(0, value10, true);
                        return true;
                    }
                    if (value == 8192) {
                        int value12 = ((android.view.View) nestedScrollView).getPaddingBottom();
                        int value13 = (value2 - value12);
                        int value14 = ((android.view.View) nestedScrollView).getPaddingTop();
                        int value15 = (value13 - value14);
                        int value16 = ((android.view.View) nestedScrollView).getScrollY();
                        int value17 = (value16 - value15);
                        int value18 = Math.max(value17, 0);
                        int value19 = ((android.view.View) nestedScrollView).getScrollY();
                        if (value18 == value19) {
                            return false;
                        }
                        nestedScrollView.smoothScrollTo(0, value18, true);
                        return true;
                    }
                    if (value == 0x1020038) {
                        int value20 = ((android.view.View) nestedScrollView).getPaddingBottom();
                        int value21 = (value2 - value20);
                        int value22 = ((android.view.View) nestedScrollView).getPaddingTop();
                        int value23 = (value21 - value22);
                        int value24 = ((android.view.View) nestedScrollView).getScrollY();
                        int value25 = (value24 - value23);
                        int value26 = Math.max(value25, 0);
                        int value27 = ((android.view.View) nestedScrollView).getScrollY();
                        if (value26 == value27) {
                            return false;
                        }
                        nestedScrollView.smoothScrollTo(0, value26, true);
                        return true;
                    }
                    if (value == 0x102003a) {
                        int value28 = ((android.view.View) nestedScrollView).getPaddingBottom();
                        int value29 = (value2 - value28);
                        int value30 = ((android.view.View) nestedScrollView).getPaddingTop();
                        int value31 = (value29 - value30);
                        int value32 = ((android.view.View) nestedScrollView).getScrollY();
                        int value33 = (value32 + value31);
                        int value34 = nestedScrollView.getScrollRange();
                        int value35 = Math.min(value33, value34);
                        int value36 = ((android.view.View) nestedScrollView).getScrollY();
                        if (value35 == value36) {
                            return false;
                        }
                        nestedScrollView.smoothScrollTo(0, value35, true);
                        return true;
                    }
                    return false;
                }
                boolean flag4 = ((android.view.View) nestedScrollView).getGlobalVisibleRect(rect);
                if (!flag4) {
                    if (value == 4096) {
                        int value37 = ((android.view.View) nestedScrollView).getPaddingBottom();
                        int value38 = (value2 - value37);
                        int value39 = ((android.view.View) nestedScrollView).getPaddingTop();
                        int value40 = (value38 - value39);
                        int value41 = ((android.view.View) nestedScrollView).getScrollY();
                        int value42 = (value41 + value40);
                        int value43 = nestedScrollView.getScrollRange();
                        int value44 = Math.min(value42, value43);
                        int value45 = ((android.view.View) nestedScrollView).getScrollY();
                        if (value44 == value45) {
                            return false;
                        }
                        nestedScrollView.smoothScrollTo(0, value44, true);
                        return true;
                    }
                    if (value == 8192) {
                        int value46 = ((android.view.View) nestedScrollView).getPaddingBottom();
                        int value47 = (value2 - value46);
                        int value48 = ((android.view.View) nestedScrollView).getPaddingTop();
                        int value49 = (value47 - value48);
                        int value50 = ((android.view.View) nestedScrollView).getScrollY();
                        int value51 = (value50 - value49);
                        int value52 = Math.max(value51, 0);
                        int value53 = ((android.view.View) nestedScrollView).getScrollY();
                        if (value52 == value53) {
                            return false;
                        }
                        nestedScrollView.smoothScrollTo(0, value52, true);
                        return true;
                    }
                    if (value == 0x1020038) {
                        int value54 = ((android.view.View) nestedScrollView).getPaddingBottom();
                        int value55 = (value2 - value54);
                        int value56 = ((android.view.View) nestedScrollView).getPaddingTop();
                        int value57 = (value55 - value56);
                        int value58 = ((android.view.View) nestedScrollView).getScrollY();
                        int value59 = (value58 - value57);
                        int value60 = Math.max(value59, 0);
                        int value61 = ((android.view.View) nestedScrollView).getScrollY();
                        if (value60 == value61) {
                            return false;
                        }
                        nestedScrollView.smoothScrollTo(0, value60, true);
                        return true;
                    }
                    if (value == 0x102003a) {
                        int value62 = ((android.view.View) nestedScrollView).getPaddingBottom();
                        int value63 = (value2 - value62);
                        int value64 = ((android.view.View) nestedScrollView).getPaddingTop();
                        int value65 = (value63 - value64);
                        int value66 = ((android.view.View) nestedScrollView).getScrollY();
                        int value67 = (value66 + value65);
                        int value68 = nestedScrollView.getScrollRange();
                        int value69 = Math.min(value67, value68);
                        int value70 = ((android.view.View) nestedScrollView).getScrollY();
                        if (value69 == value70) {
                            return false;
                        }
                        nestedScrollView.smoothScrollTo(0, value69, true);
                        return true;
                    }
                    return false;
                }
                int value71 = rect.height();
                if (value == 4096) {
                    int value72 = ((android.view.View) nestedScrollView).getPaddingBottom();
                    int value73 = (value71 - value72);
                    int value74 = ((android.view.View) nestedScrollView).getPaddingTop();
                    int value75 = (value73 - value74);
                    int value76 = ((android.view.View) nestedScrollView).getScrollY();
                    int value77 = (value76 + value75);
                    int value78 = nestedScrollView.getScrollRange();
                    int value79 = Math.min(value77, value78);
                    int value80 = ((android.view.View) nestedScrollView).getScrollY();
                    if (value79 == value80) {
                        return false;
                    }
                    nestedScrollView.smoothScrollTo(0, value79, true);
                    return true;
                }
                if (value == 8192) {
                    int value81 = ((android.view.View) nestedScrollView).getPaddingBottom();
                    int value82 = (value71 - value81);
                    int value83 = ((android.view.View) nestedScrollView).getPaddingTop();
                    int value84 = (value82 - value83);
                    int value85 = ((android.view.View) nestedScrollView).getScrollY();
                    int value86 = (value85 - value84);
                    int value87 = Math.max(value86, 0);
                    int value88 = ((android.view.View) nestedScrollView).getScrollY();
                    if (value87 == value88) {
                        return false;
                    }
                    nestedScrollView.smoothScrollTo(0, value87, true);
                    return true;
                }
                if (value == 0x1020038) {
                    int value89 = ((android.view.View) nestedScrollView).getPaddingBottom();
                    int value90 = (value71 - value89);
                    int value91 = ((android.view.View) nestedScrollView).getPaddingTop();
                    int value92 = (value90 - value91);
                    int value93 = ((android.view.View) nestedScrollView).getScrollY();
                    int value94 = (value93 - value92);
                    int value95 = Math.max(value94, 0);
                    int value96 = ((android.view.View) nestedScrollView).getScrollY();
                    if (value95 == value96) {
                        return false;
                    }
                    nestedScrollView.smoothScrollTo(0, value95, true);
                    return true;
                }
                if (value == 0x102003a) {
                    int value97 = ((android.view.View) nestedScrollView).getPaddingBottom();
                    int value98 = (value71 - value97);
                    int value99 = ((android.view.View) nestedScrollView).getPaddingTop();
                    int value100 = (value98 - value99);
                    int value101 = ((android.view.View) nestedScrollView).getScrollY();
                    int value102 = (value101 + value100);
                    int value103 = nestedScrollView.getScrollRange();
                    int value104 = Math.min(value102, value103);
                    int value105 = ((android.view.View) nestedScrollView).getScrollY();
                    if (value104 == value105) {
                        return false;
                    }
                    nestedScrollView.smoothScrollTo(0, value104, true);
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }
}
