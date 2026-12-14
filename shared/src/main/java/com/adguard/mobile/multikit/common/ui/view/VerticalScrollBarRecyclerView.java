package com.adguard.mobile.multikit.common.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.recyclerview.widget.RecyclerView;
import com.adguard.android.R;
import kotlin.jvm.internal.h;

public final class VerticalScrollBarRecyclerView extends RecyclerView {
    public VerticalScrollBarRecyclerView(Context context, AttributeSet attrs) {
        this(context, attrs, 0, 4, null);
    }

    // Matches the Kotlin constructor used by existing callers with default arguments.
    public VerticalScrollBarRecyclerView(Context context, AttributeSet attrs, int style, int defaults, h marker) {
        this(context, (defaults & 2) != 0 ? null : attrs,
                (defaults & 4) != 0 ? R.attr.kit__verticalScrollBarRecyclerView_style : style);
    }

    public VerticalScrollBarRecyclerView(Context context, AttributeSet attrs, int style) {
        super(context, attrs, style);
        java.util.Objects.requireNonNull(context, "context");
    }
}
