package p123M2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.model.Card;
import com.adguard.android.storage.DatePeriod;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p090J.HttpsFilteringState;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Collections4;
import p334f7.SetsJVM;
import p334f7._Collections;
import p472s2.UnlockButtonVariant;
import p554I2.HomeViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M2.a, reason: use source file name */
/* JADX INFO: compiled from: HomeCardsComposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001d2\u00020\u0001:\u0004\u001d\u001b\u0007\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ5\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013JO\u0010\u001b\u001a\u00020\u001a*\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ=\u0010\u001d\u001a\u00020\u001a*\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u000b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m34209d2 = {"LM2/a;", "", "<init>", "()V", "LM2/a$b;", "input", "LM2/a$c;", "c", "(LM2/a$b;)LM2/a$c;", "Lcom/adguard/android/model/Card;", "card", "", "applicableCardIds", "previousApplicableCardIds", "", DateTokenConverter.CONVERTER_KEY, "(Lcom/adguard/android/model/Card;Ljava/util/Set;Ljava/util/Set;)Z", "httpsApplicable", "e", "(Lcom/adguard/android/model/Card;LM2/a$b;Z)Z", "", "LI2/G$g;", "LJ/l;", "httpsFilteringState", "hidden", "shown", "Le7/E;", "b", "(Ljava/util/List;LM2/a$b;LJ/l;ZLjava/util/Set;Ljava/util/Set;)V", "a", "(Ljava/util/List;LM2/a$b;Ljava/util/Set;Ljava/util/Set;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HomeCardsComposer {

    /* JADX INFO: renamed from: b */
    public static final List<Card> f6747b = Collections4.m28627p(Card.BackgroundWork, Card.UnlockAdvancedFeatures, Card.MorePrivacyTools, Card.WatchVideosAdFree);

    /* JADX INFO: renamed from: M2.a$b */
    /* JADX INFO: compiled from: HomeCardsComposer.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u001a\u0018\u00002\u00020\u0001Be\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b \u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006¢\u0006\f\n\u0004\b#\u0010%\u001a\u0004\b\u0018\u0010&R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010'\u001a\u0004\b\u001c\u0010(R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\u000f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010'\u001a\u0004\b!\u0010(¨\u0006)"}, m34209d2 = {"LM2/a$b;", "", "LJ/l;", "httpsFilteringState", "", "backgroundWorkApplicable", "unlockAdvancedFeaturesApplicable", "Ls2/x;", "unlockButtonVariant", "privateBrowserRelevant", "LM2/a$d;", "statistics", "", "Lcom/adguard/android/model/Card;", "hiddenCards", "", "previousApplicableCardIds", "shownStoryCards", "<init>", "(LJ/l;ZZLs2/x;ZLM2/a$d;Ljava/util/List;Ljava/util/Set;Ljava/util/Set;)V", "a", "LJ/l;", "c", "()LJ/l;", "b", "Z", "()Z", "h", DateTokenConverter.CONVERTER_KEY, "Ls2/x;", IntegerTokenConverter.CONVERTER_KEY, "()Ls2/x;", "e", "f", "LM2/a$d;", "g", "()LM2/a$d;", "Ljava/util/List;", "()Ljava/util/List;", "Ljava/util/Set;", "()Ljava/util/Set;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final HttpsFilteringState httpsFilteringState;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final boolean backgroundWorkApplicable;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean unlockAdvancedFeaturesApplicable;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final UnlockButtonVariant unlockButtonVariant;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final boolean privateBrowserRelevant;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final d statistics;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final List<Card> hiddenCards;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Set<Card> previousApplicableCardIds;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Set<Card> shownStoryCards;

        /* JADX WARN: Multi-variable type inference failed */
        public b(HttpsFilteringState httpsFilteringState, boolean z9, boolean z10, UnlockButtonVariant unlockButtonVariant, boolean z11, d statistics, List<? extends Card> hiddenCards, Set<? extends Card> set, Set<? extends Card> shownStoryCards) {
            Intrinsics3.m34267g(unlockButtonVariant, "unlockButtonVariant");
            Intrinsics3.m34267g(statistics, "statistics");
            Intrinsics3.m34267g(hiddenCards, "hiddenCards");
            Intrinsics3.m34267g(shownStoryCards, "shownStoryCards");
            this.httpsFilteringState = httpsFilteringState;
            this.backgroundWorkApplicable = z9;
            this.unlockAdvancedFeaturesApplicable = z10;
            this.unlockButtonVariant = unlockButtonVariant;
            this.privateBrowserRelevant = z11;
            this.statistics = statistics;
            this.hiddenCards = hiddenCards;
            this.previousApplicableCardIds = set;
            this.shownStoryCards = shownStoryCards;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getBackgroundWorkApplicable() {
            return this.backgroundWorkApplicable;
        }

        /* JADX INFO: renamed from: b */
        public final List<Card> m7825b() {
            return this.hiddenCards;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final HttpsFilteringState getHttpsFilteringState() {
            return this.httpsFilteringState;
        }

        /* JADX INFO: renamed from: d */
        public final Set<Card> m7827d() {
            return this.previousApplicableCardIds;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getPrivateBrowserRelevant() {
            return this.privateBrowserRelevant;
        }

        /* JADX INFO: renamed from: f */
        public final Set<Card> m7829f() {
            return this.shownStoryCards;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final d getStatistics() {
            return this.statistics;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getUnlockAdvancedFeaturesApplicable() {
            return this.unlockAdvancedFeaturesApplicable;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final UnlockButtonVariant getUnlockButtonVariant() {
            return this.unlockButtonVariant;
        }
    }

    /* JADX INFO: renamed from: M2.a$c */
    /* JADX INFO: compiled from: HomeCardsComposer.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u000b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"LM2/a$c;", "", "", "LI2/G$g;", "configurations", "Lcom/adguard/android/model/Card;", "updatedHiddenCards", "", "applicableCardIds", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/Set;)V", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "c", "Ljava/util/Set;", "()Ljava/util/Set;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<HomeViewModel.AbstractC11787g> configurations;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List<Card> updatedHiddenCards;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Set<Card> applicableCardIds;

        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends HomeViewModel.AbstractC11787g> configurations, List<? extends Card> updatedHiddenCards, Set<? extends Card> applicableCardIds) {
            Intrinsics3.m34267g(configurations, "configurations");
            Intrinsics3.m34267g(updatedHiddenCards, "updatedHiddenCards");
            Intrinsics3.m34267g(applicableCardIds, "applicableCardIds");
            this.configurations = configurations;
            this.updatedHiddenCards = updatedHiddenCards;
            this.applicableCardIds = applicableCardIds;
        }

        /* JADX INFO: renamed from: a */
        public final Set<Card> m7833a() {
            return this.applicableCardIds;
        }

        /* JADX INFO: renamed from: b */
        public final List<HomeViewModel.AbstractC11787g> m7834b() {
            return this.configurations;
        }

        /* JADX INFO: renamed from: c */
        public final List<Card> m7835c() {
            return this.updatedHiddenCards;
        }
    }

    /* JADX INFO: renamed from: M2.a$d */
    /* JADX INFO: compiled from: HomeCardsComposer.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u000e\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\n\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000f\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"LM2/a$d;", "", "Lcom/adguard/android/storage/DatePeriod;", "datePeriod", "", "adsBlocked", "trackersBlocked", "bytesSaved", "<init>", "(Lcom/adguard/android/storage/DatePeriod;JJJ)V", "a", "Lcom/adguard/android/storage/DatePeriod;", "c", "()Lcom/adguard/android/storage/DatePeriod;", "b", "J", "()J", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final DatePeriod datePeriod;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final long adsBlocked;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final long trackersBlocked;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final long bytesSaved;

        public d(DatePeriod datePeriod, long j10, long j11, long j12) {
            Intrinsics3.m34267g(datePeriod, "datePeriod");
            this.datePeriod = datePeriod;
            this.adsBlocked = j10;
            this.trackersBlocked = j11;
            this.bytesSaved = j12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getAdsBlocked() {
            return this.adsBlocked;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getBytesSaved() {
            return this.bytesSaved;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final DatePeriod getDatePeriod() {
            return this.datePeriod;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final long getTrackersBlocked() {
            return this.trackersBlocked;
        }
    }

    /* JADX INFO: renamed from: M2.a$e */
    /* JADX INFO: compiled from: HomeCardsComposer.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6764a;

        static {
            int[] iArr = new int[Card.values().length];
            try {
                iArr[Card.HttpsFiltering.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Card.BackgroundWork.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Card.UnlockAdvancedFeatures.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Card.MorePrivacyTools.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Card.WatchVideosAdFree.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Card.PrivateBrowser.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Card.StatisticSavedDataUsage.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Card.StatisticAdsBlocked.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Card.StatisticTrackersBlocked.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Card.ShowHidden.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Card.DeveloperTools.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            f6764a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7819a(List<HomeViewModel.AbstractC11787g> list, b bVar, Set<? extends Card> set, Set<? extends Card> set2) {
        for (Card card : f6747b) {
            if (set2.contains(card) && !set.contains(card)) {
                int i10 = e.f6764a[card.ordinal()];
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            list.add(new HomeViewModel.AbstractC11787g.c());
                        } else if (i10 == 5) {
                            list.add(new HomeViewModel.AbstractC11787g.h());
                        }
                    } else if (bVar.getUnlockAdvancedFeaturesApplicable()) {
                        list.add(new HomeViewModel.AbstractC11787g.C10908g(bVar.getUnlockButtonVariant()));
                    }
                } else if (bVar.getBackgroundWorkApplicable()) {
                    list.add(new HomeViewModel.AbstractC11787g.a(true));
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7820b(List<HomeViewModel.AbstractC11787g> list, b bVar, HttpsFilteringState httpsFilteringState, boolean z9, Set<? extends Card> set, Set<? extends Card> set2) {
        d statistics = bVar.getStatistics();
        if (httpsFilteringState != null && z9 && !set.contains(Card.HttpsFiltering)) {
            list.add(new HomeViewModel.AbstractC11787g.b(httpsFilteringState));
        }
        if (bVar.getBackgroundWorkApplicable()) {
            Card card = Card.BackgroundWork;
            if (!set.contains(card) && !set2.contains(card)) {
                list.add(new HomeViewModel.AbstractC11787g.a(true));
            }
        }
        if (bVar.getUnlockAdvancedFeaturesApplicable()) {
            Card card2 = Card.UnlockAdvancedFeatures;
            if (!set.contains(card2) && !set2.contains(card2)) {
                list.add(new HomeViewModel.AbstractC11787g.C10908g(bVar.getUnlockButtonVariant()));
            }
        }
        Card card3 = Card.MorePrivacyTools;
        if (!set.contains(card3) && !set2.contains(card3)) {
            list.add(new HomeViewModel.AbstractC11787g.c());
        }
        if (bVar.getPrivateBrowserRelevant() && !set.contains(Card.PrivateBrowser)) {
            list.add(new HomeViewModel.AbstractC11787g.d(true));
        }
        Card card4 = Card.WatchVideosAdFree;
        if (!set.contains(card4) && !set2.contains(card4)) {
            list.add(new HomeViewModel.AbstractC11787g.h());
        }
        list.add(new HomeViewModel.AbstractC11787g.f.a(statistics.getDatePeriod(), statistics.getAdsBlocked()));
        list.add(new HomeViewModel.AbstractC11787g.f.c(statistics.getDatePeriod(), statistics.getTrackersBlocked()));
        list.add(new HomeViewModel.AbstractC11787g.f.b(statistics.getDatePeriod(), statistics.getBytesSaved()));
    }

    /* JADX INFO: renamed from: c */
    public final c m7821c(b input) {
        Intrinsics3.m34267g(input, "input");
        HttpsFilteringState httpsFilteringState = input.getHttpsFilteringState();
        boolean z9 = (httpsFilteringState == null || httpsFilteringState.m6684e()) ? false : true;
        Set setM28319b = SetsJVM.m28319b();
        if (z9) {
            setM28319b.add(Card.HttpsFiltering);
        }
        if (input.getBackgroundWorkApplicable()) {
            setM28319b.add(Card.BackgroundWork);
        }
        if (input.getUnlockAdvancedFeaturesApplicable()) {
            setM28319b.add(Card.UnlockAdvancedFeatures);
        }
        setM28319b.add(Card.MorePrivacyTools);
        if (input.getPrivateBrowserRelevant()) {
            setM28319b.add(Card.PrivateBrowser);
        }
        setM28319b.add(Card.WatchVideosAdFree);
        Set<? extends Card> setM28318a = SetsJVM.m28318a(setM28319b);
        List<Card> listM7825b = input.m7825b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM7825b) {
            if (!m7822d((Card) obj, setM28318a, input.m7827d())) {
                arrayList.add(obj);
            }
        }
        Set<? extends Card> setM28202d1 = _Collections.m28202d1(arrayList);
        Set<Card> setM7829f = input.m7829f();
        ArrayList arrayList2 = new ArrayList();
        m7820b(arrayList2, input, httpsFilteringState, z9, setM28202d1, setM7829f);
        m7819a(arrayList2, input, setM28202d1, setM7829f);
        if (!(setM28202d1 instanceof Collection) || !setM28202d1.isEmpty()) {
            Iterator<T> it = setM28202d1.iterator();
            while (it.hasNext()) {
                if (m7823e((Card) it.next(), input, z9)) {
                    arrayList2.add(new HomeViewModel.AbstractC11787g.e());
                    break;
                }
            }
        }
        return new c(arrayList2, arrayList, setM28318a);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m7822d(Card card, Set<? extends Card> applicableCardIds, Set<? extends Card> previousApplicableCardIds) {
        return (card == Card.HttpsFiltering || card == Card.BackgroundWork) && previousApplicableCardIds != null && applicableCardIds.contains(card) && !previousApplicableCardIds.contains(card);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7823e(Card card, b input, boolean httpsApplicable) {
        switch (e.f6764a[card.ordinal()]) {
            case 1:
                return httpsApplicable;
            case 2:
                return input.getBackgroundWorkApplicable();
            case 3:
                return input.getUnlockAdvancedFeaturesApplicable();
            case 4:
            case 5:
                return true;
            case 6:
                return input.getPrivateBrowserRelevant();
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                return false;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
