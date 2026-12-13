package kotlinx.datetime.format;

import kotlinx.datetime.internal.format.FieldSpec5;
import kotlinx.datetime.internal.format.FieldSpec6;
import kotlinx.datetime.internal.format.FieldSpec7;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.MutablePropertyReference1Impl;

/* JADX INFO: compiled from: LocalDateFormat.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lkotlinx/datetime/format/DateFields;", "", "()V", "dayOfMonth", "Lkotlinx/datetime/internal/format/UnsignedFieldSpec;", "Lkotlinx/datetime/format/DateFieldContainer;", "getDayOfMonth", "()Lkotlinx/datetime/internal/format/UnsignedFieldSpec;", "dayOfYear", "getDayOfYear", "isoDayOfWeek", "getIsoDayOfWeek", "month", "getMonth", "year", "Lkotlinx/datetime/internal/format/GenericFieldSpec;", "", "getYear", "()Lkotlinx/datetime/internal/format/GenericFieldSpec;", "kotlinx-datetime"}, m34210k = 1, m34211mv = {1, 9, 0}, m34213xi = 48)
final class DateFields {
    public static final DateFields INSTANCE = new DateFields();
    private static final FieldSpec5<DateFieldContainer, Integer> year = new FieldSpec5<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateFields$year$1
        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
        public Object get(Object obj) {
            return ((DateFieldContainer) obj).getYear();
        }

        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
        public void set(Object obj, Object obj2) {
            ((DateFieldContainer) obj).setYear((Integer) obj2);
        }
    }), null, null, null, 14, null);
    private static final FieldSpec7<DateFieldContainer> month = new FieldSpec7<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateFields$month$1
        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
        public Object get(Object obj) {
            return ((DateFieldContainer) obj).getMonthNumber();
        }

        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
        public void set(Object obj, Object obj2) {
            ((DateFieldContainer) obj).setMonthNumber((Integer) obj2);
        }
    }), 1, 12, null, null, null, 56, null);
    private static final FieldSpec7<DateFieldContainer> dayOfMonth = new FieldSpec7<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateFields$dayOfMonth$1
        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
        public Object get(Object obj) {
            return ((DateFieldContainer) obj).getDayOfMonth();
        }

        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
        public void set(Object obj, Object obj2) {
            ((DateFieldContainer) obj).setDayOfMonth((Integer) obj2);
        }
    }), 1, 31, null, null, null, 56, null);
    private static final FieldSpec7<DateFieldContainer> isoDayOfWeek = new FieldSpec7<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateFields$isoDayOfWeek$1
        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
        public Object get(Object obj) {
            return ((DateFieldContainer) obj).getIsoDayOfWeek();
        }

        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
        public void set(Object obj, Object obj2) {
            ((DateFieldContainer) obj).setIsoDayOfWeek((Integer) obj2);
        }
    }), 1, 7, null, null, null, 56, null);
    private static final FieldSpec7<DateFieldContainer> dayOfYear = new FieldSpec7<>(new FieldSpec6(new MutablePropertyReference1Impl() { // from class: kotlinx.datetime.format.DateFields$dayOfYear$1
        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty6
        public Object get(Object obj) {
            return ((DateFieldContainer) obj).getDayOfYear();
        }

        @Override // p568kotlin.jvm.internal.MutablePropertyReference1Impl, p008A7.KProperty3
        public void set(Object obj, Object obj2) {
            ((DateFieldContainer) obj).setDayOfYear((Integer) obj2);
        }
    }), 1, 366, null, null, null, 56, null);

    private DateFields() {
    }

    public final FieldSpec7<DateFieldContainer> getDayOfMonth() {
        return dayOfMonth;
    }

    public final FieldSpec7<DateFieldContainer> getDayOfYear() {
        return dayOfYear;
    }

    public final FieldSpec7<DateFieldContainer> getIsoDayOfWeek() {
        return isoDayOfWeek;
    }

    public final FieldSpec7<DateFieldContainer> getMonth() {
        return month;
    }

    public final FieldSpec5<DateFieldContainer, Integer> getYear() {
        return year;
    }
}
