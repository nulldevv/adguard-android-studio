package androidx.appcompat.widget;

/** ForwardingListener.java */
public abstract class ForwardingListener implements android.view.View.OnTouchListener, android.view.View.OnAttachStateChangeListener {
    private int mActivePointerId;
    private Runnable mDisallowIntercept;
    private boolean mForwarding;
    private final int mLongPressTimeout;
    private final float mScaledTouchSlop;
    final android.view.View mSrc;
    private final int mTapTimeout;
    private final int[] mTmpLocation;
    private Runnable mTriggerLongPress;

    public ForwardingListener(android.view.View view) {
        int[] array = new int[2];
        this.mTmpLocation = array;
        this.mSrc = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener((android.view.View.OnAttachStateChangeListener) this);
        android.content.Context context = view.getContext();
        android.view.ViewConfiguration viewConfiguration = android.view.ViewConfiguration.get(context);
        int value = viewConfiguration.getScaledTouchSlop();
        float value2 = (float) value;
        this.mScaledTouchSlop = value2;
        int value3 = android.view.ViewConfiguration.getTapTimeout();
        this.mTapTimeout = value3;
        int value4 = android.view.ViewConfiguration.getLongPressTimeout();
        int value5 = (value3 + value4);
        int value6 = (value5 / 2);
        this.mLongPressTimeout = value6;
    }

    private void clearCallbacks() {
        Runnable runnable = this.mTriggerLongPress;
        if (runnable == null) {
            Runnable runnable2 = this.mDisallowIntercept;
            if (runnable2 == null) {
                return;
            }
            android.view.View view = this.mSrc;
            view.removeCallbacks(runnable2);
            return;
        }
        android.view.View view2 = this.mSrc;
        view2.removeCallbacks(runnable);
        Runnable runnable3 = this.mDisallowIntercept;
        if (runnable3 == null) {
            return;
        }
        android.view.View view3 = this.mSrc;
        view3.removeCallbacks(runnable3);
    }

    private boolean onTouchForwarded(android.view.MotionEvent motionEvent) {
        android.view.View view = this.mSrc;
        androidx.appcompat.view.menu.ShowableListMenu showableListMenu = this.getPopup();
        if (showableListMenu == null) {
            return false;
        }
        boolean flag = showableListMenu.isShowing();
        if (flag) {
            android.widget.ListView listView = showableListMenu.getListView();
            androidx.appcompat.widget.DropDownListView dropDownListView = (androidx.appcompat.widget.DropDownListView) listView;
            if (dropDownListView == null) {
                return false;
            }
            boolean flag2 = ((android.view.View) dropDownListView).isShown();
            if (flag2) {
                android.view.MotionEvent motionEvent2 = android.view.MotionEvent.obtainNoHistory(motionEvent);
                this.toGlobalMotionEvent(view, motionEvent2);
                this.toLocalMotionEvent((android.view.View) dropDownListView, motionEvent2);
                int value = this.mActivePointerId;
                boolean flag3 = dropDownListView.onForwardedEvent(motionEvent2, value);
                motionEvent2.recycle();
                int value2 = motionEvent.getActionMasked();
                if (value2 == 1) {
                    if (!flag3) {
                        return false;
                    }
                    if (0 == 0) {
                        return false;
                    }
                    return true;
                }
                if (value2 == 3) {
                    if (!flag3) {
                        return false;
                    }
                    if (0 == 0) {
                        return false;
                    }
                    return true;
                }
                if (!flag3) {
                    return false;
                }
                if (1 == 0) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean onTouchObserved(android.view.MotionEvent motionEvent) {
        android.view.View view = this.mSrc;
        boolean flag = view.isEnabled();
        if (flag) {
            int value = motionEvent.getActionMasked();
            if (value == 0) {
                int value2 = motionEvent.getPointerId(0);
                this.mActivePointerId = value2;
                Runnable runnable = this.mDisallowIntercept;
                if (runnable != null) {
                    Runnable runnable2 = this.mDisallowIntercept;
                    int value3 = this.mTapTimeout;
                    long value4 = (long) value3;
                    view.postDelayed(runnable2, value4);
                    Runnable runnable3 = this.mTriggerLongPress;
                    if (runnable3 != null) {
                        Runnable runnable4 = this.mTriggerLongPress;
                        int value5 = this.mLongPressTimeout;
                        long value6 = (long) value5;
                        view.postDelayed(runnable4, value6);
                        return false;
                    }
                    androidx.appcompat.widget.ForwardingListener$TriggerLongPress triggerLongPress = new androidx.appcompat.widget.ForwardingListener$TriggerLongPress(this);
                    this.mTriggerLongPress = triggerLongPress;
                    Runnable runnable5 = this.mTriggerLongPress;
                    int value7 = this.mLongPressTimeout;
                    long value8 = (long) value7;
                    view.postDelayed(runnable5, value8);
                    return false;
                }
                androidx.appcompat.widget.ForwardingListener$DisallowIntercept disallowIntercept = new androidx.appcompat.widget.ForwardingListener$DisallowIntercept(this);
                this.mDisallowIntercept = disallowIntercept;
                Runnable runnable6 = this.mDisallowIntercept;
                int value9 = this.mTapTimeout;
                long value10 = (long) value9;
                view.postDelayed(runnable6, value10);
                Runnable runnable7 = this.mTriggerLongPress;
                if (runnable7 != null) {
                    Runnable runnable8 = this.mTriggerLongPress;
                    int value11 = this.mLongPressTimeout;
                    long value12 = (long) value11;
                    view.postDelayed(runnable8, value12);
                    return false;
                }
                androidx.appcompat.widget.ForwardingListener$TriggerLongPress triggerLongPress2 = new androidx.appcompat.widget.ForwardingListener$TriggerLongPress(this);
                this.mTriggerLongPress = triggerLongPress2;
                Runnable runnable9 = this.mTriggerLongPress;
                int value13 = this.mLongPressTimeout;
                long value14 = (long) value13;
                view.postDelayed(runnable9, value14);
                return false;
            }
            if (value == 1) {
                this.clearCallbacks();
                return false;
            }
            if (value == 2) {
                int value15 = this.mActivePointerId;
                int value16 = motionEvent.findPointerIndex(value15);
                if (value16 < 0) {
                    return false;
                }
                float value17 = motionEvent.getX(value16);
                float value18 = motionEvent.getY(value16);
                float value19 = this.mScaledTouchSlop;
                boolean flag2 = androidx.appcompat.widget.ForwardingListener.pointInView(view, value17, value18, value19);
                if (flag2) {
                    return false;
                }
                this.clearCallbacks();
                android.view.ViewParent viewParent = view.getParent();
                viewParent.requestDisallowInterceptTouchEvent(true);
                return true;
            }
            if (value == 3) {
                this.clearCallbacks();
                return false;
            }
            return false;
        }
        return false;
    }

    private static boolean pointInView(android.view.View view, float value, float value2, float value3) {
        float value4 = -value3;
        int value5 = (value == value4 ? 0 : value > value4 ? 1 : -1);
        if (value5 < 0) {
            return false;
        }
        int value6 = (value2 == value4 ? 0 : value2 > value4 ? 1 : -1);
        if (value6 < 0) {
            return false;
        }
        int value7 = view.getRight();
        int value8 = view.getLeft();
        int value9 = (value7 - value8);
        float value10 = (float) value9;
        float value11 = (value10 + value3);
        int value12 = (value == value11 ? 0 : value < value11 ? -1 : 1);
        if (value12 >= 0) {
            return false;
        }
        int value13 = view.getBottom();
        int value14 = view.getTop();
        int value15 = (value13 - value14);
        float value16 = (float) value15;
        float value17 = (value16 + value3);
        int value18 = (value2 == value17 ? 0 : value2 < value17 ? -1 : 1);
        if (value18 >= 0) {
            return false;
        }
        return true;
    }

    private boolean toGlobalMotionEvent(android.view.View view, android.view.MotionEvent motionEvent) {
        int[] array = this.mTmpLocation;
        view.getLocationOnScreen(array);
        int value = array[0];
        float value2 = (float) value;
        int value3 = array[1];
        float value4 = (float) value3;
        motionEvent.offsetLocation(value2, value4);
        return true;
    }

    private boolean toLocalMotionEvent(android.view.View view, android.view.MotionEvent motionEvent) {
        int[] array = this.mTmpLocation;
        view.getLocationOnScreen(array);
        int value = array[0];
        int value2 = -value;
        float value3 = (float) value2;
        int value4 = array[1];
        int value5 = -value4;
        float value6 = (float) value5;
        motionEvent.offsetLocation(value3, value6);
        return true;
    }

    public abstract androidx.appcompat.view.menu.ShowableListMenu getPopup();

    public boolean onForwardingStarted() {
        androidx.appcompat.view.menu.ShowableListMenu showableListMenu = this.getPopup();
        if (showableListMenu == null) {
            return true;
        }
        boolean flag = showableListMenu.isShowing();
        if (flag) {
            return true;
        }
        showableListMenu.show();
        return true;
    }

    public boolean onForwardingStopped() {
        androidx.appcompat.view.menu.ShowableListMenu showableListMenu = this.getPopup();
        if (showableListMenu == null) {
            return true;
        }
        boolean flag = showableListMenu.isShowing();
        if (!flag) {
            return true;
        }
        showableListMenu.dismiss();
        return true;
    }

    public void onLongPress() {
        this.clearCallbacks();
        android.view.View view = this.mSrc;
        boolean flag = view.isEnabled();
        if (!flag) {
            return;
        }
        boolean flag2 = view.isLongClickable();
        if (!flag2) {
            boolean flag3 = this.onForwardingStarted();
            if (flag3) {
                android.view.ViewParent viewParent = view.getParent();
                viewParent.requestDisallowInterceptTouchEvent(true);
                long value = android.os.SystemClock.uptimeMillis();
                android.view.MotionEvent motionEvent = android.view.MotionEvent.obtain(value, value, 3, 0.0f, 0.0f, 0);
                view.onTouchEvent(motionEvent);
                motionEvent.recycle();
                this.mForwarding = true;
                return;
            }
            return;
        }
    }

    public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        boolean flag = this.mForwarding;
        if (!flag) {
            boolean flag2 = this.onTouchObserved(motionEvent);
            if (!flag2) {
                if (0 == 0) {
                    this.mForwarding = false;
                    if (0 != 0) {
                        return true;
                    }
                    if (!flag) {
                        return false;
                    }
                    return true;
                }
                long value = android.os.SystemClock.uptimeMillis();
                android.view.MotionEvent motionEvent2 = android.view.MotionEvent.obtain(value, value, 3, 0.0f, 0.0f, 0);
                android.view.View view2 = this.mSrc;
                view2.onTouchEvent(motionEvent2);
                motionEvent2.recycle();
                this.mForwarding = false;
                if (0 != 0) {
                    return true;
                }
                if (!flag) {
                    return false;
                }
                return true;
            }
            boolean flag3 = this.onForwardingStarted();
            if (!flag3) {
                if (0 == 0) {
                    this.mForwarding = false;
                    if (0 != 0) {
                        return true;
                    }
                    if (!flag) {
                        return false;
                    }
                    return true;
                }
                long value2 = android.os.SystemClock.uptimeMillis();
                android.view.MotionEvent motionEvent3 = android.view.MotionEvent.obtain(value2, value2, 3, 0.0f, 0.0f, 0);
                android.view.View view3 = this.mSrc;
                view3.onTouchEvent(motionEvent3);
                motionEvent3.recycle();
                this.mForwarding = false;
                if (0 != 0) {
                    return true;
                }
                if (!flag) {
                    return false;
                }
                return true;
            }
            if (1 == 0) {
                this.mForwarding = true;
                if (1 != 0) {
                    return true;
                }
                if (!flag) {
                    return false;
                }
                return true;
            }
            long value3 = android.os.SystemClock.uptimeMillis();
            android.view.MotionEvent motionEvent4 = android.view.MotionEvent.obtain(value3, value3, 3, 0.0f, 0.0f, 0);
            android.view.View view4 = this.mSrc;
            view4.onTouchEvent(motionEvent4);
            motionEvent4.recycle();
            this.mForwarding = true;
            if (1 != 0) {
                return true;
            }
            if (!flag) {
                return false;
            }
            return true;
        }
        boolean flag4 = this.onTouchForwarded(motionEvent);
        if (flag4) {
            this.mForwarding = true;
            if (1 != 0) {
                return true;
            }
            if (!flag) {
                return false;
            }
            return true;
        }
        boolean flag5 = this.onForwardingStopped();
        if (flag5) {
            this.mForwarding = false;
            if (0 != 0) {
                return true;
            }
            if (!flag) {
                return false;
            }
            return true;
        }
        this.mForwarding = true;
        if (1 != 0) {
            return true;
        }
        if (!flag) {
            return false;
        }
        return true;
    }

    public void onViewAttachedToWindow(android.view.View view) {

    }

    public void onViewDetachedFromWindow(android.view.View view) {
        this.mForwarding = false;
        this.mActivePointerId = -1;
        Runnable runnable = this.mDisallowIntercept;
        if (runnable == null) {
            return;
        }
        android.view.View view2 = this.mSrc;
        view2.removeCallbacks(runnable);
    }
}
