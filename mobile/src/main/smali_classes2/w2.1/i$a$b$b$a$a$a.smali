.class public final Lw2/i$a$b$b$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "RelatedToLicenseExtensions.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lw2/i$a$b$b$a$a;->invoke()V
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
.field public final synthetic e:Landroid/app/Activity;

.field public final synthetic i:Ly4/p;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Ly4/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw2/i$a$b$b$a$a$a;->e:Landroid/app/Activity;

    .line 2
    .line 3
    iput-object p2, p0, Lw2/i$a$b$b$a$a$a;->i:Ly4/p;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw2/i$a$b$b$a$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    sget-object v0, Lg5/k;->a:Lg5/k;

    .line 3
    iget-object v1, p0, Lw2/i$a$b$b$a$a$a;->e:Landroid/app/Activity;

    .line 4
    sget v2, Le/f;->f5:I

    filled-new-array {v2}, [I

    move-result-object v3

    .line 5
    sget v4, Le/f;->w5:I

    const/16 v6, 0x10

    const/4 v7, 0x0

    .line 6
    const-class v2, Lcom/adguard/android/ui/activity/MainActivity;

    const/4 v5, 0x0

    invoke-static/range {v0 .. v7}, Lg5/k;->B(Lg5/k;Landroid/content/Context;Ljava/lang/Class;[IILandroid/os/Bundle;ILjava/lang/Object;)V

    .line 7
    iget-object v0, p0, Lw2/i$a$b$b$a$a$a;->i:Ly4/p;

    invoke-interface {v0}, Ly4/d;->dismiss()V

    return-void
.end method
