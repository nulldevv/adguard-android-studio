package p337g;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import p315e.C7996l;
import p334f7._Collections;
import p348h.AppsProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: g.b, reason: use source file name */
/* JADX INFO: compiled from: AppExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a!\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\t\u001a\u00020\u0004*\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"", "Lh/d$d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "a", "(Ljava/util/List;Landroid/content/Context;)Ljava/lang/String;", "", "appNameList", "b", "(ILandroid/content/Context;Ljava/util/List;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class AppExtensions {

    /* JADX INFO: renamed from: g.b$a */
    /* JADX INFO: compiled from: AppExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lh/d$d;", "app", "", "a", "(Lh/d$d;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<AppsProvider.d, CharSequence> {

        /* JADX INFO: renamed from: e */
        public static final a f32008e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(AppsProvider.d app) {
            Intrinsics3.m34267g(app, "app");
            return app.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m28726a(List<AppsProvider.d> list, Context context) {
        String string;
        Intrinsics3.m34267g(list, "<this>");
        if (!list.isEmpty()) {
            int uid = list.get(0).getUid();
            if (uid == 0) {
                string = context != null ? context.getString(C7996l.f29133O2) : null;
                return string == null ? "" : string;
            }
            if (uid == 1000) {
                string = context != null ? context.getString(C7996l.f29175P2) : null;
                return string == null ? "" : string;
            }
        }
        return _Collections.m28223u0(list, null, null, null, 0, null, a.f32008e, 31, null);
    }

    /* JADX INFO: renamed from: b */
    public static final String m28727b(int i10, Context context, List<String> appNameList) {
        String string;
        Intrinsics3.m34267g(appNameList, "appNameList");
        if (i10 == 0) {
            string = context != null ? context.getString(C7996l.f29133O2) : null;
            return string == null ? "" : string;
        }
        if (i10 != 1000) {
            return _Collections.m28223u0(appNameList, null, null, null, 0, null, null, 63, null);
        }
        string = context != null ? context.getString(C7996l.f29175P2) : null;
        return string == null ? "" : string;
    }
}
