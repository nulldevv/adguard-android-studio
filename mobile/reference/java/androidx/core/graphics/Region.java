package androidx.core.graphics;

import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RegionIterator;
import java.util.Iterator;
import p323e7.Unit;
import p499u7.KMarkers;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: androidx.core.graphics.RegionKt, reason: use source file name */
/* JADX INFO: compiled from: Region.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0003\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\n¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\n¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b\b\u0010\n\u001a\u001c\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\n¢\u0006\u0004\b\u000b\u0010\t\u001a\u001c\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b\u000b\u0010\n\u001a\u0014\u0010\f\u001a\u00020\u0000*\u00020\u0000H\u0086\n¢\u0006\u0004\b\f\u0010\r\u001a\u0014\u0010\u000e\u001a\u00020\u0000*\u00020\u0000H\u0086\n¢\u0006\u0004\b\u000e\u0010\r\u001a\u001c\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\f¢\u0006\u0004\b\u000f\u0010\t\u001a\u001c\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\b\u000f\u0010\n\u001a\u001c\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\f¢\u0006\u0004\b\u0010\u0010\t\u001a\u001c\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\b\u0010\u0010\n\u001a\u001c\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\f¢\u0006\u0004\b\u0011\u0010\t\u001a\u001c\u0010\u0011\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0000H\u0086\f¢\u0006\u0004\b\u0011\u0010\n\u001a(\u0010\u0015\u001a\u00020\u0013*\u00020\u00002\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00130\u0012H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0017*\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"Landroid/graphics/Region;", "Landroid/graphics/Point;", "p", "", "contains", "(Landroid/graphics/Region;Landroid/graphics/Point;)Z", "Landroid/graphics/Rect;", "r", "plus", "(Landroid/graphics/Region;Landroid/graphics/Rect;)Landroid/graphics/Region;", "(Landroid/graphics/Region;Landroid/graphics/Region;)Landroid/graphics/Region;", "minus", "unaryMinus", "(Landroid/graphics/Region;)Landroid/graphics/Region;", "not", "or", "and", "xor", "Lkotlin/Function1;", "Le7/E;", "action", "forEach", "(Landroid/graphics/Region;Lkotlin/jvm/functions/Function1;)V", "", "iterator", "(Landroid/graphics/Region;)Ljava/util/Iterator;", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Region {

    /* JADX INFO: renamed from: androidx.core.graphics.RegionKt$iterator$1 */
    /* JADX INFO: compiled from: Region.kt */
    @Metadata(m34208d1 = {"\u0000\u001d\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\t\u0010\b\u001a\u00020\u0004H\u0096\u0002J\t\u0010\t\u001a\u00020\u0002H\u0096\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0002X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m34209d2 = {"androidx/core/graphics/RegionKt$iterator$1", "", "Landroid/graphics/Rect;", "hasMore", "", "iterator", "Landroid/graphics/RegionIterator;", "rect", "hasNext", "next", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 8, 0}, m34213xi = 48)
    public static final class C31621 implements Iterator<Rect>, KMarkers {
        private boolean hasMore;
        private final RegionIterator iterator;
        private final Rect rect;

        public C31621(android.graphics.Region region) {
            RegionIterator regionIterator = new RegionIterator(region);
            this.iterator = regionIterator;
            Rect rect = new Rect();
            this.rect = rect;
            this.hasMore = regionIterator.next(rect);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.hasMore;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public Rect next() {
            if (!this.hasMore) {
                throw new IndexOutOfBoundsException();
            }
            Rect rect = new Rect(this.rect);
            this.hasMore = this.iterator.next(this.rect);
            return rect;
        }
    }

    public static final android.graphics.Region and(android.graphics.Region region, Rect rect) {
        android.graphics.Region region2 = new android.graphics.Region(region);
        region2.op(rect, android.graphics.Region.Op.INTERSECT);
        return region2;
    }

    public static final boolean contains(android.graphics.Region region, Point point) {
        return region.contains(point.x, point.y);
    }

    public static final void forEach(android.graphics.Region region, Function1<? super Rect, Unit> function1) {
        RegionIterator regionIterator = new RegionIterator(region);
        while (true) {
            Rect rect = new Rect();
            if (!regionIterator.next(rect)) {
                return;
            } else {
                function1.invoke(rect);
            }
        }
    }

    public static final Iterator<Rect> iterator(android.graphics.Region region) {
        return new C31621(region);
    }

    public static final android.graphics.Region minus(android.graphics.Region region, Rect rect) {
        android.graphics.Region region2 = new android.graphics.Region(region);
        region2.op(rect, android.graphics.Region.Op.DIFFERENCE);
        return region2;
    }

    public static final android.graphics.Region not(android.graphics.Region region) {
        android.graphics.Region region2 = new android.graphics.Region(region.getBounds());
        region2.op(region, android.graphics.Region.Op.DIFFERENCE);
        return region2;
    }

    /* JADX INFO: renamed from: or */
    public static final android.graphics.Region m14910or(android.graphics.Region region, Rect rect) {
        android.graphics.Region region2 = new android.graphics.Region(region);
        region2.union(rect);
        return region2;
    }

    public static final android.graphics.Region plus(android.graphics.Region region, Rect rect) {
        android.graphics.Region region2 = new android.graphics.Region(region);
        region2.union(rect);
        return region2;
    }

    public static final android.graphics.Region unaryMinus(android.graphics.Region region) {
        android.graphics.Region region2 = new android.graphics.Region(region.getBounds());
        region2.op(region, android.graphics.Region.Op.DIFFERENCE);
        return region2;
    }

    public static final android.graphics.Region xor(android.graphics.Region region, Rect rect) {
        android.graphics.Region region2 = new android.graphics.Region(region);
        region2.op(rect, android.graphics.Region.Op.XOR);
        return region2;
    }

    public static final android.graphics.Region and(android.graphics.Region region, android.graphics.Region region2) {
        android.graphics.Region region3 = new android.graphics.Region(region);
        region3.op(region2, android.graphics.Region.Op.INTERSECT);
        return region3;
    }

    public static final android.graphics.Region minus(android.graphics.Region region, android.graphics.Region region2) {
        android.graphics.Region region3 = new android.graphics.Region(region);
        region3.op(region2, android.graphics.Region.Op.DIFFERENCE);
        return region3;
    }

    /* JADX INFO: renamed from: or */
    public static final android.graphics.Region m14911or(android.graphics.Region region, android.graphics.Region region2) {
        android.graphics.Region region3 = new android.graphics.Region(region);
        region3.op(region2, android.graphics.Region.Op.UNION);
        return region3;
    }

    public static final android.graphics.Region plus(android.graphics.Region region, android.graphics.Region region2) {
        android.graphics.Region region3 = new android.graphics.Region(region);
        region3.op(region2, android.graphics.Region.Op.UNION);
        return region3;
    }

    public static final android.graphics.Region xor(android.graphics.Region region, android.graphics.Region region2) {
        android.graphics.Region region3 = new android.graphics.Region(region);
        region3.op(region2, android.graphics.Region.Op.XOR);
        return region3;
    }
}
