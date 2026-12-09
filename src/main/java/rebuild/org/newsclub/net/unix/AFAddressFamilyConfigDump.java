package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFAddressFamilyConfig.class
public final class AFAddressFamilyConfigDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_SUPER | ACC_ABSTRACT, "org/newsclub/net/unix/AFAddressFamilyConfig", "<A:Lorg/newsclub/net/unix/AFSocketAddress;>Ljava/lang/Object;", "java/lang/Object", null);

classWriter.visitSource("AFAddressFamilyConfig.java", null);

classWriter.visitInnerClass("org/newsclub/net/unix/AFSocket$Constructor", "org/newsclub/net/unix/AFSocket", "Constructor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("org/newsclub/net/unix/AFServerSocket$Constructor", "org/newsclub/net/unix/AFServerSocket", "Constructor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("org/newsclub/net/unix/AFDatagramSocket$Constructor", "org/newsclub/net/unix/AFDatagramSocket", "Constructor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(40, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFAddressFamilyConfig;", "Lorg/newsclub/net/unix/AFAddressFamilyConfig<TA;>;", label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "socketClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<+Lorg/newsclub/net/unix/AFSocket<TA;>;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "socketConstructor", "()Lorg/newsclub/net/unix/AFSocket$Constructor;", "()Lorg/newsclub/net/unix/AFSocket$Constructor<TA;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "serverSocketClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<+Lorg/newsclub/net/unix/AFServerSocket<TA;>;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "serverSocketConstructor", "()Lorg/newsclub/net/unix/AFServerSocket$Constructor;", "()Lorg/newsclub/net/unix/AFServerSocket$Constructor<TA;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "socketChannelClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<+Lorg/newsclub/net/unix/AFSocketChannel<TA;>;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "serverSocketChannelClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<+Lorg/newsclub/net/unix/AFServerSocketChannel<TA;>;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "datagramSocketClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<+Lorg/newsclub/net/unix/AFDatagramSocket<TA;>;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "datagramSocketConstructor", "()Lorg/newsclub/net/unix/AFDatagramSocket$Constructor;", "()Lorg/newsclub/net/unix/AFDatagramSocket$Constructor<TA;>;", null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED | ACC_ABSTRACT, "datagramChannelClass", "()Ljava/lang/Class;", "()Ljava/lang/Class<+Lorg/newsclub/net/unix/AFDatagramChannel<TA;>;>;", null);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
