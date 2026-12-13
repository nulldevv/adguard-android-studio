.class public final Lz1/a;
.super Ljava/lang/Object;
.source "AssetDescriptionsSource.kt"

# interfaces
.implements Lz1/e;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001d\u0010\u0008\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ)\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0006H\u0016\u00a2\u0006\u0004\u0008\n\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u000bR&\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\rR2\u0010\u0010\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u00060\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\r\u00a8\u0006\u0011"
    }
    d2 = {
        "Lz1/a;",
        "Lz1/e;",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(LX3/c;)V",
        "",
        "",
        "a",
        "()Ljava/util/Map;",
        "b",
        "LX3/c;",
        "Lj3/a;",
        "Lj3/a;",
        "defaultsCache",
        "c",
        "i18nCache",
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
.field public final a:LX3/c;

.field public final b:Lj3/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lj3/a<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation
.end field

.field public final c:Lj3/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lj3/a<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LX3/c;)V
    .locals 9

    .line 1
    const-string v0, "jsonSerializer"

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
    iput-object p1, p0, Lz1/a;->a:LX3/c;

    .line 10
    .line 11
    new-instance p1, Lj3/a;

    .line 12
    .line 13
    sget-object v8, Lj3/b$b;->b:Lj3/b$b;

    .line 14
    .line 15
    new-instance v5, Lz1/a$a;

    .line 16
    .line 17
    invoke-direct {v5, p0}, Lz1/a$a;-><init>(Lz1/a;)V

    .line 18
    .line 19
    .line 20
    const/4 v6, 0x6

    .line 21
    const/4 v7, 0x0

    .line 22
    const/4 v3, 0x0

    .line 23
    const/4 v4, 0x0

    .line 24
    move-object v1, p1

    .line 25
    move-object v2, v8

    .line 26
    invoke-direct/range {v1 .. v7}, Lj3/a;-><init>(Lj3/b;ZZLt7/a;ILkotlin/jvm/internal/h;)V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, Lz1/a;->b:Lj3/a;

    .line 30
    .line 31
    new-instance p1, Lj3/a;

    .line 32
    .line 33
    new-instance v4, Lz1/a$b;

    .line 34
    .line 35
    invoke-direct {v4, p0}, Lz1/a$b;-><init>(Lz1/a;)V

    .line 36
    .line 37
    .line 38
    const/4 v5, 0x6

    .line 39
    const/4 v6, 0x0

    .line 40
    const/4 v2, 0x0

    .line 41
    move-object v0, p1

    .line 42
    move-object v1, v8

    .line 43
    invoke-direct/range {v0 .. v6}, Lj3/a;-><init>(Lj3/b;ZZLt7/a;ILkotlin/jvm/internal/h;)V

    .line 44
    .line 45
    .line 46
    iput-object p1, p0, Lz1/a;->c:Lj3/a;

    .line 47
    .line 48
    return-void
.end method

.method public static final synthetic c(Lz1/a;)LX3/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lz1/a;->a:LX3/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lz1/a;->b:Lj3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj3/a;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Map;

    .line 8
    .line 9
    return-object v0
.end method

.method public b()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lz1/a;->c:Lj3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lj3/a;->b()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Map;

    .line 8
    .line 9
    return-object v0
.end method
