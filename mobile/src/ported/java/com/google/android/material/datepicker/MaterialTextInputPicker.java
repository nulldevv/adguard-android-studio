package com.google.android.material.datepicker;

/** MaterialTextInputPicker.java */
public final class MaterialTextInputPicker extends com.google.android.material.datepicker.PickerFragment {
    private static final String CALENDAR_CONSTRAINTS_KEY = "CALENDAR_CONSTRAINTS_KEY";
    private static final String DATE_SELECTOR_KEY = "DATE_SELECTOR_KEY";
    private static final String THEME_RES_ID_KEY = "THEME_RES_ID_KEY";
    private com.google.android.material.datepicker.CalendarConstraints calendarConstraints;
    private com.google.android.material.datepicker.DateSelector dateSelector;
    private int themeResId;

    public MaterialTextInputPicker() {
        super();
    }

    public static com.google.android.material.datepicker.MaterialTextInputPicker newInstance(com.google.android.material.datepicker.DateSelector dateSelector, int value, com.google.android.material.datepicker.CalendarConstraints calendarConstraints) {
        com.google.android.material.datepicker.MaterialTextInputPicker materialTextInputPicker = new com.google.android.material.datepicker.MaterialTextInputPicker();
        android.os.Bundle bundle = new android.os.Bundle();
        ((android.os.BaseBundle) bundle).putInt("THEME_RES_ID_KEY", value);
        bundle.putParcelable("DATE_SELECTOR_KEY", (android.os.Parcelable) dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", (android.os.Parcelable) calendarConstraints);
        ((androidx.fragment.app.Fragment) materialTextInputPicker).setArguments(bundle);
        return materialTextInputPicker;
    }

    public com.google.android.material.datepicker.DateSelector getDateSelector() {
        com.google.android.material.datepicker.DateSelector dateSelector2 = this.dateSelector;
        if (dateSelector2 == null) {
            IllegalStateException illegalStateException = new IllegalStateException("dateSelector should not be null. Use MaterialTextInputPicker#newInstance() to create this fragment with a DateSelector, and call this method after the fragment has been created.");
            throw illegalStateException;
        }
        return dateSelector2;
    }

    public void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            int value = ((android.os.BaseBundle) bundle).getInt("THEME_RES_ID_KEY");
            this.themeResId = value;
            android.os.Parcelable parcelable = bundle.getParcelable("DATE_SELECTOR_KEY");
            com.google.android.material.datepicker.DateSelector dateSelector = (com.google.android.material.datepicker.DateSelector) parcelable;
            this.dateSelector = dateSelector;
            android.os.Parcelable parcelable2 = bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
            com.google.android.material.datepicker.CalendarConstraints calendarConstraints = (com.google.android.material.datepicker.CalendarConstraints) parcelable2;
            this.calendarConstraints = calendarConstraints;
            return;
        }
        android.os.Bundle bundle2 = this.getArguments();
        int value2 = ((android.os.BaseBundle) bundle2).getInt("THEME_RES_ID_KEY");
        this.themeResId = value2;
        android.os.Parcelable parcelable3 = bundle2.getParcelable("DATE_SELECTOR_KEY");
        com.google.android.material.datepicker.DateSelector dateSelector2 = (com.google.android.material.datepicker.DateSelector) parcelable3;
        this.dateSelector = dateSelector2;
        android.os.Parcelable parcelable4 = bundle2.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints2 = (com.google.android.material.datepicker.CalendarConstraints) parcelable4;
        this.calendarConstraints = calendarConstraints2;
    }

    public android.view.View onCreateView(android.view.LayoutInflater layoutInflater, android.view.ViewGroup viewGroup, android.os.Bundle bundle) {
        android.content.Context context = this.getContext();
        int value = this.themeResId;
        android.view.ContextThemeWrapper contextThemeWrapper = new android.view.ContextThemeWrapper(context, value);
        android.view.LayoutInflater layoutInflater2 = layoutInflater.cloneInContext((android.content.Context) contextThemeWrapper);
        com.google.android.material.datepicker.DateSelector dateSelector2 = this.dateSelector;
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints2 = this.calendarConstraints;
        com.google.android.material.datepicker.MaterialTextInputPicker$1 item = new com.google.android.material.datepicker.MaterialTextInputPicker$1(this);
        return dateSelector2.onCreateTextInputView(layoutInflater2, viewGroup, bundle, calendarConstraints2, (com.google.android.material.datepicker.OnSelectionChangedListener) item);
    }

    public void onSaveInstanceState(android.os.Bundle bundle) {
        super.onSaveInstanceState(bundle);
        int value = this.themeResId;
        ((android.os.BaseBundle) bundle).putInt("THEME_RES_ID_KEY", value);
        com.google.android.material.datepicker.DateSelector dateSelector2 = this.dateSelector;
        bundle.putParcelable("DATE_SELECTOR_KEY", (android.os.Parcelable) dateSelector2);
        com.google.android.material.datepicker.CalendarConstraints calendarConstraints2 = this.calendarConstraints;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", (android.os.Parcelable) calendarConstraints2);
    }
}
