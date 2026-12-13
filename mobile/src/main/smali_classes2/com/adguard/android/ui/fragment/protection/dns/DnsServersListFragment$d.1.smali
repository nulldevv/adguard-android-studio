.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;
.super LN4/E;
.source "DnsServersListFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/E<",
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010\"\u0004\u0008\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014R\u0017\u0010\u0008\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;",
        "LN4/E;",
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;",
        "LI3/b;",
        "server",
        "LC5/a;",
        "",
        "selectedHolder",
        "warningIsShown",
        "LX4/a;",
        "colorStrategy",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LI3/b;LC5/a;ZLX4/a;)V",
        "g",
        "LI3/b;",
        "k",
        "()LI3/b;",
        "setServer",
        "(LI3/b;)V",
        "h",
        "LC5/a;",
        "i",
        "Z",
        "getWarningIsShown",
        "()Z",
        "j",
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
.field public g:LI3/b;

.field public final h:LC5/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final i:Z

.field public final j:LX4/a;

.field public final synthetic k:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LI3/b;LC5/a;ZLX4/a;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI3/b;",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;Z",
            "LX4/a;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "server"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "selectedHolder"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "colorStrategy"

    .line 12
    .line 13
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;->k:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    .line 17
    .line 18
    sget v2, Le/g;->b3:I

    .line 19
    .line 20
    new-instance v0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d$a;

    .line 21
    .line 22
    move-object v3, v0

    .line 23
    move-object v4, p2

    .line 24
    move-object v5, p3

    .line 25
    move-object v6, p5

    .line 26
    move-object v7, p1

    .line 27
    move v8, p4

    .line 28
    invoke-direct/range {v3 .. v8}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d$a;-><init>(LI3/b;LC5/a;LX4/a;Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Z)V

    .line 29
    .line 30
    .line 31
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d$b;

    .line 32
    .line 33
    invoke-direct {v5, p2}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d$b;-><init>(LI3/b;)V

    .line 34
    .line 35
    .line 36
    new-instance v6, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d$c;

    .line 37
    .line 38
    invoke-direct {v6, p2, p3, p5}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d$c;-><init>(LI3/b;LC5/a;LX4/a;)V

    .line 39
    .line 40
    .line 41
    const/16 v8, 0x24

    .line 42
    .line 43
    const/4 v9, 0x0

    .line 44
    const/4 v4, 0x0

    .line 45
    const/4 v7, 0x0

    .line 46
    move-object v1, p0

    .line 47
    invoke-direct/range {v1 .. v9}, LN4/E;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 48
    .line 49
    .line 50
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;->g:LI3/b;

    .line 51
    .line 52
    iput-object p3, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;->h:LC5/a;

    .line 53
    .line 54
    iput-boolean p4, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;->i:Z

    .line 55
    .line 56
    iput-object p5, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;->j:LX4/a;

    .line 57
    .line 58
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;)LX4/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;->j:LX4/a;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;)LC5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;->h:LC5/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final k()LI3/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;->g:LI3/b;

    .line 2
    .line 3
    return-object v0
.end method
