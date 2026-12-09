package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFSelectorProvider.class
public final class AFSelectorProviderDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "org/newsclub/net/unix/AFSelectorProvider", "<A:Lorg/newsclub/net/unix/AFSocketAddress;>Ljava/nio/channels/spi/SelectorProvider;", "java/nio/channels/spi/SelectorProvider", null);

classWriter.visitSource("AFSelectorProvider.java", null);

{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/nio/channels/spi/SelectorProvider", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(40, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "newPipe", "(Z)Lorg/newsclub/net/unix/AFPipe;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(50, label0);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFPipe");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFPipe", "<init>", "(Lorg/newsclub/net/unix/AFSelectorProvider;Z)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label1, 0);
methodVisitor.visitLocalVariable("selectable", "Z", null, label0, label1, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "newSocketPair", "(Lorg/newsclub/net/unix/AFSomeSocket;Lorg/newsclub/net/unix/AFSomeSocket;)Lorg/newsclub/net/unix/AFSocketPair;", "<Y::Lorg/newsclub/net/unix/AFSomeSocket;>(TY;TY;)Lorg/newsclub/net/unix/AFSocketPair<TY;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "newSocket", "()Lorg/newsclub/net/unix/AFSocket;", "()Lorg/newsclub/net/unix/AFSocket<TA;>;", new String[] { "java/io/IOException" });
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "protocolFamily", "()Ljava/net/ProtocolFamily;", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "addressFamily", "()Lorg/newsclub/net/unix/AFAddressFamily;", "()Lorg/newsclub/net/unix/AFAddressFamily<TA;>;", null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, TypePath.fromString("0;"), "Lorg/eclipse/jdt/annotation/NonNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_FINAL, "domainId", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(91, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "addressFamily", "()Lorg/newsclub/net/unix/AFAddressFamily;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFAddressFamily", "getDomain", "()I", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "openSocketChannelPair", "()Lorg/newsclub/net/unix/AFSocketPair;", "()Lorg/newsclub/net/unix/AFSocketPair<+Lorg/newsclub/net/unix/AFSocketChannel<TA;>;>;", new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(102, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "openSocketChannel", "()Lorg/newsclub/net/unix/AFSocketChannel;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(103, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "openSocketChannel", "()Lorg/newsclub/net/unix/AFSocketChannel;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(105, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "domainId", "()I", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocketChannel", "getAFCore", "()Lorg/newsclub/net/unix/AFSocketCore;", false);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFSocketCore", "fd", "Ljava/io/FileDescriptor;");
methodVisitor.visitVarInsn(ALOAD, 2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(106, label3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocketChannel", "getAFCore", "()Lorg/newsclub/net/unix/AFSocketCore;", false);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFSocketCore", "fd", "Ljava/io/FileDescriptor;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(105, label4);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/NativeUnixSocket", "socketPair", "(IILjava/io/FileDescriptor;Ljava/io/FileDescriptor;)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(108, label5);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocketChannel", "socket", "()Lorg/newsclub/net/unix/AFSocket;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocket", "internalDummyConnect", "()V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(109, label6);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocketChannel", "socket", "()Lorg/newsclub/net/unix/AFSocket;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocket", "internalDummyConnect", "()V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(111, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "newSocketPair", "(Lorg/newsclub/net/unix/AFSomeSocket;Lorg/newsclub/net/unix/AFSomeSocket;)Lorg/newsclub/net/unix/AFSocketPair;", false);
methodVisitor.visitInsn(ARETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label8, 0);
methodVisitor.visitLocalVariable("s1", "Lorg/newsclub/net/unix/AFSocketChannel;", "Lorg/newsclub/net/unix/AFSocketChannel<TA;>;", label1, label8, 1);
methodVisitor.visitLocalVariable("s2", "Lorg/newsclub/net/unix/AFSocketChannel;", "Lorg/newsclub/net/unix/AFSocketChannel<TA;>;", label2, label8, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "openDatagramChannelPair", "()Lorg/newsclub/net/unix/AFSocketPair;", "()Lorg/newsclub/net/unix/AFSocketPair<+Lorg/newsclub/net/unix/AFDatagramChannel<TA;>;>;", new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(122, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "protocolFamily", "()Ljava/net/ProtocolFamily;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(123, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "openDatagramChannel", "(Ljava/net/ProtocolFamily;)Lorg/newsclub/net/unix/AFDatagramChannel;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(124, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "openDatagramChannel", "(Ljava/net/ProtocolFamily;)Lorg/newsclub/net/unix/AFDatagramChannel;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(126, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "domainId", "()I", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFDatagramChannel", "getAFCore", "()Lorg/newsclub/net/unix/AFSocketCore;", false);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFSocketCore", "fd", "Ljava/io/FileDescriptor;");
methodVisitor.visitVarInsn(ALOAD, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(127, label4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFDatagramChannel", "getAFCore", "()Lorg/newsclub/net/unix/AFSocketCore;", false);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFSocketCore", "fd", "Ljava/io/FileDescriptor;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(126, label5);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/NativeUnixSocket", "socketPair", "(IILjava/io/FileDescriptor;Ljava/io/FileDescriptor;)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(129, label6);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFDatagramChannel", "socket", "()Lorg/newsclub/net/unix/AFDatagramSocket;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFDatagramSocket", "internalDummyBind", "()V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(130, label7);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFDatagramChannel", "socket", "()Lorg/newsclub/net/unix/AFDatagramSocket;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFDatagramSocket", "internalDummyBind", "()V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(131, label8);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFDatagramChannel", "socket", "()Lorg/newsclub/net/unix/AFDatagramSocket;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFDatagramSocket", "internalDummyConnect", "()V", false);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(132, label9);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFDatagramChannel", "socket", "()Lorg/newsclub/net/unix/AFDatagramSocket;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFDatagramSocket", "internalDummyConnect", "()V", false);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(134, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "newSocketPair", "(Lorg/newsclub/net/unix/AFSomeSocket;Lorg/newsclub/net/unix/AFSomeSocket;)Lorg/newsclub/net/unix/AFSocketPair;", false);
methodVisitor.visitInsn(ARETURN);
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label11, 0);
methodVisitor.visitLocalVariable("pf", "Ljava/net/ProtocolFamily;", null, label1, label11, 1);
methodVisitor.visitLocalVariable("s1", "Lorg/newsclub/net/unix/AFDatagramChannel;", "Lorg/newsclub/net/unix/AFDatagramChannel<TA;>;", label2, label11, 2);
methodVisitor.visitLocalVariable("s2", "Lorg/newsclub/net/unix/AFDatagramChannel;", "Lorg/newsclub/net/unix/AFDatagramChannel<TA;>;", label3, label11, 3);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "openDatagramChannel", "()Lorg/newsclub/net/unix/AFDatagramChannel;", "()Lorg/newsclub/net/unix/AFDatagramChannel<TA;>;", new String[] { "java/io/IOException" });
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "openDatagramChannel", "(Ljava/net/ProtocolFamily;)Lorg/newsclub/net/unix/AFDatagramChannel;", "(Ljava/net/ProtocolFamily;)Lorg/newsclub/net/unix/AFDatagramChannel<TA;>;", new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(142, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "protocolFamily", "()Ljava/net/ProtocolFamily;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/net/ProtocolFamily", "name", "()Ljava/lang/String;", true);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/net/ProtocolFamily", "name", "()Ljava/lang/String;", true);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(143, label2);
methodVisitor.visitTypeInsn(NEW, "java/lang/UnsupportedOperationException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("Unsupported protocol family");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/UnsupportedOperationException", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(145, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "openDatagramChannel", "()Lorg/newsclub/net/unix/AFDatagramChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label3, 0);
methodVisitor.visitLocalVariable("family", "Ljava/net/ProtocolFamily;", null, label0, label3, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "openPipe", "()Lorg/newsclub/net/unix/AFPipe;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(150, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSelectorProvider", "newPipe", "(Z)Lorg/newsclub/net/unix/AFPipe;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_FINAL, "openSelectablePipe", "()Lorg/newsclub/net/unix/AFPipe;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(160, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSelectorProvider", "newPipe", "(Z)Lorg/newsclub/net/unix/AFPipe;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "openSelector", "()Ljava/nio/channels/spi/AbstractSelector;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(165, label0);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSelector");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSelector", "<init>", "(Lorg/newsclub/net/unix/AFSelectorProvider;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "openServerSocketChannel", "()Lorg/newsclub/net/unix/AFServerSocketChannel;", "()Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", new String[] { "java/io/IOException" });
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "openServerSocketChannel", "(Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFServerSocketChannel;", "(Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", new String[] { "java/io/IOException" });
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "openSocketChannel", "()Lorg/newsclub/net/unix/AFSocketChannel;", "()Lorg/newsclub/net/unix/AFSocketChannel<TA;>;", new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(183, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "newSocket", "()Lorg/newsclub/net/unix/AFSocket;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocket", "getChannel", "()Lorg/newsclub/net/unix/AFSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "openSocketChannel", "(Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFSocketChannel;", "(Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFSocketChannel<TA;>;", new String[] { "java/io/IOException" });
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openSocketChannel", "()Ljava/nio/channels/SocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "openSocketChannel", "()Lorg/newsclub/net/unix/AFSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openServerSocketChannel", "()Ljava/nio/channels/ServerSocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "openServerSocketChannel", "()Lorg/newsclub/net/unix/AFServerSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openPipe", "()Ljava/nio/channels/Pipe;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "openPipe", "()Lorg/newsclub/net/unix/AFPipe;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openDatagramChannel", "(Ljava/net/ProtocolFamily;)Ljava/nio/channels/DatagramChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "openDatagramChannel", "(Ljava/net/ProtocolFamily;)Lorg/newsclub/net/unix/AFDatagramChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openDatagramChannel", "()Ljava/nio/channels/DatagramChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSelectorProvider", "openDatagramChannel", "()Lorg/newsclub/net/unix/AFDatagramChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
