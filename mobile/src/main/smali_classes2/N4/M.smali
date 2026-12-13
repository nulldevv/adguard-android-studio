.class public final synthetic LN4/M;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:LN4/N;


# direct methods
.method public synthetic constructor <init>(LN4/N;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN4/M;->e:LN4/N;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LN4/M;->e:LN4/N;

    .line 2
    .line 3
    invoke-static {v0}, LN4/N;->a(LN4/N;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
