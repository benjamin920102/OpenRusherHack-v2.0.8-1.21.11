package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFSocketChannel$AFSocketSupplier.class
public final class AFSocketChannel$AFSocketSupplierDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/newsclub/net/unix/AFSocketChannel$AFSocketSupplier", "<A:Lorg/newsclub/net/unix/AFSocketAddress;>Ljava/lang/Object;", "java/lang/Object", null);

classWriter.visitSource("AFSocketChannel.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Ljava/lang/FunctionalInterface;", true);
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("org/newsclub/net/unix/AFSocketChannel$AFSocketSupplier", "org/newsclub/net/unix/AFSocketChannel", "AFSocketSupplier", ACC_PROTECTED | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "newInstance", "()Lorg/newsclub/net/unix/AFSocket;", "()Lorg/newsclub/net/unix/AFSocket<TA;>;", new String[] { "java/io/IOException" });
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
