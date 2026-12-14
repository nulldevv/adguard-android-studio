package com.google.android.material.datepicker;

/** MaterialCalendar.java */
public final class MaterialCalendar extends com.google.android.material.datepicker.PickerFragment {
    private static final String CALENDAR_CONSTRAINTS_KEY = "CALENDAR_CONSTRAINTS_KEY";
    private static final String CURRENT_MONTH_KEY = "CURRENT_MONTH_KEY";
    private static final String DAY_VIEW_DECORATOR_KEY = "DAY_VIEW_DECORATOR_KEY";
    private static final String GRID_SELECTOR_KEY = "GRID_SELECTOR_KEY";
    static final Object MONTHS_VIEW_GROUP_TAG;
    static final Object NAVIGATION_NEXT_TAG;
    static final Object NAVIGATION_PREV_TAG;
    static final Object SELECTOR_TOGGLE_TAG;
    private static final int SMOOTH_SCROLL_MAX = 3;
    private static final String THEME_RES_ID_KEY = "THEME_RES_ID_KEY";
    private com.google.android.material.datepicker.CalendarConstraints calendarConstraints;
    private com.google.android.material.datepicker.MaterialCalendar$CalendarSelector calendarSelector;
    private com.google.android.material.datepicker.CalendarStyle calendarStyle;
    private com.google.android.material.datepicker.Month current;
    private com.google.android.material.datepicker.DateSelector dateSelector;
    private android.view.View dayFrame;
    private com.google.android.material.datepicker.DayViewDecorator dayViewDecorator;
    private android.view.View monthNext;
    private android.view.View monthPrev;
    private androidx.recyclerview.widget.RecyclerView recyclerView;
    private int themeResId;
    private android.view.View yearFrame;
    private androidx.recyclerview.widget.RecyclerView yearSelector;

    static {
        MONTHS_VIEW_GROUP_TAG = "MONTHS_VIEW_GROUP_TAG";
        NAVIGATION_PREV_TAG = "NAVIGATION_PREV_TAG";
        NAVIGATION_NEXT_TAG = "NAVIGATION_NEXT_TAG";
        SELECTOR_TOGGLE_TAG = "SELECTOR_TOGGLE_TAG";
    }

    public MaterialCalendar() {
        super();
    }

    public static androidx.recyclerview.widget.RecyclerView access$000(com.google.android.material.datepicker.MaterialCalendar materialCalendar) {
        return materialCalendar.recyclerView;
    }

    public static com.google.android.material.datepicker.CalendarConstraints access$100(com.google.android.material.datepicker.MaterialCalendar materialCalendar) {
        return materialCalendar.calendarConstraints;
    }

    public static com.google.android.material.datepicker.DateSelector access$200(com.google.android.material.datepicker.MaterialCalendar materialCalendar) {
        return materialCalendar.dateSelector;
    }

    public static androidx.recyclerview.widget.RecyclerView access$300(com.google.android.material.datepicker.MaterialCalendar materialCalendar) {
        return materialCalendar.yearSelector;
    }

    public static com.google.android.material.datepicker.CalendarStyle access$400(com.google.android.material.datepicker.MaterialCalendar materialCalendar) {
        return materialCalendar.calendarStyle;
    }

    public static android.view.View access$500(com.google.android.material.datepicker.MaterialCalendar materialCalendar) {
        return materialCalendar.dayFrame;
    }

    public static com.google.android.material.datepicker.Month access$602(com.google.android.material.datepicker.MaterialCalendar materialCalendar, com.google.android.material.datepicker.Month month) {
        materialCalendar.current = month;
        return month;
    }

    private void addActionsToMonthNavigation(android.view.View view, com.google.android.material.datepicker.MonthsPagerAdapter monthsPagerAdapter) {
        int value = com.google.android.material.R.id.month_navigation_fragment_toggle;
        android.view.View view2 = view.findViewById(value);
        com.google.android.material.button.MaterialButton materialButton = (com.google.android.material.button.MaterialButton) view2;
        Object object = com.google.android.material.datepicker.MaterialCalendar.SELECTOR_TOGGLE_TAG;
        ((android.view.View) materialButton).setTag(object);
        com.google.android.material.datepicker.MaterialCalendar$6 item = new com.google.android.material.datepicker.MaterialCalendar$6(this);
        androidx.core.view.ViewCompat.setAccessibilityDelegate((android.view.View) materialButton, (androidx.core.view.AccessibilityDelegateCompat) item);
        int value2 = com.google.android.material.R.id.month_navigation_previous;
        android.view.View view3 = view.findViewById(value2);
        this.monthPrev = view3;
        Object object2 = com.google.android.material.datepicker.MaterialCalendar.NAVIGATION_PREV_TAG;
        view3.setTag(object2);
        int value3 = com.google.android.material.R.id.month_navigation_next;
        android.view.View view4 = view.findViewById(value3);
        this.monthNext = view4;
        Object object3 = com.google.android.material.datepicker.MaterialCalendar.NAVIGATION_NEXT_TAG;
        view4.setTag(object3);
        int value4 = com.google.android.material.R.id.mtrl_calendar_year_selector_frame;
        android.view.View view5 = view.findViewById(value4);
        this.yearFrame = view5;
        int value5 = com.google.android.material.R.id.mtrl_calendar_day_selector_frame;
        android.view.View view6 = view.findViewById(value5);
        this.dayFrame = view6;
        com.google.android.material.datepicker.MaterialCalendar$CalendarSelector calendarSelector = com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.DAY;
        this.setSelector(calendarSelector);
        com.google.android.material.datepicker.Month month = this.current;
        String text = month.getLongName();
        ((android.widget.TextView) materialButton).setText((CharSequence) text);
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.recyclerView;
        com.google.android.material.datepicker.MaterialCalendar$7 item2 = new com.google.android.material.datepicker.MaterialCalendar$7(this, monthsPagerAdapter, materialButton);
        recyclerView2.addOnScrollListener((androidx.recyclerview.widget.RecyclerView$OnScrollListener) item2);
        com.google.android.material.datepicker.MaterialCalendar$8 item3 = new com.google.android.material.datepicker.MaterialCalendar$8(this);
        ((android.view.View) materialButton).setOnClickListener((android.view.View.OnClickListener) item3);
        android.view.View view7 = this.monthNext;
        com.google.android.material.datepicker.MaterialCalendar$9 item4 = new com.google.android.material.datepicker.MaterialCalendar$9(this, monthsPagerAdapter);
        view7.setOnClickListener((android.view.View.OnClickListener) item4);
        android.view.View view8 = this.monthPrev;
        com.google.android.material.datepicker.MaterialCalendar$10 item5 = new com.google.android.material.datepicker.MaterialCalendar$10(this, monthsPagerAdapter);
        view8.setOnClickListener((android.view.View.OnClickListener) item5);
    }

    private androidx.recyclerview.widget.RecyclerView$ItemDecoration createItemDecoration() {
        com.google.android.material.datepicker.MaterialCalendar$5 item = new com.google.android.material.datepicker.MaterialCalendar$5(this);
        return item;
    }

    public static int getDayHeight(android.content.Context context) {
        android.content.res.Resources resources = context.getResources();
        int value = com.google.android.material.R.dimen.mtrl_calendar_day_height;
        return resources.getDimensionPixelSize(value);
    }

    private static int getDialogPickerHeight(android.content.Context context) {
        android.content.res.Resources resources = context.getResources();
        int value = com.google.android.material.R.dimen.mtrl_calendar_navigation_height;
        int value2 = resources.getDimensionPixelSize(value);
        int value3 = com.google.android.material.R.dimen.mtrl_calendar_navigation_top_padding;
        int value4 = resources.getDimensionPixelOffset(value3);
        int value5 = (value2 + value4);
        int value6 = com.google.android.material.R.dimen.mtrl_calendar_navigation_bottom_padding;
        int value7 = resources.getDimensionPixelOffset(value6);
        int value8 = (value5 + value7);
        int value9 = com.google.android.material.R.dimen.mtrl_calendar_days_of_week_height;
        int value10 = resources.getDimensionPixelSize(value9);
        int value11 = com.google.android.material.datepicker.MonthAdapter.MAXIMUM_WEEKS;
        int value12 = com.google.android.material.R.dimen.mtrl_calendar_day_height;
        int value13 = resources.getDimensionPixelSize(value12);
        int value14 = (value13 * value11);
        int value15 = (value11 + -1);
        int value16 = com.google.android.material.R.dimen.mtrl_calendar_month_vertical_padding;
        int value17 = resources.getDimensionPixelOffset(value16);
        int value18 = (value15 * value17);
        int value19 = (value14 + value18);
        int value20 = com.google.android.material.R.dimen.mtrl_calendar_bottom_padding;
        int value21 = resources.getDimensionPixelOffset(value20);
        int value22 = (value8 + value10);
        int value23 = (value22 + value19);
        return (value23 + value21);
    }

    public static com.google.android.material.datepicker.MaterialCalendar newInstance(com.google.android.material.datepicker.DateSelector dateSelector, int value, com.google.android.material.datepicker.CalendarConstraints calendarConstraints) {
        return com.google.android.material.datepicker.MaterialCalendar.newInstance(dateSelector, value, calendarConstraints, (com.google.android.material.datepicker.DayViewDecorator) null);
    }

    public static com.google.android.material.datepicker.MaterialCalendar newInstance(com.google.android.material.datepicker.DateSelector dateSelector, int value, com.google.android.material.datepicker.CalendarConstraints calendarConstraints, com.google.android.material.datepicker.DayViewDecorator dayViewDecorator) {
        com.google.android.material.datepicker.MaterialCalendar materialCalendar = new com.google.android.material.datepicker.MaterialCalendar();
        android.os.Bundle bundle = new android.os.Bundle();
        ((android.os.BaseBundle) bundle).putInt("THEME_RES_ID_KEY", value);
        bundle.putParcelable("GRID_SELECTOR_KEY", (android.os.Parcelable) dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", (android.os.Parcelable) calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", (android.os.Parcelable) dayViewDecorator);
        com.google.android.material.datepicker.Month month = calendarConstraints.getOpenAt();
        bundle.putParcelable("CURRENT_MONTH_KEY", (android.os.Parcelable) month);
        ((androidx.fragment.app.Fragment) materialCalendar).setArguments(bundle);
        return materialCalendar;
    }

    private void postSmoothRecyclerViewScroll(int value) {
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.recyclerView;
        com.google.android.material.datepicker.MaterialCalendar$11 item = new com.google.android.material.datepicker.MaterialCalendar$11(this, value);
        ((android.view.View) recyclerView2).post((Runnable) item);
    }

    private void setUpForAccessibility() {
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.recyclerView;
        com.google.android.material.datepicker.MaterialCalendar$4 item = new com.google.android.material.datepicker.MaterialCalendar$4(this);
        androidx.core.view.ViewCompat.setAccessibilityDelegate((android.view.View) recyclerView2, (androidx.core.view.AccessibilityDelegateCompat) item);
    }

    public boolean addOnSelectionChangedListener(com.google.android.material.datepicker.OnSelectionChangedListener onSelectionChangedListener) {
        return super.addOnSelectionChangedListener(onSelectionChangedListener);
    }

    public com.google.android.material.datepicker.CalendarConstraints getCalendarConstraints() {
        return this.calendarConstraints;
    }

    public com.google.android.material.datepicker.CalendarStyle getCalendarStyle() {
        return this.calendarStyle;
    }

    public com.google.android.material.datepicker.Month getCurrentMonth() {
        return this.current;
    }

    public com.google.android.material.datepicker.DateSelector getDateSelector() {
        return this.dateSelector;
    }

    public androidx.recyclerview.widget.LinearLayoutManager getLayoutManager() {
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.recyclerView;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView2.getLayoutManager();
        return (androidx.recyclerview.widget.LinearLayoutManager) layoutManager;
    }

    public void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            int value = ((android.os.BaseBundle) bundle).getInt("THEME_RES_ID_KEY");
            this.themeResId = value;
            android.os.Parcelable parcelable = bundle.getParcelable("GRID_SELECTOR_KEY");
            com.google.android.material.datepicker.DateSelector dateSelector = (com.google.android.material.datepicker.DateSelector) parcelable;
            this.dateSelector = dateSelector;
            android.os.Parcelable parcelable2 = bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
            com.google.android.material.datepicker.CalendarConstraints calendarConstraints = (com.google.android.material.datepicker.CalendarConstraints) parcelable2;
            this.calendarConstraints = calendarConstraints;
            android.os.Parcelable parcelable3 = bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
            com.google.android.material.datepicker.DayViewDecorator dayViewDecorator = (com.google.android.material.datepicker.DayViewDecorator) parcelable3;
            this.dayViewDecorator = dayViewDecorator;
            android.os.Parcelable parcelable4 = bundle.getParcelable("CURRENT_MONTH_KEY");
            com.google.android.material.datepicker.Month month = (com.google.android.material.datepicker.Month) parcelable4;
            this.current = month;
            return;
        }
        android.os.Bundle bundle2 = this.getArguments();
        int value2 = ((android.os.BaseBundle) bundle2).getInt("THEME_RES_ID_KEY");
        this.themeResId = value2;
        android.os.Parcelable parcelable5 = bundle2.getParcelable("GRID_SELECTOR_KEY");
        com.google.android.material.datepicker.DateSelector dateSelector2 = (com.google.android.material.datepicker.DateSelector) parcelable5;
        this.dateSelector = dateSelector2;
        android.os.Parcelable parcelable6 = bundle2.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints2 = (com.google.android.material.datepicker.CalendarConstraints) parcelable6;
        this.calendarConstraints = calendarConstraints2;
        android.os.Parcelable parcelable7 = bundle2.getParcelable("DAY_VIEW_DECORATOR_KEY");
        com.google.android.material.datepicker.DayViewDecorator dayViewDecorator2 = (com.google.android.material.datepicker.DayViewDecorator) parcelable7;
        this.dayViewDecorator = dayViewDecorator2;
        android.os.Parcelable parcelable8 = bundle2.getParcelable("CURRENT_MONTH_KEY");
        com.google.android.material.datepicker.Month month2 = (com.google.android.material.datepicker.Month) parcelable8;
        this.current = month2;
    }

    public android.view.View onCreateView(android.view.LayoutInflater layoutInflater, android.view.ViewGroup viewGroup, android.os.Bundle bundle) {
        android.content.Context context = this.getContext();
        int value = this.themeResId;
        android.view.ContextThemeWrapper contextThemeWrapper = new android.view.ContextThemeWrapper(context, value);
        com.google.android.material.datepicker.CalendarStyle calendarStyle = new com.google.android.material.datepicker.CalendarStyle((android.content.Context) contextThemeWrapper);
        this.calendarStyle = calendarStyle;
        android.view.LayoutInflater layoutInflater2 = layoutInflater.cloneInContext((android.content.Context) contextThemeWrapper);
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints2 = this.calendarConstraints;
        com.google.android.material.datepicker.Month month = calendarConstraints2.getStart();
        boolean flag = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
        if (!flag) {
            int value2 = com.google.android.material.R.layout.mtrl_calendar_horizontal;
            android.view.View view = layoutInflater2.inflate(value2, viewGroup, false);
            android.content.Context context2 = this.requireContext();
            int value3 = com.google.android.material.datepicker.MaterialCalendar.getDialogPickerHeight(context2);
            view.setMinimumHeight(value3);
            int value4 = com.google.android.material.R.id.mtrl_calendar_days_of_week;
            android.view.View view2 = view.findViewById(value4);
            android.widget.GridView gridView = (android.widget.GridView) view2;
            com.google.android.material.datepicker.MaterialCalendar$1 item = new com.google.android.material.datepicker.MaterialCalendar$1(this);
            androidx.core.view.ViewCompat.setAccessibilityDelegate((android.view.View) gridView, (androidx.core.view.AccessibilityDelegateCompat) item);
            com.google.android.material.datepicker.CalendarConstraints calendarConstraints3 = this.calendarConstraints;
            int value5 = calendarConstraints3.getFirstDayOfWeek();
            if (value5 <= 0) {
                com.google.android.material.datepicker.DaysOfWeekAdapter daysOfWeekAdapter = new com.google.android.material.datepicker.DaysOfWeekAdapter();
                gridView.setAdapter((android.widget.ListAdapter) daysOfWeekAdapter);
                int value6 = month.daysInWeek;
                gridView.setNumColumns(value6);
                ((android.view.View) gridView).setEnabled(false);
                int value7 = com.google.android.material.R.id.mtrl_calendar_months;
                android.view.View view3 = view.findViewById(value7);
                androidx.recyclerview.widget.RecyclerView recyclerView = (androidx.recyclerview.widget.RecyclerView) view3;
                this.recyclerView = recyclerView;
                android.content.Context context3 = this.getContext();
                com.google.android.material.datepicker.MaterialCalendar$2 item2 = new com.google.android.material.datepicker.MaterialCalendar$2(this, context3, 0, false, 0);
                androidx.recyclerview.widget.RecyclerView recyclerView2 = this.recyclerView;
                recyclerView2.setLayoutManager((androidx.recyclerview.widget.RecyclerView$LayoutManager) item2);
                androidx.recyclerview.widget.RecyclerView recyclerView3 = this.recyclerView;
                Object object = com.google.android.material.datepicker.MaterialCalendar.MONTHS_VIEW_GROUP_TAG;
                ((android.view.View) recyclerView3).setTag(object);
                com.google.android.material.datepicker.DateSelector dateSelector2 = this.dateSelector;
                com.google.android.material.datepicker.CalendarConstraints calendarConstraints4 = this.calendarConstraints;
                com.google.android.material.datepicker.DayViewDecorator dayViewDecorator2 = this.dayViewDecorator;
                com.google.android.material.datepicker.MaterialCalendar$3 item3 = new com.google.android.material.datepicker.MaterialCalendar$3(this);
                com.google.android.material.datepicker.MonthsPagerAdapter monthsPagerAdapter = new com.google.android.material.datepicker.MonthsPagerAdapter((android.content.Context) contextThemeWrapper, dateSelector2, calendarConstraints4, dayViewDecorator2, (com.google.android.material.datepicker.MaterialCalendar$OnDayClickListener) item3);
                androidx.recyclerview.widget.RecyclerView recyclerView4 = this.recyclerView;
                recyclerView4.setAdapter((androidx.recyclerview.widget.RecyclerView$Adapter) monthsPagerAdapter);
                android.content.res.Resources resources = contextThemeWrapper.getResources();
                int value8 = com.google.android.material.R.integer.mtrl_calendar_year_selector_span;
                int value9 = resources.getInteger(value8);
                int value10 = com.google.android.material.R.id.mtrl_calendar_year_selector_frame;
                android.view.View view4 = view.findViewById(value10);
                androidx.recyclerview.widget.RecyclerView recyclerView5 = (androidx.recyclerview.widget.RecyclerView) view4;
                this.yearSelector = recyclerView5;
                if (recyclerView5 == null) {
                    int value11 = com.google.android.material.R.id.month_navigation_fragment_toggle;
                    android.view.View view5 = view.findViewById(value11);
                    if (view5 == null) {
                        boolean flag2 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
                        if (flag2) {
                            androidx.recyclerview.widget.RecyclerView recyclerView6 = this.recyclerView;
                            com.google.android.material.datepicker.Month month2 = this.current;
                            int value12 = monthsPagerAdapter.getPosition(month2);
                            recyclerView6.scrollToPosition(value12);
                            this.setUpForAccessibility();
                            return view;
                        }
                        androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper = new androidx.recyclerview.widget.PagerSnapHelper();
                        androidx.recyclerview.widget.RecyclerView recyclerView7 = this.recyclerView;
                        ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper).attachToRecyclerView(recyclerView7);
                        androidx.recyclerview.widget.RecyclerView recyclerView8 = this.recyclerView;
                        com.google.android.material.datepicker.Month month3 = this.current;
                        int value13 = monthsPagerAdapter.getPosition(month3);
                        recyclerView8.scrollToPosition(value13);
                        this.setUpForAccessibility();
                        return view;
                    }
                    this.addActionsToMonthNavigation(view, monthsPagerAdapter);
                    boolean flag3 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
                    if (flag3) {
                        androidx.recyclerview.widget.RecyclerView recyclerView9 = this.recyclerView;
                        com.google.android.material.datepicker.Month month4 = this.current;
                        int value14 = monthsPagerAdapter.getPosition(month4);
                        recyclerView9.scrollToPosition(value14);
                        this.setUpForAccessibility();
                        return view;
                    }
                    androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper2 = new androidx.recyclerview.widget.PagerSnapHelper();
                    androidx.recyclerview.widget.RecyclerView recyclerView10 = this.recyclerView;
                    ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper2).attachToRecyclerView(recyclerView10);
                    androidx.recyclerview.widget.RecyclerView recyclerView11 = this.recyclerView;
                    com.google.android.material.datepicker.Month month5 = this.current;
                    int value15 = monthsPagerAdapter.getPosition(month5);
                    recyclerView11.scrollToPosition(value15);
                    this.setUpForAccessibility();
                    return view;
                }
                recyclerView5.setHasFixedSize(true);
                androidx.recyclerview.widget.RecyclerView recyclerView12 = this.yearSelector;
                androidx.recyclerview.widget.GridLayoutManager gridLayoutManager = new androidx.recyclerview.widget.GridLayoutManager((android.content.Context) contextThemeWrapper, value9, 1, false);
                recyclerView12.setLayoutManager((androidx.recyclerview.widget.RecyclerView$LayoutManager) gridLayoutManager);
                androidx.recyclerview.widget.RecyclerView recyclerView13 = this.yearSelector;
                com.google.android.material.datepicker.YearGridAdapter yearGridAdapter = new com.google.android.material.datepicker.YearGridAdapter(this);
                recyclerView13.setAdapter((androidx.recyclerview.widget.RecyclerView$Adapter) yearGridAdapter);
                androidx.recyclerview.widget.RecyclerView recyclerView14 = this.yearSelector;
                androidx.recyclerview.widget.RecyclerView$ItemDecoration itemDecoration = this.createItemDecoration();
                recyclerView14.addItemDecoration(itemDecoration);
                int value16 = com.google.android.material.R.id.month_navigation_fragment_toggle;
                android.view.View view6 = view.findViewById(value16);
                if (view6 == null) {
                    boolean flag4 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
                    if (flag4) {
                        androidx.recyclerview.widget.RecyclerView recyclerView15 = this.recyclerView;
                        com.google.android.material.datepicker.Month month6 = this.current;
                        int value17 = monthsPagerAdapter.getPosition(month6);
                        recyclerView15.scrollToPosition(value17);
                        this.setUpForAccessibility();
                        return view;
                    }
                    androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper3 = new androidx.recyclerview.widget.PagerSnapHelper();
                    androidx.recyclerview.widget.RecyclerView recyclerView16 = this.recyclerView;
                    ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper3).attachToRecyclerView(recyclerView16);
                    androidx.recyclerview.widget.RecyclerView recyclerView17 = this.recyclerView;
                    com.google.android.material.datepicker.Month month7 = this.current;
                    int value18 = monthsPagerAdapter.getPosition(month7);
                    recyclerView17.scrollToPosition(value18);
                    this.setUpForAccessibility();
                    return view;
                }
                this.addActionsToMonthNavigation(view, monthsPagerAdapter);
                boolean flag5 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
                if (flag5) {
                    androidx.recyclerview.widget.RecyclerView recyclerView18 = this.recyclerView;
                    com.google.android.material.datepicker.Month month8 = this.current;
                    int value19 = monthsPagerAdapter.getPosition(month8);
                    recyclerView18.scrollToPosition(value19);
                    this.setUpForAccessibility();
                    return view;
                }
                androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper4 = new androidx.recyclerview.widget.PagerSnapHelper();
                androidx.recyclerview.widget.RecyclerView recyclerView19 = this.recyclerView;
                ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper4).attachToRecyclerView(recyclerView19);
                androidx.recyclerview.widget.RecyclerView recyclerView20 = this.recyclerView;
                com.google.android.material.datepicker.Month month9 = this.current;
                int value20 = monthsPagerAdapter.getPosition(month9);
                recyclerView20.scrollToPosition(value20);
                this.setUpForAccessibility();
                return view;
            }
            com.google.android.material.datepicker.DaysOfWeekAdapter daysOfWeekAdapter2 = new com.google.android.material.datepicker.DaysOfWeekAdapter(value5);
            gridView.setAdapter((android.widget.ListAdapter) daysOfWeekAdapter2);
            int value21 = month.daysInWeek;
            gridView.setNumColumns(value21);
            ((android.view.View) gridView).setEnabled(false);
            int value22 = com.google.android.material.R.id.mtrl_calendar_months;
            android.view.View view7 = view.findViewById(value22);
            androidx.recyclerview.widget.RecyclerView recyclerView21 = (androidx.recyclerview.widget.RecyclerView) view7;
            this.recyclerView = recyclerView21;
            android.content.Context context4 = this.getContext();
            com.google.android.material.datepicker.MaterialCalendar$2 item4 = new com.google.android.material.datepicker.MaterialCalendar$2(this, context4, 0, false, 0);
            androidx.recyclerview.widget.RecyclerView recyclerView22 = this.recyclerView;
            recyclerView22.setLayoutManager((androidx.recyclerview.widget.RecyclerView$LayoutManager) item4);
            androidx.recyclerview.widget.RecyclerView recyclerView23 = this.recyclerView;
            Object object2 = com.google.android.material.datepicker.MaterialCalendar.MONTHS_VIEW_GROUP_TAG;
            ((android.view.View) recyclerView23).setTag(object2);
            com.google.android.material.datepicker.DateSelector dateSelector3 = this.dateSelector;
            com.google.android.material.datepicker.CalendarConstraints calendarConstraints5 = this.calendarConstraints;
            com.google.android.material.datepicker.DayViewDecorator dayViewDecorator3 = this.dayViewDecorator;
            com.google.android.material.datepicker.MaterialCalendar$3 item5 = new com.google.android.material.datepicker.MaterialCalendar$3(this);
            com.google.android.material.datepicker.MonthsPagerAdapter monthsPagerAdapter2 = new com.google.android.material.datepicker.MonthsPagerAdapter((android.content.Context) contextThemeWrapper, dateSelector3, calendarConstraints5, dayViewDecorator3, (com.google.android.material.datepicker.MaterialCalendar$OnDayClickListener) item5);
            androidx.recyclerview.widget.RecyclerView recyclerView24 = this.recyclerView;
            recyclerView24.setAdapter((androidx.recyclerview.widget.RecyclerView$Adapter) monthsPagerAdapter2);
            android.content.res.Resources resources2 = contextThemeWrapper.getResources();
            int value23 = com.google.android.material.R.integer.mtrl_calendar_year_selector_span;
            int value24 = resources2.getInteger(value23);
            int value25 = com.google.android.material.R.id.mtrl_calendar_year_selector_frame;
            android.view.View view8 = view.findViewById(value25);
            androidx.recyclerview.widget.RecyclerView recyclerView25 = (androidx.recyclerview.widget.RecyclerView) view8;
            this.yearSelector = recyclerView25;
            if (recyclerView25 == null) {
                int value26 = com.google.android.material.R.id.month_navigation_fragment_toggle;
                android.view.View view9 = view.findViewById(value26);
                if (view9 == null) {
                    boolean flag6 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
                    if (flag6) {
                        androidx.recyclerview.widget.RecyclerView recyclerView26 = this.recyclerView;
                        com.google.android.material.datepicker.Month month10 = this.current;
                        int value27 = monthsPagerAdapter2.getPosition(month10);
                        recyclerView26.scrollToPosition(value27);
                        this.setUpForAccessibility();
                        return view;
                    }
                    androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper5 = new androidx.recyclerview.widget.PagerSnapHelper();
                    androidx.recyclerview.widget.RecyclerView recyclerView27 = this.recyclerView;
                    ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper5).attachToRecyclerView(recyclerView27);
                    androidx.recyclerview.widget.RecyclerView recyclerView28 = this.recyclerView;
                    com.google.android.material.datepicker.Month month11 = this.current;
                    int value28 = monthsPagerAdapter2.getPosition(month11);
                    recyclerView28.scrollToPosition(value28);
                    this.setUpForAccessibility();
                    return view;
                }
                this.addActionsToMonthNavigation(view, monthsPagerAdapter2);
                boolean flag7 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
                if (flag7) {
                    androidx.recyclerview.widget.RecyclerView recyclerView29 = this.recyclerView;
                    com.google.android.material.datepicker.Month month12 = this.current;
                    int value29 = monthsPagerAdapter2.getPosition(month12);
                    recyclerView29.scrollToPosition(value29);
                    this.setUpForAccessibility();
                    return view;
                }
                androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper6 = new androidx.recyclerview.widget.PagerSnapHelper();
                androidx.recyclerview.widget.RecyclerView recyclerView30 = this.recyclerView;
                ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper6).attachToRecyclerView(recyclerView30);
                androidx.recyclerview.widget.RecyclerView recyclerView31 = this.recyclerView;
                com.google.android.material.datepicker.Month month13 = this.current;
                int value30 = monthsPagerAdapter2.getPosition(month13);
                recyclerView31.scrollToPosition(value30);
                this.setUpForAccessibility();
                return view;
            }
            recyclerView25.setHasFixedSize(true);
            androidx.recyclerview.widget.RecyclerView recyclerView32 = this.yearSelector;
            androidx.recyclerview.widget.GridLayoutManager gridLayoutManager2 = new androidx.recyclerview.widget.GridLayoutManager((android.content.Context) contextThemeWrapper, value24, 1, false);
            recyclerView32.setLayoutManager((androidx.recyclerview.widget.RecyclerView$LayoutManager) gridLayoutManager2);
            androidx.recyclerview.widget.RecyclerView recyclerView33 = this.yearSelector;
            com.google.android.material.datepicker.YearGridAdapter yearGridAdapter2 = new com.google.android.material.datepicker.YearGridAdapter(this);
            recyclerView33.setAdapter((androidx.recyclerview.widget.RecyclerView$Adapter) yearGridAdapter2);
            androidx.recyclerview.widget.RecyclerView recyclerView34 = this.yearSelector;
            androidx.recyclerview.widget.RecyclerView$ItemDecoration itemDecoration2 = this.createItemDecoration();
            recyclerView34.addItemDecoration(itemDecoration2);
            int value31 = com.google.android.material.R.id.month_navigation_fragment_toggle;
            android.view.View view10 = view.findViewById(value31);
            if (view10 == null) {
                boolean flag8 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
                if (flag8) {
                    androidx.recyclerview.widget.RecyclerView recyclerView35 = this.recyclerView;
                    com.google.android.material.datepicker.Month month14 = this.current;
                    int value32 = monthsPagerAdapter2.getPosition(month14);
                    recyclerView35.scrollToPosition(value32);
                    this.setUpForAccessibility();
                    return view;
                }
                androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper7 = new androidx.recyclerview.widget.PagerSnapHelper();
                androidx.recyclerview.widget.RecyclerView recyclerView36 = this.recyclerView;
                ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper7).attachToRecyclerView(recyclerView36);
                androidx.recyclerview.widget.RecyclerView recyclerView37 = this.recyclerView;
                com.google.android.material.datepicker.Month month15 = this.current;
                int value33 = monthsPagerAdapter2.getPosition(month15);
                recyclerView37.scrollToPosition(value33);
                this.setUpForAccessibility();
                return view;
            }
            this.addActionsToMonthNavigation(view, monthsPagerAdapter2);
            boolean flag9 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
            if (flag9) {
                androidx.recyclerview.widget.RecyclerView recyclerView38 = this.recyclerView;
                com.google.android.material.datepicker.Month month16 = this.current;
                int value34 = monthsPagerAdapter2.getPosition(month16);
                recyclerView38.scrollToPosition(value34);
                this.setUpForAccessibility();
                return view;
            }
            androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper8 = new androidx.recyclerview.widget.PagerSnapHelper();
            androidx.recyclerview.widget.RecyclerView recyclerView39 = this.recyclerView;
            ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper8).attachToRecyclerView(recyclerView39);
            androidx.recyclerview.widget.RecyclerView recyclerView40 = this.recyclerView;
            com.google.android.material.datepicker.Month month17 = this.current;
            int value35 = monthsPagerAdapter2.getPosition(month17);
            recyclerView40.scrollToPosition(value35);
            this.setUpForAccessibility();
            return view;
        }
        int value36 = com.google.android.material.R.layout.mtrl_calendar_vertical;
        android.view.View view11 = layoutInflater2.inflate(value36, viewGroup, false);
        android.content.Context context5 = this.requireContext();
        int value37 = com.google.android.material.datepicker.MaterialCalendar.getDialogPickerHeight(context5);
        view11.setMinimumHeight(value37);
        int value38 = com.google.android.material.R.id.mtrl_calendar_days_of_week;
        android.view.View view12 = view11.findViewById(value38);
        android.widget.GridView gridView2 = (android.widget.GridView) view12;
        com.google.android.material.datepicker.MaterialCalendar$1 item6 = new com.google.android.material.datepicker.MaterialCalendar$1(this);
        androidx.core.view.ViewCompat.setAccessibilityDelegate((android.view.View) gridView2, (androidx.core.view.AccessibilityDelegateCompat) item6);
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints6 = this.calendarConstraints;
        int value39 = calendarConstraints6.getFirstDayOfWeek();
        if (value39 <= 0) {
            com.google.android.material.datepicker.DaysOfWeekAdapter daysOfWeekAdapter3 = new com.google.android.material.datepicker.DaysOfWeekAdapter();
            gridView2.setAdapter((android.widget.ListAdapter) daysOfWeekAdapter3);
            int value40 = month.daysInWeek;
            gridView2.setNumColumns(value40);
            ((android.view.View) gridView2).setEnabled(false);
            int value41 = com.google.android.material.R.id.mtrl_calendar_months;
            android.view.View view13 = view11.findViewById(value41);
            androidx.recyclerview.widget.RecyclerView recyclerView41 = (androidx.recyclerview.widget.RecyclerView) view13;
            this.recyclerView = recyclerView41;
            android.content.Context context6 = this.getContext();
            com.google.android.material.datepicker.MaterialCalendar$2 item7 = new com.google.android.material.datepicker.MaterialCalendar$2(this, context6, 1, false, 1);
            androidx.recyclerview.widget.RecyclerView recyclerView42 = this.recyclerView;
            recyclerView42.setLayoutManager((androidx.recyclerview.widget.RecyclerView$LayoutManager) item7);
            androidx.recyclerview.widget.RecyclerView recyclerView43 = this.recyclerView;
            Object object3 = com.google.android.material.datepicker.MaterialCalendar.MONTHS_VIEW_GROUP_TAG;
            ((android.view.View) recyclerView43).setTag(object3);
            com.google.android.material.datepicker.DateSelector dateSelector4 = this.dateSelector;
            com.google.android.material.datepicker.CalendarConstraints calendarConstraints7 = this.calendarConstraints;
            com.google.android.material.datepicker.DayViewDecorator dayViewDecorator4 = this.dayViewDecorator;
            com.google.android.material.datepicker.MaterialCalendar$3 item8 = new com.google.android.material.datepicker.MaterialCalendar$3(this);
            com.google.android.material.datepicker.MonthsPagerAdapter monthsPagerAdapter3 = new com.google.android.material.datepicker.MonthsPagerAdapter((android.content.Context) contextThemeWrapper, dateSelector4, calendarConstraints7, dayViewDecorator4, (com.google.android.material.datepicker.MaterialCalendar$OnDayClickListener) item8);
            androidx.recyclerview.widget.RecyclerView recyclerView44 = this.recyclerView;
            recyclerView44.setAdapter((androidx.recyclerview.widget.RecyclerView$Adapter) monthsPagerAdapter3);
            android.content.res.Resources resources3 = contextThemeWrapper.getResources();
            int value42 = com.google.android.material.R.integer.mtrl_calendar_year_selector_span;
            int value43 = resources3.getInteger(value42);
            int value44 = com.google.android.material.R.id.mtrl_calendar_year_selector_frame;
            android.view.View view14 = view11.findViewById(value44);
            androidx.recyclerview.widget.RecyclerView recyclerView45 = (androidx.recyclerview.widget.RecyclerView) view14;
            this.yearSelector = recyclerView45;
            if (recyclerView45 == null) {
                int value45 = com.google.android.material.R.id.month_navigation_fragment_toggle;
                android.view.View view15 = view11.findViewById(value45);
                if (view15 == null) {
                    boolean flag10 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
                    if (flag10) {
                        androidx.recyclerview.widget.RecyclerView recyclerView46 = this.recyclerView;
                        com.google.android.material.datepicker.Month month18 = this.current;
                        int value46 = monthsPagerAdapter3.getPosition(month18);
                        recyclerView46.scrollToPosition(value46);
                        this.setUpForAccessibility();
                        return view11;
                    }
                    androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper9 = new androidx.recyclerview.widget.PagerSnapHelper();
                    androidx.recyclerview.widget.RecyclerView recyclerView47 = this.recyclerView;
                    ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper9).attachToRecyclerView(recyclerView47);
                    androidx.recyclerview.widget.RecyclerView recyclerView48 = this.recyclerView;
                    com.google.android.material.datepicker.Month month19 = this.current;
                    int value47 = monthsPagerAdapter3.getPosition(month19);
                    recyclerView48.scrollToPosition(value47);
                    this.setUpForAccessibility();
                    return view11;
                }
                this.addActionsToMonthNavigation(view11, monthsPagerAdapter3);
                boolean flag11 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
                if (flag11) {
                    androidx.recyclerview.widget.RecyclerView recyclerView49 = this.recyclerView;
                    com.google.android.material.datepicker.Month month20 = this.current;
                    int value48 = monthsPagerAdapter3.getPosition(month20);
                    recyclerView49.scrollToPosition(value48);
                    this.setUpForAccessibility();
                    return view11;
                }
                androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper10 = new androidx.recyclerview.widget.PagerSnapHelper();
                androidx.recyclerview.widget.RecyclerView recyclerView50 = this.recyclerView;
                ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper10).attachToRecyclerView(recyclerView50);
                androidx.recyclerview.widget.RecyclerView recyclerView51 = this.recyclerView;
                com.google.android.material.datepicker.Month month21 = this.current;
                int value49 = monthsPagerAdapter3.getPosition(month21);
                recyclerView51.scrollToPosition(value49);
                this.setUpForAccessibility();
                return view11;
            }
            recyclerView45.setHasFixedSize(true);
            androidx.recyclerview.widget.RecyclerView recyclerView52 = this.yearSelector;
            androidx.recyclerview.widget.GridLayoutManager gridLayoutManager3 = new androidx.recyclerview.widget.GridLayoutManager((android.content.Context) contextThemeWrapper, value43, 1, false);
            recyclerView52.setLayoutManager((androidx.recyclerview.widget.RecyclerView$LayoutManager) gridLayoutManager3);
            androidx.recyclerview.widget.RecyclerView recyclerView53 = this.yearSelector;
            com.google.android.material.datepicker.YearGridAdapter yearGridAdapter3 = new com.google.android.material.datepicker.YearGridAdapter(this);
            recyclerView53.setAdapter((androidx.recyclerview.widget.RecyclerView$Adapter) yearGridAdapter3);
            androidx.recyclerview.widget.RecyclerView recyclerView54 = this.yearSelector;
            androidx.recyclerview.widget.RecyclerView$ItemDecoration itemDecoration3 = this.createItemDecoration();
            recyclerView54.addItemDecoration(itemDecoration3);
            int value50 = com.google.android.material.R.id.month_navigation_fragment_toggle;
            android.view.View view16 = view11.findViewById(value50);
            if (view16 == null) {
                boolean flag12 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
                if (flag12) {
                    androidx.recyclerview.widget.RecyclerView recyclerView55 = this.recyclerView;
                    com.google.android.material.datepicker.Month month22 = this.current;
                    int value51 = monthsPagerAdapter3.getPosition(month22);
                    recyclerView55.scrollToPosition(value51);
                    this.setUpForAccessibility();
                    return view11;
                }
                androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper11 = new androidx.recyclerview.widget.PagerSnapHelper();
                androidx.recyclerview.widget.RecyclerView recyclerView56 = this.recyclerView;
                ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper11).attachToRecyclerView(recyclerView56);
                androidx.recyclerview.widget.RecyclerView recyclerView57 = this.recyclerView;
                com.google.android.material.datepicker.Month month23 = this.current;
                int value52 = monthsPagerAdapter3.getPosition(month23);
                recyclerView57.scrollToPosition(value52);
                this.setUpForAccessibility();
                return view11;
            }
            this.addActionsToMonthNavigation(view11, monthsPagerAdapter3);
            boolean flag13 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
            if (flag13) {
                androidx.recyclerview.widget.RecyclerView recyclerView58 = this.recyclerView;
                com.google.android.material.datepicker.Month month24 = this.current;
                int value53 = monthsPagerAdapter3.getPosition(month24);
                recyclerView58.scrollToPosition(value53);
                this.setUpForAccessibility();
                return view11;
            }
            androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper12 = new androidx.recyclerview.widget.PagerSnapHelper();
            androidx.recyclerview.widget.RecyclerView recyclerView59 = this.recyclerView;
            ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper12).attachToRecyclerView(recyclerView59);
            androidx.recyclerview.widget.RecyclerView recyclerView60 = this.recyclerView;
            com.google.android.material.datepicker.Month month25 = this.current;
            int value54 = monthsPagerAdapter3.getPosition(month25);
            recyclerView60.scrollToPosition(value54);
            this.setUpForAccessibility();
            return view11;
        }
        com.google.android.material.datepicker.DaysOfWeekAdapter daysOfWeekAdapter4 = new com.google.android.material.datepicker.DaysOfWeekAdapter(value39);
        gridView2.setAdapter((android.widget.ListAdapter) daysOfWeekAdapter4);
        int value55 = month.daysInWeek;
        gridView2.setNumColumns(value55);
        ((android.view.View) gridView2).setEnabled(false);
        int value56 = com.google.android.material.R.id.mtrl_calendar_months;
        android.view.View view17 = view11.findViewById(value56);
        androidx.recyclerview.widget.RecyclerView recyclerView61 = (androidx.recyclerview.widget.RecyclerView) view17;
        this.recyclerView = recyclerView61;
        android.content.Context context7 = this.getContext();
        com.google.android.material.datepicker.MaterialCalendar$2 item9 = new com.google.android.material.datepicker.MaterialCalendar$2(this, context7, 1, false, 1);
        androidx.recyclerview.widget.RecyclerView recyclerView62 = this.recyclerView;
        recyclerView62.setLayoutManager((androidx.recyclerview.widget.RecyclerView$LayoutManager) item9);
        androidx.recyclerview.widget.RecyclerView recyclerView63 = this.recyclerView;
        Object object4 = com.google.android.material.datepicker.MaterialCalendar.MONTHS_VIEW_GROUP_TAG;
        ((android.view.View) recyclerView63).setTag(object4);
        com.google.android.material.datepicker.DateSelector dateSelector5 = this.dateSelector;
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints8 = this.calendarConstraints;
        com.google.android.material.datepicker.DayViewDecorator dayViewDecorator5 = this.dayViewDecorator;
        com.google.android.material.datepicker.MaterialCalendar$3 item10 = new com.google.android.material.datepicker.MaterialCalendar$3(this);
        com.google.android.material.datepicker.MonthsPagerAdapter monthsPagerAdapter4 = new com.google.android.material.datepicker.MonthsPagerAdapter((android.content.Context) contextThemeWrapper, dateSelector5, calendarConstraints8, dayViewDecorator5, (com.google.android.material.datepicker.MaterialCalendar$OnDayClickListener) item10);
        androidx.recyclerview.widget.RecyclerView recyclerView64 = this.recyclerView;
        recyclerView64.setAdapter((androidx.recyclerview.widget.RecyclerView$Adapter) monthsPagerAdapter4);
        android.content.res.Resources resources4 = contextThemeWrapper.getResources();
        int value57 = com.google.android.material.R.integer.mtrl_calendar_year_selector_span;
        int value58 = resources4.getInteger(value57);
        int value59 = com.google.android.material.R.id.mtrl_calendar_year_selector_frame;
        android.view.View view18 = view11.findViewById(value59);
        androidx.recyclerview.widget.RecyclerView recyclerView65 = (androidx.recyclerview.widget.RecyclerView) view18;
        this.yearSelector = recyclerView65;
        if (recyclerView65 == null) {
            int value60 = com.google.android.material.R.id.month_navigation_fragment_toggle;
            android.view.View view19 = view11.findViewById(value60);
            if (view19 == null) {
                boolean flag14 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
                if (flag14) {
                    androidx.recyclerview.widget.RecyclerView recyclerView66 = this.recyclerView;
                    com.google.android.material.datepicker.Month month26 = this.current;
                    int value61 = monthsPagerAdapter4.getPosition(month26);
                    recyclerView66.scrollToPosition(value61);
                    this.setUpForAccessibility();
                    return view11;
                }
                androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper13 = new androidx.recyclerview.widget.PagerSnapHelper();
                androidx.recyclerview.widget.RecyclerView recyclerView67 = this.recyclerView;
                ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper13).attachToRecyclerView(recyclerView67);
                androidx.recyclerview.widget.RecyclerView recyclerView68 = this.recyclerView;
                com.google.android.material.datepicker.Month month27 = this.current;
                int value62 = monthsPagerAdapter4.getPosition(month27);
                recyclerView68.scrollToPosition(value62);
                this.setUpForAccessibility();
                return view11;
            }
            this.addActionsToMonthNavigation(view11, monthsPagerAdapter4);
            boolean flag15 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
            if (flag15) {
                androidx.recyclerview.widget.RecyclerView recyclerView69 = this.recyclerView;
                com.google.android.material.datepicker.Month month28 = this.current;
                int value63 = monthsPagerAdapter4.getPosition(month28);
                recyclerView69.scrollToPosition(value63);
                this.setUpForAccessibility();
                return view11;
            }
            androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper14 = new androidx.recyclerview.widget.PagerSnapHelper();
            androidx.recyclerview.widget.RecyclerView recyclerView70 = this.recyclerView;
            ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper14).attachToRecyclerView(recyclerView70);
            androidx.recyclerview.widget.RecyclerView recyclerView71 = this.recyclerView;
            com.google.android.material.datepicker.Month month29 = this.current;
            int value64 = monthsPagerAdapter4.getPosition(month29);
            recyclerView71.scrollToPosition(value64);
            this.setUpForAccessibility();
            return view11;
        }
        recyclerView65.setHasFixedSize(true);
        androidx.recyclerview.widget.RecyclerView recyclerView72 = this.yearSelector;
        androidx.recyclerview.widget.GridLayoutManager gridLayoutManager4 = new androidx.recyclerview.widget.GridLayoutManager((android.content.Context) contextThemeWrapper, value58, 1, false);
        recyclerView72.setLayoutManager((androidx.recyclerview.widget.RecyclerView$LayoutManager) gridLayoutManager4);
        androidx.recyclerview.widget.RecyclerView recyclerView73 = this.yearSelector;
        com.google.android.material.datepicker.YearGridAdapter yearGridAdapter4 = new com.google.android.material.datepicker.YearGridAdapter(this);
        recyclerView73.setAdapter((androidx.recyclerview.widget.RecyclerView$Adapter) yearGridAdapter4);
        androidx.recyclerview.widget.RecyclerView recyclerView74 = this.yearSelector;
        androidx.recyclerview.widget.RecyclerView$ItemDecoration itemDecoration4 = this.createItemDecoration();
        recyclerView74.addItemDecoration(itemDecoration4);
        int value65 = com.google.android.material.R.id.month_navigation_fragment_toggle;
        android.view.View view20 = view11.findViewById(value65);
        if (view20 == null) {
            boolean flag16 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
            if (flag16) {
                androidx.recyclerview.widget.RecyclerView recyclerView75 = this.recyclerView;
                com.google.android.material.datepicker.Month month30 = this.current;
                int value66 = monthsPagerAdapter4.getPosition(month30);
                recyclerView75.scrollToPosition(value66);
                this.setUpForAccessibility();
                return view11;
            }
            androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper15 = new androidx.recyclerview.widget.PagerSnapHelper();
            androidx.recyclerview.widget.RecyclerView recyclerView76 = this.recyclerView;
            ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper15).attachToRecyclerView(recyclerView76);
            androidx.recyclerview.widget.RecyclerView recyclerView77 = this.recyclerView;
            com.google.android.material.datepicker.Month month31 = this.current;
            int value67 = monthsPagerAdapter4.getPosition(month31);
            recyclerView77.scrollToPosition(value67);
            this.setUpForAccessibility();
            return view11;
        }
        this.addActionsToMonthNavigation(view11, monthsPagerAdapter4);
        boolean flag17 = com.google.android.material.datepicker.MaterialDatePicker.isFullscreen((android.content.Context) contextThemeWrapper);
        if (flag17) {
            androidx.recyclerview.widget.RecyclerView recyclerView78 = this.recyclerView;
            com.google.android.material.datepicker.Month month32 = this.current;
            int value68 = monthsPagerAdapter4.getPosition(month32);
            recyclerView78.scrollToPosition(value68);
            this.setUpForAccessibility();
            return view11;
        }
        androidx.recyclerview.widget.PagerSnapHelper pagerSnapHelper16 = new androidx.recyclerview.widget.PagerSnapHelper();
        androidx.recyclerview.widget.RecyclerView recyclerView79 = this.recyclerView;
        ((androidx.recyclerview.widget.SnapHelper) pagerSnapHelper16).attachToRecyclerView(recyclerView79);
        androidx.recyclerview.widget.RecyclerView recyclerView80 = this.recyclerView;
        com.google.android.material.datepicker.Month month33 = this.current;
        int value69 = monthsPagerAdapter4.getPosition(month33);
        recyclerView80.scrollToPosition(value69);
        this.setUpForAccessibility();
        return view11;
    }

    public void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        int value = this.themeResId;
        ((android.os.BaseBundle) bundle).putInt("THEME_RES_ID_KEY", value);
        com.google.android.material.datepicker.DateSelector dateSelector2 = this.dateSelector;
        bundle.putParcelable("GRID_SELECTOR_KEY", (android.os.Parcelable) dateSelector2);
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints2 = this.calendarConstraints;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", (android.os.Parcelable) calendarConstraints2);
        com.google.android.material.datepicker.DayViewDecorator dayViewDecorator2 = this.dayViewDecorator;
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", (android.os.Parcelable) dayViewDecorator2);
        com.google.android.material.datepicker.Month month = this.current;
        bundle.putParcelable("CURRENT_MONTH_KEY", (android.os.Parcelable) month);
    }

    public void setCurrentMonth(com.google.android.material.datepicker.Month month) {
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.recyclerView;
        androidx.recyclerview.widget.RecyclerView$Adapter adapter = recyclerView2.getAdapter();
        com.google.android.material.datepicker.MonthsPagerAdapter monthsPagerAdapter = (com.google.android.material.datepicker.MonthsPagerAdapter) adapter;
        int value = monthsPagerAdapter.getPosition(month);
        com.google.android.material.datepicker.Month month2 = this.current;
        int value2 = monthsPagerAdapter.getPosition(month2);
        int value3 = (value - value2);
        int value4 = Math.abs(value3);
        if (value4 <= 3) {
            if (value3 <= 0) {
                this.current = month;
                if (0 == 0) {
                    if (0 == 0) {
                        this.postSmoothRecyclerViewScroll(value);
                        return;
                    }
                    androidx.recyclerview.widget.RecyclerView recyclerView3 = this.recyclerView;
                    int value5 = (value + 3);
                    recyclerView3.scrollToPosition(value5);
                    this.postSmoothRecyclerViewScroll(value);
                    return;
                }
                if (0 == 0) {
                    if (0 == 0) {
                        this.postSmoothRecyclerViewScroll(value);
                        return;
                    }
                    androidx.recyclerview.widget.RecyclerView recyclerView4 = this.recyclerView;
                    int value6 = (value + 3);
                    recyclerView4.scrollToPosition(value6);
                    this.postSmoothRecyclerViewScroll(value);
                    return;
                }
                androidx.recyclerview.widget.RecyclerView recyclerView5 = this.recyclerView;
                int value7 = (value + -3);
                recyclerView5.scrollToPosition(value7);
                this.postSmoothRecyclerViewScroll(value);
                return;
            }
            this.current = month;
            if (0 == 0) {
                if (0 == 0) {
                    this.postSmoothRecyclerViewScroll(value);
                    return;
                }
                androidx.recyclerview.widget.RecyclerView recyclerView6 = this.recyclerView;
                int value8 = (value + 3);
                recyclerView6.scrollToPosition(value8);
                this.postSmoothRecyclerViewScroll(value);
                return;
            }
            if (1 == 0) {
                if (0 == 0) {
                    this.postSmoothRecyclerViewScroll(value);
                    return;
                }
                androidx.recyclerview.widget.RecyclerView recyclerView7 = this.recyclerView;
                int value9 = (value + 3);
                recyclerView7.scrollToPosition(value9);
                this.postSmoothRecyclerViewScroll(value);
                return;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView8 = this.recyclerView;
            int value10 = (value + -3);
            recyclerView8.scrollToPosition(value10);
            this.postSmoothRecyclerViewScroll(value);
            return;
        }
        if (value3 <= 0) {
            this.current = month;
            if (1 == 0) {
                if (1 == 0) {
                    this.postSmoothRecyclerViewScroll(value);
                    return;
                }
                androidx.recyclerview.widget.RecyclerView recyclerView9 = this.recyclerView;
                int value11 = (value + 3);
                recyclerView9.scrollToPosition(value11);
                this.postSmoothRecyclerViewScroll(value);
                return;
            }
            if (0 == 0) {
                if (1 == 0) {
                    this.postSmoothRecyclerViewScroll(value);
                    return;
                }
                androidx.recyclerview.widget.RecyclerView recyclerView10 = this.recyclerView;
                int value12 = (value + 3);
                recyclerView10.scrollToPosition(value12);
                this.postSmoothRecyclerViewScroll(value);
                return;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView11 = this.recyclerView;
            int value13 = (value + -3);
            recyclerView11.scrollToPosition(value13);
            this.postSmoothRecyclerViewScroll(value);
            return;
        }
        this.current = month;
        if (1 == 0) {
            if (1 == 0) {
                this.postSmoothRecyclerViewScroll(value);
                return;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView12 = this.recyclerView;
            int value14 = (value + 3);
            recyclerView12.scrollToPosition(value14);
            this.postSmoothRecyclerViewScroll(value);
            return;
        }
        if (1 == 0) {
            if (1 == 0) {
                this.postSmoothRecyclerViewScroll(value);
                return;
            }
            androidx.recyclerview.widget.RecyclerView recyclerView13 = this.recyclerView;
            int value15 = (value + 3);
            recyclerView13.scrollToPosition(value15);
            this.postSmoothRecyclerViewScroll(value);
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView14 = this.recyclerView;
        int value16 = (value + -3);
        recyclerView14.scrollToPosition(value16);
        this.postSmoothRecyclerViewScroll(value);
    }

    public void setSelector(com.google.android.material.datepicker.MaterialCalendar$CalendarSelector calendarSelector) {
        this.calendarSelector = calendarSelector;
        com.google.android.material.datepicker.MaterialCalendar$CalendarSelector calendarSelector2 = com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.YEAR;
        if (calendarSelector != calendarSelector2) {
            com.google.android.material.datepicker.MaterialCalendar$CalendarSelector calendarSelector3 = com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.DAY;
            if (calendarSelector != calendarSelector3) {
                return;
            }
            android.view.View view = this.yearFrame;
            view.setVisibility(8);
            android.view.View view2 = this.dayFrame;
            view2.setVisibility(0);
            android.view.View view3 = this.monthPrev;
            view3.setVisibility(0);
            android.view.View view4 = this.monthNext;
            view4.setVisibility(0);
            com.google.android.material.datepicker.Month month = this.current;
            this.setCurrentMonth(month);
            return;
        }
        androidx.recyclerview.widget.RecyclerView recyclerView = this.yearSelector;
        androidx.recyclerview.widget.RecyclerView$LayoutManager layoutManager = recyclerView.getLayoutManager();
        androidx.recyclerview.widget.RecyclerView recyclerView2 = this.yearSelector;
        androidx.recyclerview.widget.RecyclerView$Adapter adapter = recyclerView2.getAdapter();
        com.google.android.material.datepicker.YearGridAdapter yearGridAdapter = (com.google.android.material.datepicker.YearGridAdapter) adapter;
        com.google.android.material.datepicker.Month month2 = this.current;
        int value = month2.year;
        int value2 = yearGridAdapter.getPositionForYear(value);
        layoutManager.scrollToPosition(value2);
        android.view.View view5 = this.yearFrame;
        view5.setVisibility(0);
        android.view.View view6 = this.dayFrame;
        view6.setVisibility(8);
        android.view.View view7 = this.monthPrev;
        view7.setVisibility(8);
        android.view.View view8 = this.monthNext;
        view8.setVisibility(8);
    }

    public void toggleVisibleSelector() {
        com.google.android.material.datepicker.MaterialCalendar$CalendarSelector calendarSelector2 = this.calendarSelector;
        com.google.android.material.datepicker.MaterialCalendar$CalendarSelector calendarSelector3 = com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.YEAR;
        if (calendarSelector2 != calendarSelector3) {
            com.google.android.material.datepicker.MaterialCalendar$CalendarSelector calendarSelector4 = com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.DAY;
            if (calendarSelector2 != calendarSelector4) {
                return;
            }
            this.setSelector(calendarSelector3);
            return;
        }
        com.google.android.material.datepicker.MaterialCalendar$CalendarSelector calendarSelector5 = com.google.android.material.datepicker.MaterialCalendar$CalendarSelector.DAY;
        this.setSelector(calendarSelector5);
    }
}
