.class public final synthetic LF2/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lv2/d;


# direct methods
.method public synthetic constructor <init>(Lv2/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LF2/b;->e:Lv2/d;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, LF2/b;->e:Lv2/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lv2/d;->a()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
