.class public final LZ3/f;
.super Ljava/lang/Object;
.source "SerializedJsonViewImpl.kt"

# interfaces
.implements Lc4/b;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J!\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ!\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000fH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J!\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0012H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0015H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJE\u0010!\u001a\u00020\t\"\u0004\u0008\u0000\u0010\u001c2\u0006\u0010\u0007\u001a\u00020\u00062\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001d2\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u001fH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J/\u0010#\u001a\u00020\t\"\u0008\u0008\u0000\u0010\u001c*\u00020\u00182\u0006\u0010\u0007\u001a\u00020\u00062\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001dH\u0016\u00a2\u0006\u0004\u0008#\u0010$J+\u0010\'\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0%H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u0019\u0010)\u001a\u00020\t2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008)\u0010*J\u0019\u0010+\u001a\u00020\t2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u000cH\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u0017\u0010-\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008-\u0010.J#\u0010/\u001a\u00020\t2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0%H\u0016\u00a2\u0006\u0004\u0008/\u00100J\u0019\u00101\u001a\u00020\t2\u0008\u0010\u0008\u001a\u0004\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u00081\u0010*J=\u00102\u001a\u00020\t\"\u0004\u0008\u0000\u0010\u001c2\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001d2\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u001fH\u0016\u00a2\u0006\u0004\u00082\u00103J\'\u00104\u001a\u00020\t\"\u0008\u0008\u0000\u0010\u001c*\u00020\u00182\u000c\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001dH\u0016\u00a2\u0006\u0004\u00084\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u00106\u00a8\u00067"
    }
    d2 = {
        "LZ3/f;",
        "Lc4/b;",
        "Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;",
        "driver",
        "<init>",
        "(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V",
        "",
        "key",
        "value",
        "Le7/E;",
        "e",
        "(Ljava/lang/String;Ljava/lang/String;)V",
        "",
        "j",
        "(Ljava/lang/String;Ljava/lang/Integer;)V",
        "",
        "f",
        "(Ljava/lang/String;Ljava/lang/Long;)V",
        "",
        "l",
        "(Ljava/lang/String;Ljava/lang/Double;)V",
        "",
        "o",
        "(Ljava/lang/String;Ljava/lang/Boolean;)V",
        "LX3/b;",
        "serializable",
        "c",
        "(Ljava/lang/String;LX3/b;)V",
        "T",
        "",
        "values",
        "Lkotlin/Function2;",
        "iterator",
        "h",
        "(Ljava/lang/String;Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)V",
        "p",
        "(Ljava/lang/String;Ljava/lang/Iterable;)V",
        "Lkotlin/Function1;",
        "block",
        "b",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V",
        "g",
        "(Ljava/lang/String;)V",
        "i",
        "(Ljava/lang/Integer;)V",
        "a",
        "(LX3/b;)V",
        "n",
        "(Lkotlin/jvm/functions/Function1;)V",
        "k",
        "d",
        "(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)V",
        "m",
        "(Ljava/lang/Iterable;)V",
        "Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;",
        "jsoner_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V
    .locals 1

    .line 1
    const-string v0, "driver"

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
    iput-object p1, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(LX3/b;)V
    .locals 2

    .line 1
    const-string v0, "serializable"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->f()Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, LZ3/f;

    .line 13
    .line 14
    invoke-direct {v1, v0}, LZ3/f;-><init>(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p1, v1}, LX3/b;->serialize(Lc4/b;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public b(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lc4/b;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "block"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->n(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, LZ3/f;

    .line 18
    .line 19
    invoke-direct {v0, p1}, LZ3/f;-><init>(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public c(Ljava/lang/String;LX3/b;)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "serializable"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->n(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, LZ3/f;

    .line 18
    .line 19
    invoke-direct {v0, p1}, LZ3/f;-><init>(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p2, v0}, LX3/b;->serialize(Lc4/b;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a()V

    .line 26
    .line 27
    .line 28
    return-void
.end method

.method public d(Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Iterable<",
            "+TT;>;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lc4/b;",
            "-TT;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "values"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "iterator"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->p()V

    .line 14
    .line 15
    .line 16
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    invoke-interface {p2, p0, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-void
.end method

.method public e(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 9
    .line 10
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->m(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 15
    .line 16
    invoke-virtual {v0, p1, p2}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    :goto_0
    return-void
.end method

.method public f(Ljava/lang/String;Ljava/lang/Long;)V
    .locals 3

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 9
    .line 10
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->m(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-virtual {v0, p1, v1, v2}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->i(Ljava/lang/String;J)V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public g(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->e()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->d(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public h(Ljava/lang/String;Ljava/lang/Iterable;Lkotlin/jvm/functions/Function2;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Iterable<",
            "+TT;>;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lc4/b;",
            "-TT;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "iterator"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->l(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    new-instance v0, LZ3/f;

    .line 23
    .line 24
    invoke-direct {v0, p1}, LZ3/f;-><init>(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V

    .line 25
    .line 26
    .line 27
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 28
    .line 29
    .line 30
    move-result-object p2

    .line 31
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-interface {p3, v0, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_0
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a()V

    .line 46
    .line 47
    .line 48
    return-void
.end method

.method public i(Ljava/lang/Integer;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->e()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->c(I)V

    .line 16
    .line 17
    .line 18
    :goto_0
    return-void
.end method

.method public j(Ljava/lang/String;Ljava/lang/Integer;)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 9
    .line 10
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->m(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    invoke-virtual {v0, p1, p2}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->h(Ljava/lang/String;I)V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public k(Ljava/lang/String;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->q()V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->o(Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    :goto_0
    return-void
.end method

.method public l(Ljava/lang/String;Ljava/lang/Double;)V
    .locals 3

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 9
    .line 10
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->m(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    .line 17
    .line 18
    .line 19
    move-result-wide v1

    .line 20
    invoke-virtual {v0, p1, v1, v2}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->g(Ljava/lang/String;D)V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public m(Ljava/lang/Iterable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "LX3/b;",
            ">(",
            "Ljava/lang/Iterable<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "values"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->p()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, LX3/b;

    .line 26
    .line 27
    invoke-virtual {p0, v0}, LZ3/f;->a(LX3/b;)V

    .line 28
    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    return-void
.end method

.method public n(Lkotlin/jvm/functions/Function1;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lc4/b;",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "block"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->f()Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, LZ3/f;

    .line 13
    .line 14
    invoke-direct {v1, v0}, LZ3/f;-><init>(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V

    .line 15
    .line 16
    .line 17
    invoke-interface {p1, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method public o(Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 9
    .line 10
    invoke-virtual {p2, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->m(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 15
    .line 16
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 17
    .line 18
    .line 19
    move-result p2

    .line 20
    invoke-virtual {v0, p1, p2}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->k(Ljava/lang/String;Z)V

    .line 21
    .line 22
    .line 23
    :goto_0
    return-void
.end method

.method public p(Ljava/lang/String;Ljava/lang/Iterable;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "LX3/b;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/Iterable<",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "values"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LZ3/f;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->l(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    new-instance v0, LZ3/f;

    .line 18
    .line 19
    invoke-direct {v0, p1}, LZ3/f;-><init>(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V

    .line 20
    .line 21
    .line 22
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object p2

    .line 26
    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 31
    .line 32
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, LX3/b;

    .line 37
    .line 38
    invoke-virtual {v0, v1}, LZ3/f;->a(LX3/b;)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    invoke-virtual {p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;->a()V

    .line 43
    .line 44
    .line 45
    return-void
.end method
