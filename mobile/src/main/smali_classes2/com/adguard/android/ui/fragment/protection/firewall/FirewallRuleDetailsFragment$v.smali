.class public final Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;
.super LN4/x;
.source "FirewallRuleDetailsFragment.kt"

# interfaces
.implements Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "v"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/x<",
        "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;",
        ">;",
        "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$q;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;",
        "LN4/x;",
        "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;",
        "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$q;",
        "",
        "uid",
        "",
        "value",
        "LI2/E$c;",
        "configuration",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;IZLI2/E$c;)V",
        "g",
        "I",
        "k",
        "()I",
        "h",
        "Z",
        "i",
        "LI2/E$c;",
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

.field public final h:Z

.field public final i:LI2/E$c;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;IZLI2/E$c;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IZ",
            "LI2/E$c;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;->j:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;

    .line 7
    .line 8
    new-instance v2, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v$a;

    .line 9
    .line 10
    invoke-direct {v2, p1, p4, p3, p2}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v$a;-><init>(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;LI2/E$c;ZI)V

    .line 11
    .line 12
    .line 13
    sget-object v4, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v$b;->e:Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v$b;

    .line 14
    .line 15
    new-instance v5, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v$c;

    .line 16
    .line 17
    invoke-direct {v5, p3, p4}, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v$c;-><init>(ZLI2/E$c;)V

    .line 18
    .line 19
    .line 20
    const/16 v7, 0x12

    .line 21
    .line 22
    const/4 v8, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v6, 0x0

    .line 25
    move-object v1, p0

    .line 26
    invoke-direct/range {v1 .. v8}, LN4/x;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 27
    .line 28
    .line 29
    iput p2, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;->g:I

    .line 30
    .line 31
    iput-boolean p3, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;->h:Z

    .line 32
    .line 33
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;->i:LI2/E$c;

    .line 34
    .line 35
    return-void
.end method

.method public static final synthetic i(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;)LI2/E$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;->i:LI2/E$c;

    .line 2
    .line 3
    return-object p0
.end method

.method public static final synthetic j(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;->h:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public final k()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;->g:I

    .line 2
    .line 3
    return v0
.end method
