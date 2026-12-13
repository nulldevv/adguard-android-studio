package p278b2;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import ch.qos.logback.core.CoreConstants;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import java.util.Date;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: b2.p, reason: use source file name */
/* JADX INFO: compiled from: DateUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"Lb2/p;", "", "<init>", "()V", "Landroidx/fragment/app/Fragment;", "fragment", "", "stringId", "Ljava/util/Date;", "date", "", "b", "(Landroidx/fragment/app/Fragment;ILjava/util/Date;)Ljava/lang/String;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "a", "(Landroid/content/Context;Ljava/util/Date;)Ljava/lang/String;", "LC3/a;", "LC3/a;", "log", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DateUtils {

    /* JADX INFO: renamed from: a */
    public static final DateUtils f13839a = new DateUtils();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final AsyncLoggerDecorator log = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(DateUtils.class)));

    /* JADX INFO: renamed from: a */
    public final String m15311a(Context context, Date date) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(date, "date");
        try {
            return DateFormat.getLongDateFormat(context).format(date);
        } catch (Throwable th) {
            log.warn("Failed to get string with pretty date", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m15312b(Fragment fragment, @StringRes int stringId, Date date) {
        String strM15311a;
        Intrinsics3.m34267g(fragment, "fragment");
        Intrinsics3.m34267g(date, "date");
        Context context = fragment.getContext();
        if (context == null || (strM15311a = m15311a(context, date)) == null) {
            return null;
        }
        return FragmentExtensions.m23996e(fragment, stringId, new Object[]{strM15311a}, null, 4, null);
    }
}
