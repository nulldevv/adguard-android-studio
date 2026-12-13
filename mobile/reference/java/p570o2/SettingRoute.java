package p570o2;

import android.os.Bundle;
import androidx.annotation.IdRes;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.B0, reason: use source file name and from toString */
/* JADX INFO: compiled from: SettingRoute.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lo2/B0;", "", "", "destination", "Lkotlin/Function1;", "Landroid/os/Bundle;", "Le7/E;", "arguments", "<init>", "(ILkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class SettingRoute {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int destination;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Function1<Bundle, Unit> arguments;

    /* JADX WARN: Multi-variable type inference failed */
    public SettingRoute(@IdRes int i10, Function1<? super Bundle, Unit> function1) {
        this.destination = i10;
        this.arguments = function1;
    }

    /* JADX INFO: renamed from: a */
    public final Function1<Bundle, Unit> m35480a() {
        return this.arguments;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDestination() {
        return this.destination;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettingRoute)) {
            return false;
        }
        SettingRoute settingRoute = (SettingRoute) other;
        return this.destination == settingRoute.destination && Intrinsics3.m34262b(this.arguments, settingRoute.arguments);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.destination) * 31;
        Function1<Bundle, Unit> function1 = this.arguments;
        return iHashCode + (function1 == null ? 0 : function1.hashCode());
    }

    public String toString() {
        return "SettingRoute(destination=" + this.destination + ", arguments=" + this.arguments + ")";
    }

    public /* synthetic */ SettingRoute(int i10, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? null : function1);
    }
}
