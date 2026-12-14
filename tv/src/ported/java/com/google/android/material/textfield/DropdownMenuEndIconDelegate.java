package com.google.android.material.textfield;

/** DropdownMenuEndIconDelegate.java */
class DropdownMenuEndIconDelegate extends com.google.android.material.textfield.EndIconDelegate {
    private static final int DEFAULT_ANIMATION_FADE_IN_DURATION = 67;
    private static final int DEFAULT_ANIMATION_FADE_OUT_DURATION = 50;
    private static final boolean IS_LOLLIPOP;
    private android.view.accessibility.AccessibilityManager accessibilityManager;
    private final int animationFadeInDuration;
    private final android.animation.TimeInterpolator animationFadeInterpolator;
    private final int animationFadeOutDuration;
    private android.widget.AutoCompleteTextView autoCompleteTextView;
    private long dropdownPopupActivatedAt;
    private boolean dropdownPopupDirty;
    private boolean editTextHasFocus;
    private android.animation.ValueAnimator fadeInAnim;
    private android.animation.ValueAnimator fadeOutAnim;
    private boolean isEndIconChecked;
    private final android.view.View.OnFocusChangeListener onEditTextFocusChangeListener;
    private final android.view.View.OnClickListener onIconClickListener;
    private final androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener touchExplorationStateChangeListener;

    static {
        IS_LOLLIPOP = true;
    }

    public DropdownMenuEndIconDelegate(com.google.android.material.textfield.EndCompoundLayout endCompoundLayout) {
        super(endCompoundLayout);
        com.google.android.material.textfield.i item = new com.google.android.material.textfield.i(this);
        this.onIconClickListener = item;
        com.google.android.material.textfield.j item2 = new com.google.android.material.textfield.j(this);
        this.onEditTextFocusChangeListener = item2;
        com.google.android.material.textfield.k item3 = new com.google.android.material.textfield.k(this);
        this.touchExplorationStateChangeListener = item3;
        this.dropdownPopupActivatedAt = 9223372036854775807L;
        android.content.Context context = ((android.view.View) endCompoundLayout).getContext();
        int value = com.google.android.material.R.attr.motionDurationShort3;
        int value2 = com.google.android.material.motion.MotionUtils.resolveThemeDuration(context, value, 67);
        this.animationFadeInDuration = value2;
        android.content.Context context2 = ((android.view.View) endCompoundLayout).getContext();
        int value3 = com.google.android.material.R.attr.motionDurationShort3;
        int value4 = com.google.android.material.motion.MotionUtils.resolveThemeDuration(context2, value3, 50);
        this.animationFadeOutDuration = value4;
        android.content.Context context3 = ((android.view.View) endCompoundLayout).getContext();
        int value5 = com.google.android.material.R.attr.motionEasingLinearInterpolator;
        android.animation.TimeInterpolator timeInterpolator = com.google.android.material.animation.AnimationUtils.LINEAR_INTERPOLATOR;
        android.animation.TimeInterpolator timeInterpolator2 = com.google.android.material.motion.MotionUtils.resolveThemeInterpolator(context3, value5, timeInterpolator);
        this.animationFadeInterpolator = timeInterpolator2;
    }

    public static void a(com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate) {
        dropdownMenuEndIconDelegate.lambda$afterEditTextChanged$3();
    }

    public static android.animation.ValueAnimator access$000(com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate) {
        return dropdownMenuEndIconDelegate.fadeInAnim;
    }

    public static void b(com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate, boolean flag) {
        dropdownMenuEndIconDelegate.lambda$new$2(flag);
    }

    public static void c(com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate, android.animation.ValueAnimator valueAnimator) {
        dropdownMenuEndIconDelegate.lambda$getAlphaAnimator$6(valueAnimator);
    }

    private static android.widget.AutoCompleteTextView castAutoCompleteTextViewOrThrow(android.widget.EditText editText) {
        boolean flag = editText instanceof android.widget.AutoCompleteTextView;
        if (!flag) {
            RuntimeException runtimeException = new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
            throw runtimeException;
        }
        return (android.widget.AutoCompleteTextView) editText;
    }

    public static void d(com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate, android.view.View view, boolean flag) {
        dropdownMenuEndIconDelegate.lambda$new$1(view, flag);
    }

    public static boolean e(com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate, android.view.View view, android.view.MotionEvent motionEvent) {
        return dropdownMenuEndIconDelegate.lambda$setUpDropdownShowHideBehavior$4(view, motionEvent);
    }

    public static void f(com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate) {
        dropdownMenuEndIconDelegate.lambda$setUpDropdownShowHideBehavior$5();
    }

    public static void g(com.google.android.material.textfield.DropdownMenuEndIconDelegate dropdownMenuEndIconDelegate, android.view.View view) {
        dropdownMenuEndIconDelegate.lambda$new$0(view);
    }

    private android.animation.ValueAnimator getAlphaAnimator(int value, float[] array) {
        android.animation.ValueAnimator valueAnimator = android.animation.ValueAnimator.ofFloat(array);
        android.animation.TimeInterpolator timeInterpolator = this.animationFadeInterpolator;
        valueAnimator.setInterpolator(timeInterpolator);
        long value2 = (long) value;
        valueAnimator.setDuration(value2);
        com.google.android.material.textfield.f item = new com.google.android.material.textfield.f(this);
        valueAnimator.addUpdateListener((android.animation.ValueAnimator.AnimatorUpdateListener) item);
        return valueAnimator;
    }

    private void initAnimators() {
        int value = this.animationFadeInDuration;
        float[] array = new float[2];
        array[0] = 0.0f;
        array[1] = 1.0f;
        android.animation.ValueAnimator valueAnimator = this.getAlphaAnimator(value, array);
        this.fadeInAnim = valueAnimator;
        int value2 = this.animationFadeOutDuration;
        float[] array2 = new float[2];
        array2[0] = 1.0f;
        array2[1] = 0.0f;
        android.animation.ValueAnimator valueAnimator2 = this.getAlphaAnimator(value2, array2);
        this.fadeOutAnim = valueAnimator2;
        com.google.android.material.textfield.DropdownMenuEndIconDelegate$1 item = new com.google.android.material.textfield.DropdownMenuEndIconDelegate$1(this);
        ((android.animation.Animator) valueAnimator2).addListener((android.animation.Animator.AnimatorListener) item);
    }

    private boolean isDropdownPopupActive() {
        long value = System.currentTimeMillis();
        long value2 = this.dropdownPopupActivatedAt;
        long value3 = (value - value2);
        int value4 = Long.compare(value3, 0L);
        if (value4 < 0) {
            return true;
        }
        int value5 = Long.compare(value3, 300L);
        if (value5 <= 0) {
            return false;
        }
        return true;
    }

    private void lambda$afterEditTextChanged$3() {
        android.widget.AutoCompleteTextView autoCompleteTextView2 = this.autoCompleteTextView;
        boolean flag = autoCompleteTextView2.isPopupShowing();
        this.setEndIconChecked(flag);
        this.dropdownPopupDirty = flag;
    }

    private void lambda$getAlphaAnimator$6(android.animation.ValueAnimator valueAnimator) {
        Object object = valueAnimator.getAnimatedValue();
        Float item = (Float) object;
        float value = item.floatValue();
        com.google.android.material.internal.CheckableImageButton checkableImageButton = this.endIconView;
        ((android.view.View) checkableImageButton).setAlpha(value);
    }

    private void lambda$new$0(android.view.View view) {
        this.showHideDropdown();
    }

    private void lambda$new$1(android.view.View view, boolean flag) {
        this.editTextHasFocus = flag;
        this.refreshIconState();
        if (flag) {
            return;
        }
        this.setEndIconChecked(false);
        this.dropdownPopupDirty = false;
    }

    private void lambda$new$2(boolean flag) {
        android.widget.AutoCompleteTextView autoCompleteTextView2 = this.autoCompleteTextView;
        if (autoCompleteTextView2 == null) {
            return;
        }
        boolean flag2 = com.google.android.material.textfield.EditTextUtils.isEditable((android.widget.EditText) autoCompleteTextView2);
        if (flag2) {
            return;
        }
        com.google.android.material.internal.CheckableImageButton checkableImageButton = this.endIconView;
        if (!flag) {
            androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 1);
            return;
        }
        androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 2);
    }

    private boolean lambda$setUpDropdownShowHideBehavior$4(android.view.View view, android.view.MotionEvent motionEvent) {
        int value = motionEvent.getAction();
        if (value != 1) {
            return false;
        }
        boolean flag = this.isDropdownPopupActive();
        if (!flag) {
            this.showHideDropdown();
            this.updateDropdownPopupDirty();
            return false;
        }
        this.dropdownPopupDirty = false;
        this.showHideDropdown();
        this.updateDropdownPopupDirty();
        return false;
    }

    private void lambda$setUpDropdownShowHideBehavior$5() {
        this.updateDropdownPopupDirty();
        this.setEndIconChecked(false);
    }

    private void setEndIconChecked(boolean flag) {
        boolean flag2 = this.isEndIconChecked;
        if (flag2 == flag) {
            return;
        }
        this.isEndIconChecked = flag;
        android.animation.ValueAnimator valueAnimator = this.fadeInAnim;
        valueAnimator.cancel();
        android.animation.ValueAnimator valueAnimator2 = this.fadeOutAnim;
        valueAnimator2.start();
    }

    private void setUpDropdownShowHideBehavior() {
        android.widget.AutoCompleteTextView autoCompleteTextView2 = this.autoCompleteTextView;
        com.google.android.material.textfield.g item = new com.google.android.material.textfield.g(this);
        ((android.view.View) autoCompleteTextView2).setOnTouchListener((android.view.View.OnTouchListener) item);
        boolean flag = com.google.android.material.textfield.DropdownMenuEndIconDelegate.IS_LOLLIPOP;
        if (!flag) {
            android.widget.AutoCompleteTextView autoCompleteTextView3 = this.autoCompleteTextView;
            autoCompleteTextView3.setThreshold(0);
            return;
        }
        android.widget.AutoCompleteTextView autoCompleteTextView4 = this.autoCompleteTextView;
        com.google.android.material.textfield.h item2 = new com.google.android.material.textfield.h(this);
        autoCompleteTextView4.setOnDismissListener((android.widget.AutoCompleteTextView.OnDismissListener) item2);
        android.widget.AutoCompleteTextView autoCompleteTextView5 = this.autoCompleteTextView;
        autoCompleteTextView5.setThreshold(0);
    }

    private void showHideDropdown() {
        android.widget.AutoCompleteTextView autoCompleteTextView2 = this.autoCompleteTextView;
        if (autoCompleteTextView2 != null) {
            boolean flag = this.isDropdownPopupActive();
            if (!flag) {
                boolean flag2 = this.dropdownPopupDirty;
                if (flag2) {
                    this.dropdownPopupDirty = false;
                    return;
                }
                boolean flag3 = com.google.android.material.textfield.DropdownMenuEndIconDelegate.IS_LOLLIPOP;
                if (!flag3) {
                    boolean flag4 = this.isEndIconChecked;
                    boolean flag5 = (flag4 ^ true);
                    this.isEndIconChecked = flag5;
                    this.refreshIconState();
                    boolean flag6 = this.isEndIconChecked;
                    if (!flag6) {
                        android.widget.AutoCompleteTextView autoCompleteTextView3 = this.autoCompleteTextView;
                        autoCompleteTextView3.dismissDropDown();
                        return;
                    }
                    android.widget.AutoCompleteTextView autoCompleteTextView4 = this.autoCompleteTextView;
                    ((android.view.View) autoCompleteTextView4).requestFocus();
                    android.widget.AutoCompleteTextView autoCompleteTextView5 = this.autoCompleteTextView;
                    autoCompleteTextView5.showDropDown();
                    return;
                }
                boolean flag7 = this.isEndIconChecked;
                boolean flag8 = (flag7 ^ true);
                this.setEndIconChecked(flag8);
                boolean flag9 = this.isEndIconChecked;
                if (!flag9) {
                    android.widget.AutoCompleteTextView autoCompleteTextView6 = this.autoCompleteTextView;
                    autoCompleteTextView6.dismissDropDown();
                    return;
                }
                android.widget.AutoCompleteTextView autoCompleteTextView7 = this.autoCompleteTextView;
                ((android.view.View) autoCompleteTextView7).requestFocus();
                android.widget.AutoCompleteTextView autoCompleteTextView8 = this.autoCompleteTextView;
                autoCompleteTextView8.showDropDown();
                return;
            }
            this.dropdownPopupDirty = false;
            boolean flag10 = this.dropdownPopupDirty;
            if (flag10) {
                this.dropdownPopupDirty = false;
                return;
            }
            boolean flag11 = com.google.android.material.textfield.DropdownMenuEndIconDelegate.IS_LOLLIPOP;
            if (!flag11) {
                boolean flag12 = this.isEndIconChecked;
                boolean flag13 = (flag12 ^ true);
                this.isEndIconChecked = flag13;
                this.refreshIconState();
                boolean flag14 = this.isEndIconChecked;
                if (!flag14) {
                    android.widget.AutoCompleteTextView autoCompleteTextView9 = this.autoCompleteTextView;
                    autoCompleteTextView9.dismissDropDown();
                    return;
                }
                android.widget.AutoCompleteTextView autoCompleteTextView10 = this.autoCompleteTextView;
                ((android.view.View) autoCompleteTextView10).requestFocus();
                android.widget.AutoCompleteTextView autoCompleteTextView11 = this.autoCompleteTextView;
                autoCompleteTextView11.showDropDown();
                return;
            }
            boolean flag15 = this.isEndIconChecked;
            boolean flag16 = (flag15 ^ true);
            this.setEndIconChecked(flag16);
            boolean flag17 = this.isEndIconChecked;
            if (!flag17) {
                android.widget.AutoCompleteTextView autoCompleteTextView12 = this.autoCompleteTextView;
                autoCompleteTextView12.dismissDropDown();
                return;
            }
            android.widget.AutoCompleteTextView autoCompleteTextView13 = this.autoCompleteTextView;
            ((android.view.View) autoCompleteTextView13).requestFocus();
            android.widget.AutoCompleteTextView autoCompleteTextView14 = this.autoCompleteTextView;
            autoCompleteTextView14.showDropDown();
            return;
        }
    }

    private void updateDropdownPopupDirty() {
        this.dropdownPopupDirty = true;
        long value = System.currentTimeMillis();
        this.dropdownPopupActivatedAt = value;
    }

    public void afterEditTextChanged(android.text.Editable editable) {
        android.view.accessibility.AccessibilityManager accessibilityManager2 = this.accessibilityManager;
        boolean flag = accessibilityManager2.isTouchExplorationEnabled();
        if (!flag) {
            android.widget.AutoCompleteTextView autoCompleteTextView2 = this.autoCompleteTextView;
            com.google.android.material.textfield.l item = new com.google.android.material.textfield.l(this);
            ((android.view.View) autoCompleteTextView2).post((Runnable) item);
            return;
        }
        android.widget.AutoCompleteTextView autoCompleteTextView3 = this.autoCompleteTextView;
        boolean flag2 = com.google.android.material.textfield.EditTextUtils.isEditable((android.widget.EditText) autoCompleteTextView3);
        if (!flag2) {
            android.widget.AutoCompleteTextView autoCompleteTextView4 = this.autoCompleteTextView;
            com.google.android.material.textfield.l item2 = new com.google.android.material.textfield.l(this);
            ((android.view.View) autoCompleteTextView4).post((Runnable) item2);
            return;
        }
        com.google.android.material.internal.CheckableImageButton checkableImageButton = this.endIconView;
        boolean flag3 = ((android.view.View) checkableImageButton).hasFocus();
        if (flag3) {
            android.widget.AutoCompleteTextView autoCompleteTextView5 = this.autoCompleteTextView;
            com.google.android.material.textfield.l item3 = new com.google.android.material.textfield.l(this);
            ((android.view.View) autoCompleteTextView5).post((Runnable) item3);
            return;
        }
        android.widget.AutoCompleteTextView autoCompleteTextView6 = this.autoCompleteTextView;
        autoCompleteTextView6.dismissDropDown();
        android.widget.AutoCompleteTextView autoCompleteTextView7 = this.autoCompleteTextView;
        com.google.android.material.textfield.l item4 = new com.google.android.material.textfield.l(this);
        ((android.view.View) autoCompleteTextView7).post((Runnable) item4);
    }

    public int getIconContentDescriptionResId() {
        return com.google.android.material.R.string.exposed_dropdown_menu_content_description;
    }

    public int getIconDrawableResId() {
        boolean flag = com.google.android.material.textfield.DropdownMenuEndIconDelegate.IS_LOLLIPOP;
        if (!flag) {
            return com.google.android.material.R.drawable.mtrl_ic_arrow_drop_down;
        }
        int value = com.google.android.material.R.drawable.mtrl_dropdown_arrow;
        return value;
    }

    public android.view.View.OnFocusChangeListener getOnEditTextFocusChangeListener() {
        return this.onEditTextFocusChangeListener;
    }

    public android.view.View.OnClickListener getOnIconClickListener() {
        return this.onIconClickListener;
    }

    public androidx.core.view.accessibility.AccessibilityManagerCompat$TouchExplorationStateChangeListener getTouchExplorationStateChangeListener() {
        return this.touchExplorationStateChangeListener;
    }

    public boolean isBoxBackgroundModeSupported(int value) {
        if (value == 0) {
            return false;
        }
        return true;
    }

    public boolean isIconActivable() {
        return true;
    }

    public boolean isIconActivated() {
        return this.editTextHasFocus;
    }

    public boolean isIconCheckable() {
        return true;
    }

    public boolean isIconChecked() {
        return this.isEndIconChecked;
    }

    public void onEditTextAttached(android.widget.EditText editText) {
        android.widget.AutoCompleteTextView autoCompleteTextView = com.google.android.material.textfield.DropdownMenuEndIconDelegate.castAutoCompleteTextViewOrThrow(editText);
        this.autoCompleteTextView = autoCompleteTextView;
        this.setUpDropdownShowHideBehavior();
        com.google.android.material.textfield.TextInputLayout textInputLayout2 = this.textInputLayout;
        textInputLayout2.setErrorIconDrawable((android.graphics.drawable.Drawable) null);
        boolean flag = com.google.android.material.textfield.EditTextUtils.isEditable(editText);
        if (flag) {
            com.google.android.material.textfield.TextInputLayout textInputLayout3 = this.textInputLayout;
            textInputLayout3.setEndIconVisible(true);
            return;
        }
        android.view.accessibility.AccessibilityManager accessibilityManager2 = this.accessibilityManager;
        boolean flag2 = accessibilityManager2.isTouchExplorationEnabled();
        if (!flag2) {
            com.google.android.material.textfield.TextInputLayout textInputLayout4 = this.textInputLayout;
            textInputLayout4.setEndIconVisible(true);
            return;
        }
        com.google.android.material.internal.CheckableImageButton checkableImageButton = this.endIconView;
        androidx.core.view.ViewCompat.setImportantForAccessibility((android.view.View) checkableImageButton, 2);
        com.google.android.material.textfield.TextInputLayout textInputLayout5 = this.textInputLayout;
        textInputLayout5.setEndIconVisible(true);
    }

    public void onInitializeAccessibilityNodeInfo(android.view.View view, androidx.core.view.accessibility.AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        android.widget.AutoCompleteTextView autoCompleteTextView2 = this.autoCompleteTextView;
        boolean flag = com.google.android.material.textfield.EditTextUtils.isEditable((android.widget.EditText) autoCompleteTextView2);
        if (flag) {
            boolean flag2 = accessibilityNodeInfoCompat.isShowingHintText();
            if (!flag2) {
                return;
            }
            accessibilityNodeInfoCompat.setHintText((CharSequence) null);
            return;
        }
        Class type = android.widget.Spinner.class;
        String text = type.getName();
        accessibilityNodeInfoCompat.setClassName((CharSequence) text);
        boolean flag3 = accessibilityNodeInfoCompat.isShowingHintText();
        if (!flag3) {
            return;
        }
        accessibilityNodeInfoCompat.setHintText((CharSequence) null);
    }

    public void onPopulateAccessibilityEvent(android.view.View view, android.view.accessibility.AccessibilityEvent accessibilityEvent) {
        android.view.accessibility.AccessibilityManager accessibilityManager2 = this.accessibilityManager;
        boolean flag = accessibilityManager2.isEnabled();
        if (!flag) {
            return;
        }
        android.widget.AutoCompleteTextView autoCompleteTextView2 = this.autoCompleteTextView;
        boolean flag2 = com.google.android.material.textfield.EditTextUtils.isEditable((android.widget.EditText) autoCompleteTextView2);
        if (!flag2) {
            int value = accessibilityEvent.getEventType();
            if (value != 32768) {
                int value2 = accessibilityEvent.getEventType();
                if (value2 == 1) {
                    this.showHideDropdown();
                    this.updateDropdownPopupDirty();
                    return;
                }
                if (0 == 0) {
                    return;
                }
                this.showHideDropdown();
                this.updateDropdownPopupDirty();
                return;
            }
            boolean flag3 = this.isEndIconChecked;
            if (!flag3) {
                int value3 = accessibilityEvent.getEventType();
                if (value3 == 1) {
                    this.showHideDropdown();
                    this.updateDropdownPopupDirty();
                    return;
                }
                if (0 == 0) {
                    return;
                }
                this.showHideDropdown();
                this.updateDropdownPopupDirty();
                return;
            }
            android.widget.AutoCompleteTextView autoCompleteTextView3 = this.autoCompleteTextView;
            boolean flag4 = autoCompleteTextView3.isPopupShowing();
            if (flag4) {
                int value4 = accessibilityEvent.getEventType();
                if (value4 == 1) {
                    this.showHideDropdown();
                    this.updateDropdownPopupDirty();
                    return;
                }
                if (0 == 0) {
                    return;
                }
                this.showHideDropdown();
                this.updateDropdownPopupDirty();
                return;
            }
            int value5 = accessibilityEvent.getEventType();
            if (value5 == 1) {
                this.showHideDropdown();
                this.updateDropdownPopupDirty();
                return;
            }
            if (1 == 0) {
                return;
            }
            this.showHideDropdown();
            this.updateDropdownPopupDirty();
            return;
        }
    }

    public void setUp() {
        this.initAnimators();
        android.content.Context context2 = this.context;
        Object object = context2.getSystemService("accessibility");
        android.view.accessibility.AccessibilityManager accessibilityManager = (android.view.accessibility.AccessibilityManager) object;
        this.accessibilityManager = accessibilityManager;
    }

    public boolean shouldTintIconOnError() {
        return true;
    }

    public void tearDown() {
        android.widget.AutoCompleteTextView autoCompleteTextView2 = this.autoCompleteTextView;
        if (autoCompleteTextView2 == null) {
            return;
        }
        ((android.view.View) autoCompleteTextView2).setOnTouchListener((android.view.View.OnTouchListener) null);
        boolean flag = com.google.android.material.textfield.DropdownMenuEndIconDelegate.IS_LOLLIPOP;
        if (!flag) {
            return;
        }
        android.widget.AutoCompleteTextView autoCompleteTextView3 = this.autoCompleteTextView;
        autoCompleteTextView3.setOnDismissListener((android.widget.AutoCompleteTextView.OnDismissListener) null);
    }
}
