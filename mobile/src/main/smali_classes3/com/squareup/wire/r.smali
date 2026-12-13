.class public final Lcom/squareup/wire/r;
.super Ljava/lang/Object;
.source "ProtoAdapter.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0000\n\u0002\u0008\u0007\u001a\u0015\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0000H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0000H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0003\u001a\u0015\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0000H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0003\u001a\u0015\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0000H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\u0003\u001a\u0015\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0000H\u0000\u00a2\u0006\u0004\u0008\t\u0010\u0003\u001a\u0015\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0000H\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u0003\u001a\u0015\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0000H\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\u0003\u001a\u0015\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0000H\u0000\u00a2\u0006\u0004\u0008\r\u0010\u0003\u001a\u0015\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0000H\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u0003\u001a\u0015\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\n0\u0000H\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0003\u001a\u000f\u0010\u0011\u001a\u00020\u0010H\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u000f\u0010\u0014\u001a\u00020\u0013H\u0000\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a\u0015\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00160\u0000H\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0003\u001a\u0015\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00180\u0000H\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u0003\u001a\u0019\u0010\u001c\u001a\u000c\u0012\u0008\u0012\u00060\u001aj\u0002`\u001b0\u0000H\u0000\u00a2\u0006\u0004\u0008\u001c\u0010\u0003\u001a\u0019\u0010\u001f\u001a\u000c\u0012\u0008\u0012\u00060\u001dj\u0002`\u001e0\u0000H\u0000\u00a2\u0006\u0004\u0008\u001f\u0010\u0003\u001a\u0015\u0010!\u001a\u0008\u0012\u0004\u0012\u00020 0\u0000H\u0000\u00a2\u0006\u0004\u0008!\u0010\u0003\u001a!\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0002\u0008\u0003\u0018\u00010\"0\u0000H\u0000\u00a2\u0006\u0004\u0008#\u0010\u0003\u001a\u001b\u0010%\u001a\u000e\u0012\n\u0012\u0008\u0012\u0002\u0008\u0003\u0018\u00010$0\u0000H\u0000\u00a2\u0006\u0004\u0008%\u0010\u0003\u001a\u0017\u0010\'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u0000H\u0000\u00a2\u0006\u0004\u0008\'\u0010\u0003\u001a\u0017\u0010)\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010(0\u0000H\u0000\u00a2\u0006\u0004\u0008)\u0010\u0003\u001a7\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0000\"\u0008\u0008\u0000\u0010**\u00020(2\u000c\u0010+\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010,\u001a\u00020\u0016H\u0000\u00a2\u0006\u0004\u0008-\u0010.\u00a8\u0006/"
    }
    d2 = {
        "Lcom/squareup/wire/q;",
        "",
        "a",
        "()Lcom/squareup/wire/q;",
        "",
        "j",
        "u",
        "n",
        "f",
        "l",
        "",
        "k",
        "v",
        "o",
        "g",
        "m",
        "Lcom/squareup/wire/f;",
        "h",
        "()Lcom/squareup/wire/f;",
        "Lcom/squareup/wire/b;",
        "c",
        "()Lcom/squareup/wire/b;",
        "",
        "p",
        "LZ8/e;",
        "b",
        "Ljava/time/Duration;",
        "Lcom/squareup/wire/Duration;",
        "d",
        "Ljava/time/Instant;",
        "Lcom/squareup/wire/Instant;",
        "i",
        "Le7/E;",
        "e",
        "",
        "r",
        "",
        "q",
        "",
        "s",
        "",
        "t",
        "T",
        "delegate",
        "typeUrl",
        "w",
        "(Lcom/squareup/wire/q;Ljava/lang/String;)Lcom/squareup/wire/q;",
        "wire-runtime"
    }
    k = 0x2
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public static final a()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->VARINT:Lcom/squareup/wire/d;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_2:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$a;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$a;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final b()Lcom/squareup/wire/q;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "LZ8/e;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 2
    .line 3
    const-class v1, LZ8/e;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_2:Lcom/squareup/wire/y;

    .line 10
    .line 11
    sget-object v3, LZ8/e;->l:LZ8/e;

    .line 12
    .line 13
    new-instance v4, Lcom/squareup/wire/r$b;

    .line 14
    .line 15
    invoke-direct {v4, v0, v1, v2, v3}, Lcom/squareup/wire/r$b;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;LZ8/e;)V

    .line 16
    .line 17
    .line 18
    return-object v4
.end method

.method public static final c()Lcom/squareup/wire/b;
    .locals 1

    .line 1
    new-instance v0, Lcom/squareup/wire/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/squareup/wire/b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final d()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/time/Duration;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 2
    .line 3
    const-class v1, Ljava/time/Duration;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_3:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$c;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$c;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final e()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 2
    .line 3
    const-class v1, Le7/E;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_3:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$d;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$d;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final f()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->FIXED32:Lcom/squareup/wire/d;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_2:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$e;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$e;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final g()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->FIXED64:Lcom/squareup/wire/d;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_2:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$f;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$f;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final h()Lcom/squareup/wire/f;
    .locals 1

    .line 1
    new-instance v0, Lcom/squareup/wire/f;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/squareup/wire/f;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static final i()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/time/Instant;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 2
    .line 3
    const-class v1, Ljava/time/Instant;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_3:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$g;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$g;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final j()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->VARINT:Lcom/squareup/wire/d;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_2:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$h;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$h;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final k()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->VARINT:Lcom/squareup/wire/d;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_2:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$i;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$i;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final l()Lcom/squareup/wire/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/squareup/wire/r;->f()Lcom/squareup/wire/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final m()Lcom/squareup/wire/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/squareup/wire/r;->g()Lcom/squareup/wire/q;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static final n()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->VARINT:Lcom/squareup/wire/d;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_2:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$j;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$j;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final o()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->VARINT:Lcom/squareup/wire/d;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_2:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$k;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$k;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final p()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 2
    .line 3
    const-class v1, Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_2:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$l;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$l;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final q()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/util/List<",
            "*>;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 2
    .line 3
    const-class v1, Ljava/util/Map;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_3:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$m;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$m;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final r()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "*>;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 2
    .line 3
    const-class v1, Ljava/util/Map;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_3:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$n;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$n;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final s()Lcom/squareup/wire/q;
    .locals 4

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->VARINT:Lcom/squareup/wire/d;

    .line 2
    .line 3
    const-class v1, Ljava/lang/Void;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_3:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$o;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$o;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final t()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 2
    .line 3
    const-class v1, Ljava/lang/Object;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_3:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$p;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$p;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final u()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->VARINT:Lcom/squareup/wire/d;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_2:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$q;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$q;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final v()Lcom/squareup/wire/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/squareup/wire/q<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/squareup/wire/d;->VARINT:Lcom/squareup/wire/d;

    .line 2
    .line 3
    sget-object v1, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-static {v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lcom/squareup/wire/y;->PROTO_2:Lcom/squareup/wire/y;

    .line 10
    .line 11
    new-instance v3, Lcom/squareup/wire/r$r;

    .line 12
    .line 13
    invoke-direct {v3, v0, v1, v2}, Lcom/squareup/wire/r$r;-><init>(Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;)V

    .line 14
    .line 15
    .line 16
    return-object v3
.end method

.method public static final w(Lcom/squareup/wire/q;Ljava/lang/String;)Lcom/squareup/wire/q;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/squareup/wire/q<",
            "TT;>;",
            "Ljava/lang/String;",
            ")",
            "Lcom/squareup/wire/q<",
            "TT;>;"
        }
    .end annotation

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "typeUrl"

    .line 7
    .line 8
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object v4, Lcom/squareup/wire/d;->LENGTH_DELIMITED:Lcom/squareup/wire/d;

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/squareup/wire/q;->getType()Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v5

    .line 17
    sget-object v6, Lcom/squareup/wire/y;->PROTO_3:Lcom/squareup/wire/y;

    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/squareup/wire/q;->getIdentity()Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v7

    .line 23
    new-instance v0, Lcom/squareup/wire/r$s;

    .line 24
    .line 25
    move-object v1, v0

    .line 26
    move-object v2, p1

    .line 27
    move-object v3, p0

    .line 28
    invoke-direct/range {v1 .. v7}, Lcom/squareup/wire/r$s;-><init>(Ljava/lang/String;Lcom/squareup/wire/q;Lcom/squareup/wire/d;Lkotlin/reflect/KClass;Lcom/squareup/wire/y;Ljava/lang/Object;)V

    .line 29
    .line 30
    .line 31
    return-object v0
.end method
