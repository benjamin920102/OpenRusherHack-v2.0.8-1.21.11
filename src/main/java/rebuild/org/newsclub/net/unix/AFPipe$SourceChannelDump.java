package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFPipe$SourceChannel.class
public final class AFPipe$SourceChannelDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/newsclub/net/unix/AFPipe$SourceChannel", null, "java/nio/channels/Pipe$SourceChannel", new String[] { "org/newsclub/net/unix/FileDescriptorAccess" });

classWriter.visitSource("AFPipe.java", null);

classWriter.visitInnerClass("org/newsclub/net/unix/AFPipe$SourceChannel", "org/newsclub/net/unix/AFPipe", "SourceChannel", ACC_PUBLIC | ACC_FINAL);

classWriter.visitInnerClass("java/nio/channels/Pipe$SourceChannel", "java/nio/channels/Pipe", "SourceChannel", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT);

{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "this$0", "Lorg/newsclub/net/unix/AFPipe;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Lorg/newsclub/net/unix/AFPipe;Ljava/nio/channels/spi/SelectorProvider;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(91, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "org/newsclub/net/unix/AFPipe$SourceChannel", "this$0", "Lorg/newsclub/net/unix/AFPipe;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(92, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/nio/channels/Pipe$SourceChannel", "<init>", "(Ljava/nio/channels/spi/SelectorProvider;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(93, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFPipe$SourceChannel;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("this$0", "Lorg/newsclub/net/unix/AFPipe;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("provider", "Ljava/nio/channels/spi/SelectorProvider;", null, label0, label3, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "read", "([Ljava/nio/ByteBuffer;II)J", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(97, label0);
methodVisitor.visitVarInsn(ILOAD, 3);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(98, label2);
methodVisitor.visitInsn(LCONST_0);
methodVisitor.visitInsn(LRETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(100, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFPipe$SourceChannel", "read", "(Ljava/nio/ByteBuffer;)I", false);
methodVisitor.visitInsn(I2L);
methodVisitor.visitInsn(LRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFPipe$SourceChannel;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("dsts", "[Ljava/nio/ByteBuffer;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("offset", "I", null, label0, label3, 2);
methodVisitor.visitLocalVariable("length", "I", null, label0, label3, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "read", "([Ljava/nio/ByteBuffer;)J", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(105, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFPipe$SourceChannel", "read", "([Ljava/nio/ByteBuffer;II)J", false);
methodVisitor.visitInsn(LRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFPipe$SourceChannel;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("dsts", "[Ljava/nio/ByteBuffer;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "read", "(Ljava/nio/ByteBuffer;)I", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(110, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFPipe$SourceChannel", "this$0", "Lorg/newsclub/net/unix/AFPipe;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFPipe", "access$100", "(Lorg/newsclub/net/unix/AFPipe;)Lorg/newsclub/net/unix/AFCore;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFPipe$SourceChannel", "this$0", "Lorg/newsclub/net/unix/AFPipe;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFPipe", "access$000", "(Lorg/newsclub/net/unix/AFPipe;)I", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFCore", "read", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)I", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFPipe$SourceChannel;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("dst", "Ljava/nio/ByteBuffer;", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "implConfigureBlocking", "(Z)V", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(115, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFPipe$SourceChannel", "this$0", "Lorg/newsclub/net/unix/AFPipe;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFPipe", "access$100", "(Lorg/newsclub/net/unix/AFPipe;)Lorg/newsclub/net/unix/AFCore;", false);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFCore", "implConfigureBlocking", "(Z)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(116, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFPipe$SourceChannel;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("block", "Z", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "implCloseSelectableChannel", "()V", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(120, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFPipe$SourceChannel", "this$0", "Lorg/newsclub/net/unix/AFPipe;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFPipe", "access$100", "(Lorg/newsclub/net/unix/AFPipe;)Lorg/newsclub/net/unix/AFCore;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFCore", "close", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(121, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFPipe$SourceChannel;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getFileDescriptor", "()Ljava/io/FileDescriptor;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(125, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFPipe$SourceChannel", "this$0", "Lorg/newsclub/net/unix/AFPipe;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFPipe", "access$100", "(Lorg/newsclub/net/unix/AFPipe;)Lorg/newsclub/net/unix/AFCore;", false);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFCore", "fd", "Ljava/io/FileDescriptor;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFPipe$SourceChannel;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
