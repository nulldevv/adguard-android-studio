.class public abstract Lw8/p;
.super Lw8/o;
.source "DeserializedPackageFragmentImpl.kt"


# instance fields
.field public final o:Lf8/a;

.field public final p:Ly8/f;

.field public final q:Lf8/d;

.field public final r:Lw8/z;

.field public s:Ld8/m;

.field public t:Lt8/h;


# direct methods
.method public constructor <init>(Li8/c;Lz8/n;LJ7/H;Ld8/m;Lf8/a;Ly8/f;)V
    .locals 1

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "storageManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "module"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string v0, "proto"

    .line 17
    .line 18
    invoke-static {p4, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v0, "metadataVersion"

    .line 22
    .line 23
    invoke-static {p5, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-direct {p0, p1, p2, p3}, Lw8/o;-><init>(Li8/c;Lz8/n;LJ7/H;)V

    .line 27
    .line 28
    .line 29
    iput-object p5, p0, Lw8/p;->o:Lf8/a;

    .line 30
    .line 31
    iput-object p6, p0, Lw8/p;->p:Ly8/f;

    .line 32
    .line 33
    new-instance p1, Lf8/d;

    .line 34
    .line 35
    invoke-virtual {p4}, Ld8/m;->O()Ld8/p;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    const-string p3, "getStrings(...)"

    .line 40
    .line 41
    invoke-static {p2, p3}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p4}, Ld8/m;->N()Ld8/o;

    .line 45
    .line 46
    .line 47
    move-result-object p3

    .line 48
    const-string p6, "getQualifiedNames(...)"

    .line 49
    .line 50
    invoke-static {p3, p6}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-direct {p1, p2, p3}, Lf8/d;-><init>(Ld8/p;Ld8/o;)V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Lw8/p;->q:Lf8/d;

    .line 57
    .line 58
    new-instance p2, Lw8/z;

    .line 59
    .line 60
    new-instance p3, Lw8/p$a;

    .line 61
    .line 62
    invoke-direct {p3, p0}, Lw8/p$a;-><init>(Lw8/p;)V

    .line 63
    .line 64
    .line 65
    invoke-direct {p2, p4, p1, p5, p3}, Lw8/z;-><init>(Ld8/m;Lf8/c;Lf8/a;Lkotlin/jvm/functions/Function1;)V

    .line 66
    .line 67
    .line 68
    iput-object p2, p0, Lw8/p;->r:Lw8/z;

    .line 69
    .line 70
    iput-object p4, p0, Lw8/p;->s:Ld8/m;

    .line 71
    .line 72
    return-void
.end method

.method public static final synthetic J0(Lw8/p;)Ly8/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lw8/p;->p:Ly8/f;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public bridge synthetic G0()Lw8/h;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lw8/p;->K0()Lw8/z;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public I0(Lw8/k;)V
    .locals 11

    .line 1
    const-string v0, "components"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lw8/p;->s:Ld8/m;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v1, 0x0

    .line 11
    iput-object v1, p0, Lw8/p;->s:Ld8/m;

    .line 12
    .line 13
    new-instance v1, Ly8/i;

    .line 14
    .line 15
    invoke-virtual {v0}, Ld8/m;->M()Ld8/l;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    const-string v0, "getPackage(...)"

    .line 20
    .line 21
    invoke-static {v4, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-object v5, p0, Lw8/p;->q:Lf8/d;

    .line 25
    .line 26
    iget-object v6, p0, Lw8/p;->o:Lf8/a;

    .line 27
    .line 28
    iget-object v7, p0, Lw8/p;->p:Ly8/f;

    .line 29
    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    .line 34
    .line 35
    const-string v2, "scope of "

    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v9

    .line 47
    new-instance v10, Lw8/p$b;

    .line 48
    .line 49
    invoke-direct {v10, p0}, Lw8/p$b;-><init>(Lw8/p;)V

    .line 50
    .line 51
    .line 52
    move-object v2, v1

    .line 53
    move-object v3, p0

    .line 54
    move-object v8, p1

    .line 55
    invoke-direct/range {v2 .. v10}, Ly8/i;-><init>(LJ7/L;Ld8/l;Lf8/c;Lf8/a;Ly8/f;Lw8/k;Ljava/lang/String;Lt7/a;)V

    .line 56
    .line 57
    .line 58
    iput-object v1, p0, Lw8/p;->t:Lt8/h;

    .line 59
    .line 60
    return-void

    .line 61
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 62
    .line 63
    const-string v0, "Repeated call to DeserializedPackageFragmentImpl::initialize"

    .line 64
    .line 65
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 70
    .line 71
    .line 72
    throw p1
.end method

.method public K0()Lw8/z;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/p;->r:Lw8/z;

    .line 2
    .line 3
    return-object v0
.end method

.method public p()Lt8/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lw8/p;->t:Lt8/h;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const-string v0, "_memberScope"

    .line 6
    .line 7
    invoke-static {v0}, Lkotlin/jvm/internal/p;->x(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :cond_0
    return-object v0
.end method
