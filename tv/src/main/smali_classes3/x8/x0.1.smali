.class public Lx8/x0;
.super Ljava/lang/Thread;
.source "ResolveThread.java"


# instance fields
.field public e:Lx8/X;

.field public i:Ljava/lang/Object;

.field public j:Lx8/A0;

.field public k:Lx8/y0;


# direct methods
.method public constructor <init>(Lx8/y0;Lx8/X;Ljava/lang/Object;Lx8/A0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lx8/x0;->k:Lx8/y0;

    .line 5
    .line 6
    iput-object p2, p0, Lx8/x0;->e:Lx8/X;

    .line 7
    .line 8
    iput-object p3, p0, Lx8/x0;->i:Ljava/lang/Object;

    .line 9
    .line 10
    iput-object p4, p0, Lx8/x0;->j:Lx8/A0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lx8/x0;->k:Lx8/y0;

    .line 2
    .line 3
    iget-object v1, p0, Lx8/x0;->e:Lx8/X;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lx8/y0;->b(Lx8/X;)Lx8/X;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lx8/x0;->j:Lx8/A0;

    .line 10
    .line 11
    iget-object v2, p0, Lx8/x0;->i:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-interface {v1, v2, v0}, Lx8/A0;->b(Ljava/lang/Object;Lx8/X;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception v0

    .line 18
    iget-object v1, p0, Lx8/x0;->j:Lx8/A0;

    .line 19
    .line 20
    iget-object v2, p0, Lx8/x0;->i:Ljava/lang/Object;

    .line 21
    .line 22
    invoke-interface {v1, v2, v0}, Lx8/A0;->a(Ljava/lang/Object;Ljava/lang/Exception;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method
