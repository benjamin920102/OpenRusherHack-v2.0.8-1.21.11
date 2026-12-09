package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFUNIXSelectorProvider$1.class
public final class AFUNIXSelectorProvider$1Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER, "org/newsclub/net/unix/AFUNIXSelectorProvider$1", "Lorg/newsclub/net/unix/AFAddressFamilyConfig<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;", "org/newsclub/net/unix/AFAddressFamilyConfig", null);

classWriter.visitSource("AFUNIXSelectorProvider.java", null);

classWriter.visitOuterClass("org/newsclub/net/unix/AFUNIXSelectorProvider", null, null);

classWriter.visitInnerClass("org/newsclub/net/unix/AFSocket$Constructor", "org/newsclub/net/unix/AFSocket", "Constructor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("org/newsclub/net/unix/AFServerSocket$Constructor", "org/newsclub/net/unix/AFServerSocket", "Constructor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("org/newsclub/net/unix/AFDatagramSocket$Constructor", "org/newsclub/net/unix/AFDatagramSocket", "Constructor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("org/newsclub/net/unix/AFUNIXSelectorProvider$1", null, null, 0);

classWriter.visitInnerClass("java/lang/invoke/MethodHandles$Lookup", "java/lang/invoke/MethodHandles", "Lookup", ACC_PUBLIC | ACC_FINAL | ACC_STATIC);

{
methodVisitor = classWriter.visitMethod(0, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFAddressFamilyConfig", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "socketClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<+Lorg/newsclub/net/unix/AFSocket<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(41, label0);
methodVisitor.visitLdcInsn(Type.getType("Lorg/newsclub/net/unix/AFUNIXSocket;"));
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "socketConstructor", "()Lorg/newsclub/net/unix/AFSocket$Constructor;", "()Lorg/newsclub/net/unix/AFSocket$Constructor<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(46, label0);
methodVisitor.visitInvokeDynamicInsn("newInstance", "()Lorg/newsclub/net/unix/AFSocket$Constructor;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/io/FileDescriptor;Lorg/newsclub/net/unix/AFSocketFactory;)Lorg/newsclub/net/unix/AFSocket;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "org/newsclub/net/unix/AFUNIXSocket", "<init>", "(Ljava/io/FileDescriptor;Lorg/newsclub/net/unix/AFSocketFactory;)V", false), Type.getType("(Ljava/io/FileDescriptor;Lorg/newsclub/net/unix/AFSocketFactory;)Lorg/newsclub/net/unix/AFSocket;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "serverSocketClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<+Lorg/newsclub/net/unix/AFServerSocket<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(51, label0);
methodVisitor.visitLdcInsn(Type.getType("Lorg/newsclub/net/unix/AFUNIXServerSocket;"));
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "serverSocketConstructor", "()Lorg/newsclub/net/unix/AFServerSocket$Constructor;", "()Lorg/newsclub/net/unix/AFServerSocket$Constructor<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(56, label0);
methodVisitor.visitInvokeDynamicInsn("newInstance", "()Lorg/newsclub/net/unix/AFServerSocket$Constructor;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/io/FileDescriptor;)Lorg/newsclub/net/unix/AFServerSocket;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "org/newsclub/net/unix/AFUNIXServerSocket", "<init>", "(Ljava/io/FileDescriptor;)V", false), Type.getType("(Ljava/io/FileDescriptor;)Lorg/newsclub/net/unix/AFServerSocket;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "socketChannelClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<+Lorg/newsclub/net/unix/AFSocketChannel<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitLdcInsn(Type.getType("Lorg/newsclub/net/unix/AFUNIXSocketChannel;"));
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "serverSocketChannelClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<+Lorg/newsclub/net/unix/AFServerSocketChannel<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(66, label0);
methodVisitor.visitLdcInsn(Type.getType("Lorg/newsclub/net/unix/AFUNIXServerSocketChannel;"));
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "datagramSocketClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<+Lorg/newsclub/net/unix/AFDatagramSocket<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(71, label0);
methodVisitor.visitLdcInsn(Type.getType("Lorg/newsclub/net/unix/AFUNIXDatagramSocket;"));
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "datagramSocketConstructor", "()Lorg/newsclub/net/unix/AFDatagramSocket$Constructor;", "()Lorg/newsclub/net/unix/AFDatagramSocket$Constructor<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(76, label0);
methodVisitor.visitInvokeDynamicInsn("newSocket", "()Lorg/newsclub/net/unix/AFDatagramSocket$Constructor;", new Handle(Opcodes.H_INVOKESTATIC, "java/lang/invoke/LambdaMetafactory", "metafactory", "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;", false), new Object[]{Type.getType("(Ljava/io/FileDescriptor;)Lorg/newsclub/net/unix/AFDatagramSocket;"), new Handle(Opcodes.H_NEWINVOKESPECIAL, "org/newsclub/net/unix/AFUNIXDatagramSocket", "<init>", "(Ljava/io/FileDescriptor;)V", false), Type.getType("(Ljava/io/FileDescriptor;)Lorg/newsclub/net/unix/AFDatagramSocket;")});
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "datagramChannelClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<+Lorg/newsclub/net/unix/AFDatagramChannel<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;>;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(81, label0);
methodVisitor.visitLdcInsn(Type.getType("Lorg/newsclub/net/unix/AFUNIXDatagramChannel;"));
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSelectorProvider$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
