package lowered.androidx.core.view.accessibility;

/** AccessibilityNodeInfoCompat.java (androidx.core.view.accessibility.AccessibilityNodeInfoCompat) */
public final class AccessibilityNodeInfoCompat {
    public static final int ACTION_ACCESSIBILITY_FOCUS = 64;
    public static final String ACTION_ARGUMENT_COLUMN_INT = "android.view.accessibility.action.ARGUMENT_COLUMN_INT";
    public static final String ACTION_ARGUMENT_DIRECTION_INT = "androidx.core.view.accessibility.action.ARGUMENT_DIRECTION_INT";
    public static final String ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN";
    public static final String ACTION_ARGUMENT_HTML_ELEMENT_STRING = "ACTION_ARGUMENT_HTML_ELEMENT_STRING";
    public static final String ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT";
    public static final String ACTION_ARGUMENT_MOVE_WINDOW_X = "ACTION_ARGUMENT_MOVE_WINDOW_X";
    public static final String ACTION_ARGUMENT_MOVE_WINDOW_Y = "ACTION_ARGUMENT_MOVE_WINDOW_Y";
    public static final String ACTION_ARGUMENT_PRESS_AND_HOLD_DURATION_MILLIS_INT = "android.view.accessibility.action.ARGUMENT_PRESS_AND_HOLD_DURATION_MILLIS_INT";
    public static final String ACTION_ARGUMENT_PROGRESS_VALUE = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE";
    public static final String ACTION_ARGUMENT_ROW_INT = "android.view.accessibility.action.ARGUMENT_ROW_INT";
    public static final String ACTION_ARGUMENT_SCROLL_AMOUNT_FLOAT = "androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT";
    public static final String ACTION_ARGUMENT_SELECTION_END_INT = "ACTION_ARGUMENT_SELECTION_END_INT";
    public static final String ACTION_ARGUMENT_SELECTION_START_INT = "ACTION_ARGUMENT_SELECTION_START_INT";
    public static final String ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE";
    public static final int ACTION_CLEAR_ACCESSIBILITY_FOCUS = 128;
    public static final int ACTION_CLEAR_FOCUS = 2;
    public static final int ACTION_CLEAR_SELECTION = 8;
    public static final int ACTION_CLICK = 16;
    public static final int ACTION_COLLAPSE = 524288;
    public static final int ACTION_COPY = 16384;
    public static final int ACTION_CUT = 65536;
    public static final int ACTION_DISMISS = 1048576;
    public static final int ACTION_EXPAND = 262144;
    public static final int ACTION_FOCUS = 1;
    public static final int ACTION_LONG_CLICK = 32;
    public static final int ACTION_NEXT_AT_MOVEMENT_GRANULARITY = 256;
    public static final int ACTION_NEXT_HTML_ELEMENT = 1024;
    public static final int ACTION_PASTE = 32768;
    public static final int ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY = 512;
    public static final int ACTION_PREVIOUS_HTML_ELEMENT = 2048;
    public static final int ACTION_SCROLL_BACKWARD = 8192;
    public static final int ACTION_SCROLL_FORWARD = 4096;
    public static final int ACTION_SELECT = 4;
    public static final int ACTION_SET_SELECTION = 131072;
    public static final int ACTION_SET_TEXT = 2097152;
    public static final int BOOLEAN_PROPERTY_ACCESSIBILITY_DATA_SENSITIVE = 64;
    public static final int BOOLEAN_PROPERTY_HAS_REQUEST_INITIAL_ACCESSIBILITY_FOCUS = 32;
    public static final int BOOLEAN_PROPERTY_IS_HEADING = 2;
    public static final int BOOLEAN_PROPERTY_IS_SHOWING_HINT = 4;
    public static final int BOOLEAN_PROPERTY_IS_TEXT_ENTRY_KEY = 8;
    public static final String BOOLEAN_PROPERTY_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";
    public static final int BOOLEAN_PROPERTY_SCREEN_READER_FOCUSABLE = 1;
    public static final int BOOLEAN_PROPERTY_SUPPORTS_GRANULAR_SCROLLING = 67108864;
    public static final int BOOLEAN_PROPERTY_TEXT_SELECTABLE = 8388608;
    public static final String BOUNDS_IN_WINDOW_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY";
    public static final String CONTAINER_TITLE_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY";
    public static final String EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH = "android.core.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH";
    public static final int EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH = 20000;
    public static final String EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX = "android.core.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX";
    public static final String EXTRA_DATA_TEXT_CHARACTER_LOCATION_KEY = "android.core.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY";
    public static final int FLAG_PREFETCH_ANCESTORS = 1;
    public static final int FLAG_PREFETCH_DESCENDANTS_BREADTH_FIRST = 16;
    public static final int FLAG_PREFETCH_DESCENDANTS_DEPTH_FIRST = 8;
    public static final int FLAG_PREFETCH_DESCENDANTS_HYBRID = 4;
    public static final int FLAG_PREFETCH_SIBLINGS = 2;
    public static final int FLAG_PREFETCH_UNINTERRUPTIBLE = 32;
    public static final int FOCUS_ACCESSIBILITY = 2;
    public static final int FOCUS_INPUT = 1;
    public static final String HINT_TEXT_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY";
    public static final int MAX_NUMBER_OF_PREFETCHED_NODES = 50;
    public static final String MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY";
    public static final int MOVEMENT_GRANULARITY_CHARACTER = 1;
    public static final int MOVEMENT_GRANULARITY_LINE = 4;
    public static final int MOVEMENT_GRANULARITY_PAGE = 16;
    public static final int MOVEMENT_GRANULARITY_PARAGRAPH = 8;
    public static final int MOVEMENT_GRANULARITY_WORD = 2;
    public static final String PANE_TITLE_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY";
    public static final String ROLE_DESCRIPTION_KEY = "AccessibilityNodeInfo.roleDescription";
    public static final String SPANS_ACTION_ID_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY";
    public static final String SPANS_END_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY";
    public static final String SPANS_FLAGS_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY";
    public static final String SPANS_ID_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY";
    public static final String SPANS_START_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY";
    public static final String STATE_DESCRIPTION_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY";
    public static final String TOOLTIP_TEXT_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY";
    public static final String UNIQUE_ID_KEY = "androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY";
    public static int sClickableSpanId;
    /** Landroid/view/accessibility/AccessibilityNodeInfo; */
    public Object mInfo;
    public int mParentVirtualDescendantId;
    public int mVirtualDescendantId;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mParentVirtualDescendantId = i0;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mVirtualDescendantId = i0;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo = arg1;
        return;
    }

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = -1;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mParentVirtualDescendantId = i0;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mVirtualDescendantId = i0;
        arg1 = bridge.Runtime.cast(arg1, api.android.view.accessibility.AccessibilityNodeInfo.class);
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo = arg1;
        return;
    }

    /** addSpanLocationToExtras(Landroid/text/style/ClickableSpan;Landroid/text/Spanned;I)V */
    public static void addSpanLocationToExtras(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        o0 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY";
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).extrasIntList(o0);
        i1 = ((api.android.text.Spanned) arg2).getSpanStart(arg1);
        o1 = api.java.lang.Integer.valueOf(i1);
        ((api.java.util.List) o0).add(o1);
        o0 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY";
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).extrasIntList(o0);
        i1 = ((api.android.text.Spanned) arg2).getSpanEnd(arg1);
        o1 = api.java.lang.Integer.valueOf(i1);
        ((api.java.util.List) o0).add(o1);
        o0 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY";
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).extrasIntList(o0);
        iA1 = ((api.android.text.Spanned) arg2).getSpanFlags(arg1);
        arg1 = api.java.lang.Integer.valueOf(iA1);
        ((api.java.util.List) o0).add(arg1);
        arg1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY";
        arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).extrasIntList(arg1);
        arg2 = api.java.lang.Integer.valueOf(arg3);
        ((api.java.util.List) arg1).add(arg2);
        return;
    }

    /** clearExtrasSpans()V */
    public static void clearExtrasSpans(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
        o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY";
        ((api.android.os.Bundle) o0).remove(o1);
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
        o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY";
        ((api.android.os.Bundle) o0).remove(o1);
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
        o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY";
        ((api.android.os.Bundle) o0).remove(o1);
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
        o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY";
        ((api.android.os.Bundle) o0).remove(o1);
        return;
    }

    /** extrasIntList(Ljava/lang/String;)Ljava/util/List; */
    public static Object extrasIntList(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
                    o0 = ((api.android.os.Bundle) o0).getIntegerArrayList(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o1 = ((api.android.view.accessibility.AccessibilityNodeInfo) o1).getExtras();
                    ((api.android.os.Bundle) o1).putIntegerArrayList(arg1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** getActionSymbolicName(I)Ljava/lang/String; */
    public static Object getActionSymbolicName(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 48; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 47; continue; }
                case 2:
                    switch (arg1) {
                        case 4: block = 46; continue;
                        case 8: block = 45; continue;
                        case 16: block = 44; continue;
                        case 32: block = 43; continue;
                        case 64: block = 42; continue;
                        case 128: block = 41; continue;
                        case 256: block = 40; continue;
                        case 512: block = 39; continue;
                        case 1024: block = 38; continue;
                        case 2048: block = 37; continue;
                        case 4096: block = 36; continue;
                        case 8192: block = 35; continue;
                        case 16384: block = 34; continue;
                        case 32768: block = 33; continue;
                        case 65536: block = 32; continue;
                        case 131072: block = 31; continue;
                        case 262144: block = 30; continue;
                        case 524288: block = 29; continue;
                        case 2097152: block = 28; continue;
                        case 16908354: block = 27; continue;
                        case 16908382: block = 26; continue;
                    }
                case 3:
                    switch (arg1) {
                        case 16908342: block = 25; continue;
                        case 16908343: block = 24; continue;
                        case 16908344: block = 23; continue;
                        case 16908345: block = 22; continue;
                        case 16908346: block = 21; continue;
                        case 16908347: block = 20; continue;
                        case 16908348: block = 19; continue;
                        case 16908349: block = 18; continue;
                    }
                case 4:
                    switch (arg1) {
                        case 16908356: block = 17; continue;
                        case 16908357: block = 16; continue;
                        case 16908358: block = 15; continue;
                        case 16908359: block = 14; continue;
                        case 16908360: block = 13; continue;
                        case 16908361: block = 12; continue;
                        case 16908362: block = 11; continue;
                    }
                case 5:
                    switch (arg1) {
                        case 16908372: block = 10; continue;
                        case 16908373: block = 9; continue;
                        case 16908374: block = 8; continue;
                        case 16908375: block = 7; continue;
                    }
                case 6:
                    oA0 = "ACTION_UNKNOWN";
                    return oA0;
                case 7:
                    oA0 = "ACTION_DRAG_CANCEL";
                    return oA0;
                case 8:
                    oA0 = "ACTION_DRAG_DROP";
                    return oA0;
                case 9:
                    oA0 = "ACTION_DRAG_START";
                    return oA0;
                case 10:
                    oA0 = "ACTION_IME_ENTER";
                    return oA0;
                case 11:
                    oA0 = "ACTION_PRESS_AND_HOLD";
                    return oA0;
                case 12:
                    oA0 = "ACTION_PAGE_RIGHT";
                    return oA0;
                case 13:
                    oA0 = "ACTION_PAGE_LEFT";
                    return oA0;
                case 14:
                    oA0 = "ACTION_PAGE_DOWN";
                    return oA0;
                case 15:
                    oA0 = "ACTION_PAGE_UP";
                    return oA0;
                case 16:
                    oA0 = "ACTION_HIDE_TOOLTIP";
                    return oA0;
                case 17:
                    oA0 = "ACTION_SHOW_TOOLTIP";
                    return oA0;
                case 18:
                    oA0 = "ACTION_SET_PROGRESS";
                    return oA0;
                case 19:
                    oA0 = "ACTION_CONTEXT_CLICK";
                    return oA0;
                case 20:
                    oA0 = "ACTION_SCROLL_RIGHT";
                    return oA0;
                case 21:
                    oA0 = "ACTION_SCROLL_DOWN";
                    return oA0;
                case 22:
                    oA0 = "ACTION_SCROLL_LEFT";
                    return oA0;
                case 23:
                    oA0 = "ACTION_SCROLL_UP";
                    return oA0;
                case 24:
                    oA0 = "ACTION_SCROLL_TO_POSITION";
                    return oA0;
                case 25:
                    oA0 = "ACTION_SHOW_ON_SCREEN";
                    return oA0;
                case 26:
                    oA0 = "ACTION_SCROLL_IN_DIRECTION";
                    return oA0;
                case 27:
                    oA0 = "ACTION_MOVE_WINDOW";
                    return oA0;
                case 28:
                    oA0 = "ACTION_SET_TEXT";
                    return oA0;
                case 29:
                    oA0 = "ACTION_COLLAPSE";
                    return oA0;
                case 30:
                    oA0 = "ACTION_EXPAND";
                    return oA0;
                case 31:
                    oA0 = "ACTION_SET_SELECTION";
                    return oA0;
                case 32:
                    oA0 = "ACTION_CUT";
                    return oA0;
                case 33:
                    oA0 = "ACTION_PASTE";
                    return oA0;
                case 34:
                    oA0 = "ACTION_COPY";
                    return oA0;
                case 35:
                    oA0 = "ACTION_SCROLL_BACKWARD";
                    return oA0;
                case 36:
                    oA0 = "ACTION_SCROLL_FORWARD";
                    return oA0;
                case 37:
                    oA0 = "ACTION_PREVIOUS_HTML_ELEMENT";
                    return oA0;
                case 38:
                    oA0 = "ACTION_NEXT_HTML_ELEMENT";
                    return oA0;
                case 39:
                    oA0 = "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
                    return oA0;
                case 40:
                    oA0 = "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
                    return oA0;
                case 41:
                    oA0 = "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
                    return oA0;
                case 42:
                    oA0 = "ACTION_ACCESSIBILITY_FOCUS";
                    return oA0;
                case 43:
                    oA0 = "ACTION_LONG_CLICK";
                    return oA0;
                case 44:
                    oA0 = "ACTION_CLICK";
                    return oA0;
                case 45:
                    oA0 = "ACTION_CLEAR_SELECTION";
                    return oA0;
                case 46:
                    oA0 = "ACTION_SELECT";
                    return oA0;
                case 47:
                    oA0 = "ACTION_CLEAR_FOCUS";
                    return oA0;
                case 48:
                    oA0 = "ACTION_FOCUS";
                    return oA0;
            }
        }
    }

    /** getBooleanProperty(I)Z */
    public static int getBooleanProperty(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getExtras();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";
                    i0 = ((api.android.os.BaseBundle) o0).getInt(o2, i1);
                    i0 = i0 & arg1;
                    if (i0 != arg1) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** getClickableSpans(Ljava/lang/CharSequence;)[Landroid/text/style/ClickableSpan; */
    public static Object getClickableSpans(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.text.Spanned ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.android.text.Spanned.class);
                    iA0 = ((api.java.lang.CharSequence) arg1).length();
                    o1 = api.android.text.style.ClickableSpan.class;
                    i2 = 0;
                    o2 = null;
                    arg1 = ((api.android.text.Spanned) o0).getSpans(i2, iA0, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.text.style.ClickableSpan[].class);
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getOrCreateSpansFromViewTags(Landroid/view/View;)Landroid/util/SparseArray; */
    public static Object getOrCreateSpansFromViewTags(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getSpansFromViewTags(arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.util.SparseArray.$allocate();
                    ((api.android.util.SparseArray) o0).$init();
                    i1 = api.androidx.core.R$id.tag_accessibility_clickable_spans;
                    ((api.android.view.View) arg1).setTag(i1, o0);
                case 2:
                    return o0;
            }
        }
    }

    /** getSpansFromViewTags(Landroid/view/View;)Landroid/util/SparseArray; */
    public static Object getSpansFromViewTags(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.core.R$id.tag_accessibility_clickable_spans;
        arg1 = ((api.android.view.View) arg1).getTag(i0);
        arg1 = bridge.Runtime.cast(arg1, api.android.util.SparseArray.class);
        return arg1;
    }

    /** hasSpans()Z */
    public static int hasSpans(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY";
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).extrasIntList(o0);
        i0 = ((api.java.util.List) o0).isEmpty();
        i0 = i0 ^ 1;
        return i0;
    }

    /** idForClickableSpan(Landroid/text/style/ClickableSpan;Landroid/util/SparseArray;)I */
    public static int idForClickableSpan(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 6; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                case 2:
                    i1 = ((api.android.util.SparseArray) arg2).size();
                    if (i0 >= i1) { block = 6; continue; }
                case 3:
                    o1 = ((api.android.util.SparseArray) arg2).valueAt(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.WeakReference.class);
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.android.text.style.ClickableSpan.class);
                    i1 = ((api.java.lang.Object) arg1).$equals(o1);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = ((api.android.util.SparseArray) arg2).keyAt(i0);
                    return iA1;
                case 5:
                    i0 = i0 + 1;
                    block = 2; continue;
                case 6:
                    iA1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.sClickableSpanId;
                    iA2 = iA1 + 1;
                    api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.sClickableSpanId = iA2;
                    return iA1;
            }
        }
    }

    /** obtain()Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object obtain() throws Throwable {
        Object o0 = null;
        o0 = api.android.view.accessibility.AccessibilityNodeInfo.obtain();
        o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(o0);
        return o0;
    }

    /** obtain(Landroid/view/View;)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object obtain$2(Object arg1) throws Throwable {
        arg1 = api.android.view.accessibility.AccessibilityNodeInfo.obtain(arg1);
        arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(arg1);
        return arg1;
    }

    /** obtain(Landroid/view/View;I)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object obtain$3(Object arg1, int arg2) throws Throwable {
        arg1 = api.android.view.accessibility.AccessibilityNodeInfo.obtain(arg1, arg2);
        arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(arg1);
        return arg1;
    }

    /** obtain(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object obtain$4(Object arg1) throws Throwable {
        arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).mInfo;
        arg1 = api.android.view.accessibility.AccessibilityNodeInfo.obtain$2(arg1);
        arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(arg1);
        return arg1;
    }

    /** removeCollectedSpans(Landroid/view/View;)V */
    public static void removeCollectedSpans(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getSpansFromViewTags(arg1);
                    if (arg1 == null) { block = 8; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 2:
                    i3 = ((api.android.util.SparseArray) arg1).size();
                    if (i2 >= i3) { block = 6; continue; }
                case 3:
                    o3 = ((api.android.util.SparseArray) arg1).valueAt(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.ref.WeakReference.class);
                    o3 = ((api.java.lang.ref.Reference) o3).get();
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    o3 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.List) o0).add(o3);
                case 5:
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    i2 = ((api.java.util.List) o0).size();
                    if (i1 >= i2) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.List) o0).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Integer.class);
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    ((api.android.util.SparseArray) arg1).remove(i2);
                    i1 = i1 + 1;
                    block = 6; continue;
                case 8:
                    return;
            }
        }
    }

    /** setBooleanProperty(IZ)V */
    public static void setBooleanProperty(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getExtras();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";
                    i2 = 0;
                    o2 = null;
                    i3 = ((api.android.os.BaseBundle) o0).getInt(o1, i2);
                    i4 = ~arg1;
                    i3 = i3 & i4;
                    if (arg2 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = i2;
                case 4:
                    arg1 = arg1 | i3;
                    ((api.android.os.BaseBundle) o0).putInt(o1, arg1);
                case 5:
                    return;
            }
        }
    }

    /** wrap(Landroid/view/accessibility/AccessibilityNodeInfo;)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object wrap(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.$allocate();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).$init(arg1);
        return o0;
    }

    /** wrapNonNullInstance(Ljava/lang/Object;)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object wrapNonNullInstance(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.$allocate();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).$init$2(arg1);
                    return o0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** addAction(I)V */
    public static void addAction(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).addAction(arg1);
        return;
    }

    /** addAction(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$AccessibilityActionCompat;)V */
    public static void addAction$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) arg1).mAction;
        arg1 = bridge.Runtime.cast(arg1, api.android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.class);
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).addAction(arg1);
        return;
    }

    /** addChild(Landroid/view/View;)V */
    public static void addChild(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).addChild(arg1);
        return;
    }

    /** addChild(Landroid/view/View;I)V */
    public static void addChild$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).addChild(arg1, arg2);
        return;
    }

    /** addSpansToExtras(Ljava/lang/CharSequence;Landroid/view/View;)V */
    public static void addSpansToExtras(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** canOpenPopup()Z */
    public static int canOpenPopup(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).canOpenPopup();
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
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
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i2 = (arg1 instanceof api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat ? 1 : 0);
                    if (i2 != 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.class);
                    o2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    if (o2 != null) { block = 9; continue; }
                case 7:
                    o2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).mInfo;
                    if (o2 == null) { block = 11; continue; }
                case 8:
                    return i1;
                case 9:
                    o3 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).mInfo;
                    i2 = ((api.android.view.accessibility.AccessibilityNodeInfo) o2).$equals(o3);
                    if (i2 != 0) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    i2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mVirtualDescendantId;
                    i3 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).mVirtualDescendantId;
                    if (i2 == i3) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    i2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mParentVirtualDescendantId;
                    iA1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).mParentVirtualDescendantId;
                    if (i2 == iA1) { block = 15; continue; }
                case 14:
                    return i1;
                case 15:
                    return i0;
            }
        }
    }

    /** findAccessibilityNodeInfosByText(Ljava/lang/String;)Ljava/util/List; */
    public static Object findAccessibilityNodeInfosByText(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    arg1 = ((api.android.view.accessibility.AccessibilityNodeInfo) o1).findAccessibilityNodeInfosByText(arg1);
                    i1 = ((api.java.util.List) arg1).size();
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.List) arg1).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.android.view.accessibility.AccessibilityNodeInfo.class);
                    o3 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(o3);
                    ((api.java.util.List) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** findAccessibilityNodeInfosByViewId(Ljava/lang/String;)Ljava/util/List; */
    public static Object findAccessibilityNodeInfosByViewId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    arg1 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).findAccessibilityNodeInfosByViewId(arg1);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.android.view.accessibility.AccessibilityNodeInfo.class);
                    o1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrap(o1);
                    ((api.java.util.List) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** findFocus(I)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object findFocus(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        oA1 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).findFocus(arg1);
        oA1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(oA1);
        return oA1;
    }

    /** focusSearch(I)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object focusSearch(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        oA1 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).focusSearch(arg1);
        oA1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(oA1);
        return oA1;
    }

    /** getActionList()Ljava/util/List; */
    public static Object getActionList(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getActionList();
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = ((api.java.util.List) o0).size();
                    i3 = 0;
                    o3 = null;
                case 2:
                    if (i3 >= i2) { block = 4; continue; }
                case 3:
                    o4 = ((api.java.util.List) o0).get(i3);
                    o5 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.$allocate();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o5).$init(o4);
                    ((api.java.util.List) o1).add(o5);
                    i3 = i3 + 1;
                    block = 2; continue;
                case 4:
                    return o1;
                case 5:
                    o0 = api.java.util.Collections.emptyList();
                    return o0;
            }
        }
    }

    /** getActions()I */
    public static int getActions(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getActions();
        return i0;
    }

    /** getAvailableExtraData()Ljava/util/List; */
    public static Object getAvailableExtraData(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getAvailableExtraData();
        return o0;
    }

    /** getBoundsInParent(Landroid/graphics/Rect;)V */
    public static void getBoundsInParent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getBoundsInParent(arg1);
        return;
    }

    /** getBoundsInScreen(Landroid/graphics/Rect;)V */
    public static void getBoundsInScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getBoundsInScreen(arg1);
        return;
    }

    /** getBoundsInWindow(Landroid/graphics/Rect;)V */
    public static void getBoundsInWindow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api34Impl.getBoundsInWindow(o0, arg1);
                    block = 4; continue;
                case 2:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
                    o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY";
                    o0 = ((api.android.os.Bundle) o0).getParcelable(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.Rect.class);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = ((api.android.graphics.Rect) o0).left;
                    i2 = ((api.android.graphics.Rect) o0).top;
                    i3 = ((api.android.graphics.Rect) o0).right;
                    i0 = ((api.android.graphics.Rect) o0).bottom;
                    ((api.android.graphics.Rect) arg1).set(i1, i2, i3, i0);
                case 4:
                    return;
            }
        }
    }

    /** getChild(I)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object getChild(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        oA1 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getChild(arg1);
        oA1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(oA1);
        return oA1;
    }

    /** getChild(II)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object getChild$2(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    oA1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api33Impl.getChild(o0, arg1, arg2);
                    return oA1;
                case 2:
                    oA1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getChild(arg1);
                    return oA1;
            }
        }
    }

    /** getChildCount()I */
    public static int getChildCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getChildCount();
        return i0;
    }

    /** getClassName()Ljava/lang/CharSequence; */
    public static Object getClassName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getClassName();
        return o0;
    }

    /** getCollectionInfo()Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$CollectionInfoCompat; */
    public static Object getCollectionInfo(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getCollectionInfo();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat.$allocate();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat) o1).$init(o0);
                    return o1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getCollectionItemInfo()Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$CollectionItemInfoCompat; */
    public static Object getCollectionItemInfo(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getCollectionItemInfo();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.$allocate();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat) o1).$init(o0);
                    return o1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getContainerTitle()Ljava/lang/CharSequence; */
    public static Object getContainerTitle(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api34Impl.getContainerTitle(o0);
                    return o0;
                case 2:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
                    o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY";
                    o0 = ((api.android.os.Bundle) o0).getCharSequence(o1);
                    return o0;
            }
        }
    }

    /** getContentDescription()Ljava/lang/CharSequence; */
    public static Object getContentDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getContentDescription();
        return o0;
    }

    /** getDrawingOrder()I */
    public static int getDrawingOrder(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getDrawingOrder();
        return i0;
    }

    /** getError()Ljava/lang/CharSequence; */
    public static Object getError(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getError();
        return o0;
    }

    /** getExtraRenderingInfo()Landroid/view/accessibility/AccessibilityNodeInfo$ExtraRenderingInfo; */
    public static Object getExtraRenderingInfo(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api33Impl.getExtraRenderingInfo(o0);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getExtras()Landroid/os/Bundle; */
    public static Object getExtras(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
        return o0;
    }

    /** getHintText()Ljava/lang/CharSequence; */
    public static Object getHintText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getHintText();
        return o0;
    }

    /** getInfo()Ljava/lang/Object; */
    public static Object getInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        return o0;
    }

    /** getInputType()I */
    public static int getInputType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getInputType();
        return i0;
    }

    /** getLabelFor()Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object getLabelFor(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getLabelFor();
        o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(o0);
        return o0;
    }

    /** getLabeledBy()Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object getLabeledBy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getLabeledBy();
        o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(o0);
        return o0;
    }

    /** getLiveRegion()I */
    public static int getLiveRegion(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getLiveRegion();
        return i0;
    }

    /** getMaxTextLength()I */
    public static int getMaxTextLength(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getMaxTextLength();
        return i0;
    }

    /** getMinDurationBetweenContentChangesMillis()J */
    public static long getMinDurationBetweenContentChangesMillis(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    l0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api34Impl.getMinDurationBetweenContentChangeMillis(o0);
                    return l0;
                case 2:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
                    o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY";
                    l0 = ((api.android.os.BaseBundle) o0).getLong(o1);
                    return l0;
            }
        }
    }

    /** getMovementGranularities()I */
    public static int getMovementGranularities(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getMovementGranularities();
        return i0;
    }

    /** getPackageName()Ljava/lang/CharSequence; */
    public static Object getPackageName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getPackageName();
        return o0;
    }

    /** getPaneTitle()Ljava/lang/CharSequence; */
    public static Object getPaneTitle(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getPaneTitle();
        return o0;
    }

    /** getParent()Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object getParent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getParent();
        o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(o0);
        return o0;
    }

    /** getParent(I)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object getParent$2(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    oA1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api33Impl.getParent(o0, arg1);
                    return oA1;
                case 2:
                    oA1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getParent();
                    return oA1;
            }
        }
    }

    /** getRangeInfo()Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$RangeInfoCompat; */
    public static Object getRangeInfo(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getRangeInfo();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$RangeInfoCompat.$allocate();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$RangeInfoCompat) o1).$init(o0);
                    return o1;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getRoleDescription()Ljava/lang/CharSequence; */
    public static Object getRoleDescription(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
        o1 = "AccessibilityNodeInfo.roleDescription";
        o0 = ((api.android.os.Bundle) o0).getCharSequence(o1);
        return o0;
    }

    /** getStateDescription()Ljava/lang/CharSequence; */
    public static Object getStateDescription(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api30Impl.getStateDescription(o0);
                    return o0;
                case 2:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
                    o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY";
                    o0 = ((api.android.os.Bundle) o0).getCharSequence(o1);
                    return o0;
            }
        }
    }

    /** getText()Ljava/lang/CharSequence; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).hasSpans();
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY";
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).extrasIntList(o0);
                    o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY";
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).extrasIntList(o1);
                    o2 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY";
                    o2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).extrasIntList(o2);
                    o3 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY";
                    o3 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).extrasIntList(o3);
                    o4 = api.android.text.SpannableString.$allocate();
                    o5 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o5 = ((api.android.view.accessibility.AccessibilityNodeInfo) o5).getText();
                    o6 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o6 = ((api.android.view.accessibility.AccessibilityNodeInfo) o6).getText();
                    i6 = ((api.java.lang.CharSequence) o6).length();
                    i7 = 0;
                    o7 = null;
                    o5 = api.android.text.TextUtils.substring(o5, i7, i6);
                    ((api.android.text.SpannableString) o4).$init(o5);
                case 2:
                    i5 = ((api.java.util.List) o0).size();
                    if (i7 >= i5) { block = 4; continue; }
                case 3:
                    o5 = api.androidx.core.view.accessibility.AccessibilityClickableSpanCompat.$allocate();
                    o6 = ((api.java.util.List) o3).get(i7);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Integer.class);
                    i6 = ((api.java.lang.Integer) o6).intValue();
                    o8 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getExtras();
                    o9 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY";
                    i8 = ((api.android.os.BaseBundle) o8).getInt(o9);
                    ((api.androidx.core.view.accessibility.AccessibilityClickableSpanCompat) o5).$init(i6, self, i8);
                    o6 = ((api.java.util.List) o0).get(i7);
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Integer.class);
                    i6 = ((api.java.lang.Integer) o6).intValue();
                    o8 = ((api.java.util.List) o1).get(i7);
                    o8 = bridge.Runtime.cast(o8, api.java.lang.Integer.class);
                    i8 = ((api.java.lang.Integer) o8).intValue();
                    o9 = ((api.java.util.List) o2).get(i7);
                    o9 = bridge.Runtime.cast(o9, api.java.lang.Integer.class);
                    i9 = ((api.java.lang.Integer) o9).intValue();
                    ((api.android.text.Spannable) o4).setSpan(o5, i6, i8, i9);
                    i7 = i7 + 1;
                    block = 2; continue;
                case 4:
                    return o4;
                case 5:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getText();
                    return o0;
            }
        }
    }

    /** getTextSelectionEnd()I */
    public static int getTextSelectionEnd(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getTextSelectionEnd();
        return i0;
    }

    /** getTextSelectionStart()I */
    public static int getTextSelectionStart(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getTextSelectionStart();
        return i0;
    }

    /** getTooltipText()Ljava/lang/CharSequence; */
    public static Object getTooltipText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getTooltipText();
        return o0;
    }

    /** getTouchDelegateInfo()Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$TouchDelegateInfoCompat; */
    public static Object getTouchDelegateInfo(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = api.androidx.core.view.accessibility.c.a(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$TouchDelegateInfoCompat.$allocate();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$TouchDelegateInfoCompat) o1).$init(o0);
                    return o1;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getTraversalAfter()Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object getTraversalAfter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getTraversalAfter();
        o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(o0);
        return o0;
    }

    /** getTraversalBefore()Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object getTraversalBefore(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getTraversalBefore();
        o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.wrapNonNullInstance(o0);
        return o0;
    }

    /** getUniqueId()Ljava/lang/String; */
    public static Object getUniqueId(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api33Impl.getUniqueId(o0);
                    return o0;
                case 2:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
                    o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY";
                    o0 = ((api.android.os.BaseBundle) o0).getString(o1);
                    return o0;
            }
        }
    }

    /** getViewIdResourceName()Ljava/lang/String; */
    public static Object getViewIdResourceName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getViewIdResourceName();
        return o0;
    }

    /** getWindow()Landroidx/core/view/accessibility/AccessibilityWindowInfoCompat; */
    public static Object getWindow(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getWindow();
        o0 = api.androidx.core.view.accessibility.AccessibilityWindowInfoCompat.wrapNonNullInstance(o0);
        return o0;
    }

    /** getWindowId()I */
    public static int getWindowId(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getWindowId();
        return i0;
    }

    /** hasRequestInitialAccessibilityFocus()Z */
    public static int hasRequestInitialAccessibilityFocus(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    i0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api34Impl.hasRequestInitialAccessibilityFocus(o0);
                    return i0;
                case 2:
                    i0 = 32;
                    i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getBooleanProperty(i0);
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).$hashCode();
                case 3:
                    return i0;
            }
        }
    }

    /** isAccessibilityDataSensitive()Z */
    public static int isAccessibilityDataSensitive(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    i0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api34Impl.isAccessibilityDataSensitive(o0);
                    return i0;
                case 2:
                    i0 = 64;
                    i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getBooleanProperty(i0);
                    return i0;
            }
        }
    }

    /** isAccessibilityFocused()Z */
    public static int isAccessibilityFocused(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isAccessibilityFocused();
        return i0;
    }

    /** isCheckable()Z */
    public static int isCheckable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isCheckable();
        return i0;
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isChecked();
        return i0;
    }

    /** isClickable()Z */
    public static int isClickable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isClickable();
        return i0;
    }

    /** isContentInvalid()Z */
    public static int isContentInvalid(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isContentInvalid();
        return i0;
    }

    /** isContextClickable()Z */
    public static int isContextClickable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isContextClickable();
        return i0;
    }

    /** isDismissable()Z */
    public static int isDismissable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isDismissable();
        return i0;
    }

    /** isEditable()Z */
    public static int isEditable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isEditable();
        return i0;
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isEnabled();
        return i0;
    }

    /** isFocusable()Z */
    public static int isFocusable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isFocusable();
        return i0;
    }

    /** isFocused()Z */
    public static int isFocused(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isFocused();
        return i0;
    }

    /** isGranularScrollingSupported()Z */
    public static int isGranularScrollingSupported(Object self) throws Throwable {
        int i0 = 0;
        i0 = 0x4000000;
        i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getBooleanProperty(i0);
        return i0;
    }

    /** isHeading()Z */
    public static int isHeading(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isHeading();
        return i0;
    }

    /** isImportantForAccessibility()Z */
    public static int isImportantForAccessibility(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isImportantForAccessibility();
        return i0;
    }

    /** isLongClickable()Z */
    public static int isLongClickable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isLongClickable();
        return i0;
    }

    /** isMultiLine()Z */
    public static int isMultiLine(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isMultiLine();
        return i0;
    }

    /** isPassword()Z */
    public static int isPassword(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isPassword();
        return i0;
    }

    /** isScreenReaderFocusable()Z */
    public static int isScreenReaderFocusable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isScreenReaderFocusable();
        return i0;
    }

    /** isScrollable()Z */
    public static int isScrollable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isScrollable();
        return i0;
    }

    /** isSelected()Z */
    public static int isSelected(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isSelected();
        return i0;
    }

    /** isShowingHintText()Z */
    public static int isShowingHintText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isShowingHintText();
        return i0;
    }

    /** isTextEntryKey()Z */
    public static int isTextEntryKey(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    i0 = api.androidx.core.view.accessibility.a.a(o0);
                    return i0;
                case 2:
                    i0 = 8;
                    i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getBooleanProperty(i0);
                    return i0;
            }
        }
    }

    /** isTextSelectable()Z */
    public static int isTextSelectable(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    i0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api33Impl.isTextSelectable(o0);
                    return i0;
                case 2:
                    i0 = 0x800000;
                    i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getBooleanProperty(i0);
                    return i0;
            }
        }
    }

    /** isVisibleToUser()Z */
    public static int isVisibleToUser(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).isVisibleToUser();
        return i0;
    }

    /** performAction(I)Z */
    public static int performAction(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        arg1 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).performAction(arg1);
        return arg1;
    }

    /** performAction(ILandroid/os/Bundle;)Z */
    public static int performAction$2(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        arg1 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).performAction(arg1, arg2);
        return arg1;
    }

    /** recycle()V */
    public static void recycle(Object self) throws Throwable {
        return;
    }

    /** refresh()Z */
    public static int refresh(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        i0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).refresh();
        return i0;
    }

    /** removeAction(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$AccessibilityActionCompat;)Z */
    public static int removeAction(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) arg1).mAction;
        arg1 = bridge.Runtime.cast(arg1, api.android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction.class);
        iA1 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).removeAction(arg1);
        return iA1;
    }

    /** removeChild(Landroid/view/View;)Z */
    public static int removeChild(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        iA1 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).removeChild(arg1);
        return iA1;
    }

    /** removeChild(Landroid/view/View;I)Z */
    public static int removeChild$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        iA1 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).removeChild(arg1, arg2);
        return iA1;
    }

    /** setAccessibilityDataSensitive(Z)V */
    public static void setAccessibilityDataSensitive(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api34Impl.setAccessibilityDataSensitive(o0, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 64;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).setBooleanProperty(i0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** setAccessibilityFocused(Z)V */
    public static void setAccessibilityFocused(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setAccessibilityFocused(arg1);
        return;
    }

    /** setAvailableExtraData(Ljava/util/List;)V */
    public static void setAvailableExtraData(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setAvailableExtraData(arg1);
        return;
    }

    /** setBoundsInParent(Landroid/graphics/Rect;)V */
    public static void setBoundsInParent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setBoundsInParent(arg1);
        return;
    }

    /** setBoundsInScreen(Landroid/graphics/Rect;)V */
    public static void setBoundsInScreen(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setBoundsInScreen(arg1);
        return;
    }

    /** setBoundsInWindow(Landroid/graphics/Rect;)V */
    public static void setBoundsInWindow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api34Impl.setBoundsInWindow(o0, arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
                    o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY";
                    ((api.android.os.Bundle) o0).putParcelable(o1, arg1);
                case 3:
                    return;
            }
        }
    }

    /** setCanOpenPopup(Z)V */
    public static void setCanOpenPopup(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setCanOpenPopup(arg1);
        return;
    }

    /** setCheckable(Z)V */
    public static void setCheckable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setCheckable(arg1);
        return;
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setChecked(arg1);
        return;
    }

    /** setClassName(Ljava/lang/CharSequence;)V */
    public static void setClassName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setClassName(arg1);
        return;
    }

    /** setClickable(Z)V */
    public static void setClickable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setClickable(arg1);
        return;
    }

    /** setCollectionInfo(Ljava/lang/Object;)V */
    public static void setCollectionInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat.class);
                    arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat) arg1).mInfo;
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.accessibility.AccessibilityNodeInfo$CollectionInfo.class);
                case 3:
                    ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setCollectionInfo(arg1);
                    return;
            }
        }
    }

    /** setCollectionItemInfo(Ljava/lang/Object;)V */
    public static void setCollectionItemInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat.class);
                    arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat) arg1).mInfo;
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.accessibility.AccessibilityNodeInfo$CollectionItemInfo.class);
                case 3:
                    ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setCollectionItemInfo(arg1);
                    return;
            }
        }
    }

    /** setContainerTitle(Ljava/lang/CharSequence;)V */
    public static void setContainerTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api34Impl.setContainerTitle(o0, arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
                    o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY";
                    ((api.android.os.Bundle) o0).putCharSequence(o1, arg1);
                case 3:
                    return;
            }
        }
    }

    /** setContentDescription(Ljava/lang/CharSequence;)V */
    public static void setContentDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setContentDescription(arg1);
        return;
    }

    /** setContentInvalid(Z)V */
    public static void setContentInvalid(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setContentInvalid(arg1);
        return;
    }

    /** setContextClickable(Z)V */
    public static void setContextClickable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setContextClickable(arg1);
        return;
    }

    /** setDismissable(Z)V */
    public static void setDismissable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setDismissable(arg1);
        return;
    }

    /** setDrawingOrder(I)V */
    public static void setDrawingOrder(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setDrawingOrder(arg1);
        return;
    }

    /** setEditable(Z)V */
    public static void setEditable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setEditable(arg1);
        return;
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setEnabled(arg1);
        return;
    }

    /** setError(Ljava/lang/CharSequence;)V */
    public static void setError(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setError(arg1);
        return;
    }

    /** setFocusable(Z)V */
    public static void setFocusable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setFocusable(arg1);
        return;
    }

    /** setFocused(Z)V */
    public static void setFocused(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setFocused(arg1);
        return;
    }

    /** setGranularScrollingSupported(Z)V */
    public static void setGranularScrollingSupported(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 0x4000000;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).setBooleanProperty(i0, arg1);
        return;
    }

    /** setHeading(Z)V */
    public static void setHeading(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setHeading(arg1);
        return;
    }

    /** setHintText(Ljava/lang/CharSequence;)V */
    public static void setHintText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setHintText(arg1);
        return;
    }

    /** setImportantForAccessibility(Z)V */
    public static void setImportantForAccessibility(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setImportantForAccessibility(arg1);
        return;
    }

    /** setInputType(I)V */
    public static void setInputType(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setInputType(arg1);
        return;
    }

    /** setLabelFor(Landroid/view/View;)V */
    public static void setLabelFor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setLabelFor(arg1);
        return;
    }

    /** setLabelFor(Landroid/view/View;I)V */
    public static void setLabelFor$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setLabelFor(arg1, arg2);
        return;
    }

    /** setLabeledBy(Landroid/view/View;)V */
    public static void setLabeledBy(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setLabeledBy(arg1);
        return;
    }

    /** setLabeledBy(Landroid/view/View;I)V */
    public static void setLabeledBy$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setLabeledBy(arg1, arg2);
        return;
    }

    /** setLiveRegion(I)V */
    public static void setLiveRegion(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setLiveRegion(arg1);
        return;
    }

    /** setLongClickable(Z)V */
    public static void setLongClickable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setLongClickable(arg1);
        return;
    }

    /** setMaxTextLength(I)V */
    public static void setMaxTextLength(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setMaxTextLength(arg1);
        return;
    }

    /** setMinDurationBetweenContentChangesMillis(J)V */
    public static void setMinDurationBetweenContentChangesMillis(Object self, long arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api34Impl.setMinDurationBetweenContentChangeMillis(o0, arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
                    o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.MIN_DURATION_BETWEEN_CONTENT_CHANGES_KEY";
                    ((api.android.os.BaseBundle) o0).putLong(o1, arg1);
                case 3:
                    return;
            }
        }
    }

    /** setMovementGranularities(I)V */
    public static void setMovementGranularities(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setMovementGranularities(arg1);
        return;
    }

    /** setMultiLine(Z)V */
    public static void setMultiLine(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setMultiLine(arg1);
        return;
    }

    /** setPackageName(Ljava/lang/CharSequence;)V */
    public static void setPackageName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setPackageName(arg1);
        return;
    }

    /** setPaneTitle(Ljava/lang/CharSequence;)V */
    public static void setPaneTitle(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setPaneTitle(arg1);
        return;
    }

    /** setParent(Landroid/view/View;)V */
    public static void setParent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = -1;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mParentVirtualDescendantId = i0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setParent(arg1);
        return;
    }

    /** setParent(Landroid/view/View;I)V */
    public static void setParent$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mParentVirtualDescendantId = arg2;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setParent(arg1, arg2);
        return;
    }

    /** setPassword(Z)V */
    public static void setPassword(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setPassword(arg1);
        return;
    }

    /** setQueryFromAppProcessEnabled(Landroid/view/View;Z)V */
    public static void setQueryFromAppProcessEnabled(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api34Impl.setQueryFromAppProcessEnabled(o0, arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** setRangeInfo(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$RangeInfoCompat;)V */
    public static void setRangeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$RangeInfoCompat) arg1).mInfo;
        arg1 = bridge.Runtime.cast(arg1, api.android.view.accessibility.AccessibilityNodeInfo$RangeInfo.class);
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setRangeInfo(arg1);
        return;
    }

    /** setRequestInitialAccessibilityFocus(Z)V */
    public static void setRequestInitialAccessibilityFocus(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 34;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api34Impl.setRequestInitialAccessibilityFocus(o0, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 32;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).setBooleanProperty(i0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** setRoleDescription(Ljava/lang/CharSequence;)V */
    public static void setRoleDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
        o1 = "AccessibilityNodeInfo.roleDescription";
        ((api.android.os.Bundle) o0).putCharSequence(o1, arg1);
        return;
    }

    /** setScreenReaderFocusable(Z)V */
    public static void setScreenReaderFocusable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setScreenReaderFocusable(arg1);
        return;
    }

    /** setScrollable(Z)V */
    public static void setScrollable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setScrollable(arg1);
        return;
    }

    /** setSelected(Z)V */
    public static void setSelected(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setSelected(arg1);
        return;
    }

    /** setShowingHintText(Z)V */
    public static void setShowingHintText(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setShowingHintText(arg1);
        return;
    }

    /** setSource(Landroid/view/View;)V */
    public static void setSource(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = -1;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mVirtualDescendantId = i0;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setSource(arg1);
        return;
    }

    /** setSource(Landroid/view/View;I)V */
    public static void setSource$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mVirtualDescendantId = arg2;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setSource(arg1, arg2);
        return;
    }

    /** setStateDescription(Ljava/lang/CharSequence;)V */
    public static void setStateDescription(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api30Impl.setStateDescription(o0, arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
                    o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY";
                    ((api.android.os.Bundle) o0).putCharSequence(o1, arg1);
                case 3:
                    return;
            }
        }
    }

    /** setText(Ljava/lang/CharSequence;)V */
    public static void setText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setText(arg1);
        return;
    }

    /** setTextEntryKey(Z)V */
    public static void setTextEntryKey(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    api.androidx.core.view.accessibility.d.a(o0, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 8;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).setBooleanProperty(i0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** setTextSelectable(Z)V */
    public static void setTextSelectable(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api33Impl.setTextSelectable(o0, arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0x800000;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).setBooleanProperty(i0, arg1);
                case 3:
                    return;
            }
        }
    }

    /** setTextSelection(II)V */
    public static void setTextSelection(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setTextSelection(arg1, arg2);
        return;
    }

    /** setTooltipText(Ljava/lang/CharSequence;)V */
    public static void setTooltipText(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setTooltipText(arg1);
        return;
    }

    /** setTouchDelegateInfo(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat$TouchDelegateInfoCompat;)V */
    public static void setTouchDelegateInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    arg1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$TouchDelegateInfoCompat) arg1).mInfo;
                    api.androidx.core.view.accessibility.b.a(o0, arg1);
                case 2:
                    return;
            }
        }
    }

    /** setTraversalAfter(Landroid/view/View;)V */
    public static void setTraversalAfter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setTraversalAfter(arg1);
        return;
    }

    /** setTraversalAfter(Landroid/view/View;I)V */
    public static void setTraversalAfter$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setTraversalAfter(arg1, arg2);
        return;
    }

    /** setTraversalBefore(Landroid/view/View;)V */
    public static void setTraversalBefore(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setTraversalBefore(arg1);
        return;
    }

    /** setTraversalBefore(Landroid/view/View;I)V */
    public static void setTraversalBefore$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setTraversalBefore(arg1, arg2);
        return;
    }

    /** setUniqueId(Ljava/lang/String;)V */
    public static void setUniqueId(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 33;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$Api33Impl.setUniqueId(o0, arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
                    o0 = ((api.android.view.accessibility.AccessibilityNodeInfo) o0).getExtras();
                    o1 = "androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY";
                    ((api.android.os.BaseBundle) o0).putString(o1, arg1);
                case 3:
                    return;
            }
        }
    }

    /** setViewIdResourceName(Ljava/lang/String;)V */
    public static void setViewIdResourceName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setViewIdResourceName(arg1);
        return;
    }

    /** setVisibleToUser(Z)V */
    public static void setVisibleToUser(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        ((api.android.view.accessibility.AccessibilityNodeInfo) o0).setVisibleToUser(arg1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = ((api.java.lang.Object) self).$parent$$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o1).$init();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getBoundsInParent(o1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "; boundsInParent: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getBoundsInScreen(o1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "; boundsInScreen: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getBoundsInWindow(o1);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "; boundsInWindow: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "; packageName: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getPackageName();
                    ((api.java.lang.StringBuilder) o0).append$3(o1);
                    o1 = "; className: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getClassName();
                    ((api.java.lang.StringBuilder) o0).append$3(o1);
                    o1 = "; text: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getText();
                    ((api.java.lang.StringBuilder) o0).append$3(o1);
                    o1 = "; error: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getError();
                    ((api.java.lang.StringBuilder) o0).append$3(o1);
                    o1 = "; maxTextLength: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getMaxTextLength();
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = "; stateDescription: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getStateDescription();
                    ((api.java.lang.StringBuilder) o0).append$3(o1);
                    o1 = "; contentDescription: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getContentDescription();
                    ((api.java.lang.StringBuilder) o0).append$3(o1);
                    o1 = "; tooltipText: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getTooltipText();
                    ((api.java.lang.StringBuilder) o0).append$3(o1);
                    o1 = "; viewIdResName: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getViewIdResourceName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "; uniqueId: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getUniqueId();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "; checkable: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isCheckable();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "; checked: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isChecked();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "; focusable: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isFocusable();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "; focused: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isFocused();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "; selected: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isSelected();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "; clickable: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isClickable();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "; longClickable: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isLongClickable();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "; contextClickable: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isContextClickable();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "; enabled: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isEnabled();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "; password: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isPassword();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "; scrollable: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isScrollable();
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "; containerTitle: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getContainerTitle();
                    ((api.java.lang.StringBuilder) o0).append$3(o1);
                    o1 = "; granularScrollingSupported: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isGranularScrollingSupported();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "; importantForAccessibility: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isImportantForAccessibility();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "; visible: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isVisibleToUser();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "; isTextSelectable: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isTextSelectable();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "; accessibilityDataSensitive: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).isAccessibilityDataSensitive();
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o1 = "; [";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).getActionList();
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.java.util.List) o1).size();
                    if (i2 >= i3) { block = 8; continue; }
                case 2:
                    o3 = ((api.java.util.List) o1).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.class);
                    i4 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o3).getId();
                    o4 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.getActionSymbolicName(i4);
                    o5 = "ACTION_UNKNOWN";
                    i5 = ((api.java.lang.String) o4).$equals(o5);
                    if (i5 == 0) { block = 5; continue; }
                case 3:
                    o5 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o3).getLabel();
                    if (o5 == null) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat) o3).getLabel();
                    o4 = ((api.java.lang.CharSequence) o3).$toString();
                case 5:
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    i3 = ((api.java.util.List) o1).size();
                    i3 = i3 + -1;
                    if (i2 == i3) { block = 7; continue; }
                case 6:
                    o3 = ", ";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                case 7:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 8:
                    o1 = "]";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** unwrap()Landroid/view/accessibility/AccessibilityNodeInfo; */
    public static Object unwrap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) self).mInfo;
        return o0;
    }
}
