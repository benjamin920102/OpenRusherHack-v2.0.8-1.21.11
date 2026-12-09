package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFSocketAddress$AFSocketAddressConstructor.class
public final class AFSocketAddress$AFSocketAddressConstructorDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/newsclub/net/unix/AFSocketAddress$AFSocketAddressConstructor", "<T:Lorg/newsclub/net/unix/AFSocketAddress;>Ljava/lang/Object;", "java/lang/Object", null);

classWriter.visitSource("AFSocketAddress.java", null);

{
annotationVisitor0 = classWriter.visitAnnotation("Ljava/lang/FunctionalInterface;", true);
annotationVisitor0.visitEnd();
}
classWriter.visitInnerClass("org/newsclub/net/unix/AFSocketAddress$AFSocketAddressConstructor", "org/newsclub/net/unix/AFSocketAddress", "AFSocketAddressConstructor", ACC_PROTECTED | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_ABSTRACT, "newAFSocketAddress", "(I[BLjava/nio/ByteBuffer;)Lorg/newsclub/net/unix/AFSocketAddress;", "(I[BLjava/nio/ByteBuffer;)TT;", new String[] { "java/net/SocketException" });
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/eclipse/jdt/annotation/NonNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
