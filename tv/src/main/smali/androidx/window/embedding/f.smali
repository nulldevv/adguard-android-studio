.class public final synthetic Landroidx/window/embedding/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Landroidx/window/embedding/ExtensionEmbeddingBackend$SplitListenerWrapper;

.field public final synthetic i:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Landroidx/window/embedding/ExtensionEmbeddingBackend$SplitListenerWrapper;Ljava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/window/embedding/f;->e:Landroidx/window/embedding/ExtensionEmbeddingBackend$SplitListenerWrapper;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/window/embedding/f;->i:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/window/embedding/f;->e:Landroidx/window/embedding/ExtensionEmbeddingBackend$SplitListenerWrapper;

    .line 2
    .line 3
    iget-object v1, p0, Landroidx/window/embedding/f;->i:Ljava/util/List;

    .line 4
    .line 5
    invoke-static {v0, v1}, Landroidx/window/embedding/ExtensionEmbeddingBackend$SplitListenerWrapper;->a(Landroidx/window/embedding/ExtensionEmbeddingBackend$SplitListenerWrapper;Ljava/util/List;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
