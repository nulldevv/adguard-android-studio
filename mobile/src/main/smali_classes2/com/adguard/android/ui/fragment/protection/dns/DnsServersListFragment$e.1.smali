.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;
.super LN4/S;
.source "DnsServersListFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/S<",
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u0011\u0012\u0008\u0008\u0001\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;",
        "LN4/S;",
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;",
        "",
        "titleId",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;I)V",
        "g",
        "I",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final g:I

.field public final synthetic h:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;I)V
    .locals 9
    .param p1    # Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;
        .annotation build Landroidx/annotation/StringRes;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;->h:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    .line 2
    .line 3
    sget v1, Le/g;->f3:I

    .line 4
    .line 5
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e$a;

    .line 6
    .line 7
    invoke-direct {v2, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e$a;-><init>(I)V

    .line 8
    .line 9
    .line 10
    sget-object v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e$b;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e$b;

    .line 11
    .line 12
    sget-object v5, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e$c;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e$c;

    .line 13
    .line 14
    const/16 v7, 0x24

    .line 15
    .line 16
    const/4 v8, 0x0

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v6, 0x0

    .line 19
    move-object v0, p0

    .line 20
    invoke-direct/range {v0 .. v8}, LN4/S;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 21
    .line 22
    .line 23
    iput p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;->g:I

    .line 24
    .line 25
    return-void
.end method
