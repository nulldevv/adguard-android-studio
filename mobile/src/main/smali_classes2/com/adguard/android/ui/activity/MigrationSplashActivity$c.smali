.class public final Lcom/adguard/android/ui/activity/MigrationSplashActivity$c;
.super Lkotlin/jvm/internal/r;
.source "MigrationSplashActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/activity/MigrationSplashActivity;->C(LJ5/b;)LJ5/b;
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
        "Le7/E;",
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
        "Le7/E;",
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
.field public final synthetic e:Lcom/adguard/android/ui/activity/MigrationSplashActivity;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/activity/MigrationSplashActivity$c;->e:Lcom/adguard/android/ui/activity/MigrationSplashActivity;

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
    invoke-virtual {p0, p1}, Lcom/adguard/android/ui/activity/MigrationSplashActivity$c;->invoke(Ljava/lang/Object;)V

    sget-object p1, Le7/E;->a:Le7/E;

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;)V
    .locals 11

    const/4 v0, 0x1

    const/4 v1, 0x0

    const-string v2, "it"

    invoke-static {p1, v2}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/adguard/android/ui/activity/MigrationSplashActivity$c;->e:Lcom/adguard/android/ui/activity/MigrationSplashActivity;

    invoke-static {p1}, Lcom/adguard/android/ui/activity/MigrationSplashActivity;->u(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)Landroid/widget/ImageView;

    move-result-object p1

    if-eqz p1, :cond_0

    sget v2, Le/e;->V:I

    invoke-virtual {p1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 3
    :cond_0
    iget-object p1, p0, Lcom/adguard/android/ui/activity/MigrationSplashActivity$c;->e:Lcom/adguard/android/ui/activity/MigrationSplashActivity;

    invoke-static {p1}, Lcom/adguard/android/ui/activity/MigrationSplashActivity;->A(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)Landroid/widget/TextView;

    move-result-object p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v2, p0, Lcom/adguard/android/ui/activity/MigrationSplashActivity$c;->e:Lcom/adguard/android/ui/activity/MigrationSplashActivity;

    sget v3, Le/l;->Qf:I

    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 4
    :goto_0
    iget-object p1, p0, Lcom/adguard/android/ui/activity/MigrationSplashActivity$c;->e:Lcom/adguard/android/ui/activity/MigrationSplashActivity;

    sget v2, Le/b;->E:I

    invoke-static {p1, v2}, Ly3/c;->a(Landroid/content/Context;I)I

    move-result p1

    invoke-static {p1, v1}, Ly3/c;->c(IZ)Ljava/lang/String;

    move-result-object p1

    .line 5
    iget-object v2, p0, Lcom/adguard/android/ui/activity/MigrationSplashActivity$c;->e:Lcom/adguard/android/ui/activity/MigrationSplashActivity;

    invoke-static {v2}, Lcom/adguard/android/ui/activity/MigrationSplashActivity;->z(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)Landroid/widget/TextView;

    move-result-object v2

    if-nez v2, :cond_2

    goto :goto_2

    :cond_2
    iget-object v3, p0, Lcom/adguard/android/ui/activity/MigrationSplashActivity$c;->e:Lcom/adguard/android/ui/activity/MigrationSplashActivity;

    sget v4, Le/l;->Pf:I

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    if-nez v4, :cond_3

    const/4 p1, 0x0

    goto :goto_1

    .line 6
    :cond_3
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v3, v4, p1}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const/16 v3, 0x3f

    invoke-static {p1, v3}, Landroidx/core/text/HtmlCompat;->fromHtml(Ljava/lang/String;I)Landroid/text/Spanned;

    move-result-object p1

    .line 7
    :goto_1
    invoke-virtual {v2, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 8
    :goto_2
    sget-object v3, Lh5/a;->a:Lh5/a;

    .line 9
    iget-object p1, p0, Lcom/adguard/android/ui/activity/MigrationSplashActivity$c;->e:Lcom/adguard/android/ui/activity/MigrationSplashActivity;

    invoke-static {p1}, Lcom/adguard/android/ui/activity/MigrationSplashActivity;->x(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)Landroid/widget/ProgressBar;

    move-result-object p1

    new-array v4, v0, [Landroid/view/View;

    aput-object p1, v4, v1

    .line 10
    iget-object p1, p0, Lcom/adguard/android/ui/activity/MigrationSplashActivity$c;->e:Lcom/adguard/android/ui/activity/MigrationSplashActivity;

    invoke-static {p1}, Lcom/adguard/android/ui/activity/MigrationSplashActivity;->w(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)Landroid/widget/Button;

    move-result-object p1

    new-array v6, v0, [Landroid/view/View;

    aput-object p1, v6, v1

    .line 11
    new-instance v8, Lcom/adguard/android/ui/activity/MigrationSplashActivity$c$a;

    iget-object p1, p0, Lcom/adguard/android/ui/activity/MigrationSplashActivity$c;->e:Lcom/adguard/android/ui/activity/MigrationSplashActivity;

    invoke-direct {v8, p1}, Lcom/adguard/android/ui/activity/MigrationSplashActivity$c$a;-><init>(Lcom/adguard/android/ui/activity/MigrationSplashActivity;)V

    const/16 v9, 0xa

    const/4 v10, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    invoke-static/range {v3 .. v10}, Lh5/a;->r(Lh5/a;[Landroid/view/View;Z[Landroid/view/View;ZLt7/a;ILjava/lang/Object;)Landroid/animation/Animator;

    return-void
.end method
