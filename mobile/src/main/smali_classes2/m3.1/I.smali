.class public final synthetic Lm3/I;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lm3/K;

.field public final synthetic i:Lm3/s;

.field public final synthetic j:Lt7/a;


# direct methods
.method public synthetic constructor <init>(Lm3/K;Lm3/s;Lt7/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm3/I;->e:Lm3/K;

    .line 5
    .line 6
    iput-object p2, p0, Lm3/I;->i:Lm3/s;

    .line 7
    .line 8
    iput-object p3, p0, Lm3/I;->j:Lt7/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lm3/I;->e:Lm3/K;

    .line 2
    .line 3
    iget-object v1, p0, Lm3/I;->i:Lm3/s;

    .line 4
    .line 5
    iget-object v2, p0, Lm3/I;->j:Lt7/a;

    .line 6
    .line 7
    invoke-static {v0, v1, v2}, Lm3/K;->k(Lm3/K;Lm3/s;Lt7/a;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
