.class public final Lo2/b;
.super Ljava/lang/Object;
.source "ActionRowProgress.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\r\u0010\u000c\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00082\u0006\u0010\u0014\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0018R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u001a\u00a8\u0006\u001c"
    }
    d2 = {
        "Lo2/b;",
        "",
        "<init>",
        "()V",
        "Lo2/A0;",
        "key",
        "Landroid/view/View;",
        "newRowView",
        "Le7/E;",
        "e",
        "(Lo2/A0;Landroid/view/View;)V",
        "a",
        "c",
        "f",
        "(Landroid/view/View;)V",
        "Landroid/content/Context;",
        "context",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "b",
        "(Landroid/content/Context;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "overlay",
        "d",
        "(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V",
        "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;",
        "Lo2/A0;",
        "activeKey",
        "Landroid/view/View;",
        "rowView",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public a:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

.field public b:Lo2/A0;

.field public c:Landroid/view/View;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(Lo2/A0;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "newRowView"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lo2/b;->b:Lo2/A0;

    .line 12
    .line 13
    invoke-static {v0, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    iput-object p2, p0, Lo2/b;->c:Landroid/view/View;

    .line 21
    .line 22
    const/4 p1, 0x0

    .line 23
    invoke-virtual {p2, p1}, Landroid/view/View;->setAlpha(F)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x0

    .line 27
    invoke-virtual {p2, p1}, Landroid/view/View;->setEnabled(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, p2}, Lo2/b;->f(Landroid/view/View;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method

.method public final b(Landroid/content/Context;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;
    .locals 7

    .line 1
    new-instance v6, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 2
    .line 3
    const/4 v4, 0x6

    .line 4
    const/4 v5, 0x0

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    move-object v0, v6

    .line 8
    move-object v1, p1

    .line 9
    invoke-direct/range {v0 .. v5}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IILkotlin/jvm/internal/h;)V

    .line 10
    .line 11
    .line 12
    sget p1, Le/e;->N0:I

    .line 13
    .line 14
    invoke-virtual {v6, p1}, Landroidx/appcompat/widget/AppCompatImageView;->setImageResource(I)V

    .line 15
    .line 16
    .line 17
    return-object v6
.end method

.method public final c()V
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lo2/b;->b:Lo2/A0;

    .line 3
    .line 4
    iget-object v1, p0, Lo2/b;->c:Landroid/view/View;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    const/16 v8, 0x1c

    .line 9
    .line 10
    const/4 v9, 0x0

    .line 11
    const/4 v2, 0x1

    .line 12
    const-wide/16 v3, 0x0

    .line 13
    .line 14
    const-wide/16 v5, 0x0

    .line 15
    .line 16
    const/4 v7, 0x0

    .line 17
    invoke-static/range {v1 .. v9}, Lh5/a;->g(Landroid/view/View;ZJJLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 18
    .line 19
    .line 20
    :cond_0
    iput-object v0, p0, Lo2/b;->c:Landroid/view/View;

    .line 21
    .line 22
    iget-object v1, p0, Lo2/b;->a:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;->e()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v1}, Lo2/b;->d(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 30
    .line 31
    .line 32
    iput-object v0, p0, Lo2/b;->a:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 33
    .line 34
    :cond_1
    return-void
.end method

.method public final d(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/view/ViewGroup;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroid/view/ViewGroup;

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    :cond_1
    return-void
.end method

.method public final e(Lo2/A0;Landroid/view/View;)V
    .locals 10

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lo2/b;->b:Lo2/A0;

    .line 7
    .line 8
    if-eqz p2, :cond_0

    .line 9
    .line 10
    iput-object p2, p0, Lo2/b;->c:Landroid/view/View;

    .line 11
    .line 12
    const/16 v8, 0x1c

    .line 13
    .line 14
    const/4 v9, 0x0

    .line 15
    const/4 v2, 0x1

    .line 16
    const-wide/16 v3, 0x0

    .line 17
    .line 18
    const-wide/16 v5, 0x0

    .line 19
    .line 20
    const/4 v7, 0x0

    .line 21
    move-object v1, p2

    .line 22
    invoke-static/range {v1 .. v9}, Lh5/a;->k(Landroid/view/View;ZJJLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0, p2}, Lo2/b;->f(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    :cond_0
    return-void
.end method

.method public final f(Landroid/view/View;)V
    .locals 11

    .line 1
    instance-of v0, p1, Landroid/view/ViewGroup;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroid/view/ViewGroup;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    if-nez v0, :cond_1

    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    iget-object v1, p0, Lo2/b;->a:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 14
    .line 15
    if-nez v1, :cond_2

    .line 16
    .line 17
    check-cast p1, Landroid/view/ViewGroup;

    .line 18
    .line 19
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string v1, "getContext(...)"

    .line 24
    .line 25
    invoke-static {p1, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, p1}, Lo2/b;->b(Landroid/content/Context;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iput-object v1, p0, Lo2/b;->a:Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    .line 33
    .line 34
    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    if-eq p1, v0, :cond_3

    .line 39
    .line 40
    invoke-virtual {p0, v1}, Lo2/b;->d(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;)V

    .line 41
    .line 42
    .line 43
    new-instance p1, Landroid/widget/LinearLayout$LayoutParams;

    .line 44
    .line 45
    const/4 v2, -0x2

    .line 46
    invoke-direct {p1, v2, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 47
    .line 48
    .line 49
    const/16 v2, 0x11

    .line 50
    .line 51
    iput v2, p1, Landroid/widget/LinearLayout$LayoutParams;->gravity:I

    .line 52
    .line 53
    sget-object v2, Le7/E;->a:Le7/E;

    .line 54
    .line 55
    invoke-virtual {v0, v1, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 56
    .line 57
    .line 58
    const/4 p1, 0x0

    .line 59
    invoke-virtual {v1, p1}, Landroid/view/View;->setAlpha(F)V

    .line 60
    .line 61
    .line 62
    const/16 v9, 0x1e

    .line 63
    .line 64
    const/4 v10, 0x0

    .line 65
    const/4 v3, 0x0

    .line 66
    const-wide/16 v4, 0x0

    .line 67
    .line 68
    const-wide/16 v6, 0x0

    .line 69
    .line 70
    const/4 v8, 0x0

    .line 71
    move-object v2, v1

    .line 72
    invoke-static/range {v2 .. v10}, Lh5/a;->g(Landroid/view/View;ZJJLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    .line 73
    .line 74
    .line 75
    :cond_3
    invoke-virtual {v1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;->d()V

    .line 76
    .line 77
    .line 78
    return-void
.end method
