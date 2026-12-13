.class public final Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;
.super Landroidx/constraintlayout/widget/ConstraintLayout;
.source "TvAnimatedMainSwitch.kt"

# interfaces
.implements Landroid/widget/Checkable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;,
        Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0002NOB\'\u0008\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u000fJ%\u0010\u0016\u001a\u00020\r2\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010\u0014H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\r2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0018H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\r2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u000bH\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u000fJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\u001fJ\u000f\u0010 \u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u0019\u0010$\u001a\u00020\r2\u0008\u0010#\u001a\u0004\u0018\u00010\"H\u0016\u00a2\u0006\u0004\u0008$\u0010%J\u0017\u0010$\u001a\u00020\r2\u0006\u0010&\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008$\u0010\'J\u0017\u0010)\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008)\u0010\'J\u0017\u0010*\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008*\u0010\'J\u0019\u0010-\u001a\u00020\r2\u0008\u0010,\u001a\u0004\u0018\u00010+H\u0016\u00a2\u0006\u0004\u0008-\u0010.J)\u00103\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u000b2\u0006\u00100\u001a\u00020\u00072\u0008\u00102\u001a\u0004\u0018\u000101H\u0014\u00a2\u0006\u0004\u00083\u00104J3\u00106\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000b2\u0008\u0008\u0002\u00105\u001a\u00020\u000b2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u0014\u00a2\u0006\u0004\u00086\u00107J\u0017\u00109\u001a\u00020\r2\u0006\u00108\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u00089\u0010\u000fJ\u000f\u0010:\u001a\u00020\"H\u0002\u00a2\u0006\u0004\u0008:\u0010;R$\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00086\u0010<R\u0018\u0010?\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010>R\u0018\u0010C\u001a\u0004\u0018\u00010@8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008A\u0010BR\u0014\u0010G\u001a\u00020D8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008E\u0010FR$\u0010L\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u000b8\u0002@BX\u0082\u000e\u00a2\u0006\u000c\n\u0004\u0008I\u0010J\"\u0004\u0008K\u0010\u000f\u00a8\u0006P"
    }
    d2 = {
        "Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;",
        "Landroidx/constraintlayout/widget/ConstraintLayout;",
        "",
        "Landroid/content/Context;",
        "context",
        "Landroid/util/AttributeSet;",
        "attrs",
        "",
        "defStyleAttr",
        "<init>",
        "(Landroid/content/Context;Landroid/util/AttributeSet;I)V",
        "",
        "isChecked",
        "Lm6/E;",
        "setFocusAnimation",
        "(Z)V",
        "hasFocus",
        "setSwitchAnimation",
        "checked",
        "setCheckedQuietly",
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
        "()Z",
        "toggle",
        "()V",
        "",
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
        "gainFocus",
        "direction",
        "Landroid/graphics/Rect;",
        "previouslyFocusedRect",
        "onFocusChanged",
        "(ZILandroid/graphics/Rect;)V",
        "withoutAnimation",
        "e",
        "(ZZLkotlin/jvm/functions/Function1;)V",
        "reverse",
        "d",
        "g",
        "()Ljava/lang/String;",
        "Lkotlin/jvm/functions/Function1;",
        "i",
        "Ljava/lang/String;",
        "talkbackText",
        "Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;",
        "j",
        "Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;",
        "currentAnimation",
        "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;",
        "k",
        "Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;",
        "mainSwitch",
        "value",
        "l",
        "Z",
        "setCheckedPrivate",
        "isCheckedPrivate",
        "m",
        "a",
        "b",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final m:Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$b;

.field public static final n:LF2/a;


# instance fields
.field public e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lm6/E;",
            ">;"
        }
    .end annotation
.end field

.field public i:Ljava/lang/String;

.field public j:Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;

.field public final k:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

.field public l:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$b;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->m:Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$b;

    .line 8
    .line 9
    new-instance v0, LF2/a;

    .line 10
    .line 11
    sget-object v1, LF2/q;->a:LF2/q;

    .line 12
    .line 13
    const-class v2, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LF2/a;-><init>(LF2/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->n:LF2/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v4, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1, p2, p3}, Landroidx/constraintlayout/widget/ConstraintLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    sget p2, Le/f;->C0:I

    invoke-virtual {p1, p2, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 5
    sget p1, Le/e;->E:I

    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    const-string p2, "findViewById(...)"

    invoke-static {p1, p2}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    iput-object p1, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->k:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    move-result p1

    invoke-direct {p0, p1}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->setSwitchAnimation(Z)V

    .line 7
    new-instance p1, LW1/b;

    invoke-direct {p1, p0}, LW1/b;-><init>(Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;)V

    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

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
    invoke-direct {p0, p1, p2, p3}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public static synthetic a(Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;ZZLkotlin/jvm/functions/Function1;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2, p3}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->f(Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;ZZLkotlin/jvm/functions/Function1;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic b(Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->c(Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final c(Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;Landroid/view/View;)V
    .locals 0

    .line 1
    const-string/jumbo p1, "this$0"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, p1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->toggle()V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public static final f(Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;ZZLkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    const-string/jumbo v0, "this$0"

    .line 2
    .line 3
    .line 4
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v0, "$listener"

    .line 8
    .line 9
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->setCheckedPrivate(Z)V

    .line 13
    .line 14
    .line 15
    if-eqz p2, :cond_1

    .line 16
    .line 17
    iget-object p2, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->k:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 18
    .line 19
    invoke-virtual {p2}, Landroid/view/View;->clearAnimation()V

    .line 20
    .line 21
    .line 22
    if-eqz p1, :cond_0

    .line 23
    .line 24
    iget-object p1, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->k:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 25
    .line 26
    const/high16 p2, 0x3f800000    # 1.0f

    .line 27
    .line 28
    :goto_0
    invoke-virtual {p1, p2}, Lcom/airbnb/lottie/LottieAnimationView;->setProgress(F)V

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    iget-object p1, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->k:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 33
    .line 34
    const/4 p2, 0x0

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    :goto_1
    invoke-virtual {p0, p3}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method private final setCheckedPrivate(Z)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->l:Z

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->l:Z

    .line 7
    .line 8
    iget-object v0, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->j:Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;

    .line 9
    .line 10
    sget-object v1, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;->Switch:Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;

    .line 11
    .line 12
    if-eq v0, v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {p0}, Landroid/view/View;->isFocused()Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    invoke-direct {p0, v0}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->setSwitchAnimation(Z)V

    .line 19
    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->e:Lkotlin/jvm/functions/Function1;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    :cond_2
    xor-int/lit8 p1, p1, 0x1

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->d(Z)V

    .line 35
    .line 36
    .line 37
    return-void
.end method

.method private final setFocusAnimation(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget p1, Le/i;->d:I

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget p1, Le/i;->f:I

    .line 7
    .line 8
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->k:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;->setAnimation(I)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;->Focus:Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->j:Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;

    .line 16
    .line 17
    return-void
.end method

.method private final setSwitchAnimation(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    sget p1, Le/i;->e:I

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget p1, Le/i;->g:I

    .line 7
    .line 8
    :goto_0
    iget-object v0, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->k:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;->setAnimation(I)V

    .line 11
    .line 12
    .line 13
    sget-object p1, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;->Switch:Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;

    .line 14
    .line 15
    iput-object p1, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->j:Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final d(Z)V
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->k:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 4
    .line 5
    const/high16 v0, -0x40800000    # -1.0f

    .line 6
    .line 7
    invoke-virtual {p1, v0}, Lcom/airbnb/lottie/LottieAnimationView;->setSpeed(F)V

    .line 8
    .line 9
    .line 10
    iget-object p1, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->k:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 11
    .line 12
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;->G()V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->k:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 17
    .line 18
    const/high16 v0, 0x3f800000    # 1.0f

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Lcom/airbnb/lottie/LottieAnimationView;->setSpeed(F)V

    .line 21
    .line 22
    .line 23
    iget-object p1, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->k:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;->G()V

    .line 26
    .line 27
    .line 28
    :goto_0
    return-void
.end method

.method public final e(ZZLkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V

    .line 8
    .line 9
    .line 10
    new-instance v0, LW1/a;

    .line 11
    .line 12
    invoke-direct {v0, p0, p1, p2, p3}, LW1/a;-><init>(Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;ZZLkotlin/jvm/functions/Function1;)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    return-void
.end method

.method public final g()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->i:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->isChecked()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sget v1, Le/j;->s3:I

    .line 16
    .line 17
    :goto_0
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    sget v1, Le/j;->r3:I

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :goto_1
    invoke-static {v0}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    return-object v0
.end method

.method public isChecked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->l:Z

    .line 2
    .line 3
    return v0
.end method

.method public onFocusChanged(ZILandroid/graphics/Rect;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/view/View;->onFocusChanged(ZILandroid/graphics/Rect;)V

    .line 2
    .line 3
    .line 4
    iget-object p2, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->j:Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;

    .line 5
    .line 6
    sget-object p3, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;->Focus:Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch$a;

    .line 7
    .line 8
    if-eq p2, p3, :cond_0

    .line 9
    .line 10
    iget-boolean p2, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->l:Z

    .line 11
    .line 12
    invoke-direct {p0, p2}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->setFocusAnimation(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    xor-int/lit8 p1, p1, 0x1

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->d(Z)V

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 1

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->isChecked()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->g()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setText(Ljava/lang/CharSequence;)V

    .line 27
    .line 28
    .line 29
    :cond_0
    return-void
.end method

.method public setChecked(Z)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->setCheckedPrivate(Z)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public setCheckedQuietly(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->e:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v1}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0, p1}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->setCheckedPrivate(Z)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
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
            "Lm6/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->e:Lkotlin/jvm/functions/Function1;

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
    iget-object v0, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->k:Lcom/adguard/mobile/multikit/common/ui/view/animation/LottieAnimationView;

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
    .locals 1

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->i:Ljava/lang/String;

    return-void
.end method

.method public setSwitchTalkback(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->i:Ljava/lang/String;

    return-void
.end method

.method public setThumbTintListColorByAttribute(I)V
    .locals 1

    .line 1
    sget-object p1, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->n:LF2/a;

    .line 2
    .line 3
    const-string/jumbo v0, "the setThumbTintListColorByAttribute function in the TvAnimatedMainSwitch.kt is not supported"

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, LF2/a;->debug(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public setTrackTintListColorByAttribute(I)V
    .locals 1

    .line 1
    sget-object p1, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->n:LF2/a;

    .line 2
    .line 3
    const-string/jumbo v0, "the setTrackTintListColorByAttribute function in the TvAnimatedMainSwitch.kt is not supported"

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, LF2/a;->debug(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method

.method public toggle()V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->l:Z

    .line 2
    .line 3
    xor-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    invoke-direct {p0, v0}, Lcom/adguard/android/ui/view/tv/TvAnimatedMainSwitch;->setCheckedPrivate(Z)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
