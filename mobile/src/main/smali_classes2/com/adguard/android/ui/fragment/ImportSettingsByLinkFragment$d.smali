.class public final Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d;
.super Lkotlin/jvm/internal/r;
.source "ImportSettingsByLinkFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->onActivityResult(IILandroid/content/Intent;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->J(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)LI2/L;

    move-result-object v0

    invoke-virtual {v0}, LI2/L;->f()Z

    move-result v0

    .line 3
    iget-object v1, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    invoke-static {v1}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->I(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)Lm3/N;

    move-result-object v1

    invoke-interface {v1}, Lm3/N;->a()Lm3/L;

    move-result-object v1

    new-instance v2, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d$a;

    iget-object v3, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d;->e:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    invoke-direct {v2, v0, v3}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d$a;-><init>(ZLcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)V

    invoke-static {v1, v2}, Lm3/M;->a(Lm3/L;Lt7/a;)V

    return-void
.end method
