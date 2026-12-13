package p551z6;

import p027C6.BallonOverlayAnimation;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: z6.e */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34207bv = {1, 0, 3}, m34210k = 3, m34211mv = {1, 4, 2})
public final /* synthetic */ class C10772e {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f42373a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f42374b;

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int[] f42375c;

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int[] f42376d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int[] f42377e;

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int[] f42378f;

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int[] f42379g;

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ int[] f42380h;

    /* JADX INFO: renamed from: i */
    public static final /* synthetic */ int[] f42381i;

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int[] f42382j;

    static {
        int[] iArr = new int[ArrowOrientation.values().length];
        f42373a = iArr;
        ArrowOrientation arrowOrientation = ArrowOrientation.BOTTOM;
        iArr[arrowOrientation.ordinal()] = 1;
        ArrowOrientation arrowOrientation2 = ArrowOrientation.TOP;
        iArr[arrowOrientation2.ordinal()] = 2;
        ArrowOrientation arrowOrientation3 = ArrowOrientation.LEFT;
        iArr[arrowOrientation3.ordinal()] = 3;
        ArrowOrientation arrowOrientation4 = ArrowOrientation.RIGHT;
        iArr[arrowOrientation4.ordinal()] = 4;
        int[] iArr2 = new int[ArrowOrientation.values().length];
        f42374b = iArr2;
        iArr2[arrowOrientation.ordinal()] = 1;
        iArr2[arrowOrientation3.ordinal()] = 2;
        iArr2[arrowOrientation4.ordinal()] = 3;
        iArr2[arrowOrientation2.ordinal()] = 4;
        int[] iArr3 = new int[ArrowOrientation.values().length];
        f42375c = iArr3;
        iArr3[arrowOrientation.ordinal()] = 1;
        iArr3[arrowOrientation2.ordinal()] = 2;
        iArr3[arrowOrientation3.ordinal()] = 3;
        iArr3[arrowOrientation4.ordinal()] = 4;
        int[] iArr4 = new int[ArrowPositionRules.values().length];
        f42376d = iArr4;
        ArrowPositionRules arrowPositionRules = ArrowPositionRules.ALIGN_BALLOON;
        iArr4[arrowPositionRules.ordinal()] = 1;
        ArrowPositionRules arrowPositionRules2 = ArrowPositionRules.ALIGN_ANCHOR;
        iArr4[arrowPositionRules2.ordinal()] = 2;
        int[] iArr5 = new int[ArrowPositionRules.values().length];
        f42377e = iArr5;
        iArr5[arrowPositionRules.ordinal()] = 1;
        iArr5[arrowPositionRules2.ordinal()] = 2;
        int[] iArr6 = new int[ArrowOrientation.values().length];
        f42378f = iArr6;
        iArr6[arrowOrientation3.ordinal()] = 1;
        iArr6[arrowOrientation4.ordinal()] = 2;
        iArr6[arrowOrientation2.ordinal()] = 3;
        iArr6[arrowOrientation.ordinal()] = 4;
        int[] iArr7 = new int[BalloonAnimation.values().length];
        f42379g = iArr7;
        iArr7[BalloonAnimation.ELASTIC.ordinal()] = 1;
        iArr7[BalloonAnimation.CIRCULAR.ordinal()] = 2;
        iArr7[BalloonAnimation.FADE.ordinal()] = 3;
        iArr7[BalloonAnimation.OVERSHOOT.ordinal()] = 4;
        iArr7[BalloonAnimation.NONE.ordinal()] = 5;
        int[] iArr8 = new int[BallonOverlayAnimation.values().length];
        f42380h = iArr8;
        iArr8[BallonOverlayAnimation.FADE.ordinal()] = 1;
        int[] iArr9 = new int[ArrowOrientation.values().length];
        f42381i = iArr9;
        iArr9[arrowOrientation2.ordinal()] = 1;
        iArr9[arrowOrientation.ordinal()] = 2;
        iArr9[arrowOrientation3.ordinal()] = 3;
        iArr9[arrowOrientation4.ordinal()] = 4;
        int[] iArr10 = new int[BalloonHighlightAnimation.values().length];
        f42382j = iArr10;
        iArr10[BalloonHighlightAnimation.HEARTBEAT.ordinal()] = 1;
    }
}
