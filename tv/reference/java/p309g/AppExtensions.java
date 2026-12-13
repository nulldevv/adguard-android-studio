package p309g;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import p289e.C5315j;
import p319h.AppsProvider;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: g.a, reason: use source file name */
/* JADX INFO: compiled from: AppExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"", "Lh/d$d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "a", "(Ljava/util/List;Landroid/content/Context;)Ljava/lang/String;", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class AppExtensions {

    /* JADX INFO: renamed from: g.a$a */
    /* JADX INFO: compiled from: AppExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lh/d$d;", "app", "", "a", "(Lh/d$d;)Ljava/lang/CharSequence;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<AppsProvider.d, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f13276e = new a();

        public a() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(AppsProvider.d app) {
            Intrinsics.m19859f(app, "app");
            return app.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m14992a(List<AppsProvider.d> list, Context context) {
        String string;
        Intrinsics.m19859f(list, "<this>");
        if (!list.isEmpty()) {
            int uid = list.get(0).getUid();
            if (uid == 0) {
                string = context != null ? context.getString(C5315j.f12679d) : null;
                return string == null ? "" : string;
            }
            if (uid == 1000) {
                string = context != null ? context.getString(C5315j.f12685e) : null;
                return string == null ? "" : string;
            }
        }
        return _Collections.m21932v0(list, null, null, null, 0, null, a.f13276e, 31, null);
    }
}
