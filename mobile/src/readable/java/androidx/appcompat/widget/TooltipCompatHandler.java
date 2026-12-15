package androidx.appcompat.widget;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.View.OnAttachStateChangeListener;
import android.view.View.OnHoverListener;
import android.view.View.OnLongClickListener;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import io.sentry.android.core.w0;

class TooltipCompatHandler implements OnLongClickListener, OnHoverListener, OnAttachStateChangeListener {
    private static final long HOVER_HIDE_TIMEOUT_MS = 15000L;
    private static final long HOVER_HIDE_TIMEOUT_SHORT_MS = 3000L;
    private static final long LONG_CLICK_HIDE_TIMEOUT_MS = 2500L;
    private static final String TAG = "TooltipCompatHandler";
    private static TooltipCompatHandler sActiveHandler;
    private static TooltipCompatHandler sPendingHandler;
    private final View mAnchor;
    private int mAnchorX;
    private int mAnchorY;
    private boolean mForceNextChangeSignificant;
    private boolean mFromTouch;
    private final Runnable mHideRunnable;
    private final int mHoverSlop;
    private TooltipPopup mPopup;
    private final Runnable mShowRunnable = new A(this);
    private final CharSequence mTooltipText;

    private TooltipCompatHandler(View mAnchor, CharSequence mTooltipText) {
        this.mHideRunnable = new B(this);
        this.mAnchor = mAnchor;
        this.mTooltipText = mTooltipText;
        this.mHoverSlop = ViewConfigurationCompat.getScaledHoverSlop(ViewConfiguration.get(mAnchor.getContext()));
        this.forceNextChangeSignificant();
        mAnchor.setOnLongClickListener(this);
        mAnchor.setOnHoverListener(this);
    }

    public static void a(TooltipCompatHandler tooltipCompatHandler) {
        tooltipCompatHandler.lambda$new$0();
    }

    private void cancelPendingShow() {
        this.mAnchor.removeCallbacks(this.mShowRunnable);
    }

    private void forceNextChangeSignificant() {
        this.mForceNextChangeSignificant = true;
    }

    private void lambda$new$0() {
        this.show(false);
    }

    private void scheduleShow() {
        this.mAnchor.postDelayed(this.mShowRunnable, ViewConfiguration.getLongPressTimeout());
    }

    private static void setPendingHandler(TooltipCompatHandler tooltipCompatHandler) {
        TooltipCompatHandler sPendingHandler2 = sPendingHandler;
        if (sPendingHandler2 != null) {
            sPendingHandler2.cancelPendingShow();
        }

        sPendingHandler = tooltipCompatHandler;
        if (tooltipCompatHandler != null) {
            tooltipCompatHandler.scheduleShow();
        }
    }

    public static void setTooltipText(View view, CharSequence charSequence) {
        TooltipCompatHandler sPendingHandler2 = sPendingHandler;
        if (sPendingHandler2 != null && sPendingHandler2.mAnchor == view) {
            setPendingHandler(null);
        }

        if (TextUtils.isEmpty(charSequence)) {
            TooltipCompatHandler sActiveHandler2 = sActiveHandler;
            if (sActiveHandler2 != null && sActiveHandler2.mAnchor == view) {
                sActiveHandler2.hide();
            }

            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
        } else {
            new TooltipCompatHandler(view, charSequence);
        }
    }

    private boolean updateAnchorPos(MotionEvent motionEvent) {
        int number = (int)motionEvent.getX();
        int number2 = (int)motionEvent.getY();
        if (!this.mForceNextChangeSignificant && Math.abs(number - this.mAnchorX) <= this.mHoverSlop && Math.abs(number2 - this.mAnchorY) <= this.mHoverSlop) {
            return false;
        } else {
            this.mAnchorX = number;
            this.mAnchorY = number2;
            this.mForceNextChangeSignificant = false;
            return true;
        }
    }

    public void hide() {
        if (sActiveHandler == this) {
            sActiveHandler = null;
            TooltipPopup mPopup = this.mPopup;
            if (mPopup != null) {
                mPopup.hide();
                this.mPopup = null;
                this.forceNextChangeSignificant();
                this.mAnchor.removeOnAttachStateChangeListener(this);
            } else {
                w0.d("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }

        if (sPendingHandler == this) {
            setPendingHandler(null);
        }

        this.mAnchor.removeCallbacks(this.mHideRunnable);
    }

    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.mPopup != null && this.mFromTouch) {
            return false;
        } else {
            AccessibilityManager accessibilityManager = (AccessibilityManager)this.mAnchor.getContext().getSystemService("accessibility");
            if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
                return false;
            } else {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.forceNextChangeSignificant();
                        this.hide();
                    }
                } else if (this.mAnchor.isEnabled() && this.mPopup == null && this.updateAnchorPos(motionEvent)) {
                    setPendingHandler(this);
                }

                return false;
            }
        }
    }

    public boolean onLongClick(View view) {
        this.mAnchorX = view.getWidth() / 2;
        this.mAnchorY = view.getHeight() / 2;
        this.show(true);
        return true;
    }

    public void onViewAttachedToWindow(View view) {
    }

    public void onViewDetachedFromWindow(View view) {
        this.hide();
    }

    public void show(boolean mFromTouch) {
        if (this.mAnchor.isAttachedToWindow()) {
            setPendingHandler(null);
            TooltipCompatHandler sActiveHandler2 = sActiveHandler;
            if (sActiveHandler2 != null) {
                sActiveHandler2.hide();
            }

            sActiveHandler = this;
            this.mFromTouch = mFromTouch;
            TooltipPopup tooltipPopup = new TooltipPopup(this.mAnchor.getContext());
            this.mPopup = tooltipPopup;
            tooltipPopup.show(this.mAnchor, this.mAnchorX, this.mAnchorY, this.mFromTouch, this.mTooltipText);
            this.mAnchor.addOnAttachStateChangeListener(this);
            long longPressTimeout;
            if (this.mFromTouch) {
                longPressTimeout = 2500L;
            } else {
                long number;
                if ((ViewCompat.getWindowSystemUiVisibility(this.mAnchor) & 1) == 1) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    number = 3000L;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    number = 15000L;
                }

                longPressTimeout = number - longPressTimeout;
            }

            this.mAnchor.removeCallbacks(this.mHideRunnable);
            this.mAnchor.postDelayed(this.mHideRunnable, longPressTimeout);
        }
    }
}
