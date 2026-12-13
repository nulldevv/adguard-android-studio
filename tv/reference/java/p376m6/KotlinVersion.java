package p376m6;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p070H6.PrimitiveRanges2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m6.e, reason: use source file name */
/* JADX INFO: compiled from: KotlinVersion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001 B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0012R\u0014\u0010\u001e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0017¨\u0006!"}, m19802d2 = {"Lm6/e;", "", "", "major", "minor", "patch", "<init>", "(III)V", "(II)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", DateTokenConverter.CONVERTER_KEY, "(Lm6/e;)I", "e", "(III)I", "I", "getMajor", IntegerTokenConverter.CONVERTER_KEY, "getMinor", "j", "getPatch", "k", "version", "l", "a", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class KotlinVersion implements Comparable<KotlinVersion> {

    /* JADX INFO: renamed from: m */
    public static final KotlinVersion f18556m = KotlinVersion2.m21601a();

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int major;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int minor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int patch;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final int version;

    public KotlinVersion(int i9, int i10, int i11) {
        this.major = i9;
        this.minor = i10;
        this.patch = i11;
        this.version = m21600e(i9, i10, i11);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int compareTo(KotlinVersion other) {
        Intrinsics.m19859f(other, "other");
        return this.version - other.version;
    }

    /* JADX INFO: renamed from: e */
    public final int m21600e(int major, int minor, int patch) {
        if (new PrimitiveRanges2(0, 255).m2249h(major) && new PrimitiveRanges2(0, 255).m2249h(minor) && new PrimitiveRanges2(0, 255).m2249h(patch)) {
            return (major << 16) + (minor << 8) + patch;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + major + CoreConstants.DOT + minor + CoreConstants.DOT + patch).toString());
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        KotlinVersion kotlinVersion = other instanceof KotlinVersion ? (KotlinVersion) other : null;
        return kotlinVersion != null && this.version == kotlinVersion.version;
    }

    /* JADX INFO: renamed from: hashCode, reason: from getter */
    public int getVersion() {
        return this.version;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.major);
        sb.append(CoreConstants.DOT);
        sb.append(this.minor);
        sb.append(CoreConstants.DOT);
        sb.append(this.patch);
        return sb.toString();
    }

    public KotlinVersion(int i9, int i10) {
        this(i9, i10, 0);
    }
}
