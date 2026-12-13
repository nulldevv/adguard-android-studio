package p003A2;

import android.view.View;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: A2.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: TransitiveWarningBundle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B\u0095\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014B\u008b\u0001\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\n\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R%\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b+\u0010)R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b%\u0010,\u001a\u0004\b-\u0010.R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b$\u0010.R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010,\u001a\u0004\b&\u0010.R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\"\u0010/\u001a\u0004\b0\u0010\u001cR\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b*\u00102\"\u0004\b3\u00104R\u0017\u0010\u0012\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b \u0010\u001c¨\u00065"}, m34209d2 = {"LA2/a;", "", "", "snackMessage", "snackActionText", "Lkotlin/Function1;", "Landroid/view/View;", "Le7/E;", "snackButtonActionWithView", "snackActionWithView", "Lkotlin/Function0;", "", "transitiveRestriction", "onClose", "onShow", "", "startIcon", "showSnackOnlyOnce", "duration", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Lt7/a;IZI)V", "snackButtonAction", "snackAction", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZI)V", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/CharSequence;", "h", "()Ljava/lang/CharSequence;", "b", "e", "c", "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", DateTokenConverter.CONVERTER_KEY, "f", "Lt7/a;", "j", "()Lt7/a;", "I", IntegerTokenConverter.CONVERTER_KEY, "Z", "()Z", "setShowSnackOnlyOnce", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class TransitiveWarningBundle {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final CharSequence snackMessage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final CharSequence snackActionText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final Function1<View, Unit> snackButtonActionWithView;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final Function1<View, Unit> snackActionWithView;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final InterfaceC10177a<Boolean> transitiveRestriction;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final InterfaceC10177a<Unit> onClose;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final InterfaceC10177a<Unit> onShow;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final int startIcon;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public boolean showSnackOnlyOnce;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final int duration;

    /* JADX INFO: renamed from: A2.a$a */
    /* JADX INFO: compiled from: TransitiveWarningBundle.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "<anonymous parameter 0>", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f121e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC10177a<Unit> interfaceC10177a) {
            super(1);
            this.f121e = interfaceC10177a;
        }

        /* JADX INFO: renamed from: a */
        public final void m101a(View view) {
            Intrinsics3.m34267g(view, "<anonymous parameter 0>");
            InterfaceC10177a<Unit> interfaceC10177a = this.f121e;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m101a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: A2.a$b */
    /* JADX INFO: compiled from: TransitiveWarningBundle.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "<anonymous parameter 0>", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f122e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC10177a<Unit> interfaceC10177a) {
            super(1);
            this.f122e = interfaceC10177a;
        }

        /* JADX INFO: renamed from: a */
        public final void m102a(View view) {
            Intrinsics3.m34267g(view, "<anonymous parameter 0>");
            this.f122e.invoke();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m102a(view);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TransitiveWarningBundle(CharSequence charSequence, CharSequence charSequence2, Function1<? super View, Unit> function1, Function1<? super View, Unit> snackActionWithView, InterfaceC10177a<Boolean> transitiveRestriction, InterfaceC10177a<Unit> interfaceC10177a, InterfaceC10177a<Unit> interfaceC10177a2, int i10, boolean z9, int i11) {
        Intrinsics3.m34267g(snackActionWithView, "snackActionWithView");
        Intrinsics3.m34267g(transitiveRestriction, "transitiveRestriction");
        this.snackMessage = charSequence;
        this.snackActionText = charSequence2;
        this.snackButtonActionWithView = function1;
        this.snackActionWithView = snackActionWithView;
        this.transitiveRestriction = transitiveRestriction;
        this.onClose = interfaceC10177a;
        this.onShow = interfaceC10177a2;
        this.startIcon = i10;
        this.showSnackOnlyOnce = z9;
        this.duration = i11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC10177a<Unit> m92b() {
        return this.onClose;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC10177a<Unit> m93c() {
        return this.onShow;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getShowSnackOnlyOnce() {
        return this.showSnackOnlyOnce;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final CharSequence getSnackActionText() {
        return this.snackActionText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics3.m34262b(TransitiveWarningBundle.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics3.m34265e(other, "null cannot be cast to non-null type com.adguard.android.ui.support.transitive_warning.TransitiveWarningBundle");
        TransitiveWarningBundle transitiveWarningBundle = (TransitiveWarningBundle) other;
        return Intrinsics3.m34262b(this.snackMessage, transitiveWarningBundle.snackMessage) && Intrinsics3.m34262b(this.snackActionText, transitiveWarningBundle.snackActionText);
    }

    /* JADX INFO: renamed from: f */
    public final Function1<View, Unit> m96f() {
        return this.snackActionWithView;
    }

    /* JADX INFO: renamed from: g */
    public final Function1<View, Unit> m97g() {
        return this.snackButtonActionWithView;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final CharSequence getSnackMessage() {
        return this.snackMessage;
    }

    public int hashCode() {
        CharSequence charSequence = this.snackMessage;
        int iHashCode = (charSequence != null ? charSequence.hashCode() : 0) * 31;
        CharSequence charSequence2 = this.snackActionText;
        return iHashCode + (charSequence2 != null ? charSequence2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getStartIcon() {
        return this.startIcon;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC10177a<Boolean> m100j() {
        return this.transitiveRestriction;
    }

    public String toString() {
        CharSequence charSequence = this.snackMessage;
        CharSequence charSequence2 = this.snackActionText;
        return "TransitiveWarningBundle(snackMessage=" + ((Object) charSequence) + ", snackActionText=" + ((Object) charSequence2) + ", snackButtonActionWithView=" + this.snackButtonActionWithView + ", snackActionWithView=" + this.snackActionWithView + ", transitiveRestriction=" + this.transitiveRestriction + ", onClose=" + this.onClose + ", onShow=" + this.onShow + ", startIcon=" + this.startIcon + ", showSnackOnlyOnce=" + this.showSnackOnlyOnce + ", duration=" + this.duration + ")";
    }

    public /* synthetic */ TransitiveWarningBundle(CharSequence charSequence, CharSequence charSequence2, Function1 function1, Function1 function2, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, InterfaceC10177a interfaceC10177a3, int i10, boolean z9, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, charSequence2, (Function1<? super View, Unit>) function1, (Function1<? super View, Unit>) function2, (InterfaceC10177a<Boolean>) interfaceC10177a, (InterfaceC10177a<Unit>) ((i12 & 32) != 0 ? null : interfaceC10177a2), (InterfaceC10177a<Unit>) ((i12 & 64) != 0 ? null : interfaceC10177a3), (i12 & 128) != 0 ? 0 : i10, (i12 & 256) != 0 ? false : z9, (i12 & 512) != 0 ? -2 : i11);
    }

    public /* synthetic */ TransitiveWarningBundle(CharSequence charSequence, CharSequence charSequence2, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, InterfaceC10177a interfaceC10177a3, InterfaceC10177a interfaceC10177a4, InterfaceC10177a interfaceC10177a5, int i10, boolean z9, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, charSequence2, (InterfaceC10177a<Unit>) interfaceC10177a, (InterfaceC10177a<Unit>) interfaceC10177a2, (InterfaceC10177a<Boolean>) interfaceC10177a3, (InterfaceC10177a<Unit>) ((i12 & 32) != 0 ? null : interfaceC10177a4), (InterfaceC10177a<Unit>) ((i12 & 64) != 0 ? null : interfaceC10177a5), (i12 & 128) != 0 ? 0 : i10, (i12 & 256) != 0 ? false : z9, (i12 & 512) != 0 ? -2 : i11);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TransitiveWarningBundle(CharSequence charSequence, CharSequence charSequence2, InterfaceC10177a<Unit> interfaceC10177a, InterfaceC10177a<Unit> snackAction, InterfaceC10177a<Boolean> transitiveRestriction, InterfaceC10177a<Unit> interfaceC10177a2, InterfaceC10177a<Unit> interfaceC10177a3, int i10, boolean z9, int i11) {
        this(charSequence, charSequence2, new a(interfaceC10177a), new b(snackAction), transitiveRestriction, interfaceC10177a2, interfaceC10177a3, i10, z9, i11);
        Intrinsics3.m34267g(snackAction, "snackAction");
        Intrinsics3.m34267g(transitiveRestriction, "transitiveRestriction");
    }
}
