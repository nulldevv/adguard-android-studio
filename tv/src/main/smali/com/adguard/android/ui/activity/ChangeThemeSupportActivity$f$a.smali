.class public final Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a;
.super Lkotlin/jvm/internal/r;
.source "ChangeThemeSupportActivity.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f;->a(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;

.field public final synthetic i:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroid/view/View;",
            "Lm6/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Landroid/view/View;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroid/view/View;",
            "Lm6/E;",
            ">;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a;->e:Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a;->i:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a;->j:Landroid/view/View;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public static synthetic a(Lkotlin/jvm/functions/Function1;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a;->b(Lkotlin/jvm/functions/Function1;Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final b(Lkotlin/jvm/functions/Function1;Landroid/view/View;)V
    .locals 1

    .line 1
    const-string v0, "$block"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "$this_doWhenViewDrawn"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-interface {p0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 13

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a;->e:Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;

    invoke-static {v0}, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;->g(Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;)Lp2/e;

    move-result-object v1

    iget-object v0, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a;->e:Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;

    invoke-static {v0}, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;->h(Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;)Lp2/M;

    move-result-object v0

    invoke-interface {v0}, Lp2/M;->getBackground()Lp2/O;

    move-result-object v2

    const-class v0, LS1/e;

    invoke-static {v0}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    const/4 v3, 0x1

    new-array v5, v3, [Lkotlin/reflect/KClass;

    const/4 v3, 0x0

    aput-object v0, v5, v3

    new-instance v10, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a$a;

    iget-object v0, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a;->e:Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;

    invoke-direct {v10, v0}, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a$a;-><init>(Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;)V

    const/16 v11, 0xf0

    const/4 v12, 0x0

    const-wide/16 v3, 0x3e8

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v1 .. v12}, Lp2/g;->b(Lp2/e;Lp2/O;J[Lkotlin/reflect/KClass;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LB6/a;ILjava/lang/Object;)Ljava/lang/Object;

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a;->e:Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;

    iget-object v1, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a;->i:Lkotlin/jvm/functions/Function1;

    iget-object v2, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a;->j:Landroid/view/View;

    new-instance v3, LC1/f;

    invoke-direct {v3, v1, v2}, LC1/f;-><init>(Lkotlin/jvm/functions/Function1;Landroid/view/View;)V

    invoke-virtual {v0, v3}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method
