.class public final Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d$a;
.super Lkotlin/jvm/internal/r;
.source "ImportSettingsByLinkFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d;->invoke()V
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
.field public final synthetic e:Z

.field public final synthetic i:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;


# direct methods
.method public constructor <init>(ZLcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d$a;->e:Z

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d$a;->i:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 1

    .line 2
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d$a;->e:Z

    if-eqz v0, :cond_1

    .line 3
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d$a;->i:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->G(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)Landroid/widget/Button;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, "button"

    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    const/4 v0, 0x0

    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->performClick()Z

    goto :goto_0

    .line 4
    :cond_1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment$d$a;->i:Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;

    invoke-static {v0}, Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;->Q(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)V

    :goto_0
    return-void
.end method
