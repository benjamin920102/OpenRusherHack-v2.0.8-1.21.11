package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFUNIXSocketChannel.class
public final class AFUNIXSocketChannelDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/newsclub/net/unix/AFUNIXSocketChannel", "Lorg/newsclub/net/unix/AFSocketChannel<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;Lorg/newsclub/net/unix/AFUNIXSocketExtensions;", "org/newsclub/net/unix/AFSocketChannel", new String[] { "org/newsclub/net/unix/AFUNIXSocketExtensions" });

classWriter.visitSource("AFUNIXSocketChannel.java", null);

classWriter.visitInnerClass("org/newsclub/net/unix/AFSocketChannel$AFSocketSupplier", "org/newsclub/net/unix/AFSocketChannel", "AFSocketSupplier", ACC_PROTECTED | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Lorg/newsclub/net/unix/AFUNIXSocket;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(33, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFUNIXSelectorProvider", "getInstance", "()Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketChannel", "<init>", "(Lorg/newsclub/net/unix/AFSocket;Lorg/newsclub/net/unix/AFSelectorProvider;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(34, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSocketChannel;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("socket", "Lorg/newsclub/net/unix/AFUNIXSocket;", null, label0, label2, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "open", "()Lorg/newsclub/net/unix/AFUNIXSocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(43, label0);
methodVisitor.visitInvokeDynamicInsn("newInstance", "()Lorg/newsclub/net/unix/AFSocketChannel$AFSocketSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Lorg/newsclub/net/unix/AFSocket;"), new Handle(Opcodes.H_INVOKESTATIC, "org/newsclub/net/unix/AFUNIXSocket", "newLenientInstance", "()Lorg/newsclub/net/unix/AFUNIXSocket;", false), Type.getType("()Lorg/newsclub/net/unix/AFSocket;")});
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFSocketChannel", "open", "(Lorg/newsclub/net/unix/AFSocketChannel$AFSocketSupplier;)Lorg/newsclub/net/unix/AFSocketChannel;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFUNIXSocketChannel");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "open", "(Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFUNIXSocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(54, label0);
methodVisitor.visitInvokeDynamicInsn("newInstance", "()Lorg/newsclub/net/unix/AFSocketChannel$AFSocketSupplier;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("()Lorg/newsclub/net/unix/AFSocket;"), new Handle(Opcodes.H_INVOKESTATIC, "org/newsclub/net/unix/AFUNIXSocket", "newLenientInstance", "()Lorg/newsclub/net/unix/AFUNIXSocket;", false), Type.getType("()Lorg/newsclub/net/unix/AFSocket;")});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFSocketChannel", "open", "(Lorg/newsclub/net/unix/AFSocketChannel$AFSocketSupplier;Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFSocketChannel;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFUNIXSocketChannel");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("remote", "Ljava/net/SocketAddress;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getReceivedFileDescriptors", "()[Ljava/io/FileDescriptor;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(59, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSocketChannel", "getAFSocket", "()Lorg/newsclub/net/unix/AFSocket;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFUNIXSocketExtensions");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/newsclub/net/unix/AFUNIXSocketExtensions", "getReceivedFileDescriptors", "()[Ljava/io/FileDescriptor;", true);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSocketChannel;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "clearReceivedFileDescriptors", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(64, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSocketChannel", "getAFSocket", "()Lorg/newsclub/net/unix/AFSocket;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFUNIXSocketExtensions");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/newsclub/net/unix/AFUNIXSocketExtensions", "clearReceivedFileDescriptors", "()V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(65, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSocketChannel;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_VARARGS, "setOutboundFileDescriptors", "([Ljava/io/FileDescriptor;)V", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(69, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitJumpInsn(IFLE, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSocketChannel", "isConnected", "()Z", false);
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(70, label2);
methodVisitor.visitTypeInsn(NEW, "java/net/SocketException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("Not connected");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/net/SocketException", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(72, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSocketChannel", "getAFSocket", "()Lorg/newsclub/net/unix/AFSocket;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFUNIXSocketExtensions");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/newsclub/net/unix/AFUNIXSocketExtensions", "setOutboundFileDescriptors", "([Ljava/io/FileDescriptor;)V", true);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(73, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSocketChannel;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("fdescs", "[Ljava/io/FileDescriptor;", null, label0, label4, 1);
methodVisitor.visitMaxs(3, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "hasOutboundFileDescriptors", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(77, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSocketChannel", "getAFSocket", "()Lorg/newsclub/net/unix/AFSocket;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFUNIXSocketExtensions");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/newsclub/net/unix/AFUNIXSocketExtensions", "hasOutboundFileDescriptors", "()Z", true);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSocketChannel;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getPeerCredentials", "()Lorg/newsclub/net/unix/AFUNIXSocketCredentials;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(82, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSocketChannel", "getAFSocket", "()Lorg/newsclub/net/unix/AFSocket;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFUNIXSocketExtensions");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/newsclub/net/unix/AFUNIXSocketExtensions", "getPeerCredentials", "()Lorg/newsclub/net/unix/AFUNIXSocketCredentials;", true);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSocketChannel;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
