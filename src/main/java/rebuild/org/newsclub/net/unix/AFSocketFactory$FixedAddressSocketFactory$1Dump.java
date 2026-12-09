package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory$1.class
public final class AFSocketFactory$FixedAddressSocketFactory$1Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory$1", null, "java/net/Socket", null);

classWriter.visitSource("AFSocketFactory.java", null);

classWriter.visitOuterClass("org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory", "createSocket", "()Ljava/net/Socket;");

classWriter.visitInnerClass("org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory", "org/newsclub/net/unix/AFSocketFactory", "FixedAddressSocketFactory", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory$1", null, null, 0);

{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "this$0", "Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(170, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory$1", "this$0", "Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/net/Socket", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory$1;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("this$0", "Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "connect", "(Ljava/net/SocketAddress;)V", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(173, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory$1", "this$0", "Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory", "access$000", "(Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;)Ljava/net/SocketAddress;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/net/Socket", "connect", "(Ljava/net/SocketAddress;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(174, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory$1;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("endpoint", "Ljava/net/SocketAddress;", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "connect", "(Ljava/net/SocketAddress;I)V", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(178, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory$1", "this$0", "Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory", "access$000", "(Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;)Ljava/net/SocketAddress;", false);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/net/Socket", "connect", "(Ljava/net/SocketAddress;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(179, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory$1;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("endpoint", "Ljava/net/SocketAddress;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("timeout", "I", null, label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
