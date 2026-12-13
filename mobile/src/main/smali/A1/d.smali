.class public final LA1/d;
.super Ljava/lang/Object;
.source "FilteringLogStorageImpl.kt"

# interfaces
.implements LA1/c;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ%\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00132\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\rH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00132\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u000e0\rH\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001fR:\u0010)\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u0010$\u001a\u0004\u0008%\u0010&\"\u0004\u0008\'\u0010(R:\u0010.\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010 8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008+\u0010$\u001a\u0004\u0008,\u0010&\"\u0004\u0008-\u0010(R:\u00103\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010 8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00080\u0010$\u001a\u0004\u00081\u0010&\"\u0004\u00082\u0010(R:\u00108\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u000204\u0018\u00010 8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u00085\u0010$\u001a\u0004\u00086\u0010&\"\u0004\u00087\u0010(R:\u0010=\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010 8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008:\u0010$\u001a\u0004\u0008;\u0010&\"\u0004\u0008<\u0010(R:\u0010A\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u000209\u0018\u00010 8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008>\u0010$\u001a\u0004\u0008?\u0010&\"\u0004\u0008@\u0010(R.\u0010I\u001a\u0004\u0018\u00010B2\u0008\u0010\"\u001a\u0004\u0018\u00010B8V@VX\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008C\u0010D\u001a\u0004\u0008E\u0010F\"\u0004\u0008G\u0010H\u00a8\u0006J"
    }
    d2 = {
        "LA1/d;",
        "LA1/c;",
        "Lo4/b;",
        "prefsAdapter",
        "Lh4/a;",
        "dbAdapter",
        "LX3/c;",
        "jsonSerializer",
        "<init>",
        "(Lo4/b;Lh4/a;LX3/c;)V",
        "",
        "limit",
        "offset",
        "",
        "LB1/g;",
        "X2",
        "(II)Ljava/util/List;",
        "",
        "ids",
        "Le7/E;",
        "V2",
        "(Ljava/util/List;)V",
        "list",
        "Y2",
        "L1",
        "()V",
        "a",
        "Lo4/b;",
        "b",
        "Lh4/a;",
        "c",
        "LX3/c;",
        "",
        "LG/g;",
        "value",
        "d",
        "Ljava/util/Set;",
        "W2",
        "()Ljava/util/Set;",
        "a3",
        "(Ljava/util/Set;)V",
        "filterRequestsTypes",
        "LG/f;",
        "e",
        "T2",
        "Z2",
        "filterRequestsOrigins",
        "LG/e;",
        "f",
        "S2",
        "O2",
        "filterEventTypes",
        "Ld3/a;",
        "g",
        "R0",
        "e2",
        "filterResourceTypes",
        "",
        "h",
        "U0",
        "D",
        "filterApps",
        "i",
        "K1",
        "c2",
        "filterCompanies",
        "",
        "j",
        "Ljava/lang/Boolean;",
        "z",
        "()Ljava/lang/Boolean;",
        "U2",
        "(Ljava/lang/Boolean;)V",
        "showUniqueUrlsOnly",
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

.field public final b:Lh4/a;

.field public final c:LX3/c;

.field public d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "+",
            "LG/g;",
            ">;"
        }
    .end annotation
.end field

.field public e:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "+",
            "LG/f;",
            ">;"
        }
    .end annotation
.end field

.field public f:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "+",
            "LG/e;",
            ">;"
        }
    .end annotation
.end field

.field public g:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "+",
            "Ld3/a;",
            ">;"
        }
    .end annotation
.end field

.field public h:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public i:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public j:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Lo4/b;Lh4/a;LX3/c;)V
    .locals 1

    .line 1
    const-string v0, "prefsAdapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "dbAdapter"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "jsonSerializer"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LA1/d;->a:Lo4/b;

    .line 20
    .line 21
    iput-object p2, p0, LA1/d;->b:Lh4/a;

    .line 22
    .line 23
    iput-object p3, p0, LA1/d;->c:LX3/c;

    .line 24
    .line 25
    return-void
.end method

.method public static final synthetic a(LA1/d;)LX3/c;
    .locals 0

    .line 1
    iget-object p0, p0, LA1/d;->c:LX3/c;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public D(Ljava/util/Set;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA1/d;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterApps:Lz1/p;

    .line 4
    .line 5
    new-instance v2, LA1/d$b;

    .line 6
    .line 7
    invoke-direct {v2, p0}, LA1/d$b;-><init>(LA1/d;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1, p1, v2}, Lo4/b;->i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public K1()Ljava/util/Set;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA1/d;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterCompanies:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LA1/d;->i:Ljava/util/Set;

    .line 6
    .line 7
    new-instance v3, LA1/d$c;

    .line 8
    .line 9
    invoke-direct {v3, p0}, LA1/d$c;-><init>(LA1/d;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lo4/b;->c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/Set;

    .line 17
    .line 18
    return-object v0
.end method

.method public L1()V
    .locals 3

    .line 1
    iget-object v0, p0, LA1/d;->b:Lh4/a;

    .line 2
    .line 3
    sget-object v1, LC1/a;->c:LC1/a;

    .line 4
    .line 5
    const-string v2, "DELETE FROM filtering_log"

    .line 6
    .line 7
    invoke-interface {v0, v1, v2}, Lh4/a;->u0(Lh4/d;Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public O2(Ljava/util/Set;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "+",
            "LG/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA1/d;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterEventTypes:Lz1/p;

    .line 4
    .line 5
    new-instance v2, LA1/d$f;

    .line 6
    .line 7
    invoke-direct {v2, p0}, LA1/d$f;-><init>(LA1/d;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1, p1, v2}, Lo4/b;->i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public R0()Ljava/util/Set;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ld3/a;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA1/d;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterResourceTypes:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LA1/d;->g:Ljava/util/Set;

    .line 6
    .line 7
    new-instance v3, LA1/d$k;

    .line 8
    .line 9
    invoke-direct {v3, p0}, LA1/d$k;-><init>(LA1/d;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lo4/b;->c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/Set;

    .line 17
    .line 18
    return-object v0
.end method

.method public S2()Ljava/util/Set;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "LG/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA1/d;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterEventTypes:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LA1/d;->f:Ljava/util/Set;

    .line 6
    .line 7
    new-instance v3, LA1/d$e;

    .line 8
    .line 9
    invoke-direct {v3, p0}, LA1/d$e;-><init>(LA1/d;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lo4/b;->c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/Set;

    .line 17
    .line 18
    return-object v0
.end method

.method public T2()Ljava/util/Set;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "LG/f;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA1/d;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterRequestsOrigins:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LA1/d;->e:Ljava/util/Set;

    .line 6
    .line 7
    new-instance v3, LA1/d$g;

    .line 8
    .line 9
    invoke-direct {v3, p0}, LA1/d$g;-><init>(LA1/d;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lo4/b;->c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/Set;

    .line 17
    .line 18
    return-object v0
.end method

.method public U0()Ljava/util/Set;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA1/d;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterApps:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LA1/d;->h:Ljava/util/Set;

    .line 6
    .line 7
    new-instance v3, LA1/d$a;

    .line 8
    .line 9
    invoke-direct {v3, p0}, LA1/d$a;-><init>(LA1/d;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lo4/b;->c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/Set;

    .line 17
    .line 18
    return-object v0
.end method

.method public U2(Ljava/lang/Boolean;)V
    .locals 2

    .line 1
    iget-object v0, p0, LA1/d;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ShowUniqueUrlsOnly:Lz1/p;

    .line 4
    .line 5
    invoke-interface {v0, v1, p1}, Lo4/b;->m(Le4/c;Ljava/lang/Boolean;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public V2(Ljava/util/List;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "ids"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    const/16 v0, 0x1f4

    .line 14
    .line 15
    invoke-static {p1, v0}, Lf7/q;->a0(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    move-object v1, v0

    .line 34
    check-cast v1, Ljava/util/List;

    .line 35
    .line 36
    const/16 v8, 0x3e

    .line 37
    .line 38
    const/4 v9, 0x0

    .line 39
    const-string v2, ","

    .line 40
    .line 41
    const/4 v3, 0x0

    .line 42
    const/4 v4, 0x0

    .line 43
    const/4 v5, 0x0

    .line 44
    const/4 v6, 0x0

    .line 45
    const/4 v7, 0x0

    .line 46
    invoke-static/range {v1 .. v9}, Lf7/q;->u0(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, LA1/d;->b:Lh4/a;

    .line 51
    .line 52
    sget-object v2, LC1/a;->c:LC1/a;

    .line 53
    .line 54
    new-instance v3, Ljava/lang/StringBuilder;

    .line 55
    .line 56
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    .line 58
    .line 59
    const-string v4, "DELETE FROM filtering_log WHERE id IN ("

    .line 60
    .line 61
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v0, ")"

    .line 68
    .line 69
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    invoke-interface {v1, v2, v0}, Lh4/a;->u0(Lh4/d;Ljava/lang/String;)Z

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_1
    return-void
.end method

.method public W2()Ljava/util/Set;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "LG/g;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA1/d;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterRequestsTypes:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LA1/d;->d:Ljava/util/Set;

    .line 6
    .line 7
    new-instance v3, LA1/d$i;

    .line 8
    .line 9
    invoke-direct {v3, p0}, LA1/d$i;-><init>(LA1/d;)V

    .line 10
    .line 11
    .line 12
    invoke-interface {v0, v1, v2, v3}, Lo4/b;->c(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Ljava/util/Set;

    .line 17
    .line 18
    return-object v0
.end method

.method public X2(II)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(II)",
            "Ljava/util/List<",
            "LB1/g;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    const-string v1, "SELECT * FROM filtering_log LIMIT "

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 12
    .line 13
    .line 14
    const-string p1, " OFFSET "

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    new-instance p2, Ljava/util/ArrayList;

    .line 27
    .line 28
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, LA1/d;->b:Lh4/a;

    .line 32
    .line 33
    sget-object v1, LC1/a;->c:LC1/a;

    .line 34
    .line 35
    invoke-interface {v0, v1, p1}, Lh4/a;->A(Lh4/d;Ljava/lang/String;)Le4/e;

    .line 36
    .line 37
    .line 38
    move-result-object p1

    .line 39
    invoke-virtual {p1}, Le4/e;->a()Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    check-cast p1, Lh4/g;

    .line 44
    .line 45
    if-nez p1, :cond_0

    .line 46
    .line 47
    invoke-static {}, Lf7/q;->m()Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    return-object p1

    .line 52
    :cond_0
    :try_start_0
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    if-eqz v1, :cond_3

    .line 61
    .line 62
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Lh4/e;

    .line 67
    .line 68
    const-string v2, "event"

    .line 69
    .line 70
    invoke-interface {v1, v2}, Lh4/e;->d(Ljava/lang/String;)Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    if-nez v2, :cond_2

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_2
    const-string v3, "id"

    .line 78
    .line 79
    invoke-interface {v1, v3}, Lh4/e;->a(Ljava/lang/String;)Ljava/lang/Long;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    if-eqz v1, :cond_1

    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 86
    .line 87
    .line 88
    move-result-wide v3

    .line 89
    new-instance v1, LB1/g;

    .line 90
    .line 91
    invoke-direct {v1, v2}, LB1/g;-><init>(Ljava/lang/String;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v1, v3, v4}, LB1/g;->c(J)V

    .line 95
    .line 96
    .line 97
    invoke-interface {p2, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    goto :goto_0

    .line 101
    :catchall_0
    move-exception p2

    .line 102
    goto :goto_1

    .line 103
    :cond_3
    sget-object v0, Le7/E;->a:Le7/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 104
    .line 105
    const/4 v0, 0x0

    .line 106
    invoke-static {p1, v0}, Lr7/a;->a(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 107
    .line 108
    .line 109
    return-object p2

    .line 110
    :goto_1
    :try_start_1
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 111
    :catchall_1
    move-exception v0

    .line 112
    invoke-static {p1, p2}, Lr7/a;->a(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    .line 113
    .line 114
    .line 115
    throw v0
.end method

.method public Y2(Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LB1/g;",
            ">;)V"
        }
    .end annotation

    .line 1
    const-string v0, "list"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, LC1/a;->c:LC1/a;

    .line 7
    .line 8
    new-instance v1, Ljava/util/ArrayList;

    .line 9
    .line 10
    const/16 v2, 0xa

    .line 11
    .line 12
    invoke-static {p1, v2}, Lf7/q;->x(Ljava/lang/Iterable;I)I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    check-cast v2, LB1/g;

    .line 34
    .line 35
    new-instance v3, Li4/d$c;

    .line 36
    .line 37
    invoke-virtual {v2}, LB1/g;->b()J

    .line 38
    .line 39
    .line 40
    move-result-wide v4

    .line 41
    invoke-direct {v3, v4, v5}, Li4/d$c;-><init>(J)V

    .line 42
    .line 43
    .line 44
    const-string v4, "id"

    .line 45
    .line 46
    invoke-static {v4, v3}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    new-instance v4, Li4/d$e;

    .line 51
    .line 52
    invoke-virtual {v2}, LB1/g;->a()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v2

    .line 56
    invoke-direct {v4, v2}, Li4/d$e;-><init>(Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-string v2, "event"

    .line 60
    .line 61
    invoke-static {v2, v4}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    filled-new-array {v3, v2}, [Le7/n;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-static {v2}, Lf7/L;->k([Le7/n;)Ljava/util/Map;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_0
    invoke-static {v1}, Lf7/q;->b1(Ljava/util/Collection;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    new-instance v1, Lk4/a;

    .line 82
    .line 83
    invoke-direct {v1, v0, p1}, Lk4/a;-><init>(Lh4/d;Ljava/util/List;)V

    .line 84
    .line 85
    .line 86
    iget-object p1, p0, LA1/d;->b:Lh4/a;

    .line 87
    .line 88
    invoke-interface {p1, v1}, Lh4/a;->N0(Lk4/a;)Z

    .line 89
    .line 90
    .line 91
    return-void
.end method

.method public Z2(Ljava/util/Set;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "+",
            "LG/f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA1/d;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterRequestsOrigins:Lz1/p;

    .line 4
    .line 5
    new-instance v2, LA1/d$h;

    .line 6
    .line 7
    invoke-direct {v2, p0}, LA1/d$h;-><init>(LA1/d;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1, p1, v2}, Lo4/b;->i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public a3(Ljava/util/Set;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "+",
            "LG/g;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA1/d;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterRequestsTypes:Lz1/p;

    .line 4
    .line 5
    new-instance v2, LA1/d$j;

    .line 6
    .line 7
    invoke-direct {v2, p0}, LA1/d$j;-><init>(LA1/d;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1, p1, v2}, Lo4/b;->i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public c2(Ljava/util/Set;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA1/d;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterCompanies:Lz1/p;

    .line 4
    .line 5
    new-instance v2, LA1/d$d;

    .line 6
    .line 7
    invoke-direct {v2, p0}, LA1/d$d;-><init>(LA1/d;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1, p1, v2}, Lo4/b;->i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public e2(Ljava/util/Set;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "+",
            "Ld3/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LA1/d;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->FilterResourceTypes:Lz1/p;

    .line 4
    .line 5
    new-instance v2, LA1/d$l;

    .line 6
    .line 7
    invoke-direct {v2, p0}, LA1/d$l;-><init>(LA1/d;)V

    .line 8
    .line 9
    .line 10
    invoke-interface {v0, v1, p1, v2}, Lo4/b;->i(Le4/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public z()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, LA1/d;->a:Lo4/b;

    .line 2
    .line 3
    sget-object v1, Lz1/p;->ShowUniqueUrlsOnly:Lz1/p;

    .line 4
    .line 5
    iget-object v2, p0, LA1/d;->j:Ljava/lang/Boolean;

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
