package kotlinx.datetime.format;

import kotlinx.datetime.internal.format.FieldSpec5;
import kotlinx.datetime.internal.format.FieldSpec6;
import kotlinx.datetime.internal.format.FieldSpec7;
import kotlinx.datetime.internal.math;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: compiled from: LocalTimeFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001d\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\r¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000f¨\u0006\u0016"}, m34209d2 = {"Lkotlinx/datetime/format/TimeFields;", "", "()V", "amPm", "Lkotlinx/datetime/internal/format/GenericFieldSpec;", "Lkotlinx/datetime/format/TimeFieldContainer;", "Lkotlinx/datetime/format/AmPmMarker;", "getAmPm", "()Lkotlinx/datetime/internal/format/GenericFieldSpec;", "fractionOfSecond", "Lkotlinx/datetime/internal/DecimalFraction;", "getFractionOfSecond", "hour", "Lkotlinx/datetime/internal/format/UnsignedFieldSpec;", "getHour", "()Lkotlinx/datetime/internal/format/UnsignedFieldSpec;", "hourOfAmPm", "getHourOfAmPm", "minute", "getMinute", "second", "getSecond", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
final class TimeFields {
    public static final TimeFields INSTANCE = new TimeFields();
    private static final FieldSpec7<TimeFieldContainer> hour = new FieldSpec7<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$hour$1
        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
        public Object get(Object obj) {
            return ((TimeFieldContainer) obj).getHour();
        }

        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
        public void set(Object obj, Object obj2) {
            ((TimeFieldContainer) obj).setHour((Integer) obj2);
        }
    }), 0, 23, null, null, null, 56, null);
    private static final FieldSpec7<TimeFieldContainer> minute = new FieldSpec7<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$minute$1
        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
        public Object get(Object obj) {
            return ((TimeFieldContainer) obj).getMinute();
        }

        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
        public void set(Object obj, Object obj2) {
            ((TimeFieldContainer) obj).setMinute((Integer) obj2);
        }
    }), 0, 59, null, null, null, 56, null);
    private static final FieldSpec7<TimeFieldContainer> second = new FieldSpec7<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$second$1
        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
        public Object get(Object obj) {
            return ((TimeFieldContainer) obj).getSecond();
        }

        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
        public void set(Object obj, Object obj2) {
            ((TimeFieldContainer) obj).setSecond((Integer) obj2);
        }
    }), 0, 59, null, 0, null, 40, null);
    private static final FieldSpec5<TimeFieldContainer, math> fractionOfSecond = new FieldSpec5<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$fractionOfSecond$1
        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
        public Object get(Object obj) {
            return ((TimeFieldContainer) obj).getFractionOfSecond();
        }

        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
        public void set(Object obj, Object obj2) {
            ((TimeFieldContainer) obj).setFractionOfSecond((math) obj2);
        }
    }), null, new math(0, 9), null, 10, null);
    private static final FieldSpec5<TimeFieldContainer, AmPmMarker> amPm = new FieldSpec5<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$amPm$1
        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
        public Object get(Object obj) {
            return ((TimeFieldContainer) obj).getAmPm();
        }

        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
        public void set(Object obj, Object obj2) {
            ((TimeFieldContainer) obj).setAmPm((AmPmMarker) obj2);
        }
    }), null, null, null, 14, null);
    private static final FieldSpec7<TimeFieldContainer> hourOfAmPm = new FieldSpec7<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.TimeFields$hourOfAmPm$1
        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
        public Object get(Object obj) {
            return ((TimeFieldContainer) obj).getHourOfAmPm();
        }

        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
        public void set(Object obj, Object obj2) {
            ((TimeFieldContainer) obj).setHourOfAmPm((Integer) obj2);
        }
    }), 1, 12, null, null, null, 56, null);

    private TimeFields() {
    }

    public final FieldSpec5<TimeFieldContainer, AmPmMarker> getAmPm() {
        return amPm;
    }

    public final FieldSpec5<TimeFieldContainer, math> getFractionOfSecond() {
        return fractionOfSecond;
    }

    public final FieldSpec7<TimeFieldContainer> getHour() {
        return hour;
    }

    public final FieldSpec7<TimeFieldContainer> getHourOfAmPm() {
        return hourOfAmPm;
    }

    public final FieldSpec7<TimeFieldContainer> getMinute() {
        return minute;
    }

    public final FieldSpec7<TimeFieldContainer> getSecond() {
        return second;
    }
}
