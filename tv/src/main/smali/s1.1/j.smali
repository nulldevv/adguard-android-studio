.class public final Ls1/j;
.super Ljava/lang/Object;
.source "PresetDnsProvidersSource.kt"

# interfaces
.implements Ls1/e;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\t0\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Ls1/j;",
        "Ls1/e;",
        "LK2/b;",
        "dnsServersDataResolver",
        "La3/c;",
        "jsonSerializer",
        "<init>",
        "(LK2/b;La3/c;)V",
        "",
        "LL2/a;",
        "a",
        "()Ljava/util/List;",
        "LK2/b;",
        "b",
        "La3/c;",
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
.field public final a:LK2/b;

.field public final b:La3/c;


# direct methods
.method public constructor <init>(LK2/b;La3/c;)V
    .locals 1

    .line 1
    const-string v0, "dnsServersDataResolver"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "jsonSerializer"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Ls1/j;->a:LK2/b;

    .line 15
    .line 16
    iput-object p2, p0, Ls1/j;->b:La3/c;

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
            "LL2/a;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lt4/b;->a:Lt4/b;

    .line 2
    .line 3
    const-string v1, "/preset/dns_providers.json"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lt4/b;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v3

    .line 9
    if-nez v3, :cond_0

    .line 10
    .line 11
    invoke-static {}, Ln6/q;->m()Ljava/util/List;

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
    invoke-virtual {v0, v1}, Lt4/b;->d(Ljava/lang/String;)Ljava/lang/String;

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
    invoke-virtual {v0, v1}, Lt4/b;->d(Ljava/lang/String;)Ljava/lang/String;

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
    sget-object v2, LK2/a;->a:LK2/a;

    .line 40
    .line 41
    iget-object v6, p0, Ls1/j;->a:LK2/b;

    .line 42
    .line 43
    iget-object v7, p0, Ls1/j;->b:La3/c;

    .line 44
    .line 45
    invoke-virtual/range {v2 .. v7}, LK2/a;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LK2/b;La3/c;)Ljava/util/List;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
.end method
