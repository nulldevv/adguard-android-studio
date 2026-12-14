package androidx.appcompat.widget;

/** ViewStubCompat.java */
public final class ViewStubCompat extends android.view.View {
    private androidx.appcompat.widget.ViewStubCompat$OnInflateListener mInflateListener;
    private int mInflatedId;
    private java.lang.ref.WeakReference mInflatedViewRef;
    private android.view.LayoutInflater mInflater;
    private int mLayoutResource;

    public ViewStubCompat(android.content.Context context, android.util.AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ViewStubCompat(android.content.Context context, android.util.AttributeSet attributeSet, int value) {
        super(context, attributeSet, value);
        this.mLayoutResource = 0;
        int[] array = androidx.appcompat.R.styleable.ViewStubCompat;
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array, value, 0);
        int value2 = androidx.appcompat.R.styleable.ViewStubCompat_android_inflatedId;
        int value3 = typedArray.getResourceId(value2, -1);
        this.mInflatedId = value3;
        int value4 = androidx.appcompat.R.styleable.ViewStubCompat_android_layout;
        int value5 = typedArray.getResourceId(value4, 0);
        this.mLayoutResource = value5;
        int value6 = androidx.appcompat.R.styleable.ViewStubCompat_android_id;
        int value7 = typedArray.getResourceId(value6, -1);
        this.setId(value7);
        typedArray.recycle();
        this.setVisibility(8);
        this.setWillNotDraw(true);
    }

    public void dispatchDraw(android.graphics.Canvas canvas) {

    }

    public void draw(android.graphics.Canvas canvas) {

    }

    public int getInflatedId() {
        return this.mInflatedId;
    }

    public android.view.LayoutInflater getLayoutInflater() {
        return this.mInflater;
    }

    public int getLayoutResource() {
        return this.mLayoutResource;
    }

    public android.view.View inflate() {
        android.view.ViewParent viewParent = this.getParent();
        boolean flag = viewParent instanceof android.view.ViewGroup;
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
            throw illegalStateException;
        }
        int value = this.mLayoutResource;
        if (value == 0) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("ViewStub must have a valid layoutResource");
            throw illegalArgumentException;
        }
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) viewParent;
        android.view.LayoutInflater layoutInflater = this.mInflater;
        if (layoutInflater == null) {
            android.content.Context context = this.getContext();
            android.view.LayoutInflater layoutInflater2 = android.view.LayoutInflater.from(context);
            int value2 = this.mLayoutResource;
            android.view.View view = layoutInflater2.inflate(value2, viewGroup, false);
            int value3 = this.mInflatedId;
            if (value3 == -1) {
                int value4 = viewGroup.indexOfChild((android.view.View) this);
                viewGroup.removeViewInLayout((android.view.View) this);
                android.view.ViewGroup.LayoutParams layoutParams = this.getLayoutParams();
                if (layoutParams == null) {
                    viewGroup.addView(view, value4);
                    java.lang.ref.WeakReference weakReference = new java.lang.ref.WeakReference((Object) view);
                    this.mInflatedViewRef = weakReference;
                    androidx.appcompat.widget.ViewStubCompat$OnInflateListener onInflateListener = this.mInflateListener;
                    if (onInflateListener == null) {
                        return view;
                    }
                    onInflateListener.onInflate(this, view);
                    return view;
                }
                viewGroup.addView(view, value4, layoutParams);
                java.lang.ref.WeakReference weakReference2 = new java.lang.ref.WeakReference((Object) view);
                this.mInflatedViewRef = weakReference2;
                androidx.appcompat.widget.ViewStubCompat$OnInflateListener onInflateListener2 = this.mInflateListener;
                if (onInflateListener2 == null) {
                    return view;
                }
                onInflateListener2.onInflate(this, view);
                return view;
            }
            view.setId(value3);
            int value5 = viewGroup.indexOfChild((android.view.View) this);
            viewGroup.removeViewInLayout((android.view.View) this);
            android.view.ViewGroup.LayoutParams layoutParams2 = this.getLayoutParams();
            if (layoutParams2 == null) {
                viewGroup.addView(view, value5);
                java.lang.ref.WeakReference weakReference3 = new java.lang.ref.WeakReference((Object) view);
                this.mInflatedViewRef = weakReference3;
                androidx.appcompat.widget.ViewStubCompat$OnInflateListener onInflateListener3 = this.mInflateListener;
                if (onInflateListener3 == null) {
                    return view;
                }
                onInflateListener3.onInflate(this, view);
                return view;
            }
            viewGroup.addView(view, value5, layoutParams2);
            java.lang.ref.WeakReference weakReference4 = new java.lang.ref.WeakReference((Object) view);
            this.mInflatedViewRef = weakReference4;
            androidx.appcompat.widget.ViewStubCompat$OnInflateListener onInflateListener4 = this.mInflateListener;
            if (onInflateListener4 == null) {
                return view;
            }
            onInflateListener4.onInflate(this, view);
            return view;
        }
        int value6 = this.mLayoutResource;
        android.view.View view2 = layoutInflater.inflate(value6, viewGroup, false);
        int value7 = this.mInflatedId;
        if (value7 == -1) {
            int value8 = viewGroup.indexOfChild((android.view.View) this);
            viewGroup.removeViewInLayout((android.view.View) this);
            android.view.ViewGroup.LayoutParams layoutParams3 = this.getLayoutParams();
            if (layoutParams3 == null) {
                viewGroup.addView(view2, value8);
                java.lang.ref.WeakReference weakReference5 = new java.lang.ref.WeakReference((Object) view2);
                this.mInflatedViewRef = weakReference5;
                androidx.appcompat.widget.ViewStubCompat$OnInflateListener onInflateListener5 = this.mInflateListener;
                if (onInflateListener5 == null) {
                    return view2;
                }
                onInflateListener5.onInflate(this, view2);
                return view2;
            }
            viewGroup.addView(view2, value8, layoutParams3);
            java.lang.ref.WeakReference weakReference6 = new java.lang.ref.WeakReference((Object) view2);
            this.mInflatedViewRef = weakReference6;
            androidx.appcompat.widget.ViewStubCompat$OnInflateListener onInflateListener6 = this.mInflateListener;
            if (onInflateListener6 == null) {
                return view2;
            }
            onInflateListener6.onInflate(this, view2);
            return view2;
        }
        view2.setId(value7);
        int value9 = viewGroup.indexOfChild((android.view.View) this);
        viewGroup.removeViewInLayout((android.view.View) this);
        android.view.ViewGroup.LayoutParams layoutParams4 = this.getLayoutParams();
        if (layoutParams4 == null) {
            viewGroup.addView(view2, value9);
            java.lang.ref.WeakReference weakReference7 = new java.lang.ref.WeakReference((Object) view2);
            this.mInflatedViewRef = weakReference7;
            androidx.appcompat.widget.ViewStubCompat$OnInflateListener onInflateListener7 = this.mInflateListener;
            if (onInflateListener7 == null) {
                return view2;
            }
            onInflateListener7.onInflate(this, view2);
            return view2;
        }
        viewGroup.addView(view2, value9, layoutParams4);
        java.lang.ref.WeakReference weakReference8 = new java.lang.ref.WeakReference((Object) view2);
        this.mInflatedViewRef = weakReference8;
        androidx.appcompat.widget.ViewStubCompat$OnInflateListener onInflateListener8 = this.mInflateListener;
        if (onInflateListener8 == null) {
            return view2;
        }
        onInflateListener8.onInflate(this, view2);
        return view2;
    }

    public void onMeasure(int value, int value2) {
        this.setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int value) {
        this.mInflatedId = value;
    }

    public void setLayoutInflater(android.view.LayoutInflater layoutInflater) {
        this.mInflater = layoutInflater;
    }

    public void setLayoutResource(int value) {
        this.mLayoutResource = value;
    }

    public void setOnInflateListener(androidx.appcompat.widget.ViewStubCompat$OnInflateListener onInflateListener) {
        this.mInflateListener = onInflateListener;
    }

    public void setVisibility(int value) {
        java.lang.ref.WeakReference weakReference = this.mInflatedViewRef;
        if (weakReference == null) {
            super.setVisibility(value);
            if (value == 0) {
                this.inflate();
                return;
            }
            if (value != 4) {
                return;
            }
            this.inflate();
            return;
        }
        Object object = ((java.lang.ref.Reference) weakReference).get();
        android.view.View view = (android.view.View) object;
        if (view == null) {
            IllegalStateException illegalStateException = new IllegalStateException("setVisibility called on un-referenced view");
            throw illegalStateException;
        }
        view.setVisibility(value);
    }
}
