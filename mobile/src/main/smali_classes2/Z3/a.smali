.class public final LZ3/a;
.super Ljava/lang/Object;
.source "NativeJsonSerializer.kt"

# interfaces
.implements LX3/c;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J%\u0010\r\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ-\u0010\u0013\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0011H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J3\u0010\u0016\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00028\u00000\tH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u001d\u00a8\u0006\u001f"
    }
    d2 = {
        "LZ3/a;",
        "LX3/c;",
        "<init>",
        "()V",
        "LX3/b;",
        "serializable",
        "",
        "c",
        "(LX3/b;)Ljava/lang/String;",
        "Lkotlin/Function1;",
        "Lc4/b;",
        "Le7/E;",
        "block",
        "d",
        "(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;",
        "T",
        "json",
        "LX3/a;",
        "deserializable",
        "b",
        "(Ljava/lang/String;LX3/a;)Ljava/lang/Object;",
        "Lc4/a;",
        "a",
        "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;",
        "driver",
        "e",
        "(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;)Lc4/a;",
        "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;",
        "Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;",
        "jsonerDriver",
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
.field public final a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 5
    .line 6
    invoke-direct {v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LZ3/a;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lc4/a;",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "json"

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
    invoke-static {p1}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    return-object v1

    .line 19
    :cond_0
    iget-object v0, p0, LZ3/a;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->b(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    return-object v1

    .line 28
    :cond_1
    :try_start_0
    invoke-virtual {p0, p1, v0}, LZ3/a;->e(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;)Lc4/a;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->a()V

    .line 37
    .line 38
    .line 39
    return-object p1

    .line 40
    :catchall_0
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->a()V

    .line 41
    .line 42
    .line 43
    return-object v1
.end method

.method public b(Ljava/lang/String;LX3/a;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "LX3/a<",
            "TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string v0, "json"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "deserializable"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {p1}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    return-object v1

    .line 19
    :cond_0
    iget-object v0, p0, LZ3/a;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 20
    .line 21
    invoke-virtual {v0, p1}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->b(Ljava/lang/String;)Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    return-object v1

    .line 28
    :cond_1
    :try_start_0
    invoke-virtual {p0, p1, v0}, LZ3/a;->e(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;)Lc4/a;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    invoke-interface {p2, p1}, LX3/a;->a(Lc4/a;)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->a()V

    .line 37
    .line 38
    .line 39
    return-object p1

    .line 40
    :catchall_0
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->a()V

    .line 41
    .line 42
    .line 43
    return-object v1
.end method

.method public c(LX3/b;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string v0, "serializable"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LZ3/a;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->c()Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :try_start_0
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
    iget-object p1, p0, LZ3/a;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->d(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    iget-object v1, p0, LZ3/a;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->a(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V

    .line 29
    .line 30
    .line 31
    return-object p1

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    iget-object v1, p0, LZ3/a;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->a(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V

    .line 36
    .line 37
    .line 38
    throw p1
.end method

.method public d(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lc4/b;",
            "Le7/E;",
            ">;)",
            "Ljava/lang/String;"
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
    iget-object v0, p0, LZ3/a;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->c()Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    :try_start_0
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
    iget-object p1, p0, LZ3/a;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 21
    .line 22
    invoke-virtual {p1, v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->d(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    iget-object v1, p0, LZ3/a;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 27
    .line 28
    invoke-virtual {v1, v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->a(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V

    .line 29
    .line 30
    .line 31
    return-object p1

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    iget-object v1, p0, LZ3/a;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 34
    .line 35
    invoke-virtual {v1, v0}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;->a(Lcom/adguard/mobile/multikit/common/serialization/json/driver/SerializedJsonViewDriver;)V

    .line 36
    .line 37
    .line 38
    throw p1
.end method

.method public final e(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;)Lc4/a;
    .locals 5

    .line 1
    invoke-static {p1}, LN8/o;->f1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const/16 v0, 0x7b

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x2

    .line 13
    const/4 v3, 0x0

    .line 14
    invoke-static {p1, v0, v1, v2, v3}, LN8/o;->J0(Ljava/lang/CharSequence;CZILjava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const-string v4, ""

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p2}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->d()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance p2, LZ3/d;

    .line 27
    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    move-object v4, p1

    .line 32
    :goto_0
    iget-object p1, p0, LZ3/a;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 33
    .line 34
    invoke-direct {p2, v4, p1}, LZ3/d;-><init>(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)V

    .line 35
    .line 36
    .line 37
    goto :goto_3

    .line 38
    :cond_1
    const/16 v0, 0x5b

    .line 39
    .line 40
    invoke-static {p1, v0, v1, v2, v3}, LN8/o;->J0(Ljava/lang/CharSequence;CZILjava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-eqz v0, :cond_3

    .line 45
    .line 46
    invoke-virtual {p2}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->c()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    if-eqz p1, :cond_2

    .line 51
    .line 52
    sget-object p2, LZ3/c;->e:LZ3/c$a;

    .line 53
    .line 54
    iget-object v0, p0, LZ3/a;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 55
    .line 56
    invoke-virtual {p2, p1, v0}, LZ3/c$a;->b(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)LZ3/c;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    :goto_1
    move-object p2, p1

    .line 61
    goto :goto_3

    .line 62
    :cond_2
    sget-object p1, LZ3/c;->e:LZ3/c$a;

    .line 63
    .line 64
    iget-object p2, p0, LZ3/a;->a:Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;

    .line 65
    .line 66
    invoke-virtual {p1, v4, p2}, LZ3/c$a;->b(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/serialization/json/driver/JsonerDriver;)LZ3/c;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    const-string v0, "null"

    .line 72
    .line 73
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_4

    .line 78
    .line 79
    new-instance p1, LZ3/e;

    .line 80
    .line 81
    const/16 p2, 0x4e

    .line 82
    .line 83
    invoke-direct {p1, p2, v4}, LZ3/e;-><init>(CLjava/lang/String;)V

    .line 84
    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_4
    new-instance v0, LZ3/e;

    .line 88
    .line 89
    invoke-virtual {p2}, Lcom/adguard/mobile/multikit/common/serialization/json/driver/DeserializedJsonViewDriver;->b()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object p2

    .line 93
    if-nez p2, :cond_5

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_5
    move-object p1, p2

    .line 97
    :goto_2
    const/16 p2, 0x53

    .line 98
    .line 99
    invoke-direct {v0, p2, p1}, LZ3/e;-><init>(CLjava/lang/String;)V

    .line 100
    .line 101
    .line 102
    move-object p2, v0

    .line 103
    :goto_3
    return-object p2
.end method
