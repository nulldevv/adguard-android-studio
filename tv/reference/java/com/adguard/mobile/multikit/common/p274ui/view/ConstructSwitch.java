package com.adguard.mobile.multikit.common.p274ui.view;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import com.google.android.material.C4606R;
import com.google.android.material.switchmaterial.SwitchMaterial;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConstructSwitch.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0014¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;", "Lcom/google/android/material/switchmaterial/SwitchMaterial;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/util/SparseArray;", "Landroid/os/Parcelable;", "container", "Lm6/E;", "dispatchRestoreInstanceState", "(Landroid/util/SparseArray;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ConstructSwitch extends SwitchMaterial {

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.ConstructSwitch$a */
    /* JADX INFO: compiled from: ConstructSwitch.kt */
    @Metadata(m19801d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/view/ConstructSwitch$a", "Landroid/view/View$OnTouchListener;", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class ViewOnTouchListenerC4315a implements View.OnTouchListener {
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v9, MotionEvent event) {
            return event != null && event.getActionMasked() == 2;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.ConstructSwitch$b */
    /* JADX INFO: compiled from: ConstructSwitch.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/view/ConstructSwitch$b", "Landroid/view/View$OnLongClickListener;", "Landroid/view/View;", "v", "", "onLongClick", "(Landroid/view/View;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class ViewOnLongClickListenerC4316b implements View.OnLongClickListener {
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v9) {
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ConstructSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m19859f(context, "context");
    }

    @Override // android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> container) {
        if (container != null) {
            container.remove(getId());
        }
        super.dispatchRestoreInstanceState(container);
    }

    public /* synthetic */ ConstructSwitch(Context context, AttributeSet attributeSet, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? C4606R.attr.switchStyle : i9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstructSwitch(Context context, AttributeSet attributeSet, @AttrRes int i9) {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        setOnTouchListener(new ViewOnTouchListenerC4315a());
        setOnLongClickListener(new ViewOnLongClickListenerC4316b());
    }
}
