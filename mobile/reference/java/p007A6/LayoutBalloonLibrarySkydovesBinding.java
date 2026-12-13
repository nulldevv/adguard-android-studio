package p007A6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.viewbinding.ViewBinding;
import com.skydoves.balloon.radius.RadiusLayout;
import com.skydoves.balloon.vectortext.VectorTextView;
import p551z6.C10784q;
import p551z6.C10785r;

/* JADX INFO: renamed from: A6.a, reason: use source file name */
/* JADX INFO: compiled from: LayoutBalloonLibrarySkydovesBinding.java */
/* JADX INFO: loaded from: classes3.dex */
public final class LayoutBalloonLibrarySkydovesBinding implements ViewBinding {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final FrameLayout f242a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final FrameLayout f243b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final AppCompatImageView f244c;

    /* JADX INFO: renamed from: d */
    @NonNull
    public final RadiusLayout f245d;

    /* JADX INFO: renamed from: e */
    @NonNull
    public final FrameLayout f246e;

    /* JADX INFO: renamed from: f */
    @NonNull
    public final VectorTextView f247f;

    /* JADX INFO: renamed from: g */
    @NonNull
    public final FrameLayout f248g;

    public LayoutBalloonLibrarySkydovesBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull AppCompatImageView appCompatImageView, @NonNull RadiusLayout radiusLayout, @NonNull FrameLayout frameLayout3, @NonNull VectorTextView vectorTextView, @NonNull FrameLayout frameLayout4) {
        this.f242a = frameLayout;
        this.f243b = frameLayout2;
        this.f244c = appCompatImageView;
        this.f245d = radiusLayout;
        this.f246e = frameLayout3;
        this.f247f = vectorTextView;
        this.f248g = frameLayout4;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static LayoutBalloonLibrarySkydovesBinding m216a(@NonNull View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i10 = C10784q.f42406a;
        AppCompatImageView appCompatImageView = (AppCompatImageView) view.findViewById(i10);
        if (appCompatImageView != null) {
            i10 = C10784q.f42407b;
            RadiusLayout radiusLayout = (RadiusLayout) view.findViewById(i10);
            if (radiusLayout != null) {
                i10 = C10784q.f42408c;
                FrameLayout frameLayout2 = (FrameLayout) view.findViewById(i10);
                if (frameLayout2 != null) {
                    i10 = C10784q.f42409d;
                    VectorTextView vectorTextView = (VectorTextView) view.findViewById(i10);
                    if (vectorTextView != null) {
                        i10 = C10784q.f42410e;
                        FrameLayout frameLayout3 = (FrameLayout) view.findViewById(i10);
                        if (frameLayout3 != null) {
                            return new LayoutBalloonLibrarySkydovesBinding((FrameLayout) view, frameLayout, appCompatImageView, radiusLayout, frameLayout2, vectorTextView, frameLayout3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static LayoutBalloonLibrarySkydovesBinding m217c(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z9) {
        View viewInflate = layoutInflater.inflate(C10785r.f42411a, viewGroup, false);
        if (z9) {
            viewGroup.addView(viewInflate);
        }
        return m216a(viewInflate);
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.f242a;
    }
}
