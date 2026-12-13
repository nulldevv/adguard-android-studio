.class public final Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$h$a$a;
.super Lkotlin/jvm/internal/r;
.source "AppDetailsFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$h$a;->a(LL4/c;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;

.field public final synthetic i:LI2/i$e$b;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;LI2/i$e$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$h$a$a;->e:Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$h$a$a;->i:LI2/i$e$b;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$h$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$h$a$a;->e:Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;

    .line 3
    sget v1, Le/f;->q5:I

    filled-new-array {v1}, [I

    move-result-object v1

    .line 4
    sget v2, Le/f;->j4:I

    .line 5
    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    iget-object v4, p0, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment$h$a$a;->i:LI2/i$e$b;

    const-string v5, "package_name"

    invoke-virtual {v4}, LI2/i$e$b;->n()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v5, v4}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v4, Le7/E;->a:Le7/E;

    .line 6
    invoke-static {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;->J(Lcom/adguard/android/ui/fragment/preferences/AppDetailsFragment;[IILandroid/os/Bundle;)V

    return-void
.end method
