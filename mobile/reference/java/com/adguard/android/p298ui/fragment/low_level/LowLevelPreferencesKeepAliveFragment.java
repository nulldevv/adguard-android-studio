package com.adguard.android.p298ui.fragment.low_level;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import p139N8.StringNumberConversions;
import p152P1.BackButtonTelemetryTrackingFragment;
import p241Y0.ProtectionSettingsManager;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: LowLevelPreferencesKeepAliveFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001a¨\u0006\u001e"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesKeepAliveFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "LY0/c;", "m", "Le7/g;", "C", "()LY0/c;", "protectionSettingsManager", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "n", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "idleTimeView", "o", "timeoutView", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LowLevelPreferencesKeepAliveFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 protectionSettingsManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ConstructLEIT idleTimeView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ConstructLEIT timeoutView;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$a */
    /* JADX INFO: compiled from: LowLevelPreferencesKeepAliveFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4955a extends Lambda implements Function1<Boolean, Unit> {
        public C4955a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18373a(boolean z9) {
            LowLevelPreferencesKeepAliveFragment.this.m18372C().mo13696T3(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18373a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$d */
    /* JADX INFO: compiled from: LowLevelPreferencesKeepAliveFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4958d extends Lambda implements Function1<ConstructLEIT, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C4958d f17431e = new C4958d();

        public C4958d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18374a(ConstructLEIT constructLEIT) {
            Intrinsics3.m34267g(constructLEIT, "$this$null");
            String trimmedText = constructLEIT.getTrimmedText();
            if (trimmedText != null) {
                if (StringNumberConversions.m8974m(trimmedText) != null || trimmedText.length() == 0) {
                    constructLEIT.m24364v();
                    return;
                }
                String string = constructLEIT.getContext().getString(C7996l.f28825Gp);
                Intrinsics3.m34266f(string, "getString(...)");
                constructLEIT.m24368z(string, 1);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructLEIT constructLEIT) {
            m18374a(constructLEIT);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4959e extends Lambda implements InterfaceC10177a<ProtectionSettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17432e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4959e(String str) {
            super(0);
            this.f17432e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Y0.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ProtectionSettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ProtectionSettingsManager.class), this.f17432e);
        }
    }

    public LowLevelPreferencesKeepAliveFragment() {
        DI di = DI.f41138a;
        this.protectionSettingsManager = LazyJVM.m27662b(new C4959e(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public final ProtectionSettingsManager m18372C() {
        return (ProtectionSettingsManager) this.protectionSettingsManager.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28176G1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        String trimmedText;
        Integer numM8974m;
        String trimmedText2;
        Integer numM8974m2;
        super.onDestroyView();
        ConstructLEIT constructLEIT = this.idleTimeView;
        if (constructLEIT != null && (trimmedText2 = constructLEIT.getTrimmedText()) != null && (numM8974m2 = StringNumberConversions.m8974m(trimmedText2)) != null) {
            m18372C().mo13717q7(numM8974m2.intValue());
        }
        ConstructLEIT constructLEIT2 = this.timeoutView;
        if (constructLEIT2 == null || (trimmedText = constructLEIT2.getTrimmedText()) == null || (numM8974m = StringNumberConversions.m8974m(trimmedText)) == null) {
            return;
        }
        m18372C().mo13706c7(numM8974m.intValue());
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((TextView) view.findViewById(C7990f.f28133z9)).setText(C7996l.f28739Ep);
        ((TextView) view.findViewById(C7990f.f27990m9)).setText(C7996l.f28653Cp);
        ConstructITS constructITS = (ConstructITS) view.findViewById(C7990f.f27567A6);
        constructITS.setMiddleTitle(C7996l.f28739Ep);
        constructITS.m24350w(m18372C().mo13687O(), new C4955a());
        C4958d c4958d = C4958d.f17431e;
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27808W5);
        constructLEIT.setText(String.valueOf(m18372C().mo13683K0()));
        Intrinsics3.m34264d(constructLEIT);
        constructLEIT.mo23417k(new C4956b(c4958d, constructLEIT));
        this.idleTimeView = constructLEIT;
        ConstructLEIT constructLEIT2 = (ConstructLEIT) view.findViewById(C7990f.f28122y9);
        constructLEIT2.setText(String.valueOf(m18372C().mo13698V()));
        Intrinsics3.m34264d(constructLEIT2);
        constructLEIT2.mo23417k(new C4957c(c4958d, constructLEIT2));
        this.timeoutView = constructLEIT2;
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$b */
    /* JADX INFO: compiled from: InputExtensions.kt */
    @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m34209d2 = {"com/adguard/android/ui/fragment/low_level/LowLevelPreferencesKeepAliveFragment$b", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C4956b implements TextWatcher {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1 f17427e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructLEIT f17428i;

        public C4956b(Function1 function1, ConstructLEIT constructLEIT) {
            this.f17427e = function1;
            this.f17428i = constructLEIT;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Function1 function1 = this.f17427e;
            Intrinsics3.m34264d(this.f17428i);
            function1.invoke(this.f17428i);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence text, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence text, int start, int before, int count) {
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesKeepAliveFragment$c */
    /* JADX INFO: compiled from: InputExtensions.kt */
    @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m34209d2 = {"com/adguard/android/ui/fragment/low_level/LowLevelPreferencesKeepAliveFragment$c", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C4957c implements TextWatcher {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Function1 f17429e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructLEIT f17430i;

        public C4957c(Function1 function1, ConstructLEIT constructLEIT) {
            this.f17429e = function1;
            this.f17430i = constructLEIT;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            Function1 function1 = this.f17429e;
            Intrinsics3.m34264d(this.f17430i);
            function1.invoke(this.f17430i);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence text, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence text, int start, int before, int count) {
        }
    }
}
