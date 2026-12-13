.class public Lm8/c;
.super Ljava/lang/Object;

# interfaces
.implements LB8/e$a;


# instance fields
.field public final a:Z

.field public final b:LJ7/a;

.field public final c:LJ7/a;


# direct methods
.method public constructor <init>(ZLJ7/a;LJ7/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lm8/c;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, Lm8/c;->b:LJ7/a;

    .line 7
    .line 8
    iput-object p3, p0, Lm8/c;->c:LJ7/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(LA8/h0;LA8/h0;)Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lm8/c;->a:Z

    .line 2
    .line 3
    iget-object v1, p0, Lm8/c;->b:LJ7/a;

    .line 4
    .line 5
    iget-object v2, p0, Lm8/c;->c:LJ7/a;

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1, p2}, Lm8/d;->a(ZLJ7/a;LJ7/a;LA8/h0;LA8/h0;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
.end method
