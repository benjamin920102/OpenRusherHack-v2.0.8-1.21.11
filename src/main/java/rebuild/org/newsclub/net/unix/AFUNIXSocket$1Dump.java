package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFUNIXSocket$1.class
public final class AFUNIXSocket$1Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER, "org/newsclub/net/unix/AFUNIXSocket$1", "Ljava/lang/Object;Lorg/newsclub/net/unix/AFSocket$Constructor<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;", "java/lang/Object", new String[] { "org/newsclub/net/unix/AFSocket$Constructor" });

classWriter.visitSource("AFUNIXSocket.java", null);

classWriter.visitOuterClass("org/newsclub/net/unix/AFUNIXSocket", null, null);

classWriter.visitInnerClass("org/newsclub/net/unix/AFUNIXSocket$1", null, null, 0);

classWriter.visitInnerClass("org/newsclub/net/unix/AFSocket$Constructor", "org/newsclub/net/unix/AFSocket", "Constructor", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(0, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSocket$1;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "newInstance", "(Ljava/io/FileDescriptor;Lorg/newsclub/net/unix/AFSocketFactory;)Lorg/newsclub/net/unix/AFSocket;", "(Ljava/io/FileDescriptor;Lorg/newsclub/net/unix/AFSocketFactory<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;)Lorg/newsclub/net/unix/AFSocket<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;", new String[] { "java/net/SocketException" });
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/eclipse/jdt/annotation/NonNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFUNIXSocket");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFUNIXSocketImpl");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFUNIXSocketImpl", "<init>", "(Ljava/io/FileDescriptor;)V", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFUNIXSocket", "<init>", "(Lorg/newsclub/net/unix/AFSocketImpl;Lorg/newsclub/net/unix/AFSocketFactory;Lorg/newsclub/net/unix/AFUNIXSocket$1;)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFUNIXSocket$1;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("fdObj", "Ljava/io/FileDescriptor;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("factory", "Lorg/newsclub/net/unix/AFSocketFactory;", "Lorg/newsclub/net/unix/AFSocketFactory<Lorg/newsclub/net/unix/AFUNIXSocketAddress;>;", label0, label1, 2);
methodVisitor.visitMaxs(5, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
