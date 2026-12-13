.class public final Le1/a$c;
.super LP2/a;
.source "FiltersUpdater.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "c"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0082\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\'\u0010\u000c\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\n0\t0\u0008H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Le1/a$c;",
        "LP2/a;",
        "",
        "id",
        "",
        "forceFullUpdate",
        "<init>",
        "(Le1/a;Ljava/lang/String;Z)V",
        "",
        "Lkotlin/Function0;",
        "Lm6/n;",
        "LP2/d;",
        "O0",
        "()Ljava/util/List;",
        "g",
        "Z",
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
.field public final g:Z

.field public final synthetic h:Le1/a;


# direct methods
.method public constructor <init>(Le1/a;Ljava/lang/String;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Z)V"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Le1/a$c;->h:Le1/a;

    .line 2
    invoke-static {p1}, Le1/a;->h(Le1/a;)Lp2/M;

    move-result-object p1

    invoke-direct {p0, p2, p1}, LP2/a;-><init>(Ljava/lang/String;Lp2/M;)V

    .line 3
    iput-boolean p3, p0, Le1/a$c;->g:Z

    return-void
.end method

.method public synthetic constructor <init>(Le1/a;Ljava/lang/String;ZILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 4
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Le1/a$c;-><init>(Le1/a;Ljava/lang/String;Z)V

    return-void
.end method

.method public static final synthetic V1(Le1/a$c;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Le1/a$c;->g:Z

    .line 2
    .line 3
    return p0
.end method


# virtual methods
.method public O0()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LB6/a<",
            "Lm6/n<",
            "LP2/d;",
            "Ljava/lang/Boolean;",
            ">;>;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Le1/a$c$a;

    .line 2
    .line 3
    iget-object v1, p0, Le1/a$c;->h:Le1/a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Le1/a$c$a;-><init>(Le1/a;)V

    .line 6
    .line 7
    .line 8
    new-instance v1, Le1/a$c$b;

    .line 9
    .line 10
    iget-object v2, p0, Le1/a$c;->h:Le1/a;

    .line 11
    .line 12
    invoke-direct {v1, p0, v2}, Le1/a$c$b;-><init>(Le1/a$c;Le1/a;)V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    new-array v2, v2, [LB6/a;

    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    aput-object v0, v2, v3

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    aput-object v1, v2, v0

    .line 23
    .line 24
    invoke-static {v2}, Ln6/q;->p([Ljava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    return-object v0
.end method
