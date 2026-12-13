package p547z2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z2.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: SerialSnackBundle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b$\u0010\"R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\u001d\u0010\"R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u0019\u0010\"R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u001f\u0010\"R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00058\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b#\u0010\"¨\u0006%"}, m34209d2 = {"Lz2/a;", "", "", "snackMessage", "snackActionText", "Lkotlin/Function0;", "Le7/E;", "snackAction", "snackMessageAction", "onDismissSwipe", "onDismiss", "onShow", "", "shouldShowSnack", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/CharSequence;", "g", "()Ljava/lang/CharSequence;", "b", "f", "c", "Lt7/a;", "e", "()Lt7/a;", DateTokenConverter.CONVERTER_KEY, "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class SerialSnackBundle {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final CharSequence snackMessage;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final CharSequence snackActionText;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final InterfaceC10177a<Unit> snackAction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final InterfaceC10177a<Unit> snackMessageAction;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final InterfaceC10177a<Unit> onDismissSwipe;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final InterfaceC10177a<Unit> onDismiss;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final InterfaceC10177a<Unit> onShow;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final InterfaceC10177a<Boolean> shouldShowSnack;

    public SerialSnackBundle(CharSequence charSequence, CharSequence charSequence2, InterfaceC10177a<Unit> snackAction, InterfaceC10177a<Unit> interfaceC10177a, InterfaceC10177a<Unit> onDismissSwipe, InterfaceC10177a<Unit> onDismiss, InterfaceC10177a<Unit> interfaceC10177a2, InterfaceC10177a<Boolean> shouldShowSnack) {
        Intrinsics3.m34267g(snackAction, "snackAction");
        Intrinsics3.m34267g(onDismissSwipe, "onDismissSwipe");
        Intrinsics3.m34267g(onDismiss, "onDismiss");
        Intrinsics3.m34267g(shouldShowSnack, "shouldShowSnack");
        this.snackMessage = charSequence;
        this.snackActionText = charSequence2;
        this.snackAction = snackAction;
        this.snackMessageAction = interfaceC10177a;
        this.onDismissSwipe = onDismissSwipe;
        this.onDismiss = onDismiss;
        this.onShow = interfaceC10177a2;
        this.shouldShowSnack = shouldShowSnack;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC10177a<Unit> m40701a() {
        return this.onDismiss;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC10177a<Unit> m40702b() {
        return this.onDismissSwipe;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC10177a<Unit> m40703c() {
        return this.onShow;
    }

    /* JADX INFO: renamed from: d */
    public final InterfaceC10177a<Boolean> m40704d() {
        return this.shouldShowSnack;
    }

    /* JADX INFO: renamed from: e */
    public final InterfaceC10177a<Unit> m40705e() {
        return this.snackAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SerialSnackBundle)) {
            return false;
        }
        SerialSnackBundle serialSnackBundle = (SerialSnackBundle) other;
        return Intrinsics3.m34262b(this.snackMessage, serialSnackBundle.snackMessage) && Intrinsics3.m34262b(this.snackActionText, serialSnackBundle.snackActionText) && Intrinsics3.m34262b(this.snackAction, serialSnackBundle.snackAction) && Intrinsics3.m34262b(this.snackMessageAction, serialSnackBundle.snackMessageAction) && Intrinsics3.m34262b(this.onDismissSwipe, serialSnackBundle.onDismissSwipe) && Intrinsics3.m34262b(this.onDismiss, serialSnackBundle.onDismiss) && Intrinsics3.m34262b(this.onShow, serialSnackBundle.onShow) && Intrinsics3.m34262b(this.shouldShowSnack, serialSnackBundle.shouldShowSnack);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final CharSequence getSnackActionText() {
        return this.snackActionText;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final CharSequence getSnackMessage() {
        return this.snackMessage;
    }

    /* JADX INFO: renamed from: h */
    public final InterfaceC10177a<Unit> m40708h() {
        return this.snackMessageAction;
    }

    public int hashCode() {
        CharSequence charSequence = this.snackMessage;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        CharSequence charSequence2 = this.snackActionText;
        int iHashCode2 = (((iHashCode + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31) + this.snackAction.hashCode()) * 31;
        InterfaceC10177a<Unit> interfaceC10177a = this.snackMessageAction;
        int iHashCode3 = (((((iHashCode2 + (interfaceC10177a == null ? 0 : interfaceC10177a.hashCode())) * 31) + this.onDismissSwipe.hashCode()) * 31) + this.onDismiss.hashCode()) * 31;
        InterfaceC10177a<Unit> interfaceC10177a2 = this.onShow;
        return ((iHashCode3 + (interfaceC10177a2 != null ? interfaceC10177a2.hashCode() : 0)) * 31) + this.shouldShowSnack.hashCode();
    }

    public String toString() {
        CharSequence charSequence = this.snackMessage;
        CharSequence charSequence2 = this.snackActionText;
        return "SerialSnackBundle(snackMessage=" + ((Object) charSequence) + ", snackActionText=" + ((Object) charSequence2) + ", snackAction=" + this.snackAction + ", snackMessageAction=" + this.snackMessageAction + ", onDismissSwipe=" + this.onDismissSwipe + ", onDismiss=" + this.onDismiss + ", onShow=" + this.onShow + ", shouldShowSnack=" + this.shouldShowSnack + ")";
    }

    public /* synthetic */ SerialSnackBundle(CharSequence charSequence, CharSequence charSequence2, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, InterfaceC10177a interfaceC10177a3, InterfaceC10177a interfaceC10177a4, InterfaceC10177a interfaceC10177a5, InterfaceC10177a interfaceC10177a6, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, charSequence2, interfaceC10177a, (i10 & 8) != 0 ? null : interfaceC10177a2, interfaceC10177a3, interfaceC10177a4, (i10 & 64) != 0 ? null : interfaceC10177a5, interfaceC10177a6);
    }
}
