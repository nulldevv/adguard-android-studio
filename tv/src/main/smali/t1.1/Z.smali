.class public final Lt1/Z;
.super Ljava/lang/Object;
.source "VpnServiceSettingsStorageImpl.kt"

# interfaces
.implements Lt1/Y;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000fR.\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0008\u0010\t\u001a\u0004\u0018\u00010\u00118V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\"\u0004\u0008\u0015\u0010\u0016R.\u0010\u001e\u001a\u0004\u0018\u00010\u00182\u0008\u0010\t\u001a\u0004\u0018\u00010\u00188V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u001c\"\u0004\u0008\n\u0010\u001dR.\u0010!\u001a\u0004\u0018\u00010\u00182\u0008\u0010\t\u001a\u0004\u0018\u00010\u00188V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0013\u0010\u001a\u001a\u0004\u0008\u001f\u0010\u001c\"\u0004\u0008 \u0010\u001dR.\u0010#\u001a\u0004\u0018\u00010\u00182\u0008\u0010\t\u001a\u0004\u0018\u00010\u00188V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010\u001a\u001a\u0004\u0008\u0006\u0010\u001c\"\u0004\u0008\"\u0010\u001dR.\u0010&\u001a\u0004\u0018\u00010\u00112\u0008\u0010\t\u001a\u0004\u0018\u00010\u00118V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008$\u0010\u0012\u001a\u0004\u0008\u0019\u0010\u0014\"\u0004\u0008%\u0010\u0016R.\u0010)\u001a\u0004\u0018\u00010\u00182\u0008\u0010\t\u001a\u0004\u0018\u00010\u00188V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\'\u0010\u001a\u001a\u0004\u0008(\u0010\u001c\"\u0004\u0008$\u0010\u001d\u00a8\u0006*"
    }
    d2 = {
        "Lt1/Z;",
        "Lt1/Y;",
        "Lr3/b;",
        "prefsAdapter",
        "<init>",
        "(Lr3/b;)V",
        "a",
        "Lr3/b;",
        "",
        "value",
        "b",
        "Ljava/lang/Integer;",
        "c",
        "()Ljava/lang/Integer;",
        "setMtu",
        "(Ljava/lang/Integer;)V",
        "mtu",
        "",
        "Ljava/lang/String;",
        "e",
        "()Ljava/lang/String;",
        "setIpv4Address",
        "(Ljava/lang/String;)V",
        "ipv4Address",
        "",
        "d",
        "Ljava/lang/Boolean;",
        "n",
        "()Ljava/lang/Boolean;",
        "(Ljava/lang/Boolean;)V",
        "includeGateway",
        "f",
        "setForceIPv4DefaultRoute",
        "forceIPv4DefaultRoute",
        "setForceIPv4ComplexRoute",
        "forceIPv4ComplexRoute",
        "g",
        "setIpv6Address",
        "ipv6Address",
        "h",
        "X",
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
.field public final a:Lr3/b;

.field public b:Ljava/lang/Integer;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/Boolean;

.field public e:Ljava/lang/Boolean;

.field public f:Ljava/lang/Boolean;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Lr3/b;)V
    .locals 1

    .line 1
    const-string v0, "prefsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, Lt1/Z;->a:Lr3/b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public X()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Z;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->WritePcap:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Z;->h:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public a()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Z;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->ForceIPv4ComplexRoute:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Z;->f:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public b(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lt1/Z;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->IncludeGateway:Lo1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lr3/b;->q(Lh3/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public c()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Z;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->Mtu:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Z;->b:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Z;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->IPv6Address:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Z;->g:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->c(Lh3/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Z;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->IPv4Address:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Z;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->c(Lh3/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public f()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Z;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->ForceIPv4DefaultRoute:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Z;->e:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public g(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lt1/Z;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->WritePcap:Lo1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lr3/b;->q(Lh3/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public n()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lt1/Z;->a:Lr3/b;

    .line 2
    .line 3
    sget-object v1, Lo1/p;->IncludeGateway:Lo1/p;

    .line 4
    .line 5
    iget-object v2, p0, Lt1/Z;->d:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lr3/b;->a(Lh3/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
