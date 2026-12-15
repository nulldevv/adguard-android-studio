package lowered.com.google.android.material.datepicker;

/** MaterialCalendar.java (com.google.android.material.datepicker.MaterialCalendar$5) */
public final class MaterialCalendar$5 {
    /** Ljava/util/Calendar; */
    public Object endItem;
    /** Ljava/util/Calendar; */
    public Object startItem;
    /** Lcom/google/android/material/datepicker/MaterialCalendar; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/datepicker/MaterialCalendar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.datepicker.MaterialCalendar$5) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView$ItemDecoration) self).$init();
        arg1 = api.com.google.android.material.datepicker.UtcDates.getUtcCalendar();
        ((api.com.google.android.material.datepicker.MaterialCalendar$5) self).startItem = arg1;
        arg1 = api.com.google.android.material.datepicker.UtcDates.getUtcCalendar();
        ((api.com.google.android.material.datepicker.MaterialCalendar$5) self).endItem = arg1;
        return;
    }

    /** onDraw(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView$State;)V */
    public static void onDraw(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o11 = null, o13 = null, o18 = null;
        int i1 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        long l6 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getAdapter();
                    i1 = (o1 instanceof api.com.google.android.material.datepicker.YearGridAdapter ? 1 : 0);
                    if (i1 == 0) { block = 22; continue; }
                case 1:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getLayoutManager();
                    i1 = (o1 instanceof api.androidx.recyclerview.widget.GridLayoutManager ? 1 : 0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    block = 22; continue;
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getAdapter();
                    o1 = bridge.Runtime.cast(o1, api.com.google.android.material.datepicker.YearGridAdapter.class);
                    o2 = ((api.androidx.recyclerview.widget.RecyclerView) arg2).getLayoutManager();
                    o2 = bridge.Runtime.cast(o2, api.androidx.recyclerview.widget.GridLayoutManager.class);
                    o3 = ((api.com.google.android.material.datepicker.MaterialCalendar$5) o0).this$0;
                    o3 = api.com.google.android.material.datepicker.MaterialCalendar.access$200(o3);
                    o3 = ((api.com.google.android.material.datepicker.DateSelector) o3).getSelectedRanges();
                    o3 = ((api.java.util.Collection) o3).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 22; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.core.util.Pair.class);
                    o5 = ((api.androidx.core.util.Pair) o4).first;
                    if (o5 == null) { block = 4; continue; }
                case 6:
                    o6 = ((api.androidx.core.util.Pair) o4).second;
                    if (o6 != null) { block = 8; continue; }
                case 7:
                    block = 4; continue;
                case 8:
                    o6 = ((api.com.google.android.material.datepicker.MaterialCalendar$5) o0).startItem;
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Long.class);
                    l7 = ((api.java.lang.Long) o5).longValue();
                    ((api.java.util.Calendar) o6).setTimeInMillis(l7);
                    o5 = ((api.com.google.android.material.datepicker.MaterialCalendar$5) o0).endItem;
                    o4 = ((api.androidx.core.util.Pair) o4).second;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Long.class);
                    l6 = ((api.java.lang.Long) o4).longValue();
                    ((api.java.util.Calendar) o5).setTimeInMillis(l6);
                    o4 = ((api.com.google.android.material.datepicker.MaterialCalendar$5) o0).startItem;
                    i5 = 1;
                    i4 = ((api.java.util.Calendar) o4).get(i5);
                    i4 = ((api.com.google.android.material.datepicker.YearGridAdapter) o1).getPositionForYear(i4);
                    o6 = ((api.com.google.android.material.datepicker.MaterialCalendar$5) o0).endItem;
                    i5 = ((api.java.util.Calendar) o6).get(i5);
                    i5 = ((api.com.google.android.material.datepicker.YearGridAdapter) o1).getPositionForYear(i5);
                    o6 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o2).findViewByPosition(i4);
                    o7 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o2).findViewByPosition(i5);
                    i8 = ((api.androidx.recyclerview.widget.GridLayoutManager) o2).getSpanCount();
                    i4 = i4 / i8;
                    i8 = ((api.androidx.recyclerview.widget.GridLayoutManager) o2).getSpanCount();
                    i5 = i5 / i8;
                    i8 = i4;
                case 9:
                    if (i8 > i5) { block = 4; continue; }
                case 10:
                    i9 = ((api.androidx.recyclerview.widget.GridLayoutManager) o2).getSpanCount();
                    i9 = i9 * i8;
                    o9 = ((api.androidx.recyclerview.widget.LinearLayoutManager) o2).findViewByPosition(i9);
                    if (o9 != null) { block = 12; continue; }
                case 11:
                    block = 21; continue;
                case 12:
                    i10 = ((api.android.view.View) o9).getTop();
                    o11 = ((api.com.google.android.material.datepicker.MaterialCalendar$5) o0).this$0;
                    o11 = api.com.google.android.material.datepicker.MaterialCalendar.access$400(o11);
                    o11 = ((api.com.google.android.material.datepicker.CalendarStyle) o11).year;
                    i11 = ((api.com.google.android.material.datepicker.CalendarItemStyle) o11).getTopInset();
                    i10 = i10 + i11;
                    i9 = ((api.android.view.View) o9).getBottom();
                    o11 = ((api.com.google.android.material.datepicker.MaterialCalendar$5) o0).this$0;
                    o11 = api.com.google.android.material.datepicker.MaterialCalendar.access$400(o11);
                    o11 = ((api.com.google.android.material.datepicker.CalendarStyle) o11).year;
                    i11 = ((api.com.google.android.material.datepicker.CalendarItemStyle) o11).getBottomInset();
                    i9 = i9 - i11;
                    if (i8 != i4) { block = 15; continue; }
                case 13:
                    if (o6 == null) { block = 15; continue; }
                case 14:
                    i11 = ((api.android.view.View) o6).getLeft();
                    i12 = ((api.android.view.View) o6).getWidth();
                    i12 = i12 / 2;
                    i11 = i11 + i12;
                    block = 16; continue;
                case 15:
                    i11 = 0;
                    o11 = null;
                case 16:
                    if (i8 != i5) { block = 19; continue; }
                case 17:
                    if (o7 == null) { block = 19; continue; }
                case 18:
                    i12 = ((api.android.view.View) o7).getLeft();
                    i13 = ((api.android.view.View) o7).getWidth();
                    i13 = i13 / 2;
                    i12 = i12 + i13;
                    block = 20; continue;
                case 19:
                    i12 = ((api.android.view.View) arg2).getWidth();
                case 20:
                    i14 = Float.floatToRawIntBits((float) i11);
                    i15 = Float.floatToRawIntBits((float) i10);
                    i10 = Float.floatToRawIntBits((float) i12);
                    i9 = Float.floatToRawIntBits((float) i9);
                    o11 = ((api.com.google.android.material.datepicker.MaterialCalendar$5) o0).this$0;
                    o11 = api.com.google.android.material.datepicker.MaterialCalendar.access$400(o11);
                    o11 = ((api.com.google.android.material.datepicker.CalendarStyle) o11).rangeFill;
                    o13 = arg1;
                    i16 = i10;
                    i17 = i9;
                    o18 = o11;
                    ((api.android.graphics.Canvas) o13).drawRect(Float.intBitsToFloat(i14), Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), Float.intBitsToFloat(i17), o18);
                case 21:
                    i8 = i8 + 1;
                    block = 9; continue;
                case 22:
                    return;
            }
        }
    }
}
