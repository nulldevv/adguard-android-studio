package com.adguard.android.p298ui.fragment.assistant;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.adguard.android.p298ui.fragment.assistant.AssistantAllowlistFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import p225W4.MakeRoundedExtensions;
import p225W4.MakeRoundedExtensions2;
import p255Z4.NavigationTelemetryTrackingFragment;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p538y3.DimensionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: AssistantAllowlistFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u000e*\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/assistant/AssistantAllowlistFragment;", "LZ4/m;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "added", "y", "(Landroid/view/View;Z)V", "k", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AssistantAllowlistFragment extends NavigationTelemetryTrackingFragment {
    /* JADX INFO: renamed from: z */
    public static final void m18057z(AssistantAllowlistFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        FragmentExtensions.m23999h(this$0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28372l0, container, false);
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        m18058y(view, arguments.getBoolean("extra_added"));
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        MakeRoundedExtensions.m13003b(view, DimensionExtensions.m40373b(context, C7986b.f27282c), MakeRoundedExtensions2.All);
    }

    /* JADX INFO: renamed from: y */
    public final void m18058y(View view, boolean z9) {
        ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
        TextView textView = (TextView) view.findViewById(C7990f.f28133z9);
        TextView textView2 = (TextView) view.findViewById(C7990f.f27990m9);
        if (z9) {
            imageView.setImageResource(C7989e.f27368L0);
            textView.setText(C7996l.f29301S2);
            textView2.setText(C7996l.f29217Q2);
        } else {
            imageView.setImageResource(C7989e.f27411V0);
            textView.setText(C7996l.f29343T2);
            textView2.setText(C7996l.f29259R2);
        }
        ConstructITI constructITI = (ConstructITI) view.findViewById(C7990f.f27982m1);
        constructITI.setOnClickListener(new View.OnClickListener() { // from class: Q1.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AssistantAllowlistFragment.m18057z(this.f8565e, view2);
            }
        });
        Intrinsics3.m34264d(constructITI);
        Context context = constructITI.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        MakeRoundedExtensions.m13003b(constructITI, DimensionExtensions.m40373b(context, C7986b.f27282c), MakeRoundedExtensions2.Bottom);
    }
}
