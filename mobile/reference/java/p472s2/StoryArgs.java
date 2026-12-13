package p472s2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: s2.r, reason: use source file name */
/* JADX INFO: compiled from: StoryArgs.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\b\n\u000b\f\u0006B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u0082\u0001\u0004\r\u000e\u000f\u0010¨\u0006\u0011"}, m34209d2 = {"Ls2/r;", "Ljava/io/Serializable;", "Ls2/r$b;", Action.KEY_ATTRIBUTE, "<init>", "(Ls2/r$b;)V", "e", "Ls2/r$b;", "a", "()Ls2/r$b;", "b", "c", DateTokenConverter.CONVERTER_KEY, "Ls2/r$a;", "Ls2/r$c;", "Ls2/r$d;", "Ls2/r$e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class StoryArgs implements Serializable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final b key;

    /* JADX INFO: renamed from: s2.r$a, reason: from toString */
    /* JADX INFO: compiled from: StoryArgs.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Ls2/r$a;", "Ls2/r;", "", "count", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "b", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class AdsBlocked extends StoryArgs {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long count;

        public AdsBlocked(long j10) {
            super(b.AdsBlockedArgKey, null);
            this.count = j10;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getCount() {
            return this.count;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AdsBlocked) && this.count == ((AdsBlocked) other).count;
        }

        public int hashCode() {
            return Long.hashCode(this.count);
        }

        public String toString() {
            return "AdsBlocked(count=" + this.count + ")";
        }
    }

    /* JADX INFO: renamed from: s2.r$b */
    /* JADX INFO: compiled from: StoryArgs.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m34209d2 = {"Ls2/r$b;", "", "<init>", "(Ljava/lang/String;I)V", "AdsBlockedArgKey", "TrackersBlockedArgKey", "SavedDataArgKey", "UnlockFeaturesArgKey", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        AdsBlockedArgKey,
        TrackersBlockedArgKey,
        SavedDataArgKey,
        UnlockFeaturesArgKey;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: s2.r$c, reason: from toString */
    /* JADX INFO: compiled from: StoryArgs.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Ls2/r$c;", "Ls2/r;", "", "bytes", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "b", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class SavedData extends StoryArgs {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long bytes;

        public SavedData(long j10) {
            super(b.SavedDataArgKey, null);
            this.bytes = j10;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getBytes() {
            return this.bytes;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SavedData) && this.bytes == ((SavedData) other).bytes;
        }

        public int hashCode() {
            return Long.hashCode(this.bytes);
        }

        public String toString() {
            return "SavedData(bytes=" + this.bytes + ")";
        }
    }

    /* JADX INFO: renamed from: s2.r$d, reason: from toString */
    /* JADX INFO: compiled from: StoryArgs.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Ls2/r$d;", "Ls2/r;", "", "count", "<init>", "(J)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "J", "b", "()J", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class TrackersBlocked extends StoryArgs {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final long count;

        public TrackersBlocked(long j10) {
            super(b.TrackersBlockedArgKey, null);
            this.count = j10;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getCount() {
            return this.count;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TrackersBlocked) && this.count == ((TrackersBlocked) other).count;
        }

        public int hashCode() {
            return Long.hashCode(this.count);
        }

        public String toString() {
            return "TrackersBlocked(count=" + this.count + ")";
        }
    }

    /* JADX INFO: renamed from: s2.r$e, reason: from toString */
    /* JADX INFO: compiled from: StoryArgs.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Ls2/r$e;", "Ls2/r;", "Ls2/x;", "variant", "<init>", "(Ls2/x;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", IntegerTokenConverter.CONVERTER_KEY, "Ls2/x;", "b", "()Ls2/x;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class UnlockFeatures extends StoryArgs {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final UnlockButtonVariant variant;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnlockFeatures(UnlockButtonVariant variant) {
            super(b.UnlockFeaturesArgKey, null);
            Intrinsics3.m34267g(variant, "variant");
            this.variant = variant;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final UnlockButtonVariant getVariant() {
            return this.variant;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UnlockFeatures) && this.variant == ((UnlockFeatures) other).variant;
        }

        public int hashCode() {
            return this.variant.hashCode();
        }

        public String toString() {
            return "UnlockFeatures(variant=" + this.variant + ")";
        }
    }

    public /* synthetic */ StoryArgs(b bVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(bVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getKey() {
        return this.key;
    }

    public StoryArgs(b bVar) {
        this.key = bVar;
    }
}
