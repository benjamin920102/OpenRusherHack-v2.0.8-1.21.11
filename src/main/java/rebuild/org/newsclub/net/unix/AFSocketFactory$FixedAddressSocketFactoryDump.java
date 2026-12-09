package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory.class
public final class AFSocketFactory$FixedAddressSocketFactoryDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory", "Lorg/newsclub/net/unix/AFSocketFactory<Lorg/newsclub/net/unix/AFSocketAddress;>;", "org/newsclub/net/unix/AFSocketFactory", null);

classWriter.visitSource("AFSocketFactory.java", null);

classWriter.visitInnerClass("org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory", "org/newsclub/net/unix/AFSocketFactory", "FixedAddressSocketFactory", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory$1", null, null, 0);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "forceAddr", "Ljava/net/SocketAddress;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "(Ljava/net/SocketAddress;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(148, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketFactory", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(149, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/net/SocketAddress");
methodVisitor.visitFieldInsn(PUTFIELD, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory", "forceAddr", "Ljava/net/SocketAddress;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(150, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("address", "Ljava/net/SocketAddress;", null, label0, label3, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isHostnameSupported", "(Ljava/lang/String;)Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(154, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("host", "Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "addressFromHost", "(Ljava/lang/String;I)Ljava/net/SocketAddress;", null, new String[] { "java/net/SocketException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(159, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory", "forceAddr", "Ljava/net/SocketAddress;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("host", "Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("port", "I", null, label0, label1, 2);
methodVisitor.visitMaxs(1, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "createSocket", "()Ljava/net/Socket;", null, new String[] { "java/net/SocketException" });
methodVisitor.visitCode();
Label label0 = new Label();
Label label1 = new Label();
Label label2 = new Label();
methodVisitor.visitTryCatchBlock(label0, label1, label2, "java/net/SocketException");
Label label3 = new Label();
Label label4 = new Label();
methodVisitor.visitTryCatchBlock(label3, label4, label2, "java/net/SocketException");
Label label5 = new Label();
methodVisitor.visitTryCatchBlock(label0, label1, label5, "java/io/IOException");
methodVisitor.visitTryCatchBlock(label3, label4, label5, "java/io/IOException");
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(165, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory", "forceAddr", "Ljava/net/SocketAddress;");
methodVisitor.visitTypeInsn(INSTANCEOF, "org/newsclub/net/unix/AFSocketAddress");
methodVisitor.visitJumpInsn(IFEQ, label3);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(166, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory", "forceAddr", "Ljava/net/SocketAddress;");
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFSocketAddress");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocketAddress", "getAddressFamily", "()Lorg/newsclub/net/unix/AFAddressFamily;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFAddressFamily", "newSocket", "()Lorg/newsclub/net/unix/AFSocket;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(167, label7);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory", "forceAddr", "Ljava/net/SocketAddress;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocket", "forceConnectAddress", "(Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFSocket;", false);
methodVisitor.visitInsn(POP);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(168, label8);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitLabel(label1);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(170, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory$1");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory$1", "<init>", "(Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;)V", false);
methodVisitor.visitLabel(label4);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(182, label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/net/SocketException"});
methodVisitor.visitVarInsn(ASTORE, 1);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(183, label9);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(184, label5);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/io/IOException"});
methodVisitor.visitVarInsn(ASTORE, 1);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(185, label10);
methodVisitor.visitTypeInsn(NEW, "java/net/SocketException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/net/SocketException", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/net/SocketException", "initCause", "(Ljava/lang/Throwable;)Ljava/lang/Throwable;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "java/net/SocketException");
methodVisitor.visitInsn(ATHROW);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("socket", "Lorg/newsclub/net/unix/AFSocket;", "Lorg/newsclub/net/unix/AFSocket<*>;", label7, label3, 1);
methodVisitor.visitLocalVariable("e", "Ljava/net/SocketException;", null, label9, label5, 1);
methodVisitor.visitLocalVariable("e", "Ljava/io/IOException;", null, label10, label11, 1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;", null, label0, label11, 0);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "connectTo", "(Lorg/newsclub/net/unix/AFSocketAddress;)Ljava/net/Socket;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(191, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory", "createSocket", "()Ljava/net/Socket;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(192, label1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory", "forceAddr", "Ljava/net/SocketAddress;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/net/Socket", "connect", "(Ljava/net/SocketAddress;)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(193, label2);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("addr", "Lorg/newsclub/net/unix/AFSocketAddress;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("sock", "Ljava/net/Socket;", null, label1, label3, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC | ACC_SYNTHETIC, "access$000", "(Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;)Ljava/net/SocketAddress;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(139, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory", "forceAddr", "Ljava/net/SocketAddress;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("x0", "Lorg/newsclub/net/unix/AFSocketFactory$FixedAddressSocketFactory;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
