.class public final Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$y;
.super Lkotlin/jvm/internal/r;
.source "DeveloperToolsFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->N(LI2/s$b;)Ljava/util/List;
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$y;->e:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$y;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$y;->e:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;

    new-instance v1, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$y$a;

    iget-object v2, p0, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$y;->e:Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;

    invoke-static {v2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;->G(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;)LI2/s;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$y$a;-><init>(Ljava/lang/Object;)V

    const/16 v2, 0x776

    invoke-static {v0, v0, v2, v1}, Lb2/x;->n(Lb2/w;Landroidx/fragment/app/Fragment;ILt7/a;)V

    return-void
.end method
