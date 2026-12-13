.class public final Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;
.super Landroidx/constraintlayout/widget/ConstraintLayout;
.source "AnimatedSwitch.kt"

# interfaces
.implements Lp5/m;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$b;,
        Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00ba\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0010%\n\u0002\u0008\u0007\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0002vwB\'\u0008\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ!\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00162\u0008\u0008\u0001\u0010\u0015\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008\u001f\u0010\u001eJ\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 H\u0002\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u0019H\u0002\u00a2\u0006\u0004\u0008%\u0010&J-\u0010,\u001a\u00020+2\u0006\u0010\'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00192\u000c\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\u000b0)H\u0002\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010.\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008.\u0010\rJ\u000f\u0010/\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008/\u0010\rJ\u000f\u00101\u001a\u000200H\u0002\u00a2\u0006\u0004\u00081\u00102J\u0017\u00104\u001a\u00020\u000b2\u0006\u00103\u001a\u000200H\u0016\u00a2\u0006\u0004\u00084\u00105J%\u00108\u001a\u00020\u000b2\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u000b\u0018\u000106H\u0016\u00a2\u0006\u0004\u00088\u00109J\u0019\u0010;\u001a\u00020\u000b2\u0008\u00107\u001a\u0004\u0018\u00010:H\u0016\u00a2\u0006\u0004\u0008;\u0010<J\u0019\u0010>\u001a\u00020\u000b2\u0008\u0010=\u001a\u0004\u0018\u000100H\u0016\u00a2\u0006\u0004\u0008>\u0010?J\u0017\u0010@\u001a\u00020\u000b2\u0006\u00103\u001a\u000200H\u0016\u00a2\u0006\u0004\u0008@\u00105J\u000f\u0010A\u001a\u000200H\u0016\u00a2\u0006\u0004\u0008A\u00102J\u000f\u0010B\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008B\u0010\rJ\u0019\u0010D\u001a\u00020\u000b2\u0008\u0010C\u001a\u0004\u0018\u00010\u0016H\u0016\u00a2\u0006\u0004\u0008D\u0010EJ\u0017\u0010D\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008D\u0010GJ\u0017\u0010I\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008I\u0010GJ\u0017\u0010J\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008J\u0010GJ\u0019\u0010M\u001a\u00020\u000b2\u0008\u0010L\u001a\u0004\u0018\u00010KH\u0016\u00a2\u0006\u0004\u0008M\u0010NJ)\u0010O\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u000b06\u00a2\u0006\u0004\u0008O\u0010PJc\u0010[\u001a\u00020\u000b2\u0012\u0010S\u001a\u000e\u0012\u0004\u0012\u00020R\u0012\u0004\u0012\u00020\u000e0Q2\u0006\u0010\u0011\u001a\u00020\u00102\u0014\u0010U\u001a\u0010\u0012\u0004\u0012\u00020T\u0012\u0006\u0012\u0004\u0018\u00010\u00160Q2\n\u0008\u0002\u0010W\u001a\u0004\u0018\u00010V2\n\u0008\u0002\u0010X\u001a\u0004\u0018\u0001002\n\u0008\u0002\u0010Z\u001a\u0004\u0018\u00010Y\u00a2\u0006\u0004\u0008[\u0010\\R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008^\u0010_R$\u00107\u001a\u0010\u0012\u0004\u0012\u000200\u0012\u0004\u0012\u00020\u000b\u0018\u0001068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010aR\u0014\u0010d\u001a\u00020b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010cR\u0016\u0010f\u001a\u0002008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u0010eR\u0018\u0010h\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010gR\u0016\u0010W\u001a\u00020V8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010iR\u0016\u0010X\u001a\u0002008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008,\u0010eR*\u0010p\u001a\u00020Y2\u0006\u0010j\u001a\u00020Y8\u0000@BX\u0081\u000e\u00a2\u0006\u0012\n\u0004\u0008k\u0010l\u0012\u0004\u0008o\u0010\r\u001a\u0004\u0008m\u0010nR\"\u0010s\u001a\u0010\u0012\u0004\u0012\u00020R\u0012\u0006\u0012\u0004\u0018\u00010\u00120q8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008/\u0010rR\u0016\u0010u\u001a\u00020 8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010t\u00a8\u0006x"
    }
    d2 = {
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;",
        "Landroidx/constraintlayout/widget/ConstraintLayout;",
        "Lp5/m;",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "Le7/E;",
        "i",
        "()V",
        "Lk5/g;",
        "spec",
        "Lk5/h;",
        "colors",
        "Lcom/airbnb/lottie/h;",
        "q",
        "(Lk5/g;Lk5/h;)Lcom/airbnb/lottie/h;",
        "color",
        "",
        "m",
        "(I)Ljava/lang/String;",
        "",
        "frame",
        "l",
        "(F)F",
        "r",
        "()F",
        "s",
        "Ll5/f;",
        "state",
        "y",
        "(Ll5/f;)V",
        "targetProgress",
        "j",
        "(F)V",
        "startProgress",
        "endProgress",
        "Lkotlin/Function0;",
        "onEnd",
        "Landroid/animation/ValueAnimator;",
        "n",
        "(FFLt7/a;)Landroid/animation/ValueAnimator;",
        "t",
        "p",
        "",
        "k",
        "()Z",
        "checked",
        "setCheckedQuietly",
        "(Z)V",
        "Lkotlin/Function1;",
        "listener",
        "setOnSwitchCheckedChangeListener",
        "(Lkotlin/jvm/functions/Function1;)V",
        "Landroid/view/View$OnClickListener;",
        "setOnSwitchClickListener",
        "(Landroid/view/View$OnClickListener;)V",
        "enabled",
        "setSwitchCustomEnabled",
        "(Ljava/lang/Boolean;)V",
        "setChecked",
        "isChecked",
        "toggle",
        "text",
        "setSwitchTalkback",
        "(Ljava/lang/String;)V",
        "resId",
        "(I)V",
        "attrId",
        "setTrackTintListColorByAttribute",
        "setThumbTintListColorByAttribute",
        "Landroid/view/accessibility/AccessibilityNodeInfo;",
        "info",
        "onInitializeAccessibilityNodeInfo",
        "(Landroid/view/accessibility/AccessibilityNodeInfo;)V",
        "u",
        "(Ll5/f;Lkotlin/jvm/functions/Function1;)V",
        "",
        "Ll5/a;",
        "compositionMap",
        "Ll5/g;",
        "talkbacks",
        "",
        "phaseDurationMs",
        "simpleAnimation",
        "Ll5/e;",
        "strategy",
        "w",
        "(Ljava/util/Map;Lk5/h;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Boolean;Ll5/e;)V",
        "Lcom/airbnb/lottie/LottieAnimationView;",
        "e",
        "Lcom/airbnb/lottie/LottieAnimationView;",
        "mainSwitch",
        "Lkotlin/jvm/functions/Function1;",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;",
        "talkback",
        "Z",
        "animationInProgress",
        "Landroid/animation/ValueAnimator;",
        "currentAnimator",
        "J",
        "<set-?>",
        "o",
        "Ll5/e;",
        "getAnimationStrategy$common_release",
        "()Ll5/e;",
        "getAnimationStrategy$common_release$annotations",
        "animationStrategy",
        "",
        "Ljava/util/Map;",
        "compositions",
        "Ll5/f;",
        "currentState",
        "b",
        "c",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final r:Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$b;

.field public static final s:LC3/n;


# instance fields
.field public final e:Lcom/airbnb/lottie/LottieAnimationView;

.field public i:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final j:Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;

.field public k:Z

.field public l:Landroid/animation/ValueAnimator;

.field public m:J

.field public n:Z

.field public o:Ll5/e;

.field public final p:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ll5/a;",
            "Lcom/airbnb/lottie/h;",
            ">;"
        }
    .end annotation
.end field

.field public q:Ll5/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->r:Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$b;

    .line 8
    .line 9
    sget-object v0, LC3/q;->a:LC3/q;

    .line 10
    .line 11
    const-class v1, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->s:LC3/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 28

    move-object/from16 v9, p0

    const-string v0, "context"

    move-object/from16 v1, p1

    invoke-static {v1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct/range {p0 .. p3}, Landroidx/constraintlayout/widget/ConstraintLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    new-instance v0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;

    invoke-direct {v0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;-><init>()V

    iput-object v0, v9, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;

    const-wide/16 v2, 0x12c

    .line 5
    iput-wide v2, v9, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->m:J

    .line 6
    sget-object v0, Ll5/e$a;->e:Ll5/e$a;

    iput-object v0, v9, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->o:Ll5/e;

    .line 7
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, v9, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->p:Ljava/util/Map;

    .line 8
    sget-object v0, Ll5/f$c;->a:Ll5/f$c;

    iput-object v0, v9, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->q:Ll5/f;

    .line 9
    invoke-static/range {p1 .. p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    sget v2, Li3/g;->H:I

    invoke-virtual {v0, v2, v9}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 10
    sget v0, Li3/f;->v:I

    invoke-virtual {v9, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    const-string v2, "findViewById(...)"

    invoke-static {v0, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v10, v0

    check-cast v10, Lcom/airbnb/lottie/LottieAnimationView;

    iput-object v10, v9, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e:Lcom/airbnb/lottie/LottieAnimationView;

    .line 11
    new-instance v0, Lkotlin/jvm/internal/E;

    invoke-direct {v0}, Lkotlin/jvm/internal/E;-><init>()V

    .line 12
    new-instance v7, Lkotlin/jvm/internal/E;

    invoke-direct {v7}, Lkotlin/jvm/internal/E;-><init>()V

    .line 13
    new-instance v8, Lkotlin/jvm/internal/E;

    invoke-direct {v8}, Lkotlin/jvm/internal/E;-><init>()V

    .line 14
    new-instance v6, Lkotlin/jvm/internal/E;

    invoke-direct {v6}, Lkotlin/jvm/internal/E;-><init>()V

    .line 15
    new-instance v5, Lkotlin/jvm/internal/E;

    invoke-direct {v5}, Lkotlin/jvm/internal/E;-><init>()V

    .line 16
    new-instance v4, Lkotlin/jvm/internal/E;

    invoke-direct {v4}, Lkotlin/jvm/internal/E;-><init>()V

    .line 17
    new-instance v3, Lkotlin/jvm/internal/E;

    invoke-direct {v3}, Lkotlin/jvm/internal/E;-><init>()V

    .line 18
    new-instance v2, Lkotlin/jvm/internal/G;

    invoke-direct {v2}, Lkotlin/jvm/internal/G;-><init>()V

    .line 19
    new-instance v15, Lkotlin/jvm/internal/G;

    invoke-direct {v15}, Lkotlin/jvm/internal/G;-><init>()V

    .line 20
    new-instance v14, Lkotlin/jvm/internal/G;

    invoke-direct {v14}, Lkotlin/jvm/internal/G;-><init>()V

    .line 21
    new-instance v13, Lkotlin/jvm/internal/G;

    invoke-direct {v13}, Lkotlin/jvm/internal/G;-><init>()V

    .line 22
    new-instance v12, Lkotlin/jvm/internal/D;

    invoke-direct {v12}, Lkotlin/jvm/internal/D;-><init>()V

    .line 23
    sget-object v11, Li3/j;->a:[I

    const-string v1, "AnimatedSwitch"

    invoke-static {v11, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v24, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$a;

    move-object/from16 v25, v11

    move-object/from16 v11, v24

    move-object v1, v12

    move-object v12, v0

    move-object/from16 p3, v13

    move-object v13, v7

    move-object/from16 v26, v14

    move-object v14, v8

    move-object/from16 v27, v15

    move-object v15, v6

    move-object/from16 v16, v5

    move-object/from16 v17, v4

    move-object/from16 v18, v3

    move-object/from16 v19, v2

    move-object/from16 v20, v27

    move-object/from16 v21, v26

    move-object/from16 v22, p3

    move-object/from16 v23, v1

    invoke-direct/range {v11 .. v23}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$a;-><init>(Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/E;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/D;)V

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object v13, v1

    move-object/from16 v1, p1

    move-object v14, v2

    move-object/from16 v2, p2

    move-object v15, v3

    move-object/from16 v3, v25

    move-object v9, v4

    move v4, v11

    move-object v11, v5

    move v5, v12

    move-object v12, v6

    move-object/from16 v6, v24

    invoke-static/range {v1 .. v6}, Ly3/j;->d(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 24
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 25
    iget v0, v0, Lkotlin/jvm/internal/E;->e:I

    if-eqz v0, :cond_0

    sget-object v2, Ll5/a;->Default:Ll5/a;

    new-instance v3, Lk5/g;

    iget v4, v7, Lkotlin/jvm/internal/E;->e:I

    invoke-direct {v3, v0, v4}, Lk5/g;-><init>(II)V

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    :cond_0
    iget v0, v8, Lkotlin/jvm/internal/E;->e:I

    if-eqz v0, :cond_1

    sget-object v2, Ll5/a;->Pause:Ll5/a;

    new-instance v3, Lk5/g;

    iget v4, v12, Lkotlin/jvm/internal/E;->e:I

    invoke-direct {v3, v0, v4}, Lk5/g;-><init>(II)V

    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    :cond_1
    new-instance v2, Lk5/h;

    iget v0, v11, Lkotlin/jvm/internal/E;->e:I

    iget v3, v9, Lkotlin/jvm/internal/E;->e:I

    iget v4, v15, Lkotlin/jvm/internal/E;->e:I

    invoke-direct {v2, v0, v3, v4}, Lk5/h;-><init>(III)V

    .line 28
    sget-object v0, Ll5/g;->On:Ll5/g;

    iget-object v3, v14, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    invoke-static {v0, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v0

    .line 29
    sget-object v3, Ll5/g;->Off:Ll5/g;

    move-object/from16 v4, v27

    iget-object v4, v4, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    invoke-static {v3, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v3

    .line 30
    sget-object v4, Ll5/g;->Paused:Ll5/g;

    move-object/from16 v5, v26

    iget-object v5, v5, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    invoke-static {v4, v5}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v4

    filled-new-array {v0, v3, v4}, [Le7/n;

    move-result-object v0

    .line 31
    invoke-static {v0}, Lf7/L;->k([Le7/n;)Ljava/util/Map;

    move-result-object v3

    move-object/from16 v0, p3

    .line 32
    iget-object v0, v0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Ljava/lang/Long;

    .line 33
    iget-boolean v0, v13, Lkotlin/jvm/internal/D;->e:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    const/16 v7, 0x20

    const/4 v8, 0x0

    const/4 v6, 0x0

    move-object/from16 v0, p0

    .line 34
    invoke-static/range {v0 .. v8}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->x(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Ljava/util/Map;Lk5/h;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Boolean;Ll5/e;ILjava/lang/Object;)V

    .line 35
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->isChecked()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual/range {p0 .. p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->s()F

    move-result v0

    goto :goto_0

    :cond_2
    invoke-virtual/range {p0 .. p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->r()F

    move-result v0

    :goto_0
    invoke-virtual {v10, v0}, Lcom/airbnb/lottie/LottieAnimationView;->setProgress(F)V

    .line 36
    new-instance v0, Lk5/b;

    move-object/from16 v1, p0

    invoke-direct {v0, v1}, Lk5/b;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V

    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    const/4 p3, 0x0

    .line 2
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static synthetic a(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Ll5/f;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->v(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Ll5/f;Lkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->o(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Landroid/animation/ValueAnimator;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic c(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->d(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final d(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string p1, "this$0"

    .line 2
    .line 3
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->toggle()V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public static final synthetic e(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;F)F
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l(F)F

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic f(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;FFLt7/a;)Landroid/animation/ValueAnimator;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->n(FFLt7/a;)Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic g(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->p()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic getAnimationStrategy$common_release$annotations()V
    .locals 0
    .annotation build Landroidx/annotation/VisibleForTesting;
        otherwise = 0x2
    .end annotation

    .line 1
    return-void
.end method

.method public static final synthetic h(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Landroid/animation/ValueAnimator;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    return-void
.end method

.method public static final o(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Landroid/animation/ValueAnimator;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "animator"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e:Lcom/airbnb/lottie/LottieAnimationView;

    .line 12
    .line 13
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    const-string v0, "null cannot be cast to non-null type kotlin.Float"

    .line 18
    .line 19
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    check-cast p1, Ljava/lang/Float;

    .line 23
    .line 24
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-virtual {p0, p1}, Lcom/airbnb/lottie/LottieAnimationView;->setProgress(F)V

    .line 29
    .line 30
    .line 31
    return-void
.end method

.method public static final v(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Ll5/f;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    const-string v0, "this$0"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$state"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "$listener"

    .line 12
    .line 13
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->y(Ll5/f;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p2}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public static synthetic x(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Ljava/util/Map;Lk5/h;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Boolean;Ll5/e;ILjava/lang/Object;)V
    .locals 9

    .line 1
    and-int/lit8 v0, p7, 0x8

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    move-object v6, v1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move-object v6, p4

    .line 9
    :goto_0
    and-int/lit8 v0, p7, 0x10

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    move-object v7, v1

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    move-object v7, p5

    .line 16
    :goto_1
    and-int/lit8 v0, p7, 0x20

    .line 17
    .line 18
    if-eqz v0, :cond_2

    .line 19
    .line 20
    move-object v8, v1

    .line 21
    goto :goto_2

    .line 22
    :cond_2
    move-object v8, p6

    .line 23
    :goto_2
    move-object v2, p0

    .line 24
    move-object v3, p1

    .line 25
    move-object v4, p2

    .line 26
    move-object v5, p3

    .line 27
    invoke-virtual/range {v2 .. v8}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->w(Ljava/util/Map;Lk5/h;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Boolean;Ll5/e;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public final getAnimationStrategy$common_release()Ll5/e;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->o:Ll5/e;

    .line 2
    .line 3
    return-object v0
.end method

.method public final i()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->p:Ljava/util/Map;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->q:Ll5/f;

    .line 4
    .line 5
    invoke-interface {v1}, Ll5/f;->b()Ll5/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lcom/airbnb/lottie/h;

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->p:Ljava/util/Map;

    .line 18
    .line 19
    sget-object v1, Ll5/a;->Default:Ll5/a;

    .line 20
    .line 21
    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Lcom/airbnb/lottie/h;

    .line 26
    .line 27
    :cond_0
    if-eqz v0, :cond_5

    .line 28
    .line 29
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e:Lcom/airbnb/lottie/LottieAnimationView;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/airbnb/lottie/LottieAnimationView;->getComposition()Lcom/airbnb/lottie/h;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    goto :goto_2

    .line 42
    :cond_1
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e:Lcom/airbnb/lottie/LottieAnimationView;

    .line 43
    .line 44
    invoke-virtual {v1}, Lcom/airbnb/lottie/LottieAnimationView;->getComposition()Lcom/airbnb/lottie/h;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    if-eqz v1, :cond_2

    .line 49
    .line 50
    const/4 v1, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_2
    const/4 v1, 0x0

    .line 53
    :goto_0
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e:Lcom/airbnb/lottie/LottieAnimationView;

    .line 54
    .line 55
    invoke-virtual {v2}, Lcom/airbnb/lottie/LottieAnimationView;->getProgress()F

    .line 56
    .line 57
    .line 58
    move-result v2

    .line 59
    iget-object v3, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e:Lcom/airbnb/lottie/LottieAnimationView;

    .line 60
    .line 61
    invoke-virtual {v3, v0}, Lcom/airbnb/lottie/LottieAnimationView;->setComposition(Lcom/airbnb/lottie/h;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e:Lcom/airbnb/lottie/LottieAnimationView;

    .line 65
    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->q:Ll5/f;

    .line 70
    .line 71
    invoke-interface {v1}, Ll5/f;->isChecked()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_4

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->s()F

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    goto :goto_1

    .line 82
    :cond_4
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->r()F

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    :goto_1
    invoke-virtual {v0, v2}, Lcom/airbnb/lottie/LottieAnimationView;->setProgress(F)V

    .line 87
    .line 88
    .line 89
    :cond_5
    :goto_2
    return-void
.end method

.method public isChecked()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->q:Ll5/f;

    .line 2
    .line 3
    invoke-interface {v0}, Ll5/f;->isChecked()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final j(F)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l:Landroid/animation/ValueAnimator;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 10
    .line 11
    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l:Landroid/animation/ValueAnimator;

    .line 14
    .line 15
    const/4 v0, 0x0

    .line 16
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->k:Z

    .line 17
    .line 18
    :cond_1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e:Lcom/airbnb/lottie/LottieAnimationView;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Lcom/airbnb/lottie/LottieAnimationView;->setProgress(F)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->i()V

    .line 24
    .line 25
    .line 26
    return-void
.end method

.method public final k()Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    const-string v2, "animator_duration_scale"

    .line 11
    .line 12
    const/high16 v3, 0x3f800000    # 1.0f

    .line 13
    .line 14
    invoke-static {v1, v2, v3}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    .line 15
    .line 16
    .line 17
    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    const/4 v2, 0x0

    .line 19
    cmpg-float v1, v1, v2

    .line 20
    .line 21
    if-nez v1, :cond_0

    .line 22
    .line 23
    move v1, v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    :goto_0
    xor-int/2addr v0, v1

    .line 27
    :catch_0
    return v0
.end method

.method public final l(F)F
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e:Lcom/airbnb/lottie/LottieAnimationView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/airbnb/lottie/LottieAnimationView;->getComposition()Lcom/airbnb/lottie/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/airbnb/lottie/h;->f()F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v1

    .line 16
    :goto_0
    cmpg-float v2, v0, v1

    .line 17
    .line 18
    if-gtz v2, :cond_1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_1
    div-float/2addr p1, v0

    .line 22
    const/high16 v0, 0x3f800000    # 1.0f

    .line 23
    .line 24
    invoke-static {p1, v1, v0}, Lz7/l;->i(FFF)F

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    :goto_1
    return v1
.end method

.method public final m(I)Ljava/lang/String;
    .locals 8
    .param p1    # I
        .annotation build Landroidx/annotation/ColorInt;
        .end annotation
    .end param

    .line 1
    invoke-static {p1}, Landroid/graphics/Color;->red(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-double v0, v0

    .line 6
    const-wide v2, 0x406fe00000000000L    # 255.0

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    div-double/2addr v0, v2

    .line 12
    invoke-static {p1}, Landroid/graphics/Color;->green(I)I

    .line 13
    .line 14
    .line 15
    move-result v4

    .line 16
    int-to-double v4, v4

    .line 17
    div-double/2addr v4, v2

    .line 18
    invoke-static {p1}, Landroid/graphics/Color;->blue(I)I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    int-to-double v6, p1

    .line 23
    div-double/2addr v6, v2

    .line 24
    new-instance p1, Ljava/lang/StringBuilder;

    .line 25
    .line 26
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 27
    .line 28
    .line 29
    const-string v2, "["

    .line 30
    .line 31
    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    const-string v0, ","

    .line 38
    .line 39
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    const-string v0, ",1]"

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    return-object p1
.end method

.method public final n(FFLt7/a;)Landroid/animation/ValueAnimator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FF",
            "Lt7/a<",
            "Le7/E;",
            ">;)",
            "Landroid/animation/ValueAnimator;"
        }
    .end annotation

    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [F

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    aput p1, v0, v1

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    aput p2, v0, p1

    .line 9
    .line 10
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-boolean p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->n:Z

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    iget-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e:Lcom/airbnb/lottie/LottieAnimationView;

    .line 19
    .line 20
    invoke-virtual {p2}, Lcom/airbnb/lottie/LottieAnimationView;->getDuration()J

    .line 21
    .line 22
    .line 23
    move-result-wide v0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-wide v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->m:J

    .line 26
    .line 27
    :goto_0
    invoke-virtual {p1, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 28
    .line 29
    .line 30
    new-instance p2, Lk5/a;

    .line 31
    .line 32
    invoke-direct {p2, p0}, Lk5/a;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, p2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 36
    .line 37
    .line 38
    new-instance p2, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$d;

    .line 39
    .line 40
    invoke-direct {p2, p3}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$d;-><init>(Lt7/a;)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p1, p2}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 47
    .line 48
    .line 49
    const-string p2, "apply(...)"

    .line 50
    .line 51
    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    return-object p1
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    const-string v0, "android.widget.Switch"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setCheckable(Z)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->isChecked()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;

    .line 23
    .line 24
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->q:Ll5/f;

    .line 25
    .line 26
    invoke-interface {v1}, Ll5/f;->a()Ll5/g;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;->c(Ll5/g;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setText(Ljava/lang/CharSequence;)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
.end method

.method public final p()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->k:Z

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l:Landroid/animation/ValueAnimator;

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->i()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public final q(Lk5/g;Lk5/h;)Lcom/airbnb/lottie/h;
    .locals 10

    .line 1
    const-string v0, "-"

    .line 2
    .line 3
    invoke-virtual {p2}, Lk5/h;->b()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p2}, Lk5/h;->a()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    move v1, v3

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    move v1, v2

    .line 20
    :goto_0
    invoke-virtual {p1}, Lk5/g;->b()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-eqz v4, :cond_1

    .line 25
    .line 26
    move v2, v3

    .line 27
    :cond_1
    if-eqz v1, :cond_3

    .line 28
    .line 29
    if-eqz v2, :cond_3

    .line 30
    .line 31
    :try_start_0
    invoke-virtual {p2}, Lk5/h;->b()I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-virtual {p0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->m(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {p2}, Lk5/h;->a()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    invoke-virtual {p0, v2}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->m(I)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v9

    .line 47
    invoke-virtual {p2}, Lk5/h;->c()I

    .line 48
    .line 49
    .line 50
    move-result v2

    .line 51
    if-eqz v2, :cond_2

    .line 52
    .line 53
    invoke-virtual {p2}, Lk5/h;->c()I

    .line 54
    .line 55
    .line 56
    move-result p2

    .line 57
    invoke-virtual {p0, p2}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->m(I)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object p2

    .line 61
    goto :goto_1

    .line 62
    :cond_2
    const-string p2, ""

    .line 63
    .line 64
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    const-string v3, "getContext(...)"

    .line 69
    .line 70
    invoke-static {v2, v3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p1}, Lk5/g;->b()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    invoke-static {v2, v3}, Ly3/k;->e(Landroid/content/Context;I)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v2

    .line 81
    const-string v3, "enabled_color_placeholder"

    .line 82
    .line 83
    const/4 v6, 0x4

    .line 84
    const/4 v7, 0x0

    .line 85
    const/4 v5, 0x0

    .line 86
    move-object v4, v1

    .line 87
    invoke-static/range {v2 .. v7}, LN8/o;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    const-string v4, "disabled_color_placeholder"

    .line 92
    .line 93
    const/4 v7, 0x4

    .line 94
    const/4 v8, 0x0

    .line 95
    const/4 v6, 0x0

    .line 96
    move-object v5, v9

    .line 97
    invoke-static/range {v3 .. v8}, LN8/o;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    const-string v3, "pause_color_placeholder"

    .line 102
    .line 103
    const/4 v6, 0x4

    .line 104
    const/4 v7, 0x0

    .line 105
    const/4 v5, 0x0

    .line 106
    move-object v4, p2

    .line 107
    invoke-static/range {v2 .. v7}, LN8/o;->E(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v2

    .line 111
    invoke-virtual {p1}, Lk5/g;->b()I

    .line 112
    .line 113
    .line 114
    move-result v3

    .line 115
    new-instance v4, Ljava/lang/StringBuilder;

    .line 116
    .line 117
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 118
    .line 119
    .line 120
    const-string v5, "kit-switch-"

    .line 121
    .line 122
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    .line 136
    .line 137
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    .line 139
    .line 140
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    .line 142
    .line 143
    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 144
    .line 145
    .line 146
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object p2

    .line 150
    invoke-static {v2, p2}, Lcom/airbnb/lottie/p;->s(Ljava/lang/String;Ljava/lang/String;)Lcom/airbnb/lottie/J;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    invoke-virtual {p2}, Lcom/airbnb/lottie/J;->b()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object p2

    .line 158
    check-cast p2, Lcom/airbnb/lottie/h;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 159
    .line 160
    return-object p2

    .line 161
    :catchall_0
    :cond_3
    invoke-virtual {p1}, Lk5/g;->a()I

    .line 162
    .line 163
    .line 164
    move-result p2

    .line 165
    if-eqz p2, :cond_4

    .line 166
    .line 167
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 168
    .line 169
    .line 170
    move-result-object p2

    .line 171
    invoke-virtual {p1}, Lk5/g;->a()I

    .line 172
    .line 173
    .line 174
    move-result p1

    .line 175
    invoke-static {p2, p1}, Lcom/airbnb/lottie/p;->v(Landroid/content/Context;I)Lcom/airbnb/lottie/J;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    invoke-virtual {p1}, Lcom/airbnb/lottie/J;->b()Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    check-cast p1, Lcom/airbnb/lottie/h;

    .line 184
    .line 185
    return-object p1

    .line 186
    :cond_4
    const/4 p1, 0x0

    .line 187
    return-object p1
.end method

.method public final r()F
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->n:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->o:Ll5/e;

    .line 8
    .line 9
    invoke-virtual {v0}, Ll5/e;->d()F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l(F)F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    :goto_0
    return v0
.end method

.method public final s()F
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->n:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/high16 v0, 0x3f800000    # 1.0f

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->o:Ll5/e;

    .line 9
    .line 10
    invoke-virtual {v0}, Ll5/e;->a()F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l(F)F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    :goto_0
    return v0
.end method

.method public setChecked(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Ll5/f$d;->a:Ll5/f$d;

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object p1, Ll5/f$b;->a:Ll5/f$b;

    .line 7
    .line 8
    :goto_0
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->y(Ll5/f;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public setCheckedQuietly(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->i:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V

    .line 5
    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    sget-object p1, Ll5/f$e;->a:Ll5/f$e;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object p1, Ll5/f$c;->a:Ll5/f$c;

    .line 13
    .line 14
    :goto_0
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->y(Ll5/f;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->i:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    return-void
.end method

.method public setOnSwitchClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    return-void
.end method

.method public setSwitchCustomEnabled(Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e:Lcom/airbnb/lottie/LottieAnimationView;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
.end method

.method public setSwitchTalkback(I)V
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;->b(Ljava/lang/String;)V

    return-void
.end method

.method public setSwitchTalkback(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;

    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;->b(Ljava/lang/String;)V

    return-void
.end method

.method public setThumbTintListColorByAttribute(I)V
    .locals 1

    .line 1
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->s:LC3/n;

    .line 2
    .line 3
    const-string v0, "the setThumbTintListColorByAttribute function in the AnimatedSwitch is not supported"

    .line 4
    .line 5
    invoke-interface {p1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public setTrackTintListColorByAttribute(I)V
    .locals 1

    .line 1
    sget-object p1, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->s:LC3/n;

    .line 2
    .line 3
    const-string v0, "the setTrackTintListColorByAttribute function in the AnimatedSwitch is not supported"

    .line 4
    .line 5
    invoke-interface {p1, v0}, LC3/n;->debug(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public final t()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e:Lcom/airbnb/lottie/LottieAnimationView;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/airbnb/lottie/LottieAnimationView;->getProgress()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l:Landroid/animation/ValueAnimator;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->pause()V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l:Landroid/animation/ValueAnimator;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 19
    .line 20
    .line 21
    :cond_1
    const/4 v1, 0x0

    .line 22
    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l:Landroid/animation/ValueAnimator;

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    iput-boolean v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->k:Z

    .line 26
    .line 27
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->q:Ll5/f;

    .line 28
    .line 29
    invoke-interface {v1}, Ll5/f;->c()Ll5/f;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iput-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->q:Ll5/f;

    .line 34
    .line 35
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->i:Lkotlin/jvm/functions/Function1;

    .line 36
    .line 37
    if-eqz v2, :cond_2

    .line 38
    .line 39
    invoke-interface {v1}, Ll5/f;->isChecked()Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-interface {v2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    :cond_2
    invoke-interface {v1}, Ll5/f;->isChecked()Z

    .line 51
    .line 52
    .line 53
    move-result v1

    .line 54
    if-eqz v1, :cond_3

    .line 55
    .line 56
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->s()F

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    goto :goto_0

    .line 61
    :cond_3
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->r()F

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    :goto_0
    new-instance v2, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$e;

    .line 66
    .line 67
    invoke-direct {v2, p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$e;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v0, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->n(FFLt7/a;)Landroid/animation/ValueAnimator;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iput-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l:Landroid/animation/ValueAnimator;

    .line 75
    .line 76
    return-void
.end method

.method public toggle()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->k:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->t()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->q:Ll5/f;

    .line 10
    .line 11
    invoke-interface {v0}, Ll5/f;->c()Ll5/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->y(Ll5/f;)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-void
.end method

.method public final u(Ll5/f;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ll5/f;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "state"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "listener"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Lk5/c;

    .line 16
    .line 17
    invoke-direct {v0, p0, p1, p2}, Lk5/c;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;Ll5/f;Lkotlin/jvm/functions/Function1;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public final w(Ljava/util/Map;Lk5/h;Ljava/util/Map;Ljava/lang/Long;Ljava/lang/Boolean;Ll5/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ll5/a;",
            "Lk5/g;",
            ">;",
            "Lk5/h;",
            "Ljava/util/Map<",
            "Ll5/g;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/Long;",
            "Ljava/lang/Boolean;",
            "Ll5/e;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "compositionMap"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "colors"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "talkbacks"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->j:Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;

    .line 17
    .line 18
    invoke-virtual {v0, p3}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$c;->a(Ljava/util/Map;)V

    .line 19
    .line 20
    .line 21
    if-eqz p4, :cond_0

    .line 22
    .line 23
    invoke-virtual {p4}, Ljava/lang/Number;->longValue()J

    .line 24
    .line 25
    .line 26
    move-result-wide p3

    .line 27
    iput-wide p3, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->m:J

    .line 28
    .line 29
    :cond_0
    if-eqz p5, :cond_1

    .line 30
    .line 31
    invoke-virtual {p5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    .line 33
    .line 34
    move-result p3

    .line 35
    iput-boolean p3, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->n:Z

    .line 36
    .line 37
    :cond_1
    if-eqz p6, :cond_2

    .line 38
    .line 39
    iput-object p6, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->o:Ll5/e;

    .line 40
    .line 41
    :cond_2
    iget-object p3, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->p:Ljava/util/Map;

    .line 42
    .line 43
    invoke-interface {p3}, Ljava/util/Map;->clear()V

    .line 44
    .line 45
    .line 46
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 55
    .line 56
    .line 57
    move-result p3

    .line 58
    if-eqz p3, :cond_3

    .line 59
    .line 60
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p3

    .line 64
    check-cast p3, Ljava/util/Map$Entry;

    .line 65
    .line 66
    invoke-interface {p3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object p4

    .line 70
    check-cast p4, Ll5/a;

    .line 71
    .line 72
    invoke-interface {p3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object p3

    .line 76
    check-cast p3, Lk5/g;

    .line 77
    .line 78
    iget-object p5, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->p:Ljava/util/Map;

    .line 79
    .line 80
    invoke-virtual {p0, p3, p2}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->q(Lk5/g;Lk5/h;)Lcom/airbnb/lottie/h;

    .line 81
    .line 82
    .line 83
    move-result-object p3

    .line 84
    invoke-interface {p5, p4, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->i()V

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public final y(Ll5/f;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->q:Ll5/f;

    .line 2
    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->k:Z

    .line 11
    .line 12
    if-eqz v0, :cond_2

    .line 13
    .line 14
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->q:Ll5/f;

    .line 15
    .line 16
    invoke-interface {v0}, Ll5/f;->isChecked()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-interface {p1}, Ll5/f;->isChecked()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-eq v0, v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->t()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_1
    invoke-interface {p1}, Ll5/f;->e()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    invoke-interface {p1}, Ll5/f;->b()Ll5/a;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    sget-object v1, Ll5/a;->Default:Ll5/a;

    .line 41
    .line 42
    if-ne v0, v1, :cond_2

    .line 43
    .line 44
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->q:Ll5/f;

    .line 45
    .line 46
    return-void

    .line 47
    :cond_2
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->q:Ll5/f;

    .line 48
    .line 49
    invoke-interface {v0}, Ll5/f;->b()Ll5/a;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {p1}, Ll5/f;->b()Ll5/a;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v0, v1}, Ll5/a;->swapTiming(Ll5/a;)Ll5/d;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    sget-object v1, Ll5/d;->None:Ll5/d;

    .line 62
    .line 63
    const/4 v2, 0x0

    .line 64
    const/4 v3, 0x1

    .line 65
    if-eq v0, v1, :cond_3

    .line 66
    .line 67
    move v1, v3

    .line 68
    goto :goto_0

    .line 69
    :cond_3
    move v1, v2

    .line 70
    :goto_0
    invoke-interface {p1}, Ll5/f;->isChecked()Z

    .line 71
    .line 72
    .line 73
    move-result v4

    .line 74
    if-eqz v4, :cond_4

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->s()F

    .line 77
    .line 78
    .line 79
    move-result v4

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->r()F

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    :goto_1
    invoke-interface {p1}, Ll5/f;->e()Z

    .line 86
    .line 87
    .line 88
    move-result v5

    .line 89
    if-eqz v5, :cond_5

    .line 90
    .line 91
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->k()Z

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    if-eqz v5, :cond_5

    .line 96
    .line 97
    move v2, v3

    .line 98
    :cond_5
    iget-object v5, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->e:Lcom/airbnb/lottie/LottieAnimationView;

    .line 99
    .line 100
    invoke-virtual {v5}, Lcom/airbnb/lottie/LottieAnimationView;->getProgress()F

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->q:Ll5/f;

    .line 105
    .line 106
    sget-object v6, Ll5/d;->Now:Ll5/d;

    .line 107
    .line 108
    if-ne v0, v6, :cond_6

    .line 109
    .line 110
    invoke-virtual {p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->i()V

    .line 111
    .line 112
    .line 113
    :cond_6
    invoke-interface {p1}, Ll5/f;->d()Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-nez v0, :cond_7

    .line 118
    .line 119
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->i:Lkotlin/jvm/functions/Function1;

    .line 120
    .line 121
    if-eqz v0, :cond_7

    .line 122
    .line 123
    invoke-interface {p1}, Ll5/f;->isChecked()Z

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 128
    .line 129
    .line 130
    move-result-object v6

    .line 131
    invoke-interface {v0, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    :cond_7
    if-eqz v2, :cond_c

    .line 135
    .line 136
    cmpg-float v0, v5, v4

    .line 137
    .line 138
    if-nez v0, :cond_8

    .line 139
    .line 140
    goto :goto_3

    .line 141
    :cond_8
    iput-boolean v3, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->k:Z

    .line 142
    .line 143
    iget-boolean v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->n:Z

    .line 144
    .line 145
    if-nez v0, :cond_b

    .line 146
    .line 147
    if-eqz v1, :cond_9

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_9
    invoke-interface {p1}, Ll5/f;->isChecked()Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-eqz p1, :cond_a

    .line 155
    .line 156
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->o:Ll5/e;

    .line 157
    .line 158
    invoke-virtual {p1}, Ll5/e;->d()F

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l(F)F

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->o:Ll5/e;

    .line 167
    .line 168
    invoke-virtual {v0}, Ll5/e;->c()F

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l(F)F

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    new-instance v1, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$g;

    .line 177
    .line 178
    invoke-direct {v1, p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$g;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, p1, v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->n(FFLt7/a;)Landroid/animation/ValueAnimator;

    .line 182
    .line 183
    .line 184
    move-result-object p1

    .line 185
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l:Landroid/animation/ValueAnimator;

    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_a
    iget-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->o:Ll5/e;

    .line 189
    .line 190
    invoke-virtual {p1}, Ll5/e;->a()F

    .line 191
    .line 192
    .line 193
    move-result p1

    .line 194
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l(F)F

    .line 195
    .line 196
    .line 197
    move-result p1

    .line 198
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->o:Ll5/e;

    .line 199
    .line 200
    invoke-virtual {v0}, Ll5/e;->b()F

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    invoke-virtual {p0, v0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l(F)F

    .line 205
    .line 206
    .line 207
    move-result v0

    .line 208
    new-instance v1, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$h;

    .line 209
    .line 210
    invoke-direct {v1, p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$h;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {p0, p1, v0, v1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->n(FFLt7/a;)Landroid/animation/ValueAnimator;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l:Landroid/animation/ValueAnimator;

    .line 218
    .line 219
    goto :goto_4

    .line 220
    :cond_b
    :goto_2
    new-instance p1, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$f;

    .line 221
    .line 222
    invoke-direct {p1, p0}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch$f;-><init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p0, v5, v4, p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->n(FFLt7/a;)Landroid/animation/ValueAnimator;

    .line 226
    .line 227
    .line 228
    move-result-object p1

    .line 229
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->l:Landroid/animation/ValueAnimator;

    .line 230
    .line 231
    goto :goto_4

    .line 232
    :cond_c
    :goto_3
    invoke-virtual {p0, v4}, Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;->j(F)V

    .line 233
    .line 234
    .line 235
    :goto_4
    return-void
.end method
