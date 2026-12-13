.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;
.super LN4/q;
.source "DnsFiltersFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/q<",
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;",
        "LN4/q;",
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;",
        "Lo1/b;",
        "filterWithMeta",
        "LX4/a;",
        "colorStrategy",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lo1/b;LX4/a;)V",
        "g",
        "Lo1/b;",
        "j",
        "()Lo1/b;",
        "h",
        "LX4/a;",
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
.field public final g:Lo1/b;

.field public final h:LX4/a;

.field public final synthetic i:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lo1/b;LX4/a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo1/b;",
            "LX4/a;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "filterWithMeta"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "colorStrategy"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;->i:Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;

    .line 12
    .line 13
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;

    .line 14
    .line 15
    invoke-direct {v2, p1, p2, p3}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$a;-><init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lo1/b;LX4/a;)V

    .line 16
    .line 17
    .line 18
    new-instance v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$b;

    .line 19
    .line 20
    invoke-direct {v4, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$b;-><init>(Lo1/b;)V

    .line 21
    .line 22
    .line 23
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$c;

    .line 24
    .line 25
    invoke-direct {v5, p2, p3}, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c$c;-><init>(Lo1/b;LX4/a;)V

    .line 26
    .line 27
    .line 28
    const/16 v7, 0x12

    .line 29
    .line 30
    const/4 v8, 0x0

    .line 31
    const/4 v3, 0x0

    .line 32
    const/4 v6, 0x0

    .line 33
    move-object v1, p0

    .line 34
    invoke-direct/range {v1 .. v8}, LN4/q;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 35
    .line 36
    .line 37
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;->g:Lo1/b;

    .line 38
    .line 39
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;->h:LX4/a;

    .line 40
    .line 41
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;)LX4/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;->h:LX4/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final j()Lo1/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;->g:Lo1/b;

    .line 2
    .line 3
    return-object v0
.end method
