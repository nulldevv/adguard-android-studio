.class public final LT0/b;
.super Ljava/lang/Object;
.source "NetworkRule.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT0/b$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0013\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001:\u0001\u0012B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00112\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008\u001f\u0010!R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010#\u001a\u0004\u0008\"\u0010$R$\u0010\n\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010&\u001a\u0004\u0008\'\u0010(\"\u0004\u0008)\u0010*\u00a8\u0006+"
    }
    d2 = {
        "LT0/b;",
        "",
        "LT0/b$a;",
        "action",
        "Lcom/adguard/corelibs/network/Protocol;",
        "protocol",
        "",
        "destinationAddress",
        "Lz1/o;",
        "destinationPortRange",
        "redirectAddress",
        "",
        "redirectPort",
        "<init>",
        "(LT0/b$a;Lcom/adguard/corelibs/network/Protocol;Ljava/lang/String;Lz1/o;Ljava/lang/String;I)V",
        "remoteHost",
        "remotePort",
        "",
        "a",
        "(Ljava/lang/String;ILcom/adguard/corelibs/network/Protocol;)Z",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "LT0/b$a;",
        "b",
        "()LT0/b$a;",
        "Lcom/adguard/corelibs/network/Protocol;",
        "e",
        "()Lcom/adguard/corelibs/network/Protocol;",
        "c",
        "Ljava/lang/String;",
        "()Ljava/lang/String;",
        "d",
        "Lz1/o;",
        "()Lz1/o;",
        "Ljava/net/InetSocketAddress;",
        "Ljava/net/InetSocketAddress;",
        "f",
        "()Ljava/net/InetSocketAddress;",
        "setRedirectAddress",
        "(Ljava/net/InetSocketAddress;)V",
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
.field public final a:LT0/b$a;

.field public final b:Lcom/adguard/corelibs/network/Protocol;

.field public final c:Ljava/lang/String;

.field public final d:Lz1/o;

.field public e:Ljava/net/InetSocketAddress;


# direct methods
.method public constructor <init>(LT0/b$a;Lcom/adguard/corelibs/network/Protocol;Ljava/lang/String;Lz1/o;Ljava/lang/String;I)V
    .locals 1

    .line 1
    const-string v0, "action"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "protocol"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "destinationPortRange"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LT0/b;->a:LT0/b$a;

    .line 20
    .line 21
    iput-object p2, p0, LT0/b;->b:Lcom/adguard/corelibs/network/Protocol;

    .line 22
    .line 23
    iput-object p3, p0, LT0/b;->c:Ljava/lang/String;

    .line 24
    .line 25
    iput-object p4, p0, LT0/b;->d:Lz1/o;

    .line 26
    .line 27
    if-eqz p5, :cond_0

    .line 28
    .line 29
    if-lez p6, :cond_0

    .line 30
    .line 31
    new-instance p1, Ljava/net/InetSocketAddress;

    .line 32
    .line 33
    invoke-direct {p1, p5, p6}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    .line 34
    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 p1, 0x0

    .line 38
    :goto_0
    iput-object p1, p0, LT0/b;->e:Ljava/net/InetSocketAddress;

    .line 39
    .line 40
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;ILcom/adguard/corelibs/network/Protocol;)Z
    .locals 1

    .line 1
    const-string v0, "remoteHost"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "protocol"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LT0/b;->c:Ljava/lang/String;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-static {v0, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_1

    .line 20
    .line 21
    :cond_0
    iget-object p1, p0, LT0/b;->d:Lz1/o;

    .line 22
    .line 23
    invoke-virtual {p1, p2}, Lz1/o;->a(I)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, LT0/b;->b:Lcom/adguard/corelibs/network/Protocol;

    .line 30
    .line 31
    if-ne p1, p3, :cond_1

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 p1, 0x0

    .line 36
    :goto_0
    return p1
.end method

.method public final b()LT0/b$a;
    .locals 1

    .line 1
    iget-object v0, p0, LT0/b;->a:LT0/b$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LT0/b;->c:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final d()Lz1/o;
    .locals 1

    .line 1
    iget-object v0, p0, LT0/b;->d:Lz1/o;

    .line 2
    .line 3
    return-object v0
.end method

.method public final e()Lcom/adguard/corelibs/network/Protocol;
    .locals 1

    .line 1
    iget-object v0, p0, LT0/b;->b:Lcom/adguard/corelibs/network/Protocol;

    .line 2
    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, LT0/b;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 9
    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, LT0/b;->a:LT0/b$a;

    .line 12
    .line 13
    check-cast p1, LT0/b;

    .line 14
    .line 15
    iget-object v3, p1, LT0/b;->a:LT0/b$a;

    .line 16
    .line 17
    if-eq v1, v3, :cond_2

    .line 18
    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, LT0/b;->b:Lcom/adguard/corelibs/network/Protocol;

    .line 21
    .line 22
    iget-object v3, p1, LT0/b;->b:Lcom/adguard/corelibs/network/Protocol;

    .line 23
    .line 24
    if-eq v1, v3, :cond_3

    .line 25
    .line 26
    return v2

    .line 27
    :cond_3
    iget-object v1, p0, LT0/b;->c:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v3, p1, LT0/b;->c:Ljava/lang/String;

    .line 30
    .line 31
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-nez v1, :cond_4

    .line 36
    .line 37
    return v2

    .line 38
    :cond_4
    iget-object v1, p0, LT0/b;->d:Lz1/o;

    .line 39
    .line 40
    iget-object v3, p1, LT0/b;->d:Lz1/o;

    .line 41
    .line 42
    invoke-static {v1, v3}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    if-nez v1, :cond_5

    .line 47
    .line 48
    return v2

    .line 49
    :cond_5
    iget-object v1, p0, LT0/b;->e:Ljava/net/InetSocketAddress;

    .line 50
    .line 51
    iget-object p1, p1, LT0/b;->e:Ljava/net/InetSocketAddress;

    .line 52
    .line 53
    invoke-static {v1, p1}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-nez p1, :cond_6

    .line 58
    .line 59
    return v2

    .line 60
    :cond_6
    return v0
.end method

.method public final f()Ljava/net/InetSocketAddress;
    .locals 1

    .line 1
    iget-object v0, p0, LT0/b;->e:Ljava/net/InetSocketAddress;

    .line 2
    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, LT0/b;->a:LT0/b$a;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    .line 9
    iget-object v1, p0, LT0/b;->b:Lcom/adguard/corelibs/network/Protocol;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    add-int/2addr v0, v1

    .line 16
    mul-int/lit8 v0, v0, 0x1f

    .line 17
    .line 18
    iget-object v1, p0, LT0/b;->c:Ljava/lang/String;

    .line 19
    .line 20
    const/4 v2, 0x0

    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move v1, v2

    .line 29
    :goto_0
    add-int/2addr v0, v1

    .line 30
    mul-int/lit8 v0, v0, 0x1f

    .line 31
    .line 32
    iget-object v1, p0, LT0/b;->d:Lz1/o;

    .line 33
    .line 34
    invoke-virtual {v1}, Lz1/o;->hashCode()I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    add-int/2addr v0, v1

    .line 39
    mul-int/lit8 v0, v0, 0x1f

    .line 40
    .line 41
    iget-object v1, p0, LT0/b;->e:Ljava/net/InetSocketAddress;

    .line 42
    .line 43
    if-eqz v1, :cond_1

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/net/InetSocketAddress;->hashCode()I

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    :cond_1
    add-int/2addr v0, v2

    .line 50
    return v0
.end method
