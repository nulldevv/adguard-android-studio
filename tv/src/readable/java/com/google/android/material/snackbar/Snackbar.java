package com.google.android.material.snackbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff.Mode;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.View.OnClickListener;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R.attr;
import com.google.android.material.R.layout;
import com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback;
import com.google.android.material.snackbar.Snackbar$Callback;

public class Snackbar extends BaseTransientBottomBar {
    private static final int[] SNACKBAR_BUTTON_STYLE_ATTR;
    private static final int[] SNACKBAR_CONTENT_STYLE_ATTRS;
    private final AccessibilityManager accessibilityManager;
    private BaseTransientBottomBar$BaseCallback callback;
    private boolean hasAction;

    static {
        int number = attr.snackbarButtonStyle;
        SNACKBAR_BUTTON_STYLE_ATTR = new int[]{number};
        SNACKBAR_CONTENT_STYLE_ATTRS = new int[]{number, attr.snackbarTextViewStyle};
    }

    private Snackbar(Context context, ViewGroup viewGroup, View view, ContentViewCallback contentViewCallback) {
        super(context, viewGroup, view, contentViewCallback);
        this.accessibilityManager = (AccessibilityManager)viewGroup.getContext().getSystemService("accessibility");
    }

    public static void a(Snackbar snackbar, OnClickListener onClickListener, View view) {
        snackbar.lambda$setAction$0(onClickListener, view);
    }

    private static ViewGroup findSuitableParent(View view) {
        ViewGroup viewGroup = null;
        View view2 = view;

        while (!(view2 instanceof CoordinatorLayout)) {
            ViewGroup viewGroup2 = viewGroup;
            if (view2 instanceof FrameLayout) {
                if (view2.getId() == 16908290) {
                    return (ViewGroup)view2;
                }

                viewGroup2 = (ViewGroup)view2;
            }

            view = view2;
            if (view2 != null) {
                ViewParent parent = view2.getParent();
                if (parent instanceof View) {
                    view = (View)parent;
                } else {
                    view = null;
                }
            }

            viewGroup = viewGroup2;
            view2 = view;
            if (view == null) {
                return viewGroup2;
            }
        }

        return (ViewGroup)view2;
    }

    private Button getActionView() {
        return this.getContentLayout().getActionView();
    }

    private SnackbarContentLayout getContentLayout() {
        return (SnackbarContentLayout)super.view.getChildAt(0);
    }

    private TextView getMessageView() {
        return this.getContentLayout().getMessageView();
    }

    public static boolean hasSnackbarButtonStyleAttr(Context context) {
        TypedArray typedArray = context.obtainStyledAttributes(SNACKBAR_BUTTON_STYLE_ATTR);
        boolean flag = false;
        int resourceId = typedArray.getResourceId(0, -1);
        typedArray.recycle();
        if (resourceId != -1) {
            flag = true;
        }

        return flag;
    }

    private static boolean hasSnackbarContentStyleAttrs(Context context) {
        TypedArray typedArray = context.obtainStyledAttributes(SNACKBAR_CONTENT_STYLE_ATTRS);
        boolean flag = false;
        int resourceId = typedArray.getResourceId(0, -1);
        int resourceId2 = typedArray.getResourceId(1, -1);
        typedArray.recycle();
        boolean flag2 = flag;
        if (resourceId != -1) {
            flag2 = flag;
            if (resourceId2 != -1) {
                flag2 = true;
            }
        }

        return flag2;
    }

    private void lambda$setAction$0(OnClickListener onClickListener, View view) {
        onClickListener.onClick(view);
        this.dispatchDismiss(1);
    }

    public static Snackbar make(Context context, View view, CharSequence charSequence, int number) {
        return makeInternal(context, view, charSequence, number);
    }

    public static Snackbar make(View view, int number, int number2) {
        return make(view, view.getResources().getText(number), number2);
    }

    public static Snackbar make(View view, CharSequence charSequence, int number) {
        return makeInternal(null, view, charSequence, number);
    }

    private static Snackbar makeInternal(Context context, View view, CharSequence charSequence, int number) {
        ViewGroup viewGroup = findSuitableParent(view);
        if (viewGroup != null) {
            Context context2 = context;
            if (context == null) {
                context2 = viewGroup.getContext();
            }

            LayoutInflater layoutInflater = LayoutInflater.from(context2);
            int number2;
            if (hasSnackbarContentStyleAttrs(context2)) {
                number2 = layout.mtrl_layout_snackbar_include;
            } else {
                number2 = layout.design_layout_snackbar_include;
            }

            SnackbarContentLayout snackbarContentLayout = (SnackbarContentLayout)layoutInflater.inflate(number2, viewGroup, false);
            Snackbar snackbar = new Snackbar(context2, viewGroup, snackbarContentLayout, snackbarContentLayout);
            snackbar.setText(charSequence);
            snackbar.setDuration(number);
            return snackbar;
        } else {
            throw new IllegalArgumentException("No suitable parent found from the given view. Please provide a valid view.");
        }
    }

    public void dismiss() {
        super.dismiss();
    }

    public int getDuration() {
        int duration = super.getDuration();
        if (duration == -2) {
            return -2;
        } else if (VERSION.SDK_INT >= 29) {
            byte octet;
            if (this.hasAction) {
                octet = 4;
            } else {
                octet = 0;
            }

            return a.a(this.accessibilityManager, duration, octet | 3);
        } else {
            int number = duration;
            if (this.hasAction) {
                number = duration;
                if (this.accessibilityManager.isTouchExplorationEnabled()) {
                    number = -2;
                }
            }

            return number;
        }
    }

    public boolean isShown() {
        return super.isShown();
    }

    public Snackbar setAction(int number, OnClickListener onClickListener) {
        return this.setAction(this.getContext().getText(number), onClickListener);
    }

    public Snackbar setAction(CharSequence charSequence, OnClickListener onClickListener) {
        Button actionView = this.getActionView();
        if (!TextUtils.isEmpty(charSequence) && onClickListener != null) {
            this.hasAction = true;
            actionView.setVisibility(0);
            actionView.setText(charSequence);
            actionView.setOnClickListener(new b(this, onClickListener));
        } else {
            actionView.setVisibility(8);
            actionView.setOnClickListener(null);
            this.hasAction = false;
        }

        return this;
    }

    public Snackbar setActionTextColor(int number) {
        this.getActionView().setTextColor(number);
        return this;
    }

    public Snackbar setActionTextColor(ColorStateList colorStateList) {
        this.getActionView().setTextColor(colorStateList);
        return this;
    }

    public Snackbar setBackgroundTint(int number) {
        return this.setBackgroundTintList(ColorStateList.valueOf(number));
    }

    public Snackbar setBackgroundTintList(ColorStateList colorStateList) {
        super.view.setBackgroundTintList(colorStateList);
        return this;
    }

    public Snackbar setBackgroundTintMode(Mode mode) {
        super.view.setBackgroundTintMode(mode);
        return this;
    }

    public Snackbar setCallback(Snackbar$Callback callback) {
        BaseTransientBottomBar$BaseCallback callback2 = this.callback;
        if (callback2 != null) {
            this.removeCallback(callback2);
        }

        if (callback != null) {
            this.addCallback(callback);
        }

        this.callback = callback;
        return this;
    }

    public Snackbar setMaxInlineActionWidth(int number) {
        this.getContentLayout().setMaxInlineActionWidth(number);
        return this;
    }

    public Snackbar setText(int number) {
        return this.setText(this.getContext().getText(number));
    }

    public Snackbar setText(CharSequence charSequence) {
        this.getMessageView().setText(charSequence);
        return this;
    }

    public Snackbar setTextColor(int number) {
        this.getMessageView().setTextColor(number);
        return this;
    }

    public Snackbar setTextColor(ColorStateList colorStateList) {
        this.getMessageView().setTextColor(colorStateList);
        return this;
    }

    public Snackbar setTextMaxLines(int number) {
        this.getMessageView().setMaxLines(number);
        return this;
    }

    public void show() {
        super.show();
    }
}
