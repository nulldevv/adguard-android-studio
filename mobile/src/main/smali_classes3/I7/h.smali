.class public LI7/h;
.super Ljava/lang/Object;

# interfaces
.implements LK8/b$c;


# instance fields
.field public final a:LI7/i;


# direct methods
.method public constructor <init>(LI7/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI7/h;->a:LI7/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 1

    .line 1
    iget-object v0, p0, LI7/h;->a:LI7/i;

    .line 2
    .line 3
    check-cast p1, LJ7/e;

    .line 4
    .line 5
    invoke-static {v0, p1}, LI7/i;->j(LI7/i;LJ7/e;)Ljava/lang/Iterable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
