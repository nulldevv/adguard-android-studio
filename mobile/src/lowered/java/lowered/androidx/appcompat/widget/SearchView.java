package lowered.androidx.appcompat.widget;

/** SearchView.java (androidx.appcompat.widget.SearchView) */
public final class SearchView {
    public static final boolean DBG = false;
    public static final String IME_OPTION_NO_MICROPHONE = "nm";
    public static final String LOG_TAG = "SearchView";
    /** Landroidx/appcompat/widget/SearchView$PreQAutoCompleteTextViewReflector; */
    public static Object PRE_API_29_HIDDEN_METHOD_INVOKER;
    /** Landroid/os/Bundle; */
    public Object mAppSearchData;
    public boolean mClearingFocus;
    /** Landroid/widget/ImageView; */
    public Object mCloseButton;
    /** Landroid/widget/ImageView; */
    public Object mCollapsedIcon;
    public int mCollapsedImeOptions;
    /** Ljava/lang/CharSequence; */
    public Object mDefaultQueryHint;
    /** Landroid/view/View; */
    public Object mDropDownAnchor;
    public boolean mExpandedInActionView;
    /** Landroid/widget/ImageView; */
    public Object mGoButton;
    public boolean mIconified;
    public boolean mIconifiedByDefault;
    public int mMaxWidth;
    /** Ljava/lang/CharSequence; */
    public Object mOldQueryText;
    /** Landroid/view/View$OnClickListener; */
    public Object mOnClickListener;
    /** Landroidx/appcompat/widget/SearchView$OnCloseListener; */
    public Object mOnCloseListener;
    /** Landroid/widget/TextView$OnEditorActionListener; */
    public Object mOnEditorActionListener;
    /** Landroid/widget/AdapterView$OnItemClickListener; */
    public Object mOnItemClickListener;
    /** Landroid/widget/AdapterView$OnItemSelectedListener; */
    public Object mOnItemSelectedListener;
    /** Landroidx/appcompat/widget/SearchView$OnQueryTextListener; */
    public Object mOnQueryChangeListener;
    /** Landroid/view/View$OnFocusChangeListener; */
    public Object mOnQueryTextFocusChangeListener;
    /** Landroid/view/View$OnClickListener; */
    public Object mOnSearchClickListener;
    /** Landroidx/appcompat/widget/SearchView$OnSuggestionListener; */
    public Object mOnSuggestionListener;
    /** Ljava/util/WeakHashMap; */
    public Object mOutsideDrawablesCache;
    /** Ljava/lang/CharSequence; */
    public Object mQueryHint;
    public boolean mQueryRefinement;
    /** Ljava/lang/Runnable; */
    public Object mReleaseCursorRunnable;
    /** Landroid/widget/ImageView; */
    public Object mSearchButton;
    /** Landroid/view/View; */
    public Object mSearchEditFrame;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mSearchHintIcon;
    /** Landroid/view/View; */
    public Object mSearchPlate;
    /** Landroidx/appcompat/widget/SearchView$SearchAutoComplete; */
    public Object mSearchSrcTextView;
    /** Landroid/graphics/Rect; */
    public Object mSearchSrcTextViewBounds;
    /** Landroid/graphics/Rect; */
    public Object mSearchSrtTextViewBoundsExpanded;
    /** Landroid/app/SearchableInfo; */
    public Object mSearchable;
    /** Landroid/view/View; */
    public Object mSubmitArea;
    public boolean mSubmitButtonEnabled;
    public int mSuggestionCommitIconResId;
    public int mSuggestionRowLayout;
    /** Landroidx/cursoradapter/widget/CursorAdapter; */
    public Object mSuggestionsAdapter;
    /** [I */
    public int[] mTemp;
    /** [I */
    public int[] mTemp2;
    /** Landroid/view/View$OnKeyListener; */
    public Object mTextKeyListener;
    /** Landroid/text/TextWatcher; */
    public Object mTextWatcher;
    /** Landroidx/appcompat/widget/SearchView$UpdatableTouchDelegate; */
    public Object mTouchDelegate;
    /** Ljava/lang/Runnable; */
    public Object mUpdateDrawableStateRunnable;
    /** Ljava/lang/CharSequence; */
    public Object mUserQuery;
    /** Landroid/content/Intent; */
    public Object mVoiceAppSearchIntent;
    /** Landroid/widget/ImageView; */
    public Object mVoiceButton;
    public boolean mVoiceButtonEnabled;
    /** Landroid/content/Intent; */
    public Object mVoiceWebSearchIntent;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 >= i1) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector.$allocate();
                    ((api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector) o0).$init();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    api.androidx.appcompat.widget.SearchView.PRE_API_29_HIDDEN_METHOD_INVOKER = o0;
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.SearchView) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.searchViewStyle;
        ((api.androidx.appcompat.widget.SearchView) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i12 = 0, i13 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).$init(arg1, arg2, arg3);
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.androidx.appcompat.widget.SearchView) o7).mSearchSrcTextViewBounds = o0;
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.androidx.appcompat.widget.SearchView) o7).mSearchSrtTextViewBoundsExpanded = o0;
                    i0 = 2;
                    o1 = new int[i0];
                    ((api.androidx.appcompat.widget.SearchView) o7).mTemp = o1;
                    o0 = new int[i0];
                    ((api.androidx.appcompat.widget.SearchView) o7).mTemp2 = o0;
                    o0 = api.androidx.appcompat.widget.SearchView$1.$allocate();
                    ((api.androidx.appcompat.widget.SearchView$1) o0).$init(o7);
                    ((api.androidx.appcompat.widget.SearchView) o7).mUpdateDrawableStateRunnable = o0;
                    o0 = api.androidx.appcompat.widget.SearchView$2.$allocate();
                    ((api.androidx.appcompat.widget.SearchView$2) o0).$init(o7);
                    ((api.androidx.appcompat.widget.SearchView) o7).mReleaseCursorRunnable = o0;
                    o0 = api.java.util.WeakHashMap.$allocate();
                    ((api.java.util.WeakHashMap) o0).$init();
                    ((api.androidx.appcompat.widget.SearchView) o7).mOutsideDrawablesCache = o0;
                    o8 = api.androidx.appcompat.widget.SearchView$5.$allocate();
                    ((api.androidx.appcompat.widget.SearchView$5) o8).$init(o7);
                    ((api.androidx.appcompat.widget.SearchView) o7).mOnClickListener = o8;
                    o0 = api.androidx.appcompat.widget.SearchView$6.$allocate();
                    ((api.androidx.appcompat.widget.SearchView$6) o0).$init(o7);
                    ((api.androidx.appcompat.widget.SearchView) o7).mTextKeyListener = o0;
                    o9 = api.androidx.appcompat.widget.SearchView$7.$allocate();
                    ((api.androidx.appcompat.widget.SearchView$7) o9).$init(o7);
                    ((api.androidx.appcompat.widget.SearchView) o7).mOnEditorActionListener = o9;
                    o10 = api.androidx.appcompat.widget.SearchView$8.$allocate();
                    ((api.androidx.appcompat.widget.SearchView$8) o10).$init(o7);
                    ((api.androidx.appcompat.widget.SearchView) o7).mOnItemClickListener = o10;
                    o11 = api.androidx.appcompat.widget.SearchView$9.$allocate();
                    ((api.androidx.appcompat.widget.SearchView$9) o11).$init(o7);
                    ((api.androidx.appcompat.widget.SearchView) o7).mOnItemSelectedListener = o11;
                    o0 = api.androidx.appcompat.widget.SearchView$10.$allocate();
                    ((api.androidx.appcompat.widget.SearchView$10) o0).$init(o7);
                    ((api.androidx.appcompat.widget.SearchView) o7).mTextWatcher = o0;
                    o0 = api.androidx.appcompat.R$styleable.SearchView;
                    i12 = 0;
                    o12 = null;
                    o13 = arg1;
                    o3 = arg2;
                    i5 = arg3;
                    o14 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o13, o3, o0, i5, i12);
                    o2 = api.androidx.appcompat.R$styleable.SearchView;
                    o4 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getWrappedTypeArray();
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    o1 = arg1;
                    api.androidx.core.view.ViewCompat.saveAttributeDataForStyleable(o0, o1, o2, o3, o4, i5, i6);
                    o0 = api.android.view.LayoutInflater.from(arg1);
                    i1 = api.androidx.appcompat.R$styleable.SearchView_layout;
                    i2 = api.androidx.appcompat.R$layout.abc_search_view;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getResourceId(i1, i2);
                    i2 = 1;
                    ((api.android.view.LayoutInflater) o0).inflate(i1, o7, i2);
                    i0 = api.androidx.appcompat.R$id.search_src_text;
                    o0 = ((api.android.view.View) o7).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.SearchView$SearchAutoComplete.class);
                    ((api.androidx.appcompat.widget.SearchView) o7).mSearchSrcTextView = o0;
                    ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) o0).setSearchView(o7);
                    i1 = api.androidx.appcompat.R$id.search_edit_frame;
                    o1 = ((api.android.view.View) o7).findViewById(i1);
                    ((api.androidx.appcompat.widget.SearchView) o7).mSearchEditFrame = o1;
                    i1 = api.androidx.appcompat.R$id.search_plate;
                    o1 = ((api.android.view.View) o7).findViewById(i1);
                    ((api.androidx.appcompat.widget.SearchView) o7).mSearchPlate = o1;
                    i3 = api.androidx.appcompat.R$id.submit_area;
                    o3 = ((api.android.view.View) o7).findViewById(i3);
                    ((api.androidx.appcompat.widget.SearchView) o7).mSubmitArea = o3;
                    i4 = api.androidx.appcompat.R$id.search_button;
                    o4 = ((api.android.view.View) o7).findViewById(i4);
                    o4 = bridge.Runtime.cast(o4, api.android.widget.ImageView.class);
                    ((api.androidx.appcompat.widget.SearchView) o7).mSearchButton = o4;
                    i5 = api.androidx.appcompat.R$id.search_go_btn;
                    o5 = ((api.android.view.View) o7).findViewById(i5);
                    o5 = bridge.Runtime.cast(o5, api.android.widget.ImageView.class);
                    ((api.androidx.appcompat.widget.SearchView) o7).mGoButton = o5;
                    i6 = api.androidx.appcompat.R$id.search_close_btn;
                    o6 = ((api.android.view.View) o7).findViewById(i6);
                    o6 = bridge.Runtime.cast(o6, api.android.widget.ImageView.class);
                    ((api.androidx.appcompat.widget.SearchView) o7).mCloseButton = o6;
                    i13 = api.androidx.appcompat.R$id.search_voice_btn;
                    o13 = ((api.android.view.View) o7).findViewById(i13);
                    o13 = bridge.Runtime.cast(o13, api.android.widget.ImageView.class);
                    ((api.androidx.appcompat.widget.SearchView) o7).mVoiceButton = o13;
                    i15 = api.androidx.appcompat.R$id.search_mag_icon;
                    o15 = ((api.android.view.View) o7).findViewById(i15);
                    o15 = bridge.Runtime.cast(o15, api.android.widget.ImageView.class);
                    ((api.androidx.appcompat.widget.SearchView) o7).mCollapsedIcon = o15;
                    i2 = api.androidx.appcompat.R$styleable.SearchView_queryBackground;
                    o2 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getDrawable(i2);
                    api.androidx.core.view.ViewCompat.setBackground(o1, o2);
                    i1 = api.androidx.appcompat.R$styleable.SearchView_submitBackground;
                    o1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getDrawable(i1);
                    api.androidx.core.view.ViewCompat.setBackground(o3, o1);
                    i1 = api.androidx.appcompat.R$styleable.SearchView_searchIcon;
                    o1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getDrawable(i1);
                    ((api.android.widget.ImageView) o4).setImageDrawable(o1);
                    i1 = api.androidx.appcompat.R$styleable.SearchView_goIcon;
                    o1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getDrawable(i1);
                    ((api.android.widget.ImageView) o5).setImageDrawable(o1);
                    i1 = api.androidx.appcompat.R$styleable.SearchView_closeIcon;
                    o1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getDrawable(i1);
                    ((api.android.widget.ImageView) o6).setImageDrawable(o1);
                    i1 = api.androidx.appcompat.R$styleable.SearchView_voiceIcon;
                    o1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getDrawable(i1);
                    ((api.android.widget.ImageView) o13).setImageDrawable(o1);
                    i1 = api.androidx.appcompat.R$styleable.SearchView_searchIcon;
                    o1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getDrawable(i1);
                    ((api.android.widget.ImageView) o15).setImageDrawable(o1);
                    i1 = api.androidx.appcompat.R$styleable.SearchView_searchHintIcon;
                    o1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getDrawable(i1);
                    ((api.androidx.appcompat.widget.SearchView) o7).mSearchHintIcon = o1;
                    o1 = ((api.android.view.View) self).getResources();
                    i2 = api.androidx.appcompat.R$string.abc_searchview_description_search;
                    o1 = ((api.android.content.res.Resources) o1).getString(i2);
                    api.androidx.appcompat.widget.TooltipCompat.setTooltipText(o4, o1);
                    i1 = api.androidx.appcompat.R$styleable.SearchView_suggestionRowLayout;
                    i2 = api.androidx.appcompat.R$layout.abc_search_dropdown_item_icons_2line;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getResourceId(i1, i2);
                    ((api.androidx.appcompat.widget.SearchView) o7).mSuggestionRowLayout = i1;
                    i1 = api.androidx.appcompat.R$styleable.SearchView_commitIcon;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getResourceId(i1, i12);
                    ((api.androidx.appcompat.widget.SearchView) o7).mSuggestionCommitIconResId = i1;
                    ((api.android.view.View) o4).setOnClickListener(o8);
                    ((api.android.view.View) o6).setOnClickListener(o8);
                    ((api.android.view.View) o5).setOnClickListener(o8);
                    ((api.android.view.View) o13).setOnClickListener(o8);
                    ((api.android.view.View) o0).setOnClickListener(o8);
                    o1 = ((api.androidx.appcompat.widget.SearchView) o7).mTextWatcher;
                    ((api.android.widget.TextView) o0).addTextChangedListener(o1);
                    ((api.android.widget.TextView) o0).setOnEditorActionListener(o9);
                    ((api.android.widget.AutoCompleteTextView) o0).setOnItemClickListener(o10);
                    ((api.android.widget.AutoCompleteTextView) o0).setOnItemSelectedListener(o11);
                    o1 = ((api.androidx.appcompat.widget.SearchView) o7).mTextKeyListener;
                    ((api.android.view.View) o0).setOnKeyListener(o1);
                    o1 = api.androidx.appcompat.widget.SearchView$3.$allocate();
                    ((api.androidx.appcompat.widget.SearchView$3) o1).$init(o7);
                    ((api.android.view.View) o0).setOnFocusChangeListener(o1);
                    i1 = api.androidx.appcompat.R$styleable.SearchView_iconifiedByDefault;
                    i2 = 1;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getBoolean(i1, i2);
                    ((api.androidx.appcompat.widget.SearchView) o7).setIconifiedByDefault(i1);
                    i1 = api.androidx.appcompat.R$styleable.SearchView_android_maxWidth;
                    i2 = -1;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getDimensionPixelSize(i1, i2);
                    if (i1 == i2) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SearchView) o7).setMaxWidth(i1);
                case 2:
                    i1 = api.androidx.appcompat.R$styleable.SearchView_defaultQueryHint;
                    o1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getText(i1);
                    ((api.androidx.appcompat.widget.SearchView) o7).mDefaultQueryHint = o1;
                    i1 = api.androidx.appcompat.R$styleable.SearchView_queryHint;
                    o1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getText(i1);
                    ((api.androidx.appcompat.widget.SearchView) o7).mQueryHint = o1;
                    i1 = api.androidx.appcompat.R$styleable.SearchView_android_imeOptions;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getInt(i1, i2);
                    if (i1 == i2) { block = 4; continue; }
                case 3:
                    ((api.androidx.appcompat.widget.SearchView) o7).setImeOptions(i1);
                case 4:
                    i1 = api.androidx.appcompat.R$styleable.SearchView_android_inputType;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getInt(i1, i2);
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.widget.SearchView) o7).setInputType(i1);
                case 6:
                    i1 = api.androidx.appcompat.R$styleable.SearchView_android_focusable;
                    i2 = 1;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) o14).getBoolean(i1, i2);
                    ((api.android.view.View) o7).setFocusable(i1);
                    ((api.androidx.appcompat.widget.TintTypedArray) o14).recycle();
                    o1 = api.android.content.Intent.$allocate();
                    o2 = "android.speech.action.WEB_SEARCH";
                    ((api.android.content.Intent) o1).$init(o2);
                    ((api.androidx.appcompat.widget.SearchView) o7).mVoiceWebSearchIntent = o1;
                    i2 = 0x10000000;
                    ((api.android.content.Intent) o1).addFlags(i2);
                    o3 = "android.speech.extra.LANGUAGE_MODEL";
                    o4 = "web_search";
                    ((api.android.content.Intent) o1).putExtra$2(o3, o4);
                    o1 = api.android.content.Intent.$allocate();
                    o3 = "android.speech.action.RECOGNIZE_SPEECH";
                    ((api.android.content.Intent) o1).$init(o3);
                    ((api.androidx.appcompat.widget.SearchView) o7).mVoiceAppSearchIntent = o1;
                    ((api.android.content.Intent) o1).addFlags(i2);
                    i0 = ((api.android.widget.AutoCompleteTextView) o0).getDropDownAnchor();
                    o0 = ((api.android.view.View) o7).findViewById(i0);
                    ((api.androidx.appcompat.widget.SearchView) o7).mDropDownAnchor = o0;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = api.androidx.appcompat.widget.SearchView$4.$allocate();
                    ((api.androidx.appcompat.widget.SearchView$4) o1).$init(o7);
                    ((api.android.view.View) o0).addOnLayoutChangeListener(o1);
                case 8:
                    i0 = ((api.androidx.appcompat.widget.SearchView) o7).mIconifiedByDefault;
                    ((api.androidx.appcompat.widget.SearchView) o7).updateViewsVisibility(i0);
                    ((api.androidx.appcompat.widget.SearchView) self).updateQueryHint();
                    return;
            }
        }
    }

    /** createIntent(Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Landroid/content/Intent; */
    public static Object createIntent(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init(arg1);
                    iA1 = 0x10000000;
                    ((api.android.content.Intent) o0).addFlags(iA1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    ((api.android.content.Intent) o0).setData(arg2);
                case 2:
                    arg1 = "user_query";
                    arg2 = ((api.androidx.appcompat.widget.SearchView) self).mUserQuery;
                    ((api.android.content.Intent) o0).putExtra$7(arg1, arg2);
                    if (arg4 == null) { block = 4; continue; }
                case 3:
                    arg1 = "query";
                    ((api.android.content.Intent) o0).putExtra$2(arg1, arg4);
                case 4:
                    if (arg3 == null) { block = 6; continue; }
                case 5:
                    arg1 = "intent_extra_data_key";
                    ((api.android.content.Intent) o0).putExtra$2(arg1, arg3);
                case 6:
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).mAppSearchData;
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    arg2 = "app_data";
                    ((api.android.content.Intent) o0).putExtra$8(arg2, arg1);
                case 8:
                    if (arg5 == 0) { block = 10; continue; }
                case 9:
                    arg1 = "action_key";
                    ((api.android.content.Intent) o0).putExtra(arg1, arg5);
                    arg1 = "action_msg";
                    ((api.android.content.Intent) o0).putExtra$2(arg1, arg6);
                case 10:
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    arg1 = ((api.android.app.SearchableInfo) arg1).getSearchActivity();
                    ((api.android.content.Intent) o0).setComponent(arg1);
                    return o0;
            }
        }
    }

    /** createIntentFromSuggestion(Landroid/database/Cursor;ILjava/lang/String;)Landroid/content/Intent; */
    public static Object createIntentFromSuggestion(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA2 = null;
        int i0 = 0, i6 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = "suggest_intent_action";
                        o1 = api.androidx.appcompat.widget.SuggestionsAdapter.getColumnString(arg1, o1);
                        if (o1 != null) { block = 4; continue; }
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                        o1 = ((api.android.app.SearchableInfo) o1).getSuggestIntentAction();
                        block = 4; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        oA2 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        if (o1 != null) { block = 6; continue; }
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o1 = "android.intent.action.SEARCH";
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        o2 = o1;
                        o1 = "suggest_intent_data";
                        o1 = api.androidx.appcompat.widget.SuggestionsAdapter.getColumnString(arg1, o1);
                        if (o1 != null) { block = 8; continue; }
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    try {
                        o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                        o1 = ((api.android.app.SearchableInfo) o1).getSuggestIntentData();
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 8:
                    try {
                        if (o1 == null) { block = 11; continue; }
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 9:
                    try {
                        o3 = "suggest_intent_data_id";
                        o3 = api.androidx.appcompat.widget.SuggestionsAdapter.getColumnString(arg1, o3);
                        if (o3 == null) { block = 11; continue; }
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    try {
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        ((api.java.lang.StringBuilder) o4).append(o1);
                        o1 = "/";
                        ((api.java.lang.StringBuilder) o4).append(o1);
                        o1 = api.android.net.Uri.encode(o3);
                        ((api.java.lang.StringBuilder) o4).append(o1);
                        o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        if (o1 != null) { block = 13; continue; }
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        o3 = o0;
                        block = 14; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        o1 = api.android.net.Uri.parse(o1);
                        o3 = o1;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        o1 = "suggest_intent_query";
                        o5 = api.androidx.appcompat.widget.SuggestionsAdapter.getColumnString(arg1, o1);
                        o1 = "suggest_intent_extra_data";
                        o4 = api.androidx.appcompat.widget.SuggestionsAdapter.getColumnString(arg1, o1);
                        o1 = self;
                        i6 = arg2;
                        o7 = arg3;
                        arg1 = ((api.androidx.appcompat.widget.SearchView) o1).createIntent(o2, o3, o4, o5, i6, o7);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    return arg1;
                case 16:
                    try {
                        iA1 = ((api.android.database.Cursor) arg1).getPosition();
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 17:
                    block = 19; continue;
                case 18:
                    iA1 = -1;
                case 19:
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o1 = "Search suggestions cursor at row ";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    ((api.java.lang.StringBuilder) arg3).append(iA1);
                    arg1 = " returned exception.";
                    ((api.java.lang.StringBuilder) arg3).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg3 = "SearchView";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(arg3, arg1, oA2);
                    return o0;
            }
        }
    }

    /** createVoiceAppSearchIntent(Landroid/content/Intent;Landroid/app/SearchableInfo;)Landroid/content/Intent; */
    public static Object createVoiceAppSearchIntent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.app.SearchableInfo) arg2).getSearchActivity();
                    o1 = api.android.content.Intent.$allocate();
                    o2 = "android.intent.action.SEARCH";
                    ((api.android.content.Intent) o1).$init(o2);
                    ((api.android.content.Intent) o1).setComponent(o0);
                    o2 = ((api.android.view.View) self).getContext();
                    i3 = 0;
                    o3 = null;
                    i4 = 0x42000000;
                    o1 = api.android.app.PendingIntent.getActivity(o2, i3, o1, i4);
                    o2 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o2).$init();
                    o3 = ((api.androidx.appcompat.widget.SearchView) self).mAppSearchData;
                    if (o3 == null) { block = 2; continue; }
                case 1:
                    o4 = "app_data";
                    ((api.android.os.Bundle) o2).putParcelable(o4, o3);
                case 2:
                    o3 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o3).$init$2(arg1);
                    arg1 = ((api.android.view.View) self).getResources();
                    i4 = ((api.android.app.SearchableInfo) arg2).getVoiceLanguageModeId();
                    if (i4 == 0) { block = 4; continue; }
                case 3:
                    i4 = ((api.android.app.SearchableInfo) arg2).getVoiceLanguageModeId();
                    o4 = ((api.android.content.res.Resources) arg1).getString(i4);
                    block = 5; continue;
                case 4:
                    o4 = "free_form";
                case 5:
                    i5 = ((api.android.app.SearchableInfo) arg2).getVoicePromptTextId();
                    i6 = 0;
                    o6 = null;
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    i5 = ((api.android.app.SearchableInfo) arg2).getVoicePromptTextId();
                    o5 = ((api.android.content.res.Resources) arg1).getString(i5);
                    block = 8; continue;
                case 7:
                    o5 = o6;
                case 8:
                    i7 = ((api.android.app.SearchableInfo) arg2).getVoiceLanguageId();
                    if (i7 == 0) { block = 10; continue; }
                case 9:
                    i7 = ((api.android.app.SearchableInfo) arg2).getVoiceLanguageId();
                    arg1 = ((api.android.content.res.Resources) arg1).getString(i7);
                    block = 11; continue;
                case 10:
                    arg1 = o6;
                case 11:
                    i7 = ((api.android.app.SearchableInfo) arg2).getVoiceMaxResults();
                    if (i7 == 0) { block = 13; continue; }
                case 12:
                    iA2 = ((api.android.app.SearchableInfo) arg2).getVoiceMaxResults();
                    block = 14; continue;
                case 13:
                    iA2 = 1;
                case 14:
                    o7 = "android.speech.extra.LANGUAGE_MODEL";
                    ((api.android.content.Intent) o3).putExtra$2(o7, o4);
                    o4 = "android.speech.extra.PROMPT";
                    ((api.android.content.Intent) o3).putExtra$2(o4, o5);
                    o4 = "android.speech.extra.LANGUAGE";
                    ((api.android.content.Intent) o3).putExtra$2(o4, arg1);
                    arg1 = "android.speech.extra.MAX_RESULTS";
                    ((api.android.content.Intent) o3).putExtra(arg1, iA2);
                    if (o0 != null) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    o6 = ((api.android.content.ComponentName) o0).flattenToShortString();
                case 17:
                    arg1 = "calling_package";
                    ((api.android.content.Intent) o3).putExtra$2(arg1, o6);
                    arg1 = "android.speech.extra.RESULTS_PENDINGINTENT";
                    ((api.android.content.Intent) o3).putExtra$6(arg1, o1);
                    arg1 = "android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE";
                    ((api.android.content.Intent) o3).putExtra$8(arg1, o2);
                    return o3;
            }
        }
    }

    /** createVoiceWebSearchIntent(Landroid/content/Intent;Landroid/app/SearchableInfo;)Landroid/content/Intent; */
    public static Object createVoiceWebSearchIntent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.Intent.$allocate();
                    ((api.android.content.Intent) o0).$init$2(arg1);
                    arg1 = ((api.android.app.SearchableInfo) arg2).getSearchActivity();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.android.content.ComponentName) arg1).flattenToShortString();
                case 3:
                    arg2 = "calling_package";
                    ((api.android.content.Intent) o0).putExtra$2(arg2, arg1);
                    return o0;
            }
        }
    }

    /** dismissSuggestions()V */
    public static void dismissSuggestions(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
        ((api.android.widget.AutoCompleteTextView) o0).dismissDropDown();
        return;
    }

    /** getChildBoundsWithinSearchView(Landroid/view/View;Landroid/graphics/Rect;)V */
    public static void getChildBoundsWithinSearchView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mTemp;
        ((api.android.view.View) arg1).getLocationInWindow(o0);
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mTemp2;
        ((api.android.view.View) self).getLocationInWindow(o0);
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mTemp;
        i1 = 1;
        i2 = ((int[]) o0)[i1];
        o3 = ((api.androidx.appcompat.widget.SearchView) self).mTemp2;
        i1 = ((int[]) o3)[i1];
        i2 = i2 - i1;
        i1 = 0;
        o1 = null;
        i0 = ((int[]) o0)[i1];
        i1 = ((int[]) o3)[i1];
        i0 = i0 - i1;
        i1 = ((api.android.view.View) arg1).getWidth();
        i1 = i1 + i0;
        iA1 = ((api.android.view.View) arg1).getHeight();
        iA1 = iA1 + i2;
        ((api.android.graphics.Rect) arg2).set(i0, i2, i1, iA1);
        return;
    }

    /** getDecoratedHint(Ljava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object getDecoratedHint(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).mIconifiedByDefault;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchHintIcon;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    i0 = Float.floatToRawIntBits(((api.android.widget.TextView) o0).getTextSize());
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l2 = 4608308318706860032L;
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) * Double.longBitsToDouble(l2));
                    i0 = (int) Double.longBitsToDouble(l0);
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchHintIcon;
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.drawable.Drawable) o1).setBounds(i2, i2, i0, i0);
                    o0 = api.android.text.SpannableStringBuilder.$allocate();
                    o1 = "   ";
                    ((api.android.text.SpannableStringBuilder) o0).$init(o1);
                    o1 = api.android.text.style.ImageSpan.$allocate();
                    o2 = ((api.androidx.appcompat.widget.SearchView) self).mSearchHintIcon;
                    ((api.android.text.style.ImageSpan) o1).$init(o2);
                    i2 = 2;
                    i3 = 33;
                    i4 = 1;
                    ((api.android.text.SpannableStringBuilder) o0).setSpan(o1, i4, i2, i3);
                    ((api.android.text.SpannableStringBuilder) o0).append(arg1);
                    return o0;
                case 4:
                    return arg1;
            }
        }
    }

    /** getPreferredHeight()I */
    public static int getPreferredHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.android.view.View) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        i1 = api.androidx.appcompat.R$dimen.abc_search_view_preferred_height;
        i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
        return i0;
    }

    /** getPreferredWidth()I */
    public static int getPreferredWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.android.view.View) self).getContext();
        o0 = ((api.android.content.Context) o0).getResources();
        i1 = api.androidx.appcompat.R$dimen.abc_search_view_preferred_width;
        i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
        return i0;
    }

    /** hasVoiceSearch()Z */
    public static int hasVoiceSearch(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 10; continue; }
                case 1:
                    i0 = ((api.android.app.SearchableInfo) o0).getVoiceSearchEnabled();
                    if (i0 == 0) { block = 10; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    i0 = ((api.android.app.SearchableInfo) o0).getVoiceSearchLaunchWebSearch();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mVoiceWebSearchIntent;
                    block = 7; continue;
                case 4:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    i0 = ((api.android.app.SearchableInfo) o0).getVoiceSearchLaunchRecognizer();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mVoiceAppSearchIntent;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    if (o0 == null) { block = 10; continue; }
                case 8:
                    o2 = ((api.android.view.View) self).getContext();
                    o2 = ((api.android.content.Context) o2).getPackageManager();
                    i3 = 0x10000;
                    o0 = ((api.android.content.pm.PackageManager) o2).resolveActivity(o0, i3);
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    i1 = 1;
                case 10:
                    return i1;
            }
        }
    }

    /** isLandscapeMode(Landroid/content/Context;)Z */
    public static int isLandscapeMode(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getConfiguration();
                    iA0 = ((api.android.content.res.Configuration) arg1).orientation;
                    i0 = 2;
                    if (iA0 != i0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** isSubmitAreaEnabled()Z */
    public static int isSubmitAreaEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).mSubmitButtonEnabled;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).mVoiceButtonEnabled;
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).isIconified();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                case 5:
                    return i0;
            }
        }
    }

    /** launchIntent(Landroid/content/Intent;)V */
    public static void launchIntent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        o0 = ((api.android.view.View) self).getContext();
                        ((api.android.content.Context) o0).startActivity(arg1);
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed launch activity: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = "SearchView";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o1, arg1, o0);
                case 5:
                    return;
            }
        }
    }

    /** launchSuggestion(IILjava/lang/String;)Z */
    public static int launchSuggestion(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSuggestionsAdapter;
                    o0 = ((api.androidx.cursoradapter.widget.CursorAdapter) o0).getCursor();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.android.database.Cursor) o0).moveToPosition(arg1);
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.androidx.appcompat.widget.SearchView) self).createIntentFromSuggestion(o0, arg2, arg3);
                    ((api.androidx.appcompat.widget.SearchView) self).launchIntent(oA1);
                    arg1 = 1;
                    return arg1;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
            }
        }
    }

    /** postUpdateFocusedState()V */
    public static void postUpdateFocusedState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mUpdateDrawableStateRunnable;
        ((api.android.view.View) self).post(o0);
        return;
    }

    /** rewriteQueryFromSuggestion(I)V */
    public static void rewriteQueryFromSuggestion(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    o0 = ((api.android.widget.EditText) o0).getText();
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSuggestionsAdapter;
                    o1 = ((api.androidx.cursoradapter.widget.CursorAdapter) o1).getCursor();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.android.database.Cursor) o1).moveToPosition(arg1);
                    if (arg1 == 0) { block = 6; continue; }
                case 3:
                    oA1 = ((api.androidx.appcompat.widget.SearchView) self).mSuggestionsAdapter;
                    oA1 = ((api.androidx.cursoradapter.widget.CursorAdapter) oA1).convertToString(o1);
                    if (oA1 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.widget.SearchView) self).setQuery(oA1);
                    block = 7; continue;
                case 5:
                    ((api.androidx.appcompat.widget.SearchView) self).setQuery(o0);
                    block = 7; continue;
                case 6:
                    ((api.androidx.appcompat.widget.SearchView) self).setQuery(o0);
                case 7:
                    return;
            }
        }
    }

    /** setQuery(Ljava/lang/CharSequence;)V */
    public static void setQuery(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.android.widget.TextView) o0).setText(arg1);
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    i1 = api.android.text.TextUtils.isEmpty(arg1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    iA1 = ((api.java.lang.CharSequence) arg1).length();
                case 3:
                    ((api.android.widget.EditText) o0).setSelection(iA1);
                    return;
            }
        }
    }

    /** updateCloseButton()V */
    public static void updateCloseButton(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    o0 = ((api.android.widget.EditText) o0).getText();
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    i1 = 1;
                    i0 = i0 ^ i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    i3 = ((api.androidx.appcompat.widget.SearchView) self).mIconifiedByDefault;
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    i3 = ((api.androidx.appcompat.widget.SearchView) self).mExpandedInActionView;
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i1 = i2;
                case 5:
                    o3 = ((api.androidx.appcompat.widget.SearchView) self).mCloseButton;
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i2 = 8;
                case 8:
                    ((api.android.widget.ImageView) o3).setVisibility(i2);
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mCloseButton;
                    o1 = ((api.android.widget.ImageView) o1).getDrawable();
                    if (o1 == null) { block = 13; continue; }
                case 9:
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    o0 = api.android.view.ViewGroup.ENABLED_STATE_SET;
                    block = 12; continue;
                case 11:
                    o0 = api.android.view.ViewGroup.EMPTY_STATE_SET;
                case 12:
                    ((api.android.graphics.drawable.Drawable) o1).setState(o0);
                case 13:
                    return;
            }
        }
    }

    /** updateQueryHint()V */
    public static void updateQueryHint(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).getQueryHint();
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).getDecoratedHint(o0);
                    ((api.android.widget.TextView) o1).setHint(o0);
                    return;
            }
        }
    }

    /** updateSearchAutoComplete()V */
    public static void updateSearchAutoComplete(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    i1 = ((api.android.app.SearchableInfo) o1).getSuggestThreshold();
                    ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) o0).setThreshold(i1);
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    i1 = ((api.android.app.SearchableInfo) o1).getImeOptions();
                    ((api.android.widget.TextView) o0).setImeOptions(i1);
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    i0 = ((api.android.app.SearchableInfo) o0).getInputType();
                    i1 = i0 & 15;
                    i2 = 1;
                    if (i1 != i2) { block = 3; continue; }
                case 1:
                    i1 = -65537;
                    i0 = i0 & i1;
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    o1 = ((api.android.app.SearchableInfo) o1).getSuggestAuthority();
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    i1 = 0x90000;
                    i0 = i0 | i1;
                case 3:
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.android.widget.TextView) o1).setInputType(i0);
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSuggestionsAdapter;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.cursoradapter.widget.CursorAdapter) o0).changeCursor(o1);
                case 5:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    o0 = ((api.android.app.SearchableInfo) o0).getSuggestAuthority();
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    o0 = api.androidx.appcompat.widget.SuggestionsAdapter.$allocate();
                    o1 = ((api.android.view.View) self).getContext();
                    o3 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    o4 = ((api.androidx.appcompat.widget.SearchView) self).mOutsideDrawablesCache;
                    ((api.androidx.appcompat.widget.SuggestionsAdapter) o0).$init(o1, self, o3, o4);
                    ((api.androidx.appcompat.widget.SearchView) self).mSuggestionsAdapter = o0;
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.android.widget.AutoCompleteTextView) o1).setAdapter(o0);
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSuggestionsAdapter;
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.SuggestionsAdapter.class);
                    i1 = ((api.androidx.appcompat.widget.SearchView) self).mQueryRefinement;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i2 = 2;
                case 8:
                    ((api.androidx.appcompat.widget.SuggestionsAdapter) o0).setQueryRefinement(i2);
                case 9:
                    return;
            }
        }
    }

    /** updateSubmitArea()V */
    public static void updateSubmitArea(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).isSubmitAreaEnabled();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mGoButton;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mVoiceButton;
                    i0 = ((api.android.view.View) o0).getVisibility();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 8;
                case 5:
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSubmitArea;
                    ((api.android.view.View) o1).setVisibility(i0);
                    return;
            }
        }
    }

    /** updateSubmitButton(Z)V */
    public static void updateSubmitButton(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).mSubmitButtonEnabled;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).isSubmitAreaEnabled();
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    i0 = ((api.android.view.View) self).hasFocus();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    if (arg1 != 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).mVoiceButtonEnabled;
                    if (arg1 != 0) { block = 6; continue; }
                case 5:
                    arg1 = 0;
                    oA1 = null;
                    block = 7; continue;
                case 6:
                    arg1 = 8;
                case 7:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mGoButton;
                    ((api.android.widget.ImageView) o0).setVisibility(arg1);
                    return;
            }
        }
    }

    /** updateViewsVisibility(Z)V */
    public static void updateViewsVisibility(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.SearchView) self).mIconified = arg1;
                    i0 = 8;
                    i1 = 0;
                    o1 = null;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    i2 = i1;
                    block = 3; continue;
                case 2:
                    i2 = i0;
                case 3:
                    o3 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    o3 = ((api.android.widget.EditText) o3).getText();
                    i3 = api.android.text.TextUtils.isEmpty(o3);
                    i4 = i3 ^ 1;
                    o5 = ((api.androidx.appcompat.widget.SearchView) self).mSearchButton;
                    ((api.android.widget.ImageView) o5).setVisibility(i2);
                    ((api.androidx.appcompat.widget.SearchView) self).updateSubmitButton(i4);
                    o2 = ((api.androidx.appcompat.widget.SearchView) self).mSearchEditFrame;
                    if (arg1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = i0;
                    block = 6; continue;
                case 5:
                    arg1 = i1;
                case 6:
                    ((api.android.view.View) o2).setVisibility(arg1);
                    oA1 = ((api.androidx.appcompat.widget.SearchView) self).mCollapsedIcon;
                    oA1 = ((api.android.widget.ImageView) oA1).getDrawable();
                    if (oA1 == null) { block = 10; continue; }
                case 7:
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).mIconifiedByDefault;
                    if (arg1 == 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i0 = i1;
                case 10:
                    oA1 = ((api.androidx.appcompat.widget.SearchView) self).mCollapsedIcon;
                    ((api.android.widget.ImageView) oA1).setVisibility(i0);
                    ((api.androidx.appcompat.widget.SearchView) self).updateCloseButton();
                    ((api.androidx.appcompat.widget.SearchView) self).updateVoiceButton(i3);
                    ((api.androidx.appcompat.widget.SearchView) self).updateSubmitArea();
                    return;
            }
        }
    }

    /** updateVoiceButton(Z)V */
    public static void updateVoiceButton(Object self, int arg1) throws Throwable {
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).mVoiceButtonEnabled;
                    i1 = 8;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).isIconified();
                    if (i0 != 0) { block = 4; continue; }
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.androidx.appcompat.widget.SearchView) self).mGoButton;
                    ((api.android.widget.ImageView) oA1).setVisibility(i1);
                    i1 = 0;
                    o1 = null;
                case 4:
                    oA1 = ((api.androidx.appcompat.widget.SearchView) self).mVoiceButton;
                    ((api.android.widget.ImageView) oA1).setVisibility(i1);
                    return;
            }
        }
    }

    /** adjustDropDownSizeAndPosition()V */
    public static void adjustDropDownSizeAndPosition(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mDropDownAnchor;
                    i0 = ((api.android.view.View) o0).getWidth();
                    i1 = 1;
                    if (i0 <= i1) { block = 8; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    o0 = ((api.android.content.Context) o0).getResources();
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchPlate;
                    i1 = ((api.android.view.View) o1).getPaddingLeft();
                    o2 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o2).$init();
                    i3 = api.androidx.appcompat.widget.ViewUtils.isLayoutRtl(self);
                    i4 = ((api.androidx.appcompat.widget.SearchView) self).mIconifiedByDefault;
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    i4 = api.androidx.appcompat.R$dimen.abc_dropdownitem_icon_width;
                    i4 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i4);
                    i5 = api.androidx.appcompat.R$dimen.abc_dropdownitem_text_padding_left;
                    i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i5);
                    i4 = i4 + i0;
                    block = 4; continue;
                case 3:
                    i4 = 0;
                    o4 = null;
                case 4:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    o0 = ((api.android.widget.AutoCompleteTextView) o0).getDropDownBackground();
                    ((api.android.graphics.drawable.Drawable) o0).getPadding(o2);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.android.graphics.Rect) o2).left;
                    i0 = -i0;
                    block = 7; continue;
                case 6:
                    i0 = ((api.android.graphics.Rect) o2).left;
                    i0 = i0 + i4;
                    i0 = i1 - i0;
                case 7:
                    o3 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.android.widget.AutoCompleteTextView) o3).setDropDownHorizontalOffset(i0);
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mDropDownAnchor;
                    i0 = ((api.android.view.View) o0).getWidth();
                    i3 = ((api.android.graphics.Rect) o2).left;
                    i0 = i0 + i3;
                    i2 = ((api.android.graphics.Rect) o2).right;
                    i0 = i0 + i2;
                    i0 = i0 + i4;
                    i0 = i0 - i1;
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.android.widget.AutoCompleteTextView) o1).setDropDownWidth(i0);
                case 8:
                    return;
            }
        }
    }

    /** clearFocus()V */
    public static void clearFocus(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 1;
        ((api.androidx.appcompat.widget.SearchView) self).mClearingFocus = i0;
        ((api.android.view.View) self).$parent$clearFocus();
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
        ((api.android.view.View) o0).clearFocus();
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
        i1 = 0;
        o1 = null;
        ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) o0).setImeVisibility(i1);
        ((api.androidx.appcompat.widget.SearchView) self).mClearingFocus = i1;
        return;
    }

    /** forceSuggestionQuery()V */
    public static void forceSuggestionQuery(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 29;
                    if (i0 < i1) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    api.androidx.appcompat.widget.SearchView$Api29Impl.refreshAutoCompleteResults(o0);
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.appcompat.widget.SearchView.PRE_API_29_HIDDEN_METHOD_INVOKER;
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector) o0).doBeforeTextChanged(o1);
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.androidx.appcompat.widget.SearchView$PreQAutoCompleteTextViewReflector) o0).doAfterTextChanged(o1);
                case 3:
                    return;
            }
        }
    }

    /** getImeOptions()I */
    public static int getImeOptions(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
        i0 = ((api.android.widget.TextView) o0).getImeOptions();
        return i0;
    }

    /** getInputType()I */
    public static int getInputType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
        i0 = ((api.android.widget.TextView) o0).getInputType();
        return i0;
    }

    /** getMaxWidth()I */
    public static int getMaxWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.SearchView) self).mMaxWidth;
        return i0;
    }

    /** getQuery()Ljava/lang/CharSequence; */
    public static Object getQuery(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
        o0 = ((api.android.widget.EditText) o0).getText();
        return o0;
    }

    /** getQueryHint()Ljava/lang/CharSequence; */
    public static Object getQueryHint(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mQueryHint;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    i0 = ((api.android.app.SearchableInfo) o0).getHintId();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.android.view.View) self).getContext();
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    i1 = ((api.android.app.SearchableInfo) o1).getHintId();
                    o0 = ((api.android.content.Context) o0).getText(i1);
                    block = 6; continue;
                case 5:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mDefaultQueryHint;
                case 6:
                    return o0;
            }
        }
    }

    /** getSuggestionCommitIconResId()I */
    public static int getSuggestionCommitIconResId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.SearchView) self).mSuggestionCommitIconResId;
        return i0;
    }

    /** getSuggestionRowLayout()I */
    public static int getSuggestionRowLayout(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.SearchView) self).mSuggestionRowLayout;
        return i0;
    }

    /** getSuggestionsAdapter()Landroidx/cursoradapter/widget/CursorAdapter; */
    public static Object getSuggestionsAdapter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mSuggestionsAdapter;
        return o0;
    }

    /** isIconfiedByDefault()Z */
    public static int isIconfiedByDefault(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.SearchView) self).mIconifiedByDefault;
        return i0;
    }

    /** isIconified()Z */
    public static int isIconified(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.SearchView) self).mIconified;
        return i0;
    }

    /** isQueryRefinementEnabled()Z */
    public static int isQueryRefinementEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.SearchView) self).mQueryRefinement;
        return i0;
    }

    /** isSubmitButtonEnabled()Z */
    public static int isSubmitButtonEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.SearchView) self).mSubmitButtonEnabled;
        return i0;
    }

    /** launchQuerySearch(ILjava/lang/String;Ljava/lang/String;)V */
    public static void launchQuerySearch(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, oA1 = null;
        int i2 = 0, i3 = 0, i5 = 0;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        o1 = "android.intent.action.SEARCH";
        o0 = self;
        o4 = arg3;
        i5 = arg1;
        o6 = arg2;
        oA1 = ((api.androidx.appcompat.widget.SearchView) o0).createIntent(o1, o2, o3, o4, i5, o6);
        arg2 = ((api.android.view.View) self).getContext();
        ((api.android.content.Context) arg2).startActivity(oA1);
        return;
    }

    /** onActionViewCollapsed()V */
    public static void onActionViewCollapsed(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        o0 = "";
        i1 = 0;
        o1 = null;
        ((api.androidx.appcompat.widget.SearchView) self).setQuery(o0, i1);
        ((api.androidx.appcompat.widget.SearchView) self).clearFocus();
        i0 = 1;
        ((api.androidx.appcompat.widget.SearchView) self).updateViewsVisibility(i0);
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
        i2 = ((api.androidx.appcompat.widget.SearchView) self).mCollapsedImeOptions;
        ((api.android.widget.TextView) o0).setImeOptions(i2);
        ((api.androidx.appcompat.widget.SearchView) self).mExpandedInActionView = i1;
        return;
    }

    /** onActionViewExpanded()V */
    public static void onActionViewExpanded(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).mExpandedInActionView;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.androidx.appcompat.widget.SearchView) self).mExpandedInActionView = i0;
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    i0 = ((api.android.widget.TextView) o0).getImeOptions();
                    ((api.androidx.appcompat.widget.SearchView) self).mCollapsedImeOptions = i0;
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    i2 = 0x2000000;
                    i0 = i0 | i2;
                    ((api.android.widget.TextView) o1).setImeOptions(i0);
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    o1 = "";
                    ((api.android.widget.TextView) o0).setText(o1);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.SearchView) self).setIconified(i0);
                    return;
            }
        }
    }

    /** onCloseClicked()V */
    public static void onCloseClicked(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    o0 = ((api.android.widget.EditText) o0).getText();
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    i1 = 1;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).mIconifiedByDefault;
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mOnCloseListener;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = ((api.androidx.appcompat.widget.SearchView$OnCloseListener) o0).onClose();
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    ((api.androidx.appcompat.widget.SearchView) self).clearFocus();
                    ((api.androidx.appcompat.widget.SearchView) self).updateViewsVisibility(i1);
                    block = 6; continue;
                case 5:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    o2 = "";
                    ((api.android.widget.TextView) o0).setText(o2);
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.android.view.View) o0).requestFocus();
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) o0).setImeVisibility(i1);
                case 6:
                    return;
            }
        }
    }

    /** onDetachedFromWindow()V */
    public static void onDetachedFromWindow(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mUpdateDrawableStateRunnable;
        ((api.android.view.View) self).removeCallbacks(o0);
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mReleaseCursorRunnable;
        ((api.android.view.View) self).post(o0);
        ((api.android.view.View) self).$parent$onDetachedFromWindow();
        return;
    }

    /** onItemClicked(IILjava/lang/String;)Z */
    public static int onItemClicked(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null, oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.androidx.appcompat.widget.SearchView) self).mOnSuggestionListener;
                    iA3 = 0;
                    arg3 = null;
                    if (oA2 == null) { block = 4; continue; }
                case 1:
                    arg2 = ((api.androidx.appcompat.widget.SearchView$OnSuggestionListener) oA2).onSuggestionClick(arg1);
                    if (arg2 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    return iA3;
                case 4:
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.appcompat.widget.SearchView) self).launchSuggestion(arg1, iA3, oA2);
                    oA1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) oA1).setImeVisibility(iA3);
                    ((api.androidx.appcompat.widget.SearchView) self).dismissSuggestions();
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** onItemSelected(I)Z */
    public static int onItemSelected(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mOnSuggestionListener;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.SearchView$OnSuggestionListener) o0).onSuggestionSelect(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 4:
                    ((api.androidx.appcompat.widget.SearchView) self).rewriteQueryFromSuggestion(arg1);
                    arg1 = 1;
                    return arg1;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null, oA2 = null, oA3 = null, oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    if (arg1 == 0) { block = 4; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    oA2 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextViewBounds;
                    ((api.androidx.appcompat.widget.SearchView) self).getChildBoundsWithinSearchView(oA1, oA2);
                    oA1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrtTextViewBoundsExpanded;
                    oA2 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextViewBounds;
                    arg4 = ((api.android.graphics.Rect) oA2).left;
                    arg2 = ((api.android.graphics.Rect) oA2).right;
                    arg5 = arg5 - arg3;
                    arg3 = 0;
                    oA3 = null;
                    ((api.android.graphics.Rect) oA1).set(arg4, arg3, arg2, arg5);
                    oA1 = ((api.androidx.appcompat.widget.SearchView) self).mTouchDelegate;
                    if (oA1 != null) { block = 3; continue; }
                case 2:
                    oA1 = api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate.$allocate();
                    oA2 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrtTextViewBoundsExpanded;
                    oA3 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextViewBounds;
                    oA4 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) oA1).$init(oA2, oA3, oA4);
                    ((api.androidx.appcompat.widget.SearchView) self).mTouchDelegate = oA1;
                    ((api.android.view.View) self).setTouchDelegate(oA1);
                    block = 4; continue;
                case 3:
                    oA2 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrtTextViewBoundsExpanded;
                    oA3 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextViewBounds;
                    ((api.androidx.appcompat.widget.SearchView$UpdatableTouchDelegate) oA1).setBounds(oA2, oA3);
                case 4:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).isIconified();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).$parent$onMeasure(arg1, arg2);
                    return;
                case 2:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg1);
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    i1 = -2147483648;
                    i2 = 0x40000000;
                    if (i0 == i1) { block = 11; continue; }
                case 3:
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    if (i0 == i2) { block = 6; continue; }
                case 5:
                    block = 14; continue;
                case 6:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).mMaxWidth;
                    if (i0 <= 0) { block = 14; continue; }
                case 7:
                    arg1 = api.java.lang.Math.min(i0, arg1);
                    block = 14; continue;
                case 8:
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).mMaxWidth;
                    if (arg1 <= 0) { block = 10; continue; }
                case 9:
                    block = 14; continue;
                case 10:
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).getPreferredWidth();
                    block = 14; continue;
                case 11:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).mMaxWidth;
                    if (i0 <= 0) { block = 13; continue; }
                case 12:
                    arg1 = api.java.lang.Math.min(i0, arg1);
                    block = 14; continue;
                case 13:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).getPreferredWidth();
                    arg1 = api.java.lang.Math.min(i0, arg1);
                case 14:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg2);
                    arg2 = api.android.view.View$MeasureSpec.getSize(arg2);
                    if (i0 == i1) { block = 18; continue; }
                case 15:
                    if (i0 == 0) { block = 17; continue; }
                case 16:
                    block = 19; continue;
                case 17:
                    arg2 = ((api.androidx.appcompat.widget.SearchView) self).getPreferredHeight();
                    block = 19; continue;
                case 18:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).getPreferredHeight();
                    arg2 = api.java.lang.Math.min(i0, arg2);
                case 19:
                    arg1 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg1, i2);
                    arg2 = api.android.view.View$MeasureSpec.makeMeasureSpec(arg2, i2);
                    ((api.androidx.appcompat.widget.LinearLayoutCompat) self).$parent$onMeasure(arg1, arg2);
                    return;
            }
        }
    }

    /** onQueryRefine(Ljava/lang/CharSequence;)V */
    public static void onQueryRefine(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SearchView) self).setQuery(arg1);
        return;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.appcompat.widget.SearchView$SavedState ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(arg1);
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.SearchView$SavedState.class);
                    o0 = ((api.androidx.customview.view.AbsSavedState) arg1).getSuperState();
                    ((api.android.view.View) self).$parent$onRestoreInstanceState(o0);
                    iA1 = ((api.androidx.appcompat.widget.SearchView$SavedState) arg1).isIconified;
                    ((api.androidx.appcompat.widget.SearchView) self).updateViewsVisibility(iA1);
                    ((api.android.view.View) self).requestLayout();
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        o0 = ((api.android.view.View) self).$parent$onSaveInstanceState();
        o1 = api.androidx.appcompat.widget.SearchView$SavedState.$allocate();
        ((api.androidx.appcompat.widget.SearchView$SavedState) o1).$init(o0);
        i0 = ((api.androidx.appcompat.widget.SearchView) self).isIconified();
        ((api.androidx.appcompat.widget.SearchView$SavedState) o1).isIconified = i0;
        return o1;
    }

    /** onSearchClicked()V */
    public static void onSearchClicked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.SearchView) self).updateViewsVisibility(i0);
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.android.view.View) o0).requestFocus();
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    i1 = 1;
                    ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) o0).setImeVisibility(i1);
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mOnSearchClickListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View$OnClickListener) o0).onClick(self);
                case 2:
                    return;
            }
        }
    }

    /** onSubmitQuery()V */
    public static void onSubmitQuery(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    o0 = ((api.android.widget.EditText) o0).getText();
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i1 = api.android.text.TextUtils.getTrimmedLength(o0);
                    if (i1 <= 0) { block = 7; continue; }
                case 2:
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mOnQueryChangeListener;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.lang.CharSequence) o0).$toString();
                    i1 = ((api.androidx.appcompat.widget.SearchView$OnQueryTextListener) o1).onQueryTextSubmit(o2);
                    if (i1 != 0) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.java.lang.CharSequence) o0).$toString();
                    ((api.androidx.appcompat.widget.SearchView) self).launchQuerySearch(i2, o1, o0);
                case 6:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) o0).setImeVisibility(i2);
                    ((api.androidx.appcompat.widget.SearchView) self).dismissSuggestions();
                case 7:
                    return;
            }
        }
    }

    /** onSuggestionsKey(Landroid/view/View;ILandroid/view/KeyEvent;)Z */
    public static int onSuggestionsKey(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).mSuggestionsAdapter;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    iA1 = ((api.android.view.KeyEvent) arg3).getAction();
                    if (iA1 != 0) { block = 20; continue; }
                case 5:
                    iA1 = ((api.android.view.KeyEvent) arg3).hasNoModifiers();
                    if (iA1 == 0) { block = 20; continue; }
                case 6:
                    iA1 = 66;
                    if (arg2 == iA1) { block = 19; continue; }
                case 7:
                    iA1 = 84;
                    if (arg2 == iA1) { block = 19; continue; }
                case 8:
                    iA1 = 61;
                    if (arg2 != iA1) { block = 10; continue; }
                case 9:
                    block = 19; continue;
                case 10:
                    iA1 = 21;
                    if (arg2 == iA1) { block = 15; continue; }
                case 11:
                    iA3 = 22;
                    if (arg2 != iA3) { block = 13; continue; }
                case 12:
                    block = 15; continue;
                case 13:
                    iA1 = 19;
                    if (arg2 != iA1) { block = 20; continue; }
                case 14:
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.android.widget.AutoCompleteTextView) arg1).getListSelection();
                    return i0;
                case 15:
                    if (arg2 != iA1) { block = 17; continue; }
                case 16:
                    iA1 = i0;
                    block = 18; continue;
                case 17:
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    iA1 = ((api.android.widget.TextView) arg1).length();
                case 18:
                    oA2 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.android.widget.EditText) oA2).setSelection(iA1);
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.android.widget.AutoCompleteTextView) arg1).setListSelection(i0);
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.android.widget.AutoCompleteTextView) arg1).clearListSelection();
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.androidx.appcompat.widget.SearchView$SearchAutoComplete) arg1).ensureImeVisible();
                    iA1 = 1;
                    return iA1;
                case 19:
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    iA1 = ((api.android.widget.AutoCompleteTextView) arg1).getListSelection();
                    arg2 = 0;
                    oA2 = null;
                    iA1 = ((api.androidx.appcompat.widget.SearchView) self).onItemClicked(iA1, i0, oA2);
                    return iA1;
                case 20:
                    return i0;
            }
        }
    }

    /** onTextChanged(Ljava/lang/CharSequence;)V */
    public static void onTextChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    o0 = ((api.android.widget.EditText) o0).getText();
                    ((api.androidx.appcompat.widget.SearchView) self).mUserQuery = o0;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    i1 = i0 ^ 1;
                    ((api.androidx.appcompat.widget.SearchView) self).updateSubmitButton(i1);
                    ((api.androidx.appcompat.widget.SearchView) self).updateVoiceButton(i0);
                    ((api.androidx.appcompat.widget.SearchView) self).updateCloseButton();
                    ((api.androidx.appcompat.widget.SearchView) self).updateSubmitArea();
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mOnQueryChangeListener;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mOldQueryText;
                    i0 = api.android.text.TextUtils.$equals(arg1, o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mOnQueryChangeListener;
                    o1 = ((api.java.lang.CharSequence) arg1).$toString();
                    ((api.androidx.appcompat.widget.SearchView$OnQueryTextListener) o0).onQueryTextChange(o1);
                case 3:
                    arg1 = ((api.java.lang.CharSequence) arg1).$toString();
                    ((api.androidx.appcompat.widget.SearchView) self).mOldQueryText = arg1;
                    return;
            }
        }
    }

    /** onTextFocusChanged()V */
    public static void onTextFocusChanged(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).isIconified();
                    ((api.androidx.appcompat.widget.SearchView) self).updateViewsVisibility(i0);
                    ((api.androidx.appcompat.widget.SearchView) self).postUpdateFocusedState();
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    i0 = ((api.android.view.View) o0).hasFocus();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SearchView) self).forceSuggestionQuery();
                case 2:
                    return;
            }
        }
    }

    /** onVoiceClicked()V */
    public static void onVoiceClicked(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchable;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    try {
                        i1 = ((api.android.app.SearchableInfo) o0).getVoiceSearchLaunchWebSearch();
                        if (i1 == 0) { block = 4; continue; }
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o1 = ((api.androidx.appcompat.widget.SearchView) self).mVoiceWebSearchIntent;
                        o0 = ((api.androidx.appcompat.widget.SearchView) self).createVoiceWebSearchIntent(o1, o0);
                        o1 = ((api.android.view.View) self).getContext();
                        ((api.android.content.Context) o1).startActivity(o0);
                        block = 8; continue;
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i1 = ((api.android.app.SearchableInfo) o0).getVoiceSearchLaunchRecognizer();
                        if (i1 == 0) { block = 8; continue; }
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        o1 = ((api.androidx.appcompat.widget.SearchView) self).mVoiceAppSearchIntent;
                        o0 = ((api.androidx.appcompat.widget.SearchView) self).createVoiceAppSearchIntent(o1, o0);
                        o1 = ((api.android.view.View) self).getContext();
                        ((api.android.content.Context) o1).startActivity(o0);
                    } catch (caught.api.android.content.ActivityNotFoundException error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = "SearchView";
                    o1 = "Could not find voice search activity";
                    api.io.sentry.android.core.SentryLogcatAdapter.f(o0, o1);
                case 8:
                    return;
            }
        }
    }

    /** onWindowFocusChanged(Z)V */
    public static void onWindowFocusChanged(Object self, int arg1) throws Throwable {
        ((api.android.view.View) self).$parent$onWindowFocusChanged(arg1);
        ((api.androidx.appcompat.widget.SearchView) self).postUpdateFocusedState();
        return;
    }

    /** requestFocus(ILandroid/graphics/Rect;)Z */
    public static int requestFocus(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).mClearingFocus;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.android.view.View) self).isFocusable();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).isIconified();
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    arg1 = ((api.android.view.View) o0).requestFocus(arg1, arg2);
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.appcompat.widget.SearchView) self).updateViewsVisibility(i1);
                case 7:
                    return arg1;
                case 8:
                    arg1 = ((api.android.view.View) self).$parent$requestFocus(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** setAppSearchData(Landroid/os/Bundle;)V */
    public static void setAppSearchData(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SearchView) self).mAppSearchData = arg1;
        return;
    }

    /** setIconified(Z)V */
    public static void setIconified(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SearchView) self).onCloseClicked();
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.widget.SearchView) self).onSearchClicked();
                case 3:
                    return;
            }
        }
    }

    /** setIconifiedByDefault(Z)V */
    public static void setIconifiedByDefault(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SearchView) self).mIconifiedByDefault;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.androidx.appcompat.widget.SearchView) self).mIconifiedByDefault = arg1;
                    ((api.androidx.appcompat.widget.SearchView) self).updateViewsVisibility(arg1);
                    ((api.androidx.appcompat.widget.SearchView) self).updateQueryHint();
                    return;
            }
        }
    }

    /** setImeOptions(I)V */
    public static void setImeOptions(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
        ((api.android.widget.TextView) o0).setImeOptions(arg1);
        return;
    }

    /** setInputType(I)V */
    public static void setInputType(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
        ((api.android.widget.TextView) o0).setInputType(arg1);
        return;
    }

    /** setMaxWidth(I)V */
    public static void setMaxWidth(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SearchView) self).mMaxWidth = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setOnCloseListener(Landroidx/appcompat/widget/SearchView$OnCloseListener;)V */
    public static void setOnCloseListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SearchView) self).mOnCloseListener = arg1;
        return;
    }

    /** setOnQueryTextFocusChangeListener(Landroid/view/View$OnFocusChangeListener;)V */
    public static void setOnQueryTextFocusChangeListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SearchView) self).mOnQueryTextFocusChangeListener = arg1;
        return;
    }

    /** setOnQueryTextListener(Landroidx/appcompat/widget/SearchView$OnQueryTextListener;)V */
    public static void setOnQueryTextListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SearchView) self).mOnQueryChangeListener = arg1;
        return;
    }

    /** setOnSearchClickListener(Landroid/view/View$OnClickListener;)V */
    public static void setOnSearchClickListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SearchView) self).mOnSearchClickListener = arg1;
        return;
    }

    /** setOnSuggestionListener(Landroidx/appcompat/widget/SearchView$OnSuggestionListener;)V */
    public static void setOnSuggestionListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SearchView) self).mOnSuggestionListener = arg1;
        return;
    }

    /** setQuery(Ljava/lang/CharSequence;Z)V */
    public static void setQuery$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    ((api.android.widget.TextView) o0).setText(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    i1 = ((api.android.widget.TextView) o0).length();
                    ((api.android.widget.EditText) o0).setSelection(i1);
                    ((api.androidx.appcompat.widget.SearchView) self).mUserQuery = arg1;
                case 2:
                    if (arg2 == 0) { block = 5; continue; }
                case 3:
                    iA1 = api.android.text.TextUtils.isEmpty(arg1);
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.widget.SearchView) self).onSubmitQuery();
                case 5:
                    return;
            }
        }
    }

    /** setQueryHint(Ljava/lang/CharSequence;)V */
    public static void setQueryHint(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SearchView) self).mQueryHint = arg1;
        ((api.androidx.appcompat.widget.SearchView) self).updateQueryHint();
        return;
    }

    /** setQueryRefinementEnabled(Z)V */
    public static void setQueryRefinementEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.SearchView) self).mQueryRefinement = arg1;
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSuggestionsAdapter;
                    i1 = (o0 instanceof api.androidx.appcompat.widget.SuggestionsAdapter ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.androidx.appcompat.widget.SuggestionsAdapter.class);
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = 2;
                    block = 4; continue;
                case 3:
                    arg1 = 1;
                case 4:
                    ((api.androidx.appcompat.widget.SuggestionsAdapter) o0).setQueryRefinement(arg1);
                case 5:
                    return;
            }
        }
    }

    /** setSearchableInfo(Landroid/app/SearchableInfo;)V */
    public static void setSearchableInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.SearchView) self).mSearchable = arg1;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SearchView) self).updateSearchAutoComplete();
                    ((api.androidx.appcompat.widget.SearchView) self).updateQueryHint();
                case 2:
                    iA1 = ((api.androidx.appcompat.widget.SearchView) self).hasVoiceSearch();
                    ((api.androidx.appcompat.widget.SearchView) self).mVoiceButtonEnabled = iA1;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    o0 = "nm";
                    ((api.android.widget.TextView) arg1).setPrivateImeOptions(o0);
                case 4:
                    iA1 = ((api.androidx.appcompat.widget.SearchView) self).isIconified();
                    ((api.androidx.appcompat.widget.SearchView) self).updateViewsVisibility(iA1);
                    return;
            }
        }
    }

    /** setSubmitButtonEnabled(Z)V */
    public static void setSubmitButtonEnabled(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SearchView) self).mSubmitButtonEnabled = arg1;
        arg1 = ((api.androidx.appcompat.widget.SearchView) self).isIconified();
        ((api.androidx.appcompat.widget.SearchView) self).updateViewsVisibility(arg1);
        return;
    }

    /** setSuggestionsAdapter(Landroidx/cursoradapter/widget/CursorAdapter;)V */
    public static void setSuggestionsAdapter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.widget.SearchView) self).mSuggestionsAdapter = arg1;
        o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
        ((api.android.widget.AutoCompleteTextView) o0).setAdapter(arg1);
        return;
    }

    /** updateFocusedState()V */
    public static void updateFocusedState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SearchView) self).mSearchSrcTextView;
                    i0 = ((api.android.view.View) o0).hasFocus();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.android.view.ViewGroup.FOCUSED_STATE_SET;
                    block = 3; continue;
                case 2:
                    o0 = api.android.view.ViewGroup.EMPTY_STATE_SET;
                case 3:
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSearchPlate;
                    o1 = ((api.android.view.View) o1).getBackground();
                    if (o1 == null) { block = 5; continue; }
                case 4:
                    ((api.android.graphics.drawable.Drawable) o1).setState(o0);
                case 5:
                    o1 = ((api.androidx.appcompat.widget.SearchView) self).mSubmitArea;
                    o1 = ((api.android.view.View) o1).getBackground();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.android.graphics.drawable.Drawable) o1).setState(o0);
                case 7:
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }
}
