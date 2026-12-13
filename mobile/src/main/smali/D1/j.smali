.class public final LD1/j;
.super Ljava/lang/Object;
.source "PresetDnsProvidersSource.kt"

# interfaces
.implements LD1/e;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "LD1/j;",
        "LD1/e;",
        "LH3/b;",
        "dnsServersDataResolver",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(LH3/b;LX3/c;)V",
        "",
        "LI3/a;",
        "a",
        "()Ljava/util/List;",
        "LH3/b;",
        "b",
        "LX3/c;",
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
.field public final a:LH3/b;

.field public final b:LX3/c;


# direct methods
.method public constructor <init>(LH3/b;LX3/c;)V
    .locals 1

    .line 1
    const-string v0, "dnsServersDataResolver"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jsonSerializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LD1/j;->a:LH3/b;

    .line 15
    .line 16
    iput-object p2, p0, LD1/j;->b:LX3/c;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LI3/a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lx5/b;->a:Lx5/b;

    .line 2
    .line 3
    const-string v1, "/preset/dns_providers.json"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lx5/b;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    return-object v0

    .line 16
    :cond_0
    const-string v1, "/preset/dns_providers_i18n.json"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Lx5/b;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    const-string/jumbo v1, "{}"

    .line 25
    .line 26
    .line 27
    :cond_1
    move-object v4, v1

    .line 28
    const-string v1, "/preset/dns_server_features.json"

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Lx5/b;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    if-nez v0, :cond_2

    .line 35
    .line 36
    const-string v0, "[]"

    .line 37
    .line 38
    :cond_2
    move-object v5, v0

    .line 39
    sget-object v2, LH3/a;->a:LH3/a;

    .line 40
    .line 41
    iget-object v6, p0, LD1/j;->a:LH3/b;

    .line 42
    .line 43
    iget-object v7, p0, LD1/j;->b:LX3/c;

    .line 44
    .line 45
    invoke-virtual/range {v2 .. v7}, LH3/a;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LH3/b;LX3/c;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method
