package com.google.android.material.badge;

/** BadgeState.java */
public final class BadgeState$State implements android.os.Parcelable {
    private static final int BADGE_NUMBER_NONE = -1;
    public static final android.os.Parcelable.Creator CREATOR;
    private static final int NOT_SET = -2;
    private Integer additionalHorizontalOffset;
    private Integer additionalVerticalOffset;
    private int alpha;
    private Integer backgroundColor;
    private Integer badgeGravity;
    private int badgeResId;
    private Integer badgeShapeAppearanceOverlayResId;
    private Integer badgeShapeAppearanceResId;
    private Integer badgeTextAppearanceResId;
    private Integer badgeTextColor;
    private Integer badgeWithTextShapeAppearanceOverlayResId;
    private Integer badgeWithTextShapeAppearanceResId;
    private int contentDescriptionExceedsMaxBadgeNumberRes;
    private CharSequence contentDescriptionNumberless;
    private int contentDescriptionQuantityStrings;
    private Integer horizontalOffsetWithText;
    private Integer horizontalOffsetWithoutText;
    private Boolean isVisible;
    private int maxCharacterCount;
    private int number;
    private java.util.Locale numberLocale;
    private Integer verticalOffsetWithText;
    private Integer verticalOffsetWithoutText;

    static {
        com.google.android.material.badge.BadgeState$State$1 item = new com.google.android.material.badge.BadgeState$State$1();
        CREATOR = item;
    }

    public BadgeState$State() {
        this.alpha = 255;
        this.number = -2;
        this.maxCharacterCount = -2;
        Boolean item = Boolean.TRUE;
        this.isVisible = item;
    }

    public BadgeState$State(android.os.Parcel parcel) {
        this.alpha = 255;
        this.number = -2;
        this.maxCharacterCount = -2;
        Boolean item = Boolean.TRUE;
        this.isVisible = item;
        int value = parcel.readInt();
        this.badgeResId = value;
        java.io.Serializable serializable = parcel.readSerializable();
        Integer integer = (Integer) serializable;
        this.backgroundColor = integer;
        java.io.Serializable serializable2 = parcel.readSerializable();
        Integer integer2 = (Integer) serializable2;
        this.badgeTextColor = integer2;
        java.io.Serializable serializable3 = parcel.readSerializable();
        Integer integer3 = (Integer) serializable3;
        this.badgeTextAppearanceResId = integer3;
        java.io.Serializable serializable4 = parcel.readSerializable();
        Integer integer4 = (Integer) serializable4;
        this.badgeShapeAppearanceResId = integer4;
        java.io.Serializable serializable5 = parcel.readSerializable();
        Integer integer5 = (Integer) serializable5;
        this.badgeShapeAppearanceOverlayResId = integer5;
        java.io.Serializable serializable6 = parcel.readSerializable();
        Integer integer6 = (Integer) serializable6;
        this.badgeWithTextShapeAppearanceResId = integer6;
        java.io.Serializable serializable7 = parcel.readSerializable();
        Integer integer7 = (Integer) serializable7;
        this.badgeWithTextShapeAppearanceOverlayResId = integer7;
        int value2 = parcel.readInt();
        this.alpha = value2;
        int value3 = parcel.readInt();
        this.number = value3;
        int value4 = parcel.readInt();
        this.maxCharacterCount = value4;
        String text = parcel.readString();
        this.contentDescriptionNumberless = text;
        int value5 = parcel.readInt();
        this.contentDescriptionQuantityStrings = value5;
        java.io.Serializable serializable8 = parcel.readSerializable();
        Integer integer8 = (Integer) serializable8;
        this.badgeGravity = integer8;
        java.io.Serializable serializable9 = parcel.readSerializable();
        Integer integer9 = (Integer) serializable9;
        this.horizontalOffsetWithoutText = integer9;
        java.io.Serializable serializable10 = parcel.readSerializable();
        Integer integer10 = (Integer) serializable10;
        this.verticalOffsetWithoutText = integer10;
        java.io.Serializable serializable11 = parcel.readSerializable();
        Integer integer11 = (Integer) serializable11;
        this.horizontalOffsetWithText = integer11;
        java.io.Serializable serializable12 = parcel.readSerializable();
        Integer integer12 = (Integer) serializable12;
        this.verticalOffsetWithText = integer12;
        java.io.Serializable serializable13 = parcel.readSerializable();
        Integer integer13 = (Integer) serializable13;
        this.additionalHorizontalOffset = integer13;
        java.io.Serializable serializable14 = parcel.readSerializable();
        Integer integer14 = (Integer) serializable14;
        this.additionalVerticalOffset = integer14;
        java.io.Serializable serializable15 = parcel.readSerializable();
        Boolean item2 = (Boolean) serializable15;
        this.isVisible = item2;
        java.io.Serializable serializable16 = parcel.readSerializable();
        java.util.Locale locale = (java.util.Locale) serializable16;
        this.numberLocale = locale;
    }

    public static int access$000(com.google.android.material.badge.BadgeState$State state) {
        return state.badgeResId;
    }

    public static int access$002(com.google.android.material.badge.BadgeState$State state, int value) {
        state.badgeResId = value;
        return value;
    }

    public static int access$100(com.google.android.material.badge.BadgeState$State state) {
        return state.alpha;
    }

    public static Integer access$1000(com.google.android.material.badge.BadgeState$State state) {
        return state.badgeWithTextShapeAppearanceResId;
    }

    public static Integer access$1002(com.google.android.material.badge.BadgeState$State state, Integer integer) {
        state.badgeWithTextShapeAppearanceResId = integer;
        return integer;
    }

    public static int access$102(com.google.android.material.badge.BadgeState$State state, int value) {
        state.alpha = value;
        return value;
    }

    public static Integer access$1100(com.google.android.material.badge.BadgeState$State state) {
        return state.badgeWithTextShapeAppearanceOverlayResId;
    }

    public static Integer access$1102(com.google.android.material.badge.BadgeState$State state, Integer integer) {
        state.badgeWithTextShapeAppearanceOverlayResId = integer;
        return integer;
    }

    public static Integer access$1200(com.google.android.material.badge.BadgeState$State state) {
        return state.backgroundColor;
    }

    public static Integer access$1202(com.google.android.material.badge.BadgeState$State state, Integer integer) {
        state.backgroundColor = integer;
        return integer;
    }

    public static Integer access$1300(com.google.android.material.badge.BadgeState$State state) {
        return state.badgeTextAppearanceResId;
    }

    public static Integer access$1302(com.google.android.material.badge.BadgeState$State state, Integer integer) {
        state.badgeTextAppearanceResId = integer;
        return integer;
    }

    public static Integer access$1400(com.google.android.material.badge.BadgeState$State state) {
        return state.badgeTextColor;
    }

    public static Integer access$1402(com.google.android.material.badge.BadgeState$State state, Integer integer) {
        state.badgeTextColor = integer;
        return integer;
    }

    public static Integer access$1500(com.google.android.material.badge.BadgeState$State state) {
        return state.badgeGravity;
    }

    public static Integer access$1502(com.google.android.material.badge.BadgeState$State state, Integer integer) {
        state.badgeGravity = integer;
        return integer;
    }

    public static Integer access$1600(com.google.android.material.badge.BadgeState$State state) {
        return state.horizontalOffsetWithoutText;
    }

    public static Integer access$1602(com.google.android.material.badge.BadgeState$State state, Integer integer) {
        state.horizontalOffsetWithoutText = integer;
        return integer;
    }

    public static Integer access$1700(com.google.android.material.badge.BadgeState$State state) {
        return state.verticalOffsetWithoutText;
    }

    public static Integer access$1702(com.google.android.material.badge.BadgeState$State state, Integer integer) {
        state.verticalOffsetWithoutText = integer;
        return integer;
    }

    public static Integer access$1800(com.google.android.material.badge.BadgeState$State state) {
        return state.horizontalOffsetWithText;
    }

    public static Integer access$1802(com.google.android.material.badge.BadgeState$State state, Integer integer) {
        state.horizontalOffsetWithText = integer;
        return integer;
    }

    public static Integer access$1900(com.google.android.material.badge.BadgeState$State state) {
        return state.verticalOffsetWithText;
    }

    public static Integer access$1902(com.google.android.material.badge.BadgeState$State state, Integer integer) {
        state.verticalOffsetWithText = integer;
        return integer;
    }

    public static CharSequence access$200(com.google.android.material.badge.BadgeState$State state) {
        return state.contentDescriptionNumberless;
    }

    public static Integer access$2000(com.google.android.material.badge.BadgeState$State state) {
        return state.additionalHorizontalOffset;
    }

    public static Integer access$2002(com.google.android.material.badge.BadgeState$State state, Integer integer) {
        state.additionalHorizontalOffset = integer;
        return integer;
    }

    public static CharSequence access$202(com.google.android.material.badge.BadgeState$State state, CharSequence charSequence) {
        state.contentDescriptionNumberless = charSequence;
        return charSequence;
    }

    public static Integer access$2100(com.google.android.material.badge.BadgeState$State state) {
        return state.additionalVerticalOffset;
    }

    public static Integer access$2102(com.google.android.material.badge.BadgeState$State state, Integer integer) {
        state.additionalVerticalOffset = integer;
        return integer;
    }

    public static java.util.Locale access$2200(com.google.android.material.badge.BadgeState$State state) {
        return state.numberLocale;
    }

    public static java.util.Locale access$2202(com.google.android.material.badge.BadgeState$State state, java.util.Locale locale) {
        state.numberLocale = locale;
        return locale;
    }

    public static int access$300(com.google.android.material.badge.BadgeState$State state) {
        return state.contentDescriptionQuantityStrings;
    }

    public static int access$302(com.google.android.material.badge.BadgeState$State state, int value) {
        state.contentDescriptionQuantityStrings = value;
        return value;
    }

    public static int access$400(com.google.android.material.badge.BadgeState$State state) {
        return state.contentDescriptionExceedsMaxBadgeNumberRes;
    }

    public static int access$402(com.google.android.material.badge.BadgeState$State state, int value) {
        state.contentDescriptionExceedsMaxBadgeNumberRes = value;
        return value;
    }

    public static Boolean access$500(com.google.android.material.badge.BadgeState$State state) {
        return state.isVisible;
    }

    public static Boolean access$502(com.google.android.material.badge.BadgeState$State state, Boolean item) {
        state.isVisible = item;
        return item;
    }

    public static int access$600(com.google.android.material.badge.BadgeState$State state) {
        return state.maxCharacterCount;
    }

    public static int access$602(com.google.android.material.badge.BadgeState$State state, int value) {
        state.maxCharacterCount = value;
        return value;
    }

    public static int access$700(com.google.android.material.badge.BadgeState$State state) {
        return state.number;
    }

    public static int access$702(com.google.android.material.badge.BadgeState$State state, int value) {
        state.number = value;
        return value;
    }

    public static Integer access$800(com.google.android.material.badge.BadgeState$State state) {
        return state.badgeShapeAppearanceResId;
    }

    public static Integer access$802(com.google.android.material.badge.BadgeState$State state, Integer integer) {
        state.badgeShapeAppearanceResId = integer;
        return integer;
    }

    public static Integer access$900(com.google.android.material.badge.BadgeState$State state) {
        return state.badgeShapeAppearanceOverlayResId;
    }

    public static Integer access$902(com.google.android.material.badge.BadgeState$State state, Integer integer) {
        state.badgeShapeAppearanceOverlayResId = integer;
        return integer;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(android.os.Parcel parcel, int value) {
        int value2 = this.badgeResId;
        parcel.writeInt(value2);
        Integer integer = this.backgroundColor;
        parcel.writeSerializable((java.io.Serializable) integer);
        Integer integer2 = this.badgeTextColor;
        parcel.writeSerializable((java.io.Serializable) integer2);
        Integer integer3 = this.badgeTextAppearanceResId;
        parcel.writeSerializable((java.io.Serializable) integer3);
        Integer integer4 = this.badgeShapeAppearanceResId;
        parcel.writeSerializable((java.io.Serializable) integer4);
        Integer integer5 = this.badgeShapeAppearanceOverlayResId;
        parcel.writeSerializable((java.io.Serializable) integer5);
        Integer integer6 = this.badgeWithTextShapeAppearanceResId;
        parcel.writeSerializable((java.io.Serializable) integer6);
        Integer integer7 = this.badgeWithTextShapeAppearanceOverlayResId;
        parcel.writeSerializable((java.io.Serializable) integer7);
        int value3 = this.alpha;
        parcel.writeInt(value3);
        int value4 = this.number;
        parcel.writeInt(value4);
        int value5 = this.maxCharacterCount;
        parcel.writeInt(value5);
        CharSequence charSequence = this.contentDescriptionNumberless;
        if (charSequence != null) {
            String text = charSequence.toString();
            parcel.writeString(text);
            int value6 = this.contentDescriptionQuantityStrings;
            parcel.writeInt(value6);
            Integer integer8 = this.badgeGravity;
            parcel.writeSerializable((java.io.Serializable) integer8);
            Integer integer9 = this.horizontalOffsetWithoutText;
            parcel.writeSerializable((java.io.Serializable) integer9);
            Integer integer10 = this.verticalOffsetWithoutText;
            parcel.writeSerializable((java.io.Serializable) integer10);
            Integer integer11 = this.horizontalOffsetWithText;
            parcel.writeSerializable((java.io.Serializable) integer11);
            Integer integer12 = this.verticalOffsetWithText;
            parcel.writeSerializable((java.io.Serializable) integer12);
            Integer integer13 = this.additionalHorizontalOffset;
            parcel.writeSerializable((java.io.Serializable) integer13);
            Integer integer14 = this.additionalVerticalOffset;
            parcel.writeSerializable((java.io.Serializable) integer14);
            Boolean item = this.isVisible;
            parcel.writeSerializable((java.io.Serializable) item);
            java.util.Locale locale = this.numberLocale;
            parcel.writeSerializable((java.io.Serializable) locale);
            return;
        }
        parcel.writeString((String) null);
        int value7 = this.contentDescriptionQuantityStrings;
        parcel.writeInt(value7);
        Integer integer15 = this.badgeGravity;
        parcel.writeSerializable((java.io.Serializable) integer15);
        Integer integer16 = this.horizontalOffsetWithoutText;
        parcel.writeSerializable((java.io.Serializable) integer16);
        Integer integer17 = this.verticalOffsetWithoutText;
        parcel.writeSerializable((java.io.Serializable) integer17);
        Integer integer18 = this.horizontalOffsetWithText;
        parcel.writeSerializable((java.io.Serializable) integer18);
        Integer integer19 = this.verticalOffsetWithText;
        parcel.writeSerializable((java.io.Serializable) integer19);
        Integer integer20 = this.additionalHorizontalOffset;
        parcel.writeSerializable((java.io.Serializable) integer20);
        Integer integer21 = this.additionalVerticalOffset;
        parcel.writeSerializable((java.io.Serializable) integer21);
        Boolean item2 = this.isVisible;
        parcel.writeSerializable((java.io.Serializable) item2);
        java.util.Locale locale2 = this.numberLocale;
        parcel.writeSerializable((java.io.Serializable) locale2);
    }
}
