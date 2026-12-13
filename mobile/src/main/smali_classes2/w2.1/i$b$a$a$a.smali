.class public final Lw2/i$b$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToLicenseExtensions.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw2/i$b$a$a;->b(LE4/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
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
.field public final synthetic e:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "LN0/c;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Ly4/p;

.field public final synthetic j:I

.field public final synthetic k:Landroid/app/Activity;

.field public final synthetic l:Lz/e;


# direct methods
.method public constructor <init>(Lt7/a;Ly4/p;ILandroid/app/Activity;Lz/e;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lt7/a<",
            "+",
            "LN0/c;",
            ">;",
            "Ly4/p;",
            "I",
            "Landroid/app/Activity;",
            "Lz/e;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lw2/i$b$a$a$a;->e:Lt7/a;

    .line 2
    .line 3
    iput-object p2, p0, Lw2/i$b$a$a$a;->i:Ly4/p;

    .line 4
    .line 5
    iput p3, p0, Lw2/i$b$a$a$a;->j:I

    .line 6
    .line 7
    iput-object p4, p0, Lw2/i$b$a$a$a;->k:Landroid/app/Activity;

    .line 8
    .line 9
    iput-object p5, p0, Lw2/i$b$a$a$a;->l:Lz/e;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw2/i$b$a$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 11

    .line 2
    iget-object v0, p0, Lw2/i$b$a$a$a;->e:Lt7/a;

    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LN0/c;

    .line 3
    sget-object v1, LN0/c$a;->a:LN0/c$a;

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, p0, Lw2/i$b$a$a$a;->i:Ly4/p;

    iget v1, p0, Lw2/i$b$a$a$a;->j:I

    invoke-interface {v0, v1}, Ly4/p;->e(I)V

    goto :goto_0

    .line 4
    :cond_0
    instance-of v1, v0, LN0/c$b;

    if-eqz v1, :cond_1

    .line 5
    sget-object v2, Lg5/k;->a:Lg5/k;

    iget-object v3, p0, Lw2/i$b$a$a$a;->k:Landroid/app/Activity;

    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    iget-object v1, p0, Lw2/i$b$a$a$a;->l:Lz/e;

    .line 6
    check-cast v0, LN0/c$b;

    invoke-virtual {v0}, LN0/c$b;->a()Lw2/b;

    move-result-object v0

    const-string v4, "LICENSE_OR_TRIAL_SUCCESS_ACTIVATION_STRATEGY_KEY"

    invoke-virtual {v5, v4, v0}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 7
    invoke-static {v5, v1}, Lx3/c;->i(Landroid/os/Bundle;LJ3/k;)Landroid/os/Bundle;

    .line 8
    sget-object v0, Le7/E;->a:Le7/E;

    const/16 v9, 0x38

    const/4 v10, 0x0

    .line 9
    const-class v4, Lcom/adguard/android/ui/activity/LicenseOrTrialSuccessActivationActivity;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v2 .. v10}, Lg5/k;->x(Lg5/k;Landroid/content/Context;Ljava/lang/Class;Landroid/os/Bundle;Landroid/content/Intent;Landroid/net/Uri;IILjava/lang/Object;)V

    .line 10
    iget-object v0, p0, Lw2/i$b$a$a$a;->i:Ly4/p;

    invoke-interface {v0}, Ly4/d;->dismiss()V

    :cond_1
    :goto_0
    return-void
.end method
