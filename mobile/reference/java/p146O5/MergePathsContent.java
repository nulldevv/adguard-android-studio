package p146O5;

import android.annotation.TargetApi;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p196T5.MergePaths;

/* JADX INFO: renamed from: O5.l, reason: use source file name */
/* JADX INFO: compiled from: MergePathsContent.java */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(19)
public class MergePathsContent implements PathContent, GreedyContent {

    /* JADX INFO: renamed from: d */
    public final String f7885d;

    /* JADX INFO: renamed from: f */
    public final MergePaths f7887f;

    /* JADX INFO: renamed from: a */
    public final Path f7882a = new Path();

    /* JADX INFO: renamed from: b */
    public final Path f7883b = new Path();

    /* JADX INFO: renamed from: c */
    public final Path f7884c = new Path();

    /* JADX INFO: renamed from: e */
    public final List<PathContent> f7886e = new ArrayList();

    /* JADX INFO: renamed from: O5.l$a */
    /* JADX INFO: compiled from: MergePathsContent.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7888a;

        static {
            int[] iArr = new int[MergePaths.a.values().length];
            f7888a = iArr;
            try {
                iArr[MergePaths.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7888a[MergePaths.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7888a[MergePaths.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7888a[MergePaths.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7888a[MergePaths.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public MergePathsContent(MergePaths mergePaths) {
        this.f7885d = mergePaths.m11569c();
        this.f7887f = mergePaths;
    }

    /* JADX INFO: renamed from: a */
    public final void m9264a() {
        for (int i10 = 0; i10 < this.f7886e.size(); i10++) {
            this.f7884c.addPath(this.f7886e.get(i10).getPath());
        }
    }

    @Override // p146O5.Content
    /* JADX INFO: renamed from: b */
    public void mo9238b(List<Content> list, List<Content> list2) {
        for (int i10 = 0; i10 < this.f7886e.size(); i10++) {
            this.f7886e.get(i10).mo9238b(list, list2);
        }
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: c */
    public final void m9265c(Path.Op op) {
        this.f7883b.reset();
        this.f7882a.reset();
        for (int size = this.f7886e.size() - 1; size >= 1; size--) {
            PathContent pathContent = this.f7886e.get(size);
            if (pathContent instanceof ContentGroup) {
                ContentGroup contentGroup = (ContentGroup) pathContent;
                List<PathContent> listM9251j = contentGroup.m9251j();
                for (int size2 = listM9251j.size() - 1; size2 >= 0; size2--) {
                    Path path = listM9251j.get(size2).getPath();
                    path.transform(contentGroup.m9252k());
                    this.f7883b.addPath(path);
                }
            } else {
                this.f7883b.addPath(pathContent.getPath());
            }
        }
        PathContent pathContent2 = this.f7886e.get(0);
        if (pathContent2 instanceof ContentGroup) {
            ContentGroup contentGroup2 = (ContentGroup) pathContent2;
            List<PathContent> listM9251j2 = contentGroup2.m9251j();
            for (int i10 = 0; i10 < listM9251j2.size(); i10++) {
                Path path2 = listM9251j2.get(i10).getPath();
                path2.transform(contentGroup2.m9252k());
                this.f7882a.addPath(path2);
            }
        } else {
            this.f7882a.set(pathContent2.getPath());
        }
        this.f7884c.op(this.f7882a, this.f7883b, op);
    }

    @Override // p146O5.GreedyContent
    /* JADX INFO: renamed from: f */
    public void mo9263f(ListIterator<Content> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            Content contentPrevious = listIterator.previous();
            if (contentPrevious instanceof PathContent) {
                this.f7886e.add((PathContent) contentPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // p146O5.PathContent
    public Path getPath() {
        this.f7884c.reset();
        if (this.f7887f.m11570d()) {
            return this.f7884c;
        }
        int i10 = a.f7888a[this.f7887f.m11568b().ordinal()];
        if (i10 == 1) {
            m9264a();
        } else if (i10 == 2) {
            m9265c(Path.Op.UNION);
        } else if (i10 == 3) {
            m9265c(Path.Op.REVERSE_DIFFERENCE);
        } else if (i10 == 4) {
            m9265c(Path.Op.INTERSECT);
        } else if (i10 == 5) {
            m9265c(Path.Op.XOR);
        }
        return this.f7884c;
    }
}
