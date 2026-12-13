.class public final LE1/Z;
.super Ljava/lang/Object;
.source "VpnServiceSettingsStorageImpl.kt"

# interfaces
.implements LE1/Y;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0018\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\u00082\u0008\u0010\t\u001a\u0004\u0018\u00010\u00088V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0008\u0010\t\u001a\u0004\u0018\u00010\u00118V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0017R.\u0010 \u001a\u0004\u0018\u00010\u00192\u0008\u0010\t\u001a\u0004\u0018\u00010\u00198V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001d\"\u0004\u0008\u001e\u0010\u001fR.\u0010$\u001a\u0004\u0018\u00010\u00192\u0008\u0010\t\u001a\u0004\u0018\u00010\u00198V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010\u001b\u001a\u0004\u0008\"\u0010\u001d\"\u0004\u0008#\u0010\u001fR.\u0010(\u001a\u0004\u0018\u00010\u00192\u0008\u0010\t\u001a\u0004\u0018\u00010\u00198V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008%\u0010\u001b\u001a\u0004\u0008&\u0010\u001d\"\u0004\u0008\'\u0010\u001fR.\u0010,\u001a\u0004\u0018\u00010\u00112\u0008\u0010\t\u001a\u0004\u0018\u00010\u00118V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008)\u0010\u0013\u001a\u0004\u0008*\u0010\u0015\"\u0004\u0008+\u0010\u0017R.\u00100\u001a\u0004\u0018\u00010\u00192\u0008\u0010\t\u001a\u0004\u0018\u00010\u00198V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008-\u0010\u001b\u001a\u0004\u0008.\u0010\u001d\"\u0004\u0008/\u0010\u001f\u00a8\u00061"
    }
    d2 = {
        "LE1/Z;",
        "LE1/Y;",
        "Lo4/b;",
        "prefsAdapter",
        "<init>",
        "(Lo4/b;)V",
        "a",
        "Lo4/b;",
        "",
        "value",
        "b",
        "Ljava/lang/Integer;",
        "m0",
        "()Ljava/lang/Integer;",
        "y2",
        "(Ljava/lang/Integer;)V",
        "mtu",
        "",
        "c",
        "Ljava/lang/String;",
        "l2",
        "()Ljava/lang/String;",
        "A2",
        "(Ljava/lang/String;)V",
        "ipv4Address",
        "",
        "d",
        "Ljava/lang/Boolean;",
        "Q",
        "()Ljava/lang/Boolean;",
        "w2",
        "(Ljava/lang/Boolean;)V",
        "includeGateway",
        "e",
        "v2",
        "B2",
        "forceIPv4DefaultRoute",
        "f",
        "l",
        "x2",
        "forceIPv4ComplexRoute",
        "g",
        "z0",
        "z2",
        "ipv6Address",
        "h",
        "u2",
        "C2",
        "writePcap",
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
.field public final a:Lo4/b;

.field public b:Ljava/lang/Integer;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/Boolean;

.field public e:Ljava/lang/Boolean;

.field public f:Ljava/lang/Boolean;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Lo4/b;)V
    .locals 1

    .line 1
    const-string v0, "prefsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LE1/Z;->a:Lo4/b;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public A2(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Z;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->IPv4Address:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public B2(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Z;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ForceIPv4DefaultRoute:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public C2(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Z;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->WritePcap:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public Q()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Z;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->IncludeGateway:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Z;->d:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public l()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Z;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ForceIPv4ComplexRoute:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Z;->f:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public l2()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Z;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->IPv4Address:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Z;->c:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->n(Le4/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public m0()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Z;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->Mtu:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Z;->b:Ljava/lang/Integer;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->h(Le4/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public u2()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Z;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->WritePcap:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Z;->h:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public v2()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Z;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ForceIPv4DefaultRoute:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Z;->e:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public w2(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Z;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->IncludeGateway:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public x2(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Z;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ForceIPv4ComplexRoute:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public y2(Ljava/lang/Integer;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Z;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->Mtu:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->t(Le4/c;Ljava/lang/Integer;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public z0()Ljava/lang/String;
    .locals 3

    .line 1
    iget-object v0, p0, LE1/Z;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->IPv6Address:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LE1/Z;->g:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lo4/b;->n(Le4/c;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public z2(Ljava/lang/String;)V
    .locals 2

    .line 1
    iget-object v0, p0, LE1/Z;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->IPv6Address:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->j(Le4/c;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
