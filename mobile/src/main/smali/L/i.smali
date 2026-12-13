.class public final LL/i;
.super Ljava/lang/Object;
.source "ImpExMigrationManagerFactoryImpl.kt"

# interfaces
.implements LL/h;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "LL/i;",
        "LL/h;",
        "Lm3/e;",
        "bus",
        "Lm4/a;",
        "ipcLocker",
        "Ln4/j;",
        "migrationRequisite",
        "Lr0/b;",
        "timelineProvider",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Lm3/e;Lm4/a;Ln4/j;Lr0/b;Lm3/N;)V",
        "LL/j;",
        "storage",
        "Ln4/h;",
        "a",
        "(LL/j;)Ln4/h;",
        "Lm3/e;",
        "b",
        "Lm4/a;",
        "c",
        "Ln4/j;",
        "d",
        "Lr0/b;",
        "e",
        "Lm3/N;",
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
.field public final a:Lm3/e;

.field public final b:Lm4/a;

.field public final c:Ln4/j;

.field public final d:Lr0/b;

.field public final e:Lm3/N;


# direct methods
.method public constructor <init>(Lm3/e;Lm4/a;Ln4/j;Lr0/b;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "bus"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "ipcLocker"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "migrationRequisite"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "timelineProvider"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "threading"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LL/i;->a:Lm3/e;

    .line 30
    .line 31
    iput-object p2, p0, LL/i;->b:Lm4/a;

    .line 32
    .line 33
    iput-object p3, p0, LL/i;->c:Ln4/j;

    .line 34
    .line 35
    iput-object p4, p0, LL/i;->d:Lr0/b;

    .line 36
    .line 37
    iput-object p5, p0, LL/i;->e:Lm3/N;

    .line 38
    .line 39
    return-void
.end method


# virtual methods
.method public a(LL/j;)Ln4/h;
    .locals 9

    .line 1
    const-string v0, "storage"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, LL/j;->b()Lr0/a;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    new-instance v8, Ln4/i;

    .line 11
    .line 12
    iget-object v1, p0, LL/i;->a:Lm3/e;

    .line 13
    .line 14
    iget-object v2, p0, LL/i;->b:Lm4/a;

    .line 15
    .line 16
    iget-object v3, p0, LL/i;->c:Ln4/j;

    .line 17
    .line 18
    iget-object v0, p0, LL/i;->d:Lr0/b;

    .line 19
    .line 20
    invoke-interface {v0, p1}, Lr0/b;->a(Lr0/a;)Ln4/m;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    iget-object v0, p0, LL/i;->d:Lr0/b;

    .line 25
    .line 26
    invoke-interface {v0, p1}, Lr0/b;->b(Ln4/g;)Ln4/f;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    sget-object v6, Lr0/k;->a:Lr0/k;

    .line 31
    .line 32
    iget-object v7, p0, LL/i;->e:Lm3/N;

    .line 33
    .line 34
    move-object v0, v8

    .line 35
    invoke-direct/range {v0 .. v7}, Ln4/i;-><init>(Lm3/e;Lm4/a;Ln4/j;Ln4/m;Ln4/f;Ln4/e;Lm3/N;)V

    .line 36
    .line 37
    .line 38
    return-object v8
.end method
