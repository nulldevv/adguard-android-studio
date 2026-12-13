.class public final Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$d;
.super Lkotlin/jvm/internal/r;
.source "TvMigrationSplashActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;->w(LF4/b;)LF4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Object;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "it",
        "Lm6/E;",
        "invoke",
        "(Ljava/lang/Object;)V",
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
.field public final synthetic e:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$d;->e:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$d;->invoke(Ljava/lang/Object;)V

    sget-object p1, Lm6/E;->a:Lm6/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 10

    const/4 v0, 0x0

    const/4 v1, 0x1

    const-string v2, "it"

    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$d;->e:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    invoke-static {p1}, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;->o(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)Landroid/widget/ImageView;

    move-result-object p1

    if-eqz p1, :cond_0

    sget v2, Le/d;->o:I

    invoke-virtual {p1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 3
    :cond_0
    iget-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$d;->e:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    invoke-static {p1}, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;->t(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)Landroid/widget/TextView;

    move-result-object p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v2, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$d;->e:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    sget v3, Le/j;->D2:I

    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    :goto_0
    iget-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$d;->e:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    invoke-static {p1}, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;->s(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)Landroid/widget/TextView;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    iget-object v2, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$d;->e:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    sget v3, Le/j;->C2:I

    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 5
    :goto_1
    iget-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$d;->e:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    invoke-static {p1}, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;->q(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    move-result-object p1

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;->d()V

    .line 6
    :cond_3
    sget-object v2, Ld4/a;->a:Ld4/a;

    .line 7
    iget-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$d;->e:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    invoke-static {p1}, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;->n(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)Landroid/widget/Button;

    move-result-object p1

    new-array v3, v1, [Landroid/view/View;

    aput-object p1, v3, v0

    .line 8
    iget-object p1, p0, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity$d;->e:Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;

    invoke-static {p1}, Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;->q(Lcom/adguard/android/ui/activity/tv/TvMigrationSplashActivity;)Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;

    move-result-object p1

    new-array v5, v1, [Landroid/view/View;

    aput-object p1, v5, v0

    const/16 v8, 0x1a

    const/4 v9, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    .line 9
    invoke-static/range {v2 .. v9}, Ld4/a;->p(Ld4/a;[Landroid/view/View;Z[Landroid/view/View;ZLB6/a;ILjava/lang/Object;)Landroid/animation/Animator;

    return-void
.end method
