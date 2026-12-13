package p430o4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o4.c */
/* JADX INFO: compiled from: PreferencesInfo.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m34209d2 = {"Lo4/c;", "", "<init>", "()V", "a", "Lo4/c$a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractC9808c {

    /* JADX INFO: renamed from: o4.c$a */
    /* JADX INFO: compiled from: PreferencesInfo.android.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m34209d2 = {"Lo4/c$a;", "Lo4/c;", "", Action.NAME_ATTRIBUTE, "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Ljava/lang/String;Landroid/content/Context;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Landroid/content/Context;", "()Landroid/content/Context;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends AbstractC9808c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Context context;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, Context context) {
            super(null);
            Intrinsics3.m34267g(context, "context");
            this.name = str;
            this.context = context;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getName() {
            return this.name;
        }
    }

    public AbstractC9808c() {
    }

    public /* synthetic */ AbstractC9808c(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
