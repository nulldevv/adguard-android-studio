.class public final Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;
.super LN4/E;
.source "DnsServersListFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/E<",
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\u0008\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u000e\u001a\u0004\u0008\u0014\u0010\u0010R\u0017\u0010\u0008\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u000e\u001a\u0004\u0008\u0016\u0010\u0010R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0017\u001a\u0004\u0008\u0015\u0010\u0018\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;",
        "LN4/E;",
        "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;",
        "",
        "selected",
        "LC5/a;",
        "selectedHolder",
        "integrationOrOutboundProxyEnabled",
        "warningIsShown",
        "LX4/a;",
        "colorStrategy",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;ZLC5/a;ZZLX4/a;)V",
        "g",
        "Z",
        "getSelected",
        "()Z",
        "h",
        "LC5/a;",
        "i",
        "k",
        "j",
        "getWarningIsShown",
        "LX4/a;",
        "()LX4/a;",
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
.field public final g:Z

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

.field public final j:Z

.field public final k:LX4/a;

.field public final synthetic l:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;ZLC5/a;ZZLX4/a;)V
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "LC5/a<",
            "Ljava/lang/Boolean;",
            ">;ZZ",
            "LX4/a;",
            ")V"
        }
    .end annotation

    .line 1
    move-object v9, p0

    .line 2
    move-object/from16 v10, p3

    .line 3
    .line 4
    move/from16 v11, p4

    .line 5
    .line 6
    move-object/from16 v12, p6

    .line 7
    .line 8
    const-string v0, "selectedHolder"

    .line 9
    .line 10
    invoke-static {v10, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    const-string v0, "colorStrategy"

    .line 14
    .line 15
    invoke-static {v12, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    move-object/from16 v5, p1

    .line 19
    .line 20
    iput-object v5, v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;->l:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;

    .line 21
    .line 22
    sget v7, Le/g;->e3:I

    .line 23
    .line 24
    new-instance v8, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b$a;

    .line 25
    .line 26
    move-object v0, v8

    .line 27
    move/from16 v1, p2

    .line 28
    .line 29
    move/from16 v2, p4

    .line 30
    .line 31
    move-object/from16 v3, p6

    .line 32
    .line 33
    move-object/from16 v4, p3

    .line 34
    .line 35
    move/from16 v6, p5

    .line 36
    .line 37
    invoke-direct/range {v0 .. v6}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b$a;-><init>(ZZLX4/a;LC5/a;Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;Z)V

    .line 38
    .line 39
    .line 40
    sget-object v4, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b$b;->e:Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b$b;

    .line 41
    .line 42
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b$c;

    .line 43
    .line 44
    invoke-direct {v5, v10, v11, v12}, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b$c;-><init>(LC5/a;ZLX4/a;)V

    .line 45
    .line 46
    .line 47
    const/16 v13, 0x24

    .line 48
    .line 49
    const/4 v14, 0x0

    .line 50
    const/4 v3, 0x0

    .line 51
    const/4 v6, 0x0

    .line 52
    move-object v0, p0

    .line 53
    move v1, v7

    .line 54
    move-object v2, v8

    .line 55
    move v7, v13

    .line 56
    move-object v8, v14

    .line 57
    invoke-direct/range {v0 .. v8}, LN4/E;-><init>(ILt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 58
    .line 59
    .line 60
    move/from16 v0, p2

    .line 61
    .line 62
    iput-boolean v0, v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;->g:Z

    .line 63
    .line 64
    iput-object v10, v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;->h:LC5/a;

    .line 65
    .line 66
    iput-boolean v11, v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;->i:Z

    .line 67
    .line 68
    move/from16 v0, p5

    .line 69
    .line 70
    iput-boolean v0, v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;->j:Z

    .line 71
    .line 72
    iput-object v12, v9, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;->k:LX4/a;

    .line 73
    .line 74
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;)LC5/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;->h:LC5/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final j()LX4/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;->k:LX4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;->i:Z

    .line 2
    .line 3
    return v0
.end method
