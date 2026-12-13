.class public final Lf1/b;
.super Ljava/lang/Object;
.source "VpnSettingsManagerImpl.kt"

# interfaces
.implements Lf1/a;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015R$\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u001b\u0010\u001cR$\u0010#\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u001e8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\"R$\u0010&\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u001e8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008$\u0010 \"\u0004\u0008%\u0010\"R$\u0010)\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u001e8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\'\u0010 \"\u0004\u0008(\u0010\"R$\u0010,\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008*\u0010\u001a\"\u0004\u0008+\u0010\u001cR$\u0010/\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u001e8V@VX\u0096\u000e\u00a2\u0006\u000c\u001a\u0004\u0008-\u0010 \"\u0004\u0008.\u0010\"\u00a8\u00060"
    }
    d2 = {
        "Lf1/b;",
        "Lf1/a;",
        "Lt1/Y;",
        "storage",
        "<init>",
        "(Lt1/Y;)V",
        "Lcom/adguard/android/storage/RoutingMode;",
        "routingMode",
        "Lf1/a$a;",
        "z1",
        "(Lcom/adguard/android/storage/RoutingMode;)Lf1/a$a;",
        "Le0/a;",
        "z0",
        "()Le0/a;",
        "c",
        "Lt1/Y;",
        "d",
        "Lf1/a$a;",
        "defaults",
        "",
        "U1",
        "()I",
        "mtu",
        "",
        "value",
        "S1",
        "()Ljava/lang/String;",
        "setIpv4Address",
        "(Ljava/lang/String;)V",
        "ipv4Address",
        "",
        "n",
        "()Z",
        "G1",
        "(Z)V",
        "includeGateway",
        "R1",
        "setForceIPv4DefaultRoute",
        "forceIPv4DefaultRoute",
        "O0",
        "setForceIPv4ComplexRoute",
        "forceIPv4ComplexRoute",
        "T1",
        "setIpv6Address",
        "ipv6Address",
        "X",
        "f1",
        "writePcap",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final c:Lt1/Y;

.field public final d:Lf1/a$a;


# direct methods
.method public constructor <init>(Lt1/Y;)V
    .locals 9

    .line 1
    const-string/jumbo v0, "storage"

    .line 2
    .line 3
    .line 4
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, Lf1/b;->c:Lt1/Y;

    .line 11
    .line 12
    new-instance p1, Lf1/a$a;

    .line 13
    .line 14
    const-string v7, "2001:db8:ad:0:ff::"

    .line 15
    .line 16
    const/4 v8, 0x0

    .line 17
    const/16 v2, 0x2328

    .line 18
    .line 19
    const-string v3, "172.18.11.218"

    .line 20
    .line 21
    const/4 v4, 0x1

    .line 22
    const/4 v5, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    move-object v1, p1

    .line 25
    invoke-direct/range {v1 .. v8}, Lf1/a$a;-><init>(ILjava/lang/String;ZZZLjava/lang/String;Z)V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, Lf1/b;->d:Lf1/a$a;

    .line 29
    .line 30
    return-void
.end method


# virtual methods
.method public G1(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lf1/b;->c:Lt1/Y;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lt1/Y;->b(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public O0()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lf1/b;->c:Lt1/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/Y;->a()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lf1/b;->d:Lf1/a$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lf1/a$a;->a()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public bridge synthetic P1()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lf1/b;->z0()Le0/a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public R1()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lf1/b;->c:Lt1/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/Y;->f()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lf1/b;->d:Lf1/a$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lf1/a$a;->b()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public S1()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lf1/b;->c:Lt1/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/Y;->e()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lf1/b;->d:Lf1/a$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lf1/a$a;->d()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public T1()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lf1/b;->c:Lt1/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/Y;->d()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lf1/b;->d:Lf1/a$a;

    .line 10
    .line 11
    invoke-virtual {v0}, Lf1/a$a;->e()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    :cond_0
    return-object v0
.end method

.method public U1()I
    .locals 1

    .line 1
    iget-object v0, p0, Lf1/b;->c:Lt1/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/Y;->c()Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lf1/b;->d:Lf1/a$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lf1/a$a;->f()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public X()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lf1/b;->c:Lt1/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/Y;->X()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lf1/b;->d:Lf1/a$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lf1/a$a;->g()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public f1(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lf1/b;->c:Lt1/Y;

    .line 2
    .line 3
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lt1/Y;->g(Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public n()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lf1/b;->c:Lt1/Y;

    .line 2
    .line 3
    invoke-interface {v0}, Lt1/Y;->n()Ljava/lang/Boolean;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lf1/b;->d:Lf1/a$a;

    .line 15
    .line 16
    invoke-virtual {v0}, Lf1/a$a;->c()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    :goto_0
    return v0
.end method

.method public z0()Le0/a;
    .locals 9

    .line 1
    new-instance v8, Le0/a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lf1/b;->U1()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p0}, Lf1/b;->S1()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {p0}, Lf1/b;->n()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {p0}, Lf1/b;->R1()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-virtual {p0}, Lf1/b;->O0()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 36
    .line 37
    .line 38
    move-result-object v5

    .line 39
    invoke-virtual {p0}, Lf1/b;->T1()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v6

    .line 43
    invoke-virtual {p0}, Lf1/b;->X()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    move-object v0, v8

    .line 52
    invoke-direct/range {v0 .. v7}, Le0/a;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 53
    .line 54
    .line 55
    return-object v8
.end method

.method public z1(Lcom/adguard/android/storage/RoutingMode;)Lf1/a$a;
    .locals 9

    .line 1
    const-string v0, "routingMode"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lf1/a$a;

    .line 7
    .line 8
    invoke-virtual {p0}, Lf1/b;->U1()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    invoke-virtual {p0}, Lf1/b;->S1()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v3

    .line 16
    invoke-virtual {p0}, Lf1/b;->n()Z

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    invoke-virtual {p0}, Lf1/b;->R1()Z

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    invoke-virtual {p0}, Lf1/b;->O0()Z

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    invoke-virtual {p0}, Lf1/b;->T1()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v7

    .line 32
    invoke-virtual {p0}, Lf1/b;->X()Z

    .line 33
    .line 34
    .line 35
    move-result v8

    .line 36
    move-object v1, v0

    .line 37
    invoke-direct/range {v1 .. v8}, Lf1/a$a;-><init>(ILjava/lang/String;ZZZLjava/lang/String;Z)V

    .line 38
    .line 39
    .line 40
    sget-object v1, Lcom/adguard/android/storage/RoutingMode;->LocalVpn:Lcom/adguard/android/storage/RoutingMode;

    .line 41
    .line 42
    if-ne p1, v1, :cond_0

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v0, 0x0

    .line 46
    :goto_0
    return-object v0
.end method
