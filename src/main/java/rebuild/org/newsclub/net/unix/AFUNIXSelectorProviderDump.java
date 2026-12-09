package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFUNIXSelectorProvider.class
public final class AFUNIXSelectorProviderDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
return classWriter.toByteArray();
}
private static final class Part0 implements Opcodes {
final ClassWriter classWriter;
Part0(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "org/newsclub/net/unix/AFUNIXSelectorProvider", "Lorg/newsclub/net/unix/AFSelectorProvider<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;", "org/newsclub/net/unix/AFSelectorProvider", null);
classWriter.visitSource("AFUNIXSelectorProvider.java", null);
classWriter.visitInnerClass("org/newsclub/net/unix/AFUNIXSelectorProvider$1", null, null, 0);
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "INSTANCE", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_STATIC, "AF_UNIX", "Lorg/newsclub/net/unix/AFAddressFamily;", "Lorg/newsclub/net/unix/AFAddressFamily<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;", null);
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, TypePath.fromString("0;"), "Lorg/eclipse/jdt/annotation/NonNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(86, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSelectorProvider", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(87, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "getInstance", "()Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/kohlschutter/annotations/compiletime/SuppressFBWarnings;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, "MS_EXPOSE_REP");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(96, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFUNIXSelectorProvider", "INSTANCE", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "provider", "()Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(105, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFUNIXSelectorProvider", "getInstance", "()Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "newSocketPair", "(Lorg/newsclub/net/unix/AFSomeSocket;Lorg/newsclub/net/unix/AFSomeSocket;)Lorg/newsclub/net/unix/AFSocketPair;", "<P::Lorg/newsclub/net/unix/AFSomeSocket;>(TP;TP;)Lorg/newsclub/net/unix/AFSocketPair<TP;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(110, label0);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFUNIXSocketPair");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFUNIXSocketPair", "<init>", "(Lorg/newsclub/net/unix/AFSomeSocket;Lorg/newsclub/net/unix/AFSomeSocket;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("s1", "Lorg/newsclub/net/unix/AFSomeSocket;", "TP;", label0, label1, 1);
methodVisitor.visitLocalVariable("s2", "Lorg/newsclub/net/unix/AFSomeSocket;", "TP;", label0, label1, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "openSocketChannelPair", "()Lorg/newsclub/net/unix/AFUNIXSocketPair;", "()Lorg/newsclub/net/unix/AFUNIXSocketPair<Lorg/newsclub/net/unix/AFUNIXSocketChannel;>;", new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(116, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSelectorProvider", "openSocketChannelPair", "()Lorg/newsclub/net/unix/AFSocketPair;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFUNIXSocketPair");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "openDatagramChannelPair", "()Lorg/newsclub/net/unix/AFUNIXSocketPair;", "()Lorg/newsclub/net/unix/AFUNIXSocketPair<Lorg/newsclub/net/unix/AFUNIXDatagramChannel;>;", new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(122, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSelectorProvider", "openDatagramChannelPair", "()Lorg/newsclub/net/unix/AFSocketPair;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFUNIXSocketPair");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "newSocket", "()Lorg/newsclub/net/unix/AFUNIXSocket;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(127, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFUNIXSocket", "newInstance", "()Lorg/newsclub/net/unix/AFUNIXSocket;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "openDatagramChannel", "()Lorg/newsclub/net/unix/AFUNIXDatagramChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(132, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFUNIXDatagramSocket", "newInstance", "()Lorg/newsclub/net/unix/AFUNIXDatagramSocket;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXDatagramSocket", "getChannel", "()Lorg/newsclub/net/unix/AFUNIXDatagramChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "openDatagramChannel", "(Ljava/net/ProtocolFamily;)Lorg/newsclub/net/unix/AFUNIXDatagramChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(137, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSelectorProvider", "openDatagramChannel", "(Ljava/net/ProtocolFamily;)Lorg/newsclub/net/unix/AFDatagramChannel;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFUNIXDatagramChannel");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("family", "Ljava/net/ProtocolFamily;", null, label0, label1, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "openServerSocketChannel", "()Lorg/newsclub/net/unix/AFUNIXServerSocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(142, label0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFUNIXServerSocket", "newInstance", "()Lorg/newsclub/net/unix/AFUNIXServerSocket;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXServerSocket", "getChannel", "()Lorg/newsclub/net/unix/AFUNIXServerSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "openServerSocketChannel", "(Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFUNIXServerSocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(147, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFUNIXSocketAddress", "unwrap", "(Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFUNIXSocketAddress;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFUNIXServerSocket", "bindOn", "(Lorg/newsclub/net/unix/AFUNIXSocketAddress;)Lorg/newsclub/net/unix/AFUNIXServerSocket;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXServerSocket", "getChannel", "()Lorg/newsclub/net/unix/AFUNIXServerSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("sa", "Ljava/net/SocketAddress;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "openSocketChannel", "()Lorg/newsclub/net/unix/AFUNIXSocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(152, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSelectorProvider", "openSocketChannel", "()Lorg/newsclub/net/unix/AFSocketChannel;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFUNIXSocketChannel");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "openSocketChannel", "(Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFUNIXSocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(157, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFUNIXSocketAddress", "unwrap", "(Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFUNIXSocketAddress;", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFUNIXSocket", "connectTo", "(Lorg/newsclub/net/unix/AFUNIXSocketAddress;)Lorg/newsclub/net/unix/AFUNIXSocket;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSocket", "getChannel", "()Lorg/newsclub/net/unix/AFUNIXSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("sa", "Ljava/net/SocketAddress;", null, label0, label1, 1);
methodVisitor.visitMaxs(1, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "protocolFamily", "()Ljava/net/ProtocolFamily;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(162, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFUNIXProtocolFamily", "UNIX", "Lorg/newsclub/net/unix/AFUNIXProtocolFamily;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "addressFamily", "()Lorg/newsclub/net/unix/AFAddressFamily;", "()Lorg/newsclub/net/unix/AFAddressFamily<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;", null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, TypePath.fromString("0;"), "Lorg/eclipse/jdt/annotation/NonNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(167, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFUNIXSocketAddress", "AF_UNIX", "Lorg/newsclub/net/unix/AFAddressFamily;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openSocketChannel", "(Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFSocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "openSocketChannel", "(Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFUNIXSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openSocketChannel", "()Lorg/newsclub/net/unix/AFSocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "openSocketChannel", "()Lorg/newsclub/net/unix/AFUNIXSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openServerSocketChannel", "(Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFServerSocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "openServerSocketChannel", "(Ljava/net/SocketAddress;)Lorg/newsclub/net/unix/AFUNIXServerSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openServerSocketChannel", "()Lorg/newsclub/net/unix/AFServerSocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "openServerSocketChannel", "()Lorg/newsclub/net/unix/AFUNIXServerSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openDatagramChannel", "(Ljava/net/ProtocolFamily;)Lorg/newsclub/net/unix/AFDatagramChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "openDatagramChannel", "(Ljava/net/ProtocolFamily;)Lorg/newsclub/net/unix/AFUNIXDatagramChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openDatagramChannel", "()Lorg/newsclub/net/unix/AFDatagramChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "openDatagramChannel", "()Lorg/newsclub/net/unix/AFUNIXDatagramChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openDatagramChannelPair", "()Lorg/newsclub/net/unix/AFSocketPair;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "openDatagramChannelPair", "()Lorg/newsclub/net/unix/AFUNIXSocketPair;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openSocketChannelPair", "()Lorg/newsclub/net/unix/AFSocketPair;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "openSocketChannelPair", "()Lorg/newsclub/net/unix/AFUNIXSocketPair;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}
}
private static final class Part1 implements Opcodes {
final ClassWriter classWriter;
Part1(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_BRIDGE | ACC_SYNTHETIC, "newSocket", "()Lorg/newsclub/net/unix/AFSocket;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "newSocket", "()Lorg/newsclub/net/unix/AFUNIXSocket;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openSocketChannel", "()Ljava/nio/channels/SocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "openSocketChannel", "()Lorg/newsclub/net/unix/AFUNIXSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openServerSocketChannel", "()Ljava/nio/channels/ServerSocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "openServerSocketChannel", "()Lorg/newsclub/net/unix/AFUNIXServerSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openDatagramChannel", "(Ljava/net/ProtocolFamily;)Ljava/nio/channels/DatagramChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "openDatagramChannel", "(Ljava/net/ProtocolFamily;)Lorg/newsclub/net/unix/AFUNIXDatagramChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "openDatagramChannel", "()Ljava/nio/channels/DatagramChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(31, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "openDatagramChannel", "()Lorg/newsclub/net/unix/AFUNIXDatagramChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(32, label0);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFUNIXSelectorProvider");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFUNIXSelectorProvider", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFUNIXSelectorProvider", "INSTANCE", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(35, label1);
methodVisitor.visitLdcInsn("un");
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFUNIXSocketAddress", "AF_UNIX", "Lorg/newsclub/net/unix/AFAddressFamily;");
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFUNIXSelectorProvider$1");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFUNIXSelectorProvider$1", "<init>", "()V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(36, label2);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFAddressFamily", "registerAddressFamilyImpl", "(Ljava/lang/String;Lorg/newsclub/net/unix/AFAddressFamily;Lorg/newsclub/net/unix/AFAddressFamilyConfig;)Lorg/newsclub/net/unix/AFAddressFamily;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFUNIXSelectorProvider", "AF_UNIX", "Lorg/newsclub/net/unix/AFAddressFamily;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(35, label3);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
