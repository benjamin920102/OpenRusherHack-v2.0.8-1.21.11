package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFServerSocketChannel.class
public final class AFServerSocketChannelDump implements Opcodes {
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
classWriter.visit(V1_8, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "org/newsclub/net/unix/AFServerSocketChannel", "<A:Lorg/newsclub/net/unix/AFSocketAddress;>Ljava/nio/channels/ServerSocketChannel;Lorg/newsclub/net/unix/FileDescriptorAccess;", "java/nio/channels/ServerSocketChannel", new String[] { "org/newsclub/net/unix/FileDescriptorAccess" });
classWriter.visitSource("AFServerSocketChannel.java", null);
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "afSocket", "Lorg/newsclub/net/unix/AFServerSocket;", "Lorg/newsclub/net/unix/AFServerSocket<TA;>;", null);
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/eclipse/jdt/annotation/NonNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "<init>", "(Lorg/newsclub/net/unix/AFServerSocket;Lorg/newsclub/net/unix/AFSelectorProvider;)V", "(Lorg/newsclub/net/unix/AFServerSocket<TA;>;Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;)V", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(52, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/nio/channels/ServerSocketChannel", "<init>", "(Ljava/nio/channels/spi/SelectorProvider;)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(53, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Objects", "requireNonNull", "(Ljava/lang/Object;)Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFServerSocket");
methodVisitor.visitFieldInsn(PUTFIELD, "org/newsclub/net/unix/AFServerSocketChannel", "afSocket", "Lorg/newsclub/net/unix/AFServerSocket;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(54, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label3, 0);
methodVisitor.visitLocalVariable("socket", "Lorg/newsclub/net/unix/AFServerSocket;", "Lorg/newsclub/net/unix/AFServerSocket<TA;>;", label0, label3, 1);
methodVisitor.visitLocalVariable("sp", "Lorg/newsclub/net/unix/AFSelectorProvider;", "Lorg/newsclub/net/unix/AFSelectorProvider<TA;>;", label0, label3, 2);
methodVisitor.visitMaxs(2, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "getOption", "(Ljava/net/SocketOption;)Ljava/lang/Object;", "<T:Ljava/lang/Object;>(Ljava/net/SocketOption<TT;>;)TT;", new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(INSTANCEOF, "org/newsclub/net/unix/AFSocketOption");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(62, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocketChannel", "getAFCore", "()Lorg/newsclub/net/unix/AFSocketCore;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFSocketOption");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocketCore", "getOption", "(Lorg/newsclub/net/unix/AFSocketOption;)Ljava/lang/Object;", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(64, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "resolve", "(Ljava/net/SocketOption;)Ljava/lang/Integer;", false);
methodVisitor.visitVarInsn(ASTORE, 2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(65, label3);
methodVisitor.visitVarInsn(ALOAD, 2);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(66, label5);
methodVisitor.visitTypeInsn(NEW, "java/lang/UnsupportedOperationException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("unsupported option");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/UnsupportedOperationException", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(68, label4);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/lang/Integer"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFServerSocketChannel", "afSocket", "Lorg/newsclub/net/unix/AFServerSocket;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocket", "getAFImpl", "()Lorg/newsclub/net/unix/AFSocketImpl;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Integer", "intValue", "()I", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocketImpl", "getOption", "(I)Ljava/lang/Object;", false);
methodVisitor.visitInsn(ARETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label6, 0);
methodVisitor.visitLocalVariable("name", "Ljava/net/SocketOption;", "Ljava/net/SocketOption<TT;>;", label0, label6, 1);
methodVisitor.visitLocalVariable("optionId", "Ljava/lang/Integer;", null, label3, label6, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "setOption", "(Ljava/net/SocketOption;Ljava/lang/Object;)Lorg/newsclub/net/unix/AFServerSocketChannel;", "<T:Ljava/lang/Object;>(Ljava/net/SocketOption<TT;>;TT;)Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(74, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(INSTANCEOF, "org/newsclub/net/unix/AFSocketOption");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(75, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocketChannel", "getAFCore", "()Lorg/newsclub/net/unix/AFSocketCore;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFSocketOption");
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocketCore", "setOption", "(Lorg/newsclub/net/unix/AFSocketOption;Ljava/lang/Object;)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(76, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(78, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "resolve", "(Ljava/net/SocketOption;)Ljava/lang/Integer;", false);
methodVisitor.visitVarInsn(ASTORE, 3);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(79, label4);
methodVisitor.visitVarInsn(ALOAD, 3);
Label label5 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label5);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(80, label6);
methodVisitor.visitTypeInsn(NEW, "java/lang/UnsupportedOperationException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("unsupported option");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/UnsupportedOperationException", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ATHROW);
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(82, label5);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"java/lang/Integer"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFServerSocketChannel", "afSocket", "Lorg/newsclub/net/unix/AFServerSocket;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocket", "getAFImpl", "()Lorg/newsclub/net/unix/AFSocketImpl;", false);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/Integer", "intValue", "()I", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocketImpl", "setOption", "(ILjava/lang/Object;)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(84, label7);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label8, 0);
methodVisitor.visitLocalVariable("name", "Ljava/net/SocketOption;", "Ljava/net/SocketOption<TT;>;", label0, label8, 1);
methodVisitor.visitLocalVariable("value", "Ljava/lang/Object;", "TT;", label0, label8, 2);
methodVisitor.visitLocalVariable("optionId", "Ljava/lang/Integer;", null, label4, label8, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "supportedOptions", "()Ljava/util/Set;", "()Ljava/util/Set<Ljava/net/SocketOption<*>;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(89, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "SUPPORTED_SOCKET_OPTIONS", "Ljava/util/Set;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "bind", "(Ljava/net/SocketAddress;I)Lorg/newsclub/net/unix/AFServerSocketChannel;", "(Ljava/net/SocketAddress;I)Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(96, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFServerSocketChannel", "afSocket", "Lorg/newsclub/net/unix/AFServerSocket;");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocket", "bind", "(Ljava/net/SocketAddress;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(97, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("local", "Ljava/net/SocketAddress;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("backlog", "I", null, label0, label2, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "socket", "()Lorg/newsclub/net/unix/AFServerSocket;", "()Lorg/newsclub/net/unix/AFServerSocket<TA;>;", null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/kohlschutter/annotations/compiletime/SuppressFBWarnings;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, "EI_EXPOSE_REP");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(103, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFServerSocketChannel", "afSocket", "Lorg/newsclub/net/unix/AFServerSocket;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "accept", "()Lorg/newsclub/net/unix/AFSocketChannel;", "()Lorg/newsclub/net/unix/AFSocketChannel<TA;>;", new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(108, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFServerSocketChannel", "afSocket", "Lorg/newsclub/net/unix/AFServerSocket;");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocket", "accept1", "(Z)Lorg/newsclub/net/unix/AFSocket;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(109, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
methodVisitor.visitInsn(ACONST_NULL);
Label label3 = new Label();
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"org/newsclub/net/unix/AFSocket"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocket", "getChannel", "()Lorg/newsclub/net/unix/AFSocketChannel;", false);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"org/newsclub/net/unix/AFSocketChannel"});
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label4, 0);
methodVisitor.visitLocalVariable("socket", "Lorg/newsclub/net/unix/AFSocket;", "Lorg/newsclub/net/unix/AFSocket<TA;>;", label1, label4, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "getLocalAddress", "()Lorg/newsclub/net/unix/AFSocketAddress;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(114, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFServerSocketChannel", "afSocket", "Lorg/newsclub/net/unix/AFServerSocket;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocket", "getLocalSocketAddress", "()Lorg/newsclub/net/unix/AFSocketAddress;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "isLocalSocketAddressValid", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(126, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFServerSocketChannel", "afSocket", "Lorg/newsclub/net/unix/AFServerSocket;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocket", "isLocalSocketAddressValid", "()Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_FINAL, "implCloseSelectableChannel", "()V", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(131, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFServerSocketChannel", "afSocket", "Lorg/newsclub/net/unix/AFServerSocket;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocket", "close", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(132, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_FINAL, "implConfigureBlocking", "(Z)V", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(136, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocketChannel", "getAFCore", "()Lorg/newsclub/net/unix/AFSocketCore;", false);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocketCore", "implConfigureBlocking", "(Z)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(137, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("block", "Z", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_FINAL, "getAFCore", "()Lorg/newsclub/net/unix/AFSocketCore;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(140, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFServerSocketChannel", "afSocket", "Lorg/newsclub/net/unix/AFServerSocket;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocket", "getAFImpl", "()Lorg/newsclub/net/unix/AFSocketImpl;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFSocketImpl", "getCore", "()Lorg/newsclub/net/unix/AFSocketCore;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "getFileDescriptor", "()Ljava/io/FileDescriptor;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(145, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFServerSocketChannel", "afSocket", "Lorg/newsclub/net/unix/AFServerSocket;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocket", "getFileDescriptor", "()Ljava/io/FileDescriptor;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label1, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "isDeleteOnClose", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(157, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocketChannel", "socket", "()Lorg/newsclub/net/unix/AFServerSocket;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocket", "isDeleteOnClose", "()Z", false);
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_FINAL, "setDeleteOnClose", "(Z)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(170, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocketChannel", "socket", "()Lorg/newsclub/net/unix/AFServerSocket;", false);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocket", "setDeleteOnClose", "(Z)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(171, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("b", "Z", null, label0, label2, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "getLocalAddress", "()Ljava/net/SocketAddress;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocketChannel", "getLocalAddress", "()Lorg/newsclub/net/unix/AFSocketAddress;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "accept", "()Ljava/nio/channels/SocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocketChannel", "accept", "()Lorg/newsclub/net/unix/AFSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "socket", "()Ljava/net/ServerSocket;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lcom/kohlschutter/annotations/compiletime/SuppressFBWarnings;", false);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visit(null, "EI_EXPOSE_REP");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocketChannel", "socket", "()Lorg/newsclub/net/unix/AFServerSocket;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "setOption", "(Ljava/net/SocketOption;Ljava/lang/Object;)Ljava/nio/channels/ServerSocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocketChannel", "setOption", "(Ljava/net/SocketOption;Ljava/lang/Object;)Lorg/newsclub/net/unix/AFServerSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "bind", "(Ljava/net/SocketAddress;I)Ljava/nio/channels/ServerSocketChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocketChannel", "bind", "(Ljava/net/SocketAddress;I)Lorg/newsclub/net/unix/AFServerSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_BRIDGE | ACC_SYNTHETIC, "setOption", "(Ljava/net/SocketOption;Ljava/lang/Object;)Ljava/nio/channels/NetworkChannel;", null, new String[] { "java/io/IOException" });
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/newsclub/net/unix/AFServerSocketChannel", "setOption", "(Ljava/net/SocketOption;Ljava/lang/Object;)Lorg/newsclub/net/unix/AFServerSocketChannel;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFServerSocketChannel;", "Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;", label0, label1, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
