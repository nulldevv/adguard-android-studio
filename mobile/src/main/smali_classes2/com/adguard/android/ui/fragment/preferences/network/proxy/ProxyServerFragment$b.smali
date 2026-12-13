.class public final Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;
.super LN4/y;
.source "ProxyServerFragment.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LN4/y<",
        "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0008\u0082\u0004\u0018\u00002\u000c\u0012\u0008\u0012\u00060\u0000R\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012R\u0017\u0010\u0008\u001a\u00020\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u0014\u001a\u0004\u0008\u0013\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;",
        "LN4/y;",
        "Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;",
        "LI0/c;",
        "proxy",
        "",
        "selected",
        "LX4/a;",
        "colorStrategy",
        "<init>",
        "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LI0/c;ZLX4/a;)V",
        "g",
        "LI0/c;",
        "j",
        "()LI0/c;",
        "h",
        "Z",
        "k",
        "()Z",
        "i",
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
.field public final g:LI0/c;

.field public final h:Z

.field public final i:LX4/a;

.field public final synthetic j:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;


# direct methods
.method public constructor <init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LI0/c;ZLX4/a;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LI0/c;",
            "Z",
            "LX4/a;",
            ")V"
        }
    .end annotation

    .line 1
    const-string v0, "proxy"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "colorStrategy"

    .line 7
    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iput-object p1, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;->j:Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;

    .line 12
    .line 13
    new-instance v2, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b$a;

    .line 14
    .line 15
    invoke-direct {v2, p2, p1, p4, p3}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b$a;-><init>(LI0/c;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;LX4/a;Z)V

    .line 16
    .line 17
    .line 18
    new-instance v4, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b$b;

    .line 19
    .line 20
    invoke-direct {v4, p2}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b$b;-><init>(LI0/c;)V

    .line 21
    .line 22
    .line 23
    new-instance v5, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b$c;

    .line 24
    .line 25
    invoke-direct {v5, p3, p4}, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b$c;-><init>(ZLX4/a;)V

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
    invoke-direct/range {v1 .. v8}, LN4/y;-><init>(Lt7/o;Lt7/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZILkotlin/jvm/internal/h;)V

    .line 35
    .line 36
    .line 37
    iput-object p2, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;->g:LI0/c;

    .line 38
    .line 39
    iput-boolean p3, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;->h:Z

    .line 40
    .line 41
    iput-object p4, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;->i:LX4/a;

    .line 42
    .line 43
    return-void
.end method


# virtual methods
.method public final i()LX4/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;->i:LX4/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final j()LI0/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;->g:LI0/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$b;->h:Z

    .line 2
    .line 3
    return v0
.end method
