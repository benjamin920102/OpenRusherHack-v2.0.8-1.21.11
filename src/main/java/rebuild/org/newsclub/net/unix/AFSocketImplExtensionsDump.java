package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFSocketImplExtensions.class
public final class AFSocketImplExtensionsDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_ABSTRACT | ACC_INTERFACE, "org/newsclub/net/unix/AFSocketImplExtensions", "<A:Lorg/newsclub/net/unix/AFSocketAddress;>Ljava/lang/Object;", "java/lang/Object", null);

classWriter.visitSource("AFSocketImplExtensions.java", null);

classWriter.visitEnd();

return classWriter.toByteArray();
}
}
