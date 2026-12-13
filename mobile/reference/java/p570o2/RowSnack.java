package p570o2;

import androidx.annotation.StringRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.r0, reason: use source file name */
/* JADX INFO: compiled from: RowSnack.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m34209d2 = {"Lo2/r0;", "", "<init>", "()V", "a", "b", "Lo2/r0$a;", "Lo2/r0$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class RowSnack {

    /* JADX INFO: renamed from: o2.r0$a, reason: from toString */
    /* JADX INFO: compiled from: RowSnack.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001a\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u0016\u0010\u001f¨\u0006 "}, m34209d2 = {"Lo2/r0$a;", "Lo2/r0;", "", "messageRes", "actionRes", "Lo2/B0;", "messageRoute", "actionRoute", "Lo2/w0;", "actionRequest", "<init>", "(IILo2/B0;Lo2/B0;Lo2/w0;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", DateTokenConverter.CONVERTER_KEY, "b", "c", "Lo2/B0;", "e", "()Lo2/B0;", "Lo2/w0;", "()Lo2/w0;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Action extends RowSnack {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int messageRes;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int actionRes;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final SettingRoute messageRoute;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final SettingRoute actionRoute;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final SettingConfirmationRequest actionRequest;

        public /* synthetic */ Action(int i10, int i11, SettingRoute settingRoute, SettingRoute settingRoute2, SettingConfirmationRequest settingConfirmationRequest, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, i11, (i12 & 4) != 0 ? null : settingRoute, (i12 & 8) != 0 ? null : settingRoute2, (i12 & 16) != 0 ? null : settingConfirmationRequest);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SettingConfirmationRequest getActionRequest() {
            return this.actionRequest;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getActionRes() {
            return this.actionRes;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final SettingRoute getActionRoute() {
            return this.actionRoute;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getMessageRes() {
            return this.messageRes;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final SettingRoute getMessageRoute() {
            return this.messageRoute;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return this.messageRes == action.messageRes && this.actionRes == action.actionRes && Intrinsics3.m34262b(this.messageRoute, action.messageRoute) && Intrinsics3.m34262b(this.actionRoute, action.actionRoute) && Intrinsics3.m34262b(this.actionRequest, action.actionRequest);
        }

        public int hashCode() {
            int iHashCode = ((Integer.hashCode(this.messageRes) * 31) + Integer.hashCode(this.actionRes)) * 31;
            SettingRoute settingRoute = this.messageRoute;
            int iHashCode2 = (iHashCode + (settingRoute == null ? 0 : settingRoute.hashCode())) * 31;
            SettingRoute settingRoute2 = this.actionRoute;
            int iHashCode3 = (iHashCode2 + (settingRoute2 == null ? 0 : settingRoute2.hashCode())) * 31;
            SettingConfirmationRequest settingConfirmationRequest = this.actionRequest;
            return iHashCode3 + (settingConfirmationRequest != null ? settingConfirmationRequest.hashCode() : 0);
        }

        public String toString() {
            return "Action(messageRes=" + this.messageRes + ", actionRes=" + this.actionRes + ", messageRoute=" + this.messageRoute + ", actionRoute=" + this.actionRoute + ", actionRequest=" + this.actionRequest + ")";
        }

        public Action(@StringRes int i10, @StringRes int i11, SettingRoute settingRoute, SettingRoute settingRoute2, SettingConfirmationRequest settingConfirmationRequest) {
            super(null);
            this.messageRes = i10;
            this.actionRes = i11;
            this.messageRoute = settingRoute;
            this.actionRoute = settingRoute2;
            this.actionRequest = settingConfirmationRequest;
        }
    }

    /* JADX INFO: renamed from: o2.r0$b, reason: from toString */
    /* JADX INFO: compiled from: RowSnack.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, m34209d2 = {"Lo2/r0$b;", "Lo2/r0;", "", "resId", "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Message extends RowSnack {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int resId;

        public Message(@StringRes int i10) {
            super(null);
            this.resId = i10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getResId() {
            return this.resId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Message) && this.resId == ((Message) other).resId;
        }

        public int hashCode() {
            return Integer.hashCode(this.resId);
        }

        public String toString() {
            return "Message(resId=" + this.resId + ")";
        }
    }

    public RowSnack() {
    }

    public /* synthetic */ RowSnack(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
