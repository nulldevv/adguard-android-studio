package p442p5;

import android.widget.Checkable;
import androidx.annotation.AttrRes;
import androidx.annotation.StringRes;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: p5.m, reason: use source file name */
/* JADX INFO: compiled from: Switch.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\t\u001a\u00020\u00042\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\r\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u000fH&¢\u0006\u0004\b\u0013\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\b\u0001\u0010\u0012\u001a\u00020\u000fH&¢\u0006\u0004\b\u0014\u0010\u0011¨\u0006\u0015"}, m34209d2 = {"Lp5/m;", "Landroid/widget/Checkable;", "", "checked", "Le7/E;", "setCheckedQuietly", "(Z)V", "Lkotlin/Function1;", "listener", "setOnSwitchCheckedChangeListener", "(Lkotlin/jvm/functions/Function1;)V", "", "text", "setSwitchTalkback", "(Ljava/lang/String;)V", "", "resId", "(I)V", "attrId", "setTrackTintListColorByAttribute", "setThumbTintListColorByAttribute", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Switch extends Checkable {
    void setCheckedQuietly(boolean checked);

    void setOnSwitchCheckedChangeListener(Function1<? super Boolean, Unit> listener);

    void setSwitchTalkback(@StringRes int resId);

    void setSwitchTalkback(String text);

    void setThumbTintListColorByAttribute(@AttrRes int attrId);

    void setTrackTintListColorByAttribute(@AttrRes int attrId);
}
