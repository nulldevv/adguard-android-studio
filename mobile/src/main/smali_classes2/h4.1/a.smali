.class public interface abstract Lh4/a;
.super Ljava/lang/Object;
.source "DatabaseAdapter.kt"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008f\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\t\u0010\nJ%\u0010\r\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u000b2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000fH&\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u0015\u0010\nJ\u001d\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u000b2\u0006\u0010\u0008\u001a\u00020\u0007H&\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J=\u0010 \u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00022\u000c\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001eH&\u00a2\u0006\u0004\u0008 \u0010!J\u001d\u0010#\u001a\u00020\u00042\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0019H&\u00a2\u0006\u0004\u0008#\u0010$\u00a8\u0006%"
    }
    d2 = {
        "Lh4/a;",
        "Ljava/lang/AutoCloseable;",
        "",
        "sql",
        "",
        "M0",
        "(Ljava/lang/String;)Z",
        "Lh4/d;",
        "tableInfo",
        "E",
        "(Lh4/d;)Z",
        "Le4/e;",
        "Lh4/g;",
        "A",
        "(Lh4/d;Ljava/lang/String;)Le4/e;",
        "Lk4/a;",
        "query",
        "N0",
        "(Lk4/a;)Z",
        "u0",
        "(Lh4/d;Ljava/lang/String;)Z",
        "m0",
        "k0",
        "(Lh4/d;)Le4/e;",
        "name",
        "",
        "Lj4/a;",
        "parameterTypes",
        "returnType",
        "deterministic",
        "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;",
        "function",
        "z0",
        "(Ljava/lang/String;Ljava/util/List;Lj4/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z",
        "statements",
        "C0",
        "(Ljava/util/List;)Z",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# virtual methods
.method public abstract A(Lh4/d;Ljava/lang/String;)Le4/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh4/d;",
            "Ljava/lang/String;",
            ")",
            "Le4/e<",
            "Lh4/g;",
            ">;"
        }
    .end annotation
.end method

.method public abstract C0(Ljava/util/List;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation
.end method

.method public abstract E(Lh4/d;)Z
.end method

.method public abstract M0(Ljava/lang/String;)Z
.end method

.method public abstract N0(Lk4/a;)Z
.end method

.method public abstract k0(Lh4/d;)Le4/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lh4/d;",
            ")",
            "Le4/e<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end method

.method public abstract m0(Lh4/d;)Z
.end method

.method public abstract u0(Lh4/d;Ljava/lang/String;)Z
.end method

.method public abstract z0(Ljava/lang/String;Ljava/util/List;Lj4/a;ZLcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "+",
            "Lj4/a;",
            ">;",
            "Lj4/a;",
            "Z",
            "Lcom/adguard/mobile/multikit/common/storage/db/driver/SqliteFunction;",
            ")Z"
        }
    .end annotation
.end method
