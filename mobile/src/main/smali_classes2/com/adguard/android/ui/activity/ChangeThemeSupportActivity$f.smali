.class public final Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f;
.super Lkotlin/jvm/internal/r;
.source "ChangeThemeSupportActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;->t(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/view/View;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroid/view/View;",
        "it",
        "Le7/E;",
        "a",
        "(Landroid/view/View;)V"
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
            "Le7/E;",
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
            "Le7/E;",
            ">;",
            "Landroid/view/View;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f;->e:Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f;->i:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f;->j:Landroid/view/View;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;)V
    .locals 4

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f;->e:Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;

    .line 7
    .line 8
    invoke-static {p1}, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;->o(Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;)Lm3/N;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-interface {p1}, Lm3/N;->getBackground()Lm3/P;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    new-instance v0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a;

    .line 17
    .line 18
    iget-object v1, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f;->e:Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f;->i:Lkotlin/jvm/functions/Function1;

    .line 21
    .line 22
    iget-object v3, p0, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f;->j:Landroid/view/View;

    .line 23
    .line 24
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f$a;-><init>(Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p1, v0}, Lm3/P;->d(Lt7/a;)V

    .line 28
    .line 29
    .line 30
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/ChangeThemeSupportActivity$f;->a(Landroid/view/View;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
