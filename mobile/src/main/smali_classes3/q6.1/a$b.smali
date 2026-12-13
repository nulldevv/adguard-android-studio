.class public Lq6/a$b;
.super Ljava/lang/Object;
.source "AesCtrHmacStreaming.java"

# interfaces
.implements Lq6/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field public final a:Ljavax/crypto/spec/SecretKeySpec;

.field public final b:Ljavax/crypto/spec/SecretKeySpec;

.field public final c:Ljavax/crypto/Cipher;

.field public final d:Ljavax/crypto/Mac;

.field public final e:[B

.field public f:Ljava/nio/ByteBuffer;

.field public g:J

.field public final synthetic h:Lq6/a;


# direct methods
.method public constructor <init>(Lq6/a;[B)V
    .locals 4

    .line 1
    iput-object p1, p0, Lq6/a$b;->h:Lq6/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const-wide/16 v0, 0x0

    .line 7
    .line 8
    iput-wide v0, p0, Lq6/a$b;->g:J

    .line 9
    .line 10
    invoke-static {}, Lq6/a;->i()Ljavax/crypto/Cipher;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iput-object v2, p0, Lq6/a$b;->c:Ljavax/crypto/Cipher;

    .line 15
    .line 16
    invoke-static {p1}, Lq6/a;->j(Lq6/a;)Ljavax/crypto/Mac;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    iput-object v2, p0, Lq6/a$b;->d:Ljavax/crypto/Mac;

    .line 21
    .line 22
    iput-wide v0, p0, Lq6/a$b;->g:J

    .line 23
    .line 24
    invoke-static {p1}, Lq6/a;->k(Lq6/a;)[B

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {p1}, Lq6/a;->l(Lq6/a;)[B

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    iput-object v1, p0, Lq6/a$b;->e:[B

    .line 33
    .line 34
    invoke-virtual {p1}, Lq6/a;->e()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    invoke-static {v2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    iput-object v2, p0, Lq6/a$b;->f:Ljava/nio/ByteBuffer;

    .line 43
    .line 44
    invoke-virtual {p1}, Lq6/a;->e()I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    int-to-byte v3, v3

    .line 49
    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .line 50
    .line 51
    .line 52
    iget-object v2, p0, Lq6/a$b;->f:Ljava/nio/ByteBuffer;

    .line 53
    .line 54
    invoke-virtual {v2, v0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 55
    .line 56
    .line 57
    iget-object v2, p0, Lq6/a$b;->f:Ljava/nio/ByteBuffer;

    .line 58
    .line 59
    invoke-virtual {v2, v1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 60
    .line 61
    .line 62
    iget-object v1, p0, Lq6/a$b;->f:Ljava/nio/ByteBuffer;

    .line 63
    .line 64
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 65
    .line 66
    .line 67
    invoke-static {p1, v0, p2}, Lq6/a;->m(Lq6/a;[B[B)[B

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    invoke-static {p1, p2}, Lq6/a;->n(Lq6/a;[B)Ljavax/crypto/spec/SecretKeySpec;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    iput-object v0, p0, Lq6/a$b;->a:Ljavax/crypto/spec/SecretKeySpec;

    .line 76
    .line 77
    invoke-static {p1, p2}, Lq6/a;->o(Lq6/a;[B)Ljavax/crypto/spec/SecretKeySpec;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    iput-object p1, p0, Lq6/a$b;->b:Ljavax/crypto/spec/SecretKeySpec;

    .line 82
    .line 83
    return-void
.end method


# virtual methods
.method public declared-synchronized a(Ljava/nio/ByteBuffer;ZLjava/nio/ByteBuffer;)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p3}, Ljava/nio/Buffer;->position()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Lq6/a$b;->h:Lq6/a;

    .line 7
    .line 8
    iget-object v2, p0, Lq6/a$b;->e:[B

    .line 9
    .line 10
    iget-wide v3, p0, Lq6/a$b;->g:J

    .line 11
    .line 12
    invoke-static {v1, v2, v3, v4, p2}, Lq6/a;->p(Lq6/a;[BJZ)[B

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    iget-object v1, p0, Lq6/a$b;->c:Ljavax/crypto/Cipher;

    .line 17
    .line 18
    iget-object v2, p0, Lq6/a$b;->a:Ljavax/crypto/spec/SecretKeySpec;

    .line 19
    .line 20
    new-instance v3, Ljavax/crypto/spec/IvParameterSpec;

    .line 21
    .line 22
    invoke-direct {v3, p2}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V

    .line 23
    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    invoke-virtual {v1, v4, v2, v3}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 27
    .line 28
    .line 29
    iget-wide v1, p0, Lq6/a$b;->g:J

    .line 30
    .line 31
    const-wide/16 v3, 0x1

    .line 32
    .line 33
    add-long/2addr v1, v3

    .line 34
    iput-wide v1, p0, Lq6/a$b;->g:J

    .line 35
    .line 36
    iget-object v1, p0, Lq6/a$b;->c:Ljavax/crypto/Cipher;

    .line 37
    .line 38
    invoke-virtual {v1, p1, p3}, Ljavax/crypto/Cipher;->doFinal(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)I

    .line 39
    .line 40
    .line 41
    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 49
    .line 50
    .line 51
    iget-object v0, p0, Lq6/a$b;->d:Ljavax/crypto/Mac;

    .line 52
    .line 53
    iget-object v1, p0, Lq6/a$b;->b:Ljavax/crypto/spec/SecretKeySpec;

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Ljavax/crypto/Mac;->init(Ljava/security/Key;)V

    .line 56
    .line 57
    .line 58
    iget-object v0, p0, Lq6/a$b;->d:Ljavax/crypto/Mac;

    .line 59
    .line 60
    invoke-virtual {v0, p2}, Ljavax/crypto/Mac;->update([B)V

    .line 61
    .line 62
    .line 63
    iget-object p2, p0, Lq6/a$b;->d:Ljavax/crypto/Mac;

    .line 64
    .line 65
    invoke-virtual {p2, p1}, Ljavax/crypto/Mac;->update(Ljava/nio/ByteBuffer;)V

    .line 66
    .line 67
    .line 68
    iget-object p1, p0, Lq6/a$b;->d:Ljavax/crypto/Mac;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljavax/crypto/Mac;->doFinal()[B

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    iget-object p2, p0, Lq6/a$b;->h:Lq6/a;

    .line 75
    .line 76
    invoke-static {p2}, Lq6/a;->q(Lq6/a;)I

    .line 77
    .line 78
    .line 79
    move-result p2

    .line 80
    const/4 v0, 0x0

    .line 81
    invoke-virtual {p3, p1, v0, p2}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 82
    .line 83
    .line 84
    monitor-exit p0

    .line 85
    return-void

    .line 86
    :catchall_0
    move-exception p1

    .line 87
    monitor-exit p0

    .line 88
    throw p1
.end method

.method public declared-synchronized b(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;ZLjava/nio/ByteBuffer;)V
    .locals 5

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-virtual {p4}, Ljava/nio/Buffer;->position()I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    iget-object v1, p0, Lq6/a$b;->h:Lq6/a;

    .line 7
    .line 8
    iget-object v2, p0, Lq6/a$b;->e:[B

    .line 9
    .line 10
    iget-wide v3, p0, Lq6/a$b;->g:J

    .line 11
    .line 12
    invoke-static {v1, v2, v3, v4, p3}, Lq6/a;->p(Lq6/a;[BJZ)[B

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    iget-object v1, p0, Lq6/a$b;->c:Ljavax/crypto/Cipher;

    .line 17
    .line 18
    iget-object v2, p0, Lq6/a$b;->a:Ljavax/crypto/spec/SecretKeySpec;

    .line 19
    .line 20
    new-instance v3, Ljavax/crypto/spec/IvParameterSpec;

    .line 21
    .line 22
    invoke-direct {v3, p3}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V

    .line 23
    .line 24
    .line 25
    const/4 v4, 0x1

    .line 26
    invoke-virtual {v1, v4, v2, v3}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    .line 27
    .line 28
    .line 29
    iget-wide v1, p0, Lq6/a$b;->g:J

    .line 30
    .line 31
    const-wide/16 v3, 0x1

    .line 32
    .line 33
    add-long/2addr v1, v3

    .line 34
    iput-wide v1, p0, Lq6/a$b;->g:J

    .line 35
    .line 36
    iget-object v1, p0, Lq6/a$b;->c:Ljavax/crypto/Cipher;

    .line 37
    .line 38
    invoke-virtual {v1, p1, p4}, Ljavax/crypto/Cipher;->update(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)I

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lq6/a$b;->c:Ljavax/crypto/Cipher;

    .line 42
    .line 43
    invoke-virtual {p1, p2, p4}, Ljavax/crypto/Cipher;->doFinal(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;)I

    .line 44
    .line 45
    .line 46
    invoke-virtual {p4}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    .line 47
    .line 48
    .line 49
    move-result-object p1

    .line 50
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    .line 51
    .line 52
    .line 53
    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 54
    .line 55
    .line 56
    iget-object p2, p0, Lq6/a$b;->d:Ljavax/crypto/Mac;

    .line 57
    .line 58
    iget-object v0, p0, Lq6/a$b;->b:Ljavax/crypto/spec/SecretKeySpec;

    .line 59
    .line 60
    invoke-virtual {p2, v0}, Ljavax/crypto/Mac;->init(Ljava/security/Key;)V

    .line 61
    .line 62
    .line 63
    iget-object p2, p0, Lq6/a$b;->d:Ljavax/crypto/Mac;

    .line 64
    .line 65
    invoke-virtual {p2, p3}, Ljavax/crypto/Mac;->update([B)V

    .line 66
    .line 67
    .line 68
    iget-object p2, p0, Lq6/a$b;->d:Ljavax/crypto/Mac;

    .line 69
    .line 70
    invoke-virtual {p2, p1}, Ljavax/crypto/Mac;->update(Ljava/nio/ByteBuffer;)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lq6/a$b;->d:Ljavax/crypto/Mac;

    .line 74
    .line 75
    invoke-virtual {p1}, Ljavax/crypto/Mac;->doFinal()[B

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    iget-object p2, p0, Lq6/a$b;->h:Lq6/a;

    .line 80
    .line 81
    invoke-static {p2}, Lq6/a;->q(Lq6/a;)I

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    const/4 p3, 0x0

    .line 86
    invoke-virtual {p4, p1, p3, p2}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    .line 88
    .line 89
    monitor-exit p0

    .line 90
    return-void

    .line 91
    :catchall_0
    move-exception p1

    .line 92
    monitor-exit p0

    .line 93
    throw p1
.end method

.method public c()Ljava/nio/ByteBuffer;
    .locals 1

    .line 1
    iget-object v0, p0, Lq6/a$b;->f:Ljava/nio/ByteBuffer;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
