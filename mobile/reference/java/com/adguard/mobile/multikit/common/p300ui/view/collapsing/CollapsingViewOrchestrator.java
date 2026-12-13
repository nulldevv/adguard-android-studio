package com.adguard.mobile.multikit.common.p300ui.view.collapsing;

import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.util.List;
import java.util.Map;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.collapsing.a, reason: use source file name */
/* JADX INFO: compiled from: CollapsingViewOrchestrator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t2\u0018\u0010\u000e\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\t¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0015\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/collapsing/a;", "", "<init>", "()V", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "collapsingView", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "expandedSearchView", "collapsedSearchView", "", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView$FadeStrategy;", "", "", "expandedViewsStrategies", "collapsedViewsStrategies", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/util/Map;Ljava/util/Map;)V", "Landroid/text/Editable;", "targetText", "sourceText", "b", "(Landroid/text/Editable;Landroid/text/Editable;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CollapsingViewOrchestrator {

    /* JADX INFO: renamed from: a */
    public static final CollapsingViewOrchestrator f25516a = new CollapsingViewOrchestrator();

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.collapsing.a$a */
    /* JADX INFO: compiled from: CollapsingViewOrchestrator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructLEIT f25517e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructLEIT f25518i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ConstructLEIT constructLEIT, ConstructLEIT constructLEIT2) {
            super(0);
            this.f25517e = constructLEIT;
            this.f25518i = constructLEIT2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f25517e.m24362t();
            ConstructLEIT constructLEIT = this.f25518i;
            if (constructLEIT != null) {
                constructLEIT.m24362t();
            }
            this.f25517e.requestFocus();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.collapsing.a$b */
    /* JADX INFO: compiled from: CollapsingViewOrchestrator.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructLEIT f25519e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructLEIT f25520i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ConstructLEIT constructLEIT, ConstructLEIT constructLEIT2) {
            super(0);
            this.f25519e = constructLEIT;
            this.f25520i = constructLEIT2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f25519e.m24362t();
            ConstructLEIT constructLEIT = this.f25520i;
            if (constructLEIT != null) {
                constructLEIT.m24362t();
            }
            this.f25519e.requestFocus();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.collapsing.a$c */
    /* JADX INFO: compiled from: CollapsingViewOrchestrator.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "percentage", "", "<anonymous parameter 1>", "Le7/E;", "a", "(DI)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<Double, Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructLEIT f25521e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructLEIT f25522i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConstructLEIT constructLEIT, ConstructLEIT constructLEIT2) {
            super(2);
            this.f25521e = constructLEIT;
            this.f25522i = constructLEIT2;
        }

        /* JADX INFO: renamed from: a */
        public final void m24244a(double d10, int i10) {
            ConstructEditText editTextView;
            ConstructLEIT constructLEIT;
            ConstructLEIT constructLEIT2;
            ConstructEditText editTextView2;
            ConstructLEIT constructLEIT3;
            if (0.5d > d10 || d10 > 0.99d) {
                if (0.0d > d10 || d10 > 0.49d) {
                    return;
                }
                ConstructLEIT constructLEIT4 = this.f25522i;
                if (constructLEIT4 == null || constructLEIT4.getVisibility() != 8) {
                    CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
                    ConstructLEIT constructLEIT5 = this.f25521e;
                    Editable text = constructLEIT5 != null ? constructLEIT5.getText() : null;
                    ConstructLEIT constructLEIT6 = this.f25522i;
                    collapsingViewOrchestrator.m24243b(text, constructLEIT6 != null ? constructLEIT6.getText() : null);
                    ConstructLEIT constructLEIT7 = this.f25522i;
                    if (constructLEIT7 != null && (editTextView = constructLEIT7.getEditTextView()) != null && editTextView.hasFocus() && (constructLEIT = this.f25521e) != null) {
                        constructLEIT.requestFocus();
                    }
                    ConstructLEIT constructLEIT8 = this.f25522i;
                    if (constructLEIT8 == null) {
                        return;
                    }
                    constructLEIT8.setVisibility(8);
                    return;
                }
                return;
            }
            ConstructLEIT constructLEIT9 = this.f25521e;
            Editable text2 = constructLEIT9 != null ? constructLEIT9.getText() : null;
            ConstructLEIT constructLEIT10 = this.f25522i;
            Editable text3 = constructLEIT10 != null ? constructLEIT10.getText() : null;
            ConstructLEIT constructLEIT11 = this.f25521e;
            if (constructLEIT11 != null && (editTextView2 = constructLEIT11.getEditTextView()) != null && editTextView2.hasFocus() && (constructLEIT3 = this.f25522i) != null) {
                constructLEIT3.requestFocus();
            }
            if (!Intrinsics3.m34262b(String.valueOf(text2), String.valueOf(text3))) {
                ConstructLEIT constructLEIT12 = this.f25522i;
                if (constructLEIT12 != null) {
                    constructLEIT12.setText(String.valueOf(text2));
                }
                CollapsingViewOrchestrator collapsingViewOrchestrator2 = CollapsingViewOrchestrator.f25516a;
                ConstructLEIT constructLEIT13 = this.f25522i;
                collapsingViewOrchestrator2.m24243b(constructLEIT13 != null ? constructLEIT13.getText() : null, text2);
            }
            ConstructLEIT constructLEIT14 = this.f25522i;
            if ((constructLEIT14 == null || constructLEIT14.getVisibility() != 0) && (constructLEIT2 = this.f25522i) != null) {
                constructLEIT2.setVisibility(0);
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Double d10, Integer num) {
            m24244a(d10.doubleValue(), num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.collapsing.a$d */
    /* JADX INFO: compiled from: CollapsingViewOrchestrator.kt */
    @Metadata(m34208d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J/\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/view/collapsing/a$d", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Le7/E;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d implements TextWatcher {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructLEIT f25523e;

        public d(ConstructLEIT constructLEIT) {
            this.f25523e = constructLEIT;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Intrinsics3.m34267g(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
            Intrinsics3.m34267g(s10, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int start, int before, int count) {
            Intrinsics3.m34267g(s10, "s");
            ConstructLEIT constructLEIT = this.f25523e;
            if (constructLEIT != null) {
                constructLEIT.setText(s10.toString());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m24242a(CollapsingView collapsingView, ConstructLEIT expandedSearchView, ConstructLEIT collapsedSearchView, Map<CollapsingView.FadeStrategy, ? extends List<Integer>> expandedViewsStrategies, Map<CollapsingView.FadeStrategy, ? extends List<Integer>> collapsedViewsStrategies) {
        Intrinsics3.m34267g(expandedViewsStrategies, "expandedViewsStrategies");
        Intrinsics3.m34267g(collapsedViewsStrategies, "collapsedViewsStrategies");
        d dVar = new d(expandedSearchView);
        if (expandedSearchView != null) {
            expandedSearchView.setEndIconClickListener(new a(expandedSearchView, collapsedSearchView));
        }
        if (collapsedSearchView != null) {
            collapsedSearchView.setEndIconClickListener(new b(collapsedSearchView, expandedSearchView));
        }
        if (collapsingView != null) {
            collapsingView.m24224j(new c(expandedSearchView, collapsedSearchView));
            collapsingView.m24223i(collapsedViewsStrategies, expandedViewsStrategies);
        }
        if (collapsedSearchView != null) {
            collapsedSearchView.mo23417k(dVar);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m24243b(Editable targetText, Editable sourceText) {
        int selectionEnd;
        if (targetText != null && (selectionEnd = Selection.getSelectionEnd(sourceText)) >= 0) {
            Selection.setSelection(targetText, _Ranges.m40822f(selectionEnd, targetText.length()));
        }
    }
}
