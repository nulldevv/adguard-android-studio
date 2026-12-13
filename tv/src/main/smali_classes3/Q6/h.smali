.class public LQ6/h;
.super Ljava/lang/Object;

# interfaces
.implements LS7/b$c;


# instance fields
.field public final a:LQ6/i;


# direct methods
.method public constructor <init>(LQ6/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ6/h;->a:LQ6/i;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Ljava/lang/Iterable;
    .locals 1

    .line 1
    iget-object v0, p0, LQ6/h;->a:LQ6/i;

    .line 2
    .line 3
    check-cast p1, LR6/e;

    .line 4
    .line 5
    invoke-static {v0, p1}, LQ6/i;->j(LQ6/i;LR6/e;)Ljava/lang/Iterable;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
