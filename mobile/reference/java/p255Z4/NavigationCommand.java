package p255Z4;

import android.content.Intent;
import android.os.Bundle;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z4.g, reason: use source file name */
/* JADX INFO: compiled from: NavigationCommand.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u0000 \u00132\u00020\u0001:\u0001\nB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\n\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"LZ4/g;", "", "", "destination", "", "wayPoints", "Landroid/os/Bundle;", "args", "<init>", "(I[ILandroid/os/Bundle;)V", "a", "I", "b", "()I", "[I", "c", "()[I", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", DateTokenConverter.CONVERTER_KEY, "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NavigationCommand {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int destination;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int[] wayPoints;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Bundle args;

    /* JADX INFO: renamed from: Z4.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: NavigationCommand.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LZ4/g$a;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "LZ4/g;", "a", "(Landroid/content/Intent;)LZ4/g;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final NavigationCommand m14033a(Intent intent) {
            Bundle extras;
            if (intent == null || !intent.hasExtra("destination extra") || (extras = intent.getExtras()) == null) {
                return null;
            }
            int i10 = extras.getInt("destination extra");
            int[] intArray = extras.getIntArray("intermediate way points");
            if (intArray == null) {
                intArray = new int[0];
            }
            extras.remove("destination extra");
            extras.remove("intermediate way points");
            intent.removeExtra("destination extra");
            intent.removeExtra("intermediate way points");
            return new NavigationCommand(i10, intArray, extras);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public NavigationCommand(int i10, int[] wayPoints, Bundle args) {
        Intrinsics3.m34267g(wayPoints, "wayPoints");
        Intrinsics3.m34267g(args, "args");
        this.destination = i10;
        this.wayPoints = wayPoints;
        this.args = args;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Bundle getArgs() {
        return this.args;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDestination() {
        return this.destination;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int[] getWayPoints() {
        return this.wayPoints;
    }
}
