package p251b2;

import android.util.Patterns;
import androidx.p516lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.List;
import java.util.Locale;
import p003A2.CharSequenceExtensions;
import p016B6.InterfaceC0107a;
import p197V7.StringsJVM;
import p386n6._Collections;
import p402p2.Future;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p402p2.WorkExecutor2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.j, reason: use source file name */
/* JADX INFO: compiled from: TvDialogAllowlistAddItemViewModel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m19802d2 = {"Lb2/j;", "Landroidx/lifecycle/ViewModel;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lp2/M;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;Lp2/M;)V", "", "domain", "Lp2/r;", "Lb2/l$a;", "c", "(Ljava/lang/String;)Lp2/r;", "a", "Lcom/adguard/android/management/filtering/a;", "Lp2/K;", "b", "Lp2/K;", "singleThread", "", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "allowList", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvDialogAllowlistAddItemViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: b2.j$a */
    /* JADX INFO: compiled from: TvDialogAllowlistAddItemViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/l$a;", "a", "()Lb2/l$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<TvDialogAllowlistViewModel.a> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f8038e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvDialogAllowlistAddItemViewModel f8039i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, TvDialogAllowlistAddItemViewModel tvDialogAllowlistAddItemViewModel) {
            super(0);
            this.f8038e = str;
            this.f8039i = tvDialogAllowlistAddItemViewModel;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TvDialogAllowlistViewModel.a invoke() {
            String str = this.f8038e;
            if (str == null || StringsJVM.m7143y(str)) {
                return TvDialogAllowlistViewModel.a.EmptyFieldError;
            }
            if (!Patterns.DOMAIN_NAME.matcher(this.f8038e).matches()) {
                return TvDialogAllowlistViewModel.a.NotValidError;
            }
            List listM9807d = this.f8039i.m9807d();
            String str2 = this.f8038e;
            Locale locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
            if (listM9807d.contains(lowerCase)) {
                return TvDialogAllowlistViewModel.a.DuplicateError;
            }
            String lowerCase2 = this.f8038e.toLowerCase(locale);
            Intrinsics.m19858e(lowerCase2, "toLowerCase(...)");
            listM9807d.add(lowerCase2);
            this.f8039i.filteringManager.mo10472C1(_Collections.m21932v0(listM9807d, "\n", null, null, 0, null, null, 62, null));
            return TvDialogAllowlistViewModel.a.Added;
        }
    }

    public TvDialogAllowlistAddItemViewModel(FilteringManager filteringManager, Threading threading) {
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(threading, "threading");
        this.filteringManager = filteringManager;
        this.singleThread = threading.mo22973b("tv-allow-list-add-item-view-model");
    }

    /* JADX INFO: renamed from: c */
    public final Future<TvDialogAllowlistViewModel.a> m9806c(String domain) {
        return WorkExecutor2.m23010a(this.singleThread, new a(domain, this));
    }

    /* JADX INFO: renamed from: d */
    public final List<String> m9807d() {
        return CharSequenceExtensions.m82e(this.filteringManager.mo10500v1(), "\n", false, 2, null);
    }
}
