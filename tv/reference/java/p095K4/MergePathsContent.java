package p095K4;

import android.annotation.TargetApi;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p140P4.MergePaths;

/* JADX INFO: renamed from: K4.l, reason: use source file name */
/* JADX INFO: compiled from: MergePathsContent.java */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(19)
public class MergePathsContent implements PathContent, GreedyContent {

    /* JADX INFO: renamed from: d */
    public final String f2711d;

    /* JADX INFO: renamed from: f */
    public final MergePaths f2713f;

    /* JADX INFO: renamed from: a */
    public final Path f2708a = new Path();

    /* JADX INFO: renamed from: b */
    public final Path f2709b = new Path();

    /* JADX INFO: renamed from: c */
    public final Path f2710c = new Path();

    /* JADX INFO: renamed from: e */
    public final List<PathContent> f2712e = new ArrayList();

    /* JADX INFO: renamed from: K4.l$a */
    /* JADX INFO: compiled from: MergePathsContent.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2714a;

        static {
            int[] iArr = new int[MergePaths.a.values().length];
            f2714a = iArr;
            try {
                iArr[MergePaths.a.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2714a[MergePaths.a.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2714a[MergePaths.a.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2714a[MergePaths.a.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2714a[MergePaths.a.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public MergePathsContent(MergePaths mergePaths) {
        this.f2711d = mergePaths.m5166c();
        this.f2713f = mergePaths;
    }

    /* JADX INFO: renamed from: a */
    public final void m3351a() {
        for (int i9 = 0; i9 < this.f2712e.size(); i9++) {
            this.f2710c.addPath(this.f2712e.get(i9).getPath());
        }
    }

    @Override // p095K4.Content
    /* JADX INFO: renamed from: b */
    public void mo3325b(List<Content> list, List<Content> list2) {
        for (int i9 = 0; i9 < this.f2712e.size(); i9++) {
            this.f2712e.get(i9).mo3325b(list, list2);
        }
    }

    @TargetApi(19)
    /* JADX INFO: renamed from: c */
    public final void m3352c(Path.Op op) {
        this.f2709b.reset();
        this.f2708a.reset();
        for (int size = this.f2712e.size() - 1; size >= 1; size--) {
            PathContent pathContent = this.f2712e.get(size);
            if (pathContent instanceof ContentGroup) {
                ContentGroup contentGroup = (ContentGroup) pathContent;
                List<PathContent> listM3338j = contentGroup.m3338j();
                for (int size2 = listM3338j.size() - 1; size2 >= 0; size2--) {
                    Path path = listM3338j.get(size2).getPath();
                    path.transform(contentGroup.m3339k());
                    this.f2709b.addPath(path);
                }
            } else {
                this.f2709b.addPath(pathContent.getPath());
            }
        }
        PathContent pathContent2 = this.f2712e.get(0);
        if (pathContent2 instanceof ContentGroup) {
            ContentGroup contentGroup2 = (ContentGroup) pathContent2;
            List<PathContent> listM3338j2 = contentGroup2.m3338j();
            for (int i9 = 0; i9 < listM3338j2.size(); i9++) {
                Path path2 = listM3338j2.get(i9).getPath();
                path2.transform(contentGroup2.m3339k());
                this.f2708a.addPath(path2);
            }
        } else {
            this.f2708a.set(pathContent2.getPath());
        }
        this.f2710c.op(this.f2708a, this.f2709b, op);
    }

    @Override // p095K4.GreedyContent
    /* JADX INFO: renamed from: f */
    public void mo3350f(ListIterator<Content> listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            Content contentPrevious = listIterator.previous();
            if (contentPrevious instanceof PathContent) {
                this.f2712e.add((PathContent) contentPrevious);
                listIterator.remove();
            }
        }
    }

    @Override // p095K4.PathContent
    public Path getPath() {
        this.f2710c.reset();
        if (this.f2713f.m5167d()) {
            return this.f2710c;
        }
        int i9 = a.f2714a[this.f2713f.m5165b().ordinal()];
        if (i9 == 1) {
            m3351a();
        } else if (i9 == 2) {
            m3352c(Path.Op.UNION);
        } else if (i9 == 3) {
            m3352c(Path.Op.REVERSE_DIFFERENCE);
        } else if (i9 == 4) {
            m3352c(Path.Op.INTERSECT);
        } else if (i9 == 5) {
            m3352c(Path.Op.XOR);
        }
        return this.f2710c;
    }
}
