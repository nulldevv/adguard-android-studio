.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$j;
.super Lkotlin/jvm/internal/r;
.source "DnsProviderDetailsFragment.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;->I(Landroid/view/View;LC5/b;)V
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
.field public final synthetic e:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;

.field public final synthetic i:LC5/b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/b<",
            "LL2/e$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;LC5/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;",
            "LC5/b<",
            "LL2/e$b;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$j;->i:LC5/b;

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
    invoke-virtual {p0}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$j;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$j;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;

    .line 3
    sget v1, Le/f;->f5:I

    .line 4
    sget v2, Le/f;->H4:I

    .line 5
    sget v3, Le/f;->e5:I

    .line 6
    sget v4, Le/f;->l5:I

    .line 7
    sget v5, Le/f;->m5:I

    filled-new-array {v1, v2, v3, v4, v5}, [I

    move-result-object v1

    .line 8
    sget v2, Le/f;->D4:I

    .line 9
    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    iget-object v4, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment$j;->i:LC5/b;

    .line 10
    invoke-virtual {v4}, LC5/b;->a()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LL2/e$b;

    if-eqz v4, :cond_0

    invoke-virtual {v4}, LL2/e$b;->j()LI0/c;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v4}, LI0/c;->e()Ljava/lang/Integer;

    move-result-object v4

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    .line 11
    const-string v5, "current_proxy_id"

    invoke-virtual {v3, v5, v4}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 12
    :cond_0
    sget-object v4, Le7/E;->a:Le7/E;

    .line 13
    invoke-static {v0, v1, v2, v3}, Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;->A(Lcom/adguard/android/ui/fragment/protection/dns/DnsProviderDetailsFragment;[IILandroid/os/Bundle;)V

    return-void
.end method
